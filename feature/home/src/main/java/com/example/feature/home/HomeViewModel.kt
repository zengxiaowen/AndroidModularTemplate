package com.example.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.core.model.Article
import com.example.domain.ObserveArticlesUseCase
import com.example.domain.RefreshArticlesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    observeArticles: ObserveArticlesUseCase,
    private val refreshArticles: RefreshArticlesUseCase,
) : ViewModel() {
    val articles: Flow<PagingData<Article>> = observeArticles().cachedIn(viewModelScope)

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = HomeUiState(isManualRefreshing = true)
            runCatching { refreshArticles() }
                .onSuccess {
                    _uiState.value = HomeUiState(message = "刷新完成")
                }
                .onFailure { throwable ->
                    _uiState.value = HomeUiState(message = throwable.message ?: "刷新失败")
                }
        }
    }
}
