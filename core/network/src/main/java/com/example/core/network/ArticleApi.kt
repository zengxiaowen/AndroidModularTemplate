package com.example.core.network

import retrofit2.http.GET
import retrofit2.http.Query

interface ArticleApi {
    @GET("articles")
    suspend fun getArticles(
        @Query("page") page: Int,
        @Query("page_size") pageSize: Int,
    ): List<ArticleDto>
}

