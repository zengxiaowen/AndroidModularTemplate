package com.example.core.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ArticleDto(
    val id: Long,
    val title: String,
    val summary: String,
    val category: String,
    @SerialName("published_at")
    val publishedAt: String,
)

