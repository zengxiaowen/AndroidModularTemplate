package com.example.domain

import androidx.paging.PagingData
import com.example.core.model.Article
import kotlinx.coroutines.flow.Flow

interface ArticleRepository {
    fun observeArticles(): Flow<PagingData<Article>>
    suspend fun refreshArticles()
}

