package com.example.core.data

import com.example.core.database.ArticleEntity
import com.example.core.model.Article
import com.example.core.network.ArticleDto

fun ArticleDto.toEntity(): ArticleEntity {
    return ArticleEntity(
        id = id,
        title = title,
        summary = summary,
        category = category,
        publishedAt = publishedAt,
    )
}

fun ArticleEntity.toDomain(): Article {
    return Article(
        id = id,
        title = title,
        summary = summary,
        category = category,
        publishedAt = publishedAt,
    )
}

