package com.example.domain

import com.example.core.model.UserPreferences
import kotlinx.coroutines.flow.Flow

interface UserPreferencesRepository {
    val userPreferences: Flow<UserPreferences>
    suspend fun setSyncOnlyOnWifi(enabled: Boolean)
}

