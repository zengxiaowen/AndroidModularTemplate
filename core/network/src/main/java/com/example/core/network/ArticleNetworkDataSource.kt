package com.example.core.network

interface ArticleNetworkDataSource {
    suspend fun getArticles(page: Int, pageSize: Int): List<ArticleDto>
}

