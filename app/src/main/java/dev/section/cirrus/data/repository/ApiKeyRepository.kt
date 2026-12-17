package dev.section.cirrus.data.repository

import androidx.datastore.core.DataStore
import dev.section.cirrus.BuildConfig
import dev.section.cirrus.data.local.secure.ApiKeyData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ApiKeyRepository @Inject constructor(
    private val store: DataStore<ApiKeyData>,
) {
    val customKey: Flow<String?> = store.data
        .map { it.key.ifBlank { null } }
        .catch { emit(null) }

    suspend fun save(key: String) {
        store.updateData { ApiKeyData(key.trim()) }
    }

    suspend fun reset() {
        store.updateData { ApiKeyData() }
    }

    fun activeKey(): String =
        runBlocking { store.data.first() }.key.ifBlank { BuildConfig.WEATHER_API_KEY }
}
