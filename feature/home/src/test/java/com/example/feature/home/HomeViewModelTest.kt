package com.example.feature.home

import androidx.paging.PagingData
import com.example.core.model.Article
import com.example.domain.ArticleRepository
import com.example.domain.ObserveArticlesUseCase
import com.example.domain.RefreshArticlesUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {
    private val dispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun refreshUpdatesUiStateAfterRepositoryRefresh() = runTest(dispatcher) {
        val repository = FakeArticleRepository()
        val viewModel = HomeViewModel(
            observeArticles = ObserveArticlesUseCase(repository),
            refreshArticles = RefreshArticlesUseCase(repository),
        )

        viewModel.refresh()
        advanceUntilIdle()

        assertEquals(1, repository.refreshCount)
        assertFalse(viewModel.uiState.value.isManualRefreshing)
        assertEquals("刷新完成", viewModel.uiState.value.message)
    }
}

private class FakeArticleRepository : ArticleRepository {
    var refreshCount = 0

    override fun observeArticles(): Flow<PagingData<Article>> {
        return flowOf(PagingData.empty())
    }

    override suspend fun refreshArticles() {
        refreshCount += 1
    }
}
