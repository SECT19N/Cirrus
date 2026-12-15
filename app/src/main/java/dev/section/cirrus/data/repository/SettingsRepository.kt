package dev.section.cirrus.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

const val DEFAULT_LOCATION_QUERY = "auto:ip"

@Singleton
class SettingsRepository @Inject constructor(
    private val dataStore: DataStore<Preferences>,
) {
    val locationQuery: Flow<String> =
        dataStore.data.map { it[LOCATION_QUERY] ?: DEFAULT_LOCATION_QUERY }

    suspend fun setLocationQuery(query: String) {
        dataStore.edit { it[LOCATION_QUERY] = query }
    }

    private companion object {
        val LOCATION_QUERY = stringPreferencesKey("location_query")
    }
}
