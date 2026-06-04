package com.example.core.data

import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import androidx.room.withTransaction
import com.example.core.database.AppDatabase
import com.example.core.database.ArticleEntity
import com.example.core.database.ArticleRemoteKeyEntity
import com.example.core.network.ArticleNetworkDataSource
import javax.inject.Inject

@OptIn(ExperimentalPagingApi::class)
class ArticleRemoteMediator @Inject constructor(
    private val database: AppDatabase,
    private val network: ArticleNetworkDataSource,
) : RemoteMediator<Int, ArticleEntity>() {
    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, ArticleEntity>,
    ): MediatorResult {
        val page = when (loadType) {
            LoadType.REFRESH -> 1
            LoadType.PREPEND -> return MediatorResult.Success(endOfPaginationReached = true)
            LoadType.APPEND -> {
                val lastItem = state.lastItemOrNull()
                    ?: return MediatorResult.Success(endOfPaginationReached = true)
                val remoteKey = database.articleRemoteKeyDao().remoteKeyByArticleId(lastItem.id)
                remoteKey?.nextKey ?: return MediatorResult.Success(endOfPaginationReached = true)
            }
        }

        return runCatching {
            val pageSize = state.config.pageSize
            val articles = network.getArticles(page = page, pageSize = pageSize)
            val endOfPaginationReached = articles.isEmpty()
            val prevKey = if (page == 1) null else page - 1
            val nextKey = if (endOfPaginationReached) null else page + 1

            database.withTransaction {
                if (loadType == LoadType.REFRESH) {
                    database.articleRemoteKeyDao().clearAll()
                    database.articleDao().clearAll()
                }
                database.articleDao().insertAll(articles.map { it.toEntity() })
                database.articleRemoteKeyDao().insertAll(
                    articles.map {
                        ArticleRemoteKeyEntity(
                            articleId = it.id,
                            prevKey = prevKey,
                            nextKey = nextKey,
                        )
                    },
                )
            }

            MediatorResult.Success(endOfPaginationReached = endOfPaginationReached)
        }.getOrElse { throwable ->
            MediatorResult.Error(throwable)
        }
    }
}
