package com.example.core.data

import com.example.core.datastore.UserPreferencesDataSource
import com.example.core.model.UserPreferences
import com.example.domain.UserPreferencesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DefaultUserPreferencesRepository @Inject constructor(
    private val dataSource: UserPreferencesDataSource,
) : UserPreferencesRepository {
    override val userPreferences: Flow<UserPreferences> = dataSource.userPreferences

    override suspend fun setSyncOnlyOnWifi(enabled: Boolean) {
        dataSource.setSyncOnlyOnWifi(enabled)
    }
}

