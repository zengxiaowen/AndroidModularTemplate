package com.example.core.data

import com.example.core.network.ArticleDto
import org.junit.Assert.assertEquals
import org.junit.Test

class ArticleMappersTest {
    @Test
    fun dtoMapsToEntityAndDomainModel() {
        val dto = ArticleDto(
            id = 7,
            title = "Android 架构",
            summary = "Repository 隔离数据来源",
            category = "Architecture",
            publishedAt = "2026-06-04",
        )

        val domain = dto.toEntity().toDomain()

        assertEquals(7, domain.id)
        assertEquals("Android 架构", domain.title)
        assertEquals("Repository 隔离数据来源", domain.summary)
        assertEquals("Architecture", domain.category)
        assertEquals("2026-06-04", domain.publishedAt)
    }
}

