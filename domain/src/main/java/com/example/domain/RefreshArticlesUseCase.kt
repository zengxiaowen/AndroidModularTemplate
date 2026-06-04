package com.example.domain

import javax.inject.Inject

class RefreshArticlesUseCase @Inject constructor(
    private val repository: ArticleRepository,
) {
    suspend operator fun invoke() = repository.refreshArticles()
}

