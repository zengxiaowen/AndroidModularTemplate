package com.example.core.datastore

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import com.example.core.model.UserPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.userPreferencesStore by preferencesDataStore(name = "user_preferences")

@Singleton
class UserPreferencesDataSource @Inject constructor(
    @param:ApplicationContext private val context: Context,
) {
    val userPreferences: Flow<UserPreferences> = context.userPreferencesStore.data.map { preferences ->
        UserPreferences(
            syncOnlyOnWifi = preferences[SYNC_ONLY_ON_WIFI] ?: false,
        )
    }

    suspend fun setSyncOnlyOnWifi(enabled: Boolean) {
        context.userPreferencesStore.edit { preferences ->
            preferences[SYNC_ONLY_ON_WIFI] = enabled
        }
    }

    private companion object {
        val SYNC_ONLY_ON_WIFI = booleanPreferencesKey("sync_only_on_wifi")
    }
}
