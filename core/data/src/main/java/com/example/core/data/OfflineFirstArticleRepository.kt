package com.example.core.data

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import androidx.room.withTransaction
import com.example.core.database.AppDatabase
import com.example.core.database.ArticleRemoteKeyEntity
import com.example.core.model.Article
import com.example.core.network.ArticleNetworkDataSource
import com.example.domain.ArticleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class OfflineFirstArticleRepository @Inject constructor(
    private val database: AppDatabase,
    private val network: ArticleNetworkDataSource,
    private val remoteMediator: ArticleRemoteMediator,
) : ArticleRepository {
    @OptIn(ExperimentalPagingApi::class)
    override fun observeArticles(): Flow<PagingData<Article>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                initialLoadSize = 20,
                prefetchDistance = 5,
                enablePlaceholders = false,
            ),
            remoteMediator = remoteMediator,
            pagingSourceFactory = { database.articleDao().pagingSource() },
        ).flow.map { pagingData ->
            pagingData.map { it.toDomain() }
        }
    }

    override suspend fun refreshArticles() {
        val articles = network.getArticles(page = 1, pageSize = 20)
        database.withTransaction {
            database.articleRemoteKeyDao().clearAll()
            database.articleDao().clearAll()
            database.articleDao().insertAll(articles.map { it.toEntity() })
            database.articleRemoteKeyDao().insertAll(
                articles.map {
                    ArticleRemoteKeyEntity(
                        articleId = it.id,
                        prevKey = null,
                        nextKey = 2,
                    )
                },
            )
        }
    }
}
