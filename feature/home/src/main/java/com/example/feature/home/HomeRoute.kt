package com.example.feature.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.core.model.Article
import com.example.core.ui.EmptyState
import com.example.core.ui.ErrorState
import com.example.core.ui.LoadingState

@Composable
fun HomeRoute(
    onOpenSettings: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val articles = viewModel.articles.collectAsLazyPagingItems()

    HomeScreen(
        articlesCount = articles.itemCount,
        isRefreshing = articles.loadState.refresh is LoadState.Loading,
        refreshError = (articles.loadState.refresh as? LoadState.Error)?.error?.message,
        onRetry = articles::retry,
        onRefresh = {
            viewModel.refresh()
            articles.refresh()
        },
        onOpenSettings = onOpenSettings,
        itemContent = { index ->
            articles[index]?.let { article ->
                ArticleCard(article = article)
            }
        },
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeScreen(
    articlesCount: Int,
    isRefreshing: Boolean,
    refreshError: String?,
    onRetry: () -> Unit,
    onRefresh: () -> Unit,
    onOpenSettings: () -> Unit,
    itemContent: @Composable (Int) -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Android 模块化模板") },
                actions = {
                    Button(onClick = onOpenSettings) {
                        Text("设置")
                    }
                },
            )
        },
    ) { padding ->
        when {
            isRefreshing && articlesCount == 0 -> LoadingState(Modifier.padding(padding))
            refreshError != null && articlesCount == 0 -> ErrorState(
                message = refreshError,
                onRetry = onRetry,
                modifier = Modifier.padding(padding),
            )
            articlesCount == 0 -> EmptyState(
                message = "暂无文章，点击刷新加载示例数据",
                modifier = Modifier.padding(padding),
            )
            else -> LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text("示例文章流", style = MaterialTheme.typography.titleMedium)
                        Button(onClick = onRefresh) {
                            Text("刷新")
                        }
                    }
                }
                items(articlesCount) { index ->
                    itemContent(index)
                }
            }
        }
    }
}

@Composable
private fun ArticleCard(article: Article) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = article.title, style = MaterialTheme.typography.titleMedium)
            Text(
                text = article.summary,
                modifier = Modifier.padding(top = 8.dp),
                style = MaterialTheme.typography.bodyMedium,
            )
            Text(
                text = "${article.category} · ${article.publishedAt}",
                modifier = Modifier.padding(top = 12.dp),
                style = MaterialTheme.typography.labelMedium,
            )
        }
    }
}
