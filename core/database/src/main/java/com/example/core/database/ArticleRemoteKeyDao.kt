package com.example.core.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface ArticleRemoteKeyDao {
    @Query("SELECT * FROM article_remote_keys WHERE articleId = :articleId")
    suspend fun remoteKeyByArticleId(articleId: Long): ArticleRemoteKeyEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(keys: List<ArticleRemoteKeyEntity>)

    @Query("DELETE FROM article_remote_keys")
    suspend fun clearAll()
}
