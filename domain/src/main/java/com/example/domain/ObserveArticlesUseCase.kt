package com.example.domain

import javax.inject.Inject

class ObserveArticlesUseCase @Inject constructor(
    private val repository: ArticleRepository,
) {
    operator fun invoke() = repository.observeArticles()
}

