package com.example.core.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "article_remote_keys")
data class ArticleRemoteKeyEntity(
    @PrimaryKey val articleId: Long,
    val prevKey: Int?,
    val nextKey: Int?,
)
