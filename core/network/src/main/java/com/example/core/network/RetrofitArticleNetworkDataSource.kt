package com.example.core.network

import javax.inject.Inject

class RetrofitArticleNetworkDataSource @Inject constructor(
    private val api: ArticleApi,
) : ArticleNetworkDataSource {
    override suspend fun getArticles(page: Int, pageSize: Int): List<ArticleDto> {
        return runCatching {
            api.getArticles(page = page, pageSize = pageSize)
        }.getOrElse {
            demoArticles(page = page, pageSize = pageSize)
        }
    }

    private fun demoArticles(page: Int, pageSize: Int): List<ArticleDto> {
        if (page > 3) return emptyList()
        val start = (page - 1) * pageSize
        return List(pageSize) { index ->
            val id = start + index + 1L
            ArticleDto(
                id = id,
                title = "模块化架构示例 #$id",
                summary = "这是一条内置示例数据，用于在没有后端服务时验证 Paging、Room 和 Compose 状态渲染。",
                category = if (id % 2L == 0L) "Architecture" else "Jetpack",
                publishedAt = "2026-06-${(id % 28L + 1L).toString().padStart(2, '0')}",
            )
        }
    }
}

