package com.example.modulartemplate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.dropUnlessResumed
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.feature.home.HomeRoute
import com.example.feature.settings.SettingsRoute
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ModularTemplateTheme {
                AppNavHost()
            }
        }
    }
}

@Composable
private fun ModularTemplateTheme(content: @Composable () -> Unit) {
    MaterialTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            content()
        }
    }
}

@Composable
private fun AppNavHost() {
    val backStack = rememberNavBackStack(AppRoute.Home)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = { route ->
            when (route) {
                AppRoute.Home -> NavEntry(route) {
                    HomeRoute(
                        onOpenSettings = dropUnlessResumed {
                            backStack.add(AppRoute.Settings)
                        },
                    )
                }
                AppRoute.Settings -> NavEntry(route) {
                    SettingsRoute(
                        onBack = dropUnlessResumed {
                            backStack.removeLastOrNull()
                        },
                    )
                }
                else -> error("Unknown route: $route")
            }
        },
    )
}

