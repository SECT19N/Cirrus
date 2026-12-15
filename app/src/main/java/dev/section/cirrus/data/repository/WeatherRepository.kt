package dev.section.cirrus.data.repository

import dev.section.cirrus.data.local.dao.ForecastCacheDao
import dev.section.cirrus.data.local.entity.ForecastCacheEntity
import dev.section.cirrus.data.remote.WeatherApi
import dev.section.cirrus.data.remote.dto.ForecastDto
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

data class CachedForecast(
    val forecast: ForecastDto,
    val fetchedAt: Long,
)

@Singleton
class WeatherRepository @Inject constructor(
    private val api: WeatherApi,
    private val cache: ForecastCacheDao,
    private val json: Json,
) {
    suspend fun getCached(query: String): CachedForecast? {
        val entity = cache.get(query) ?: return null
        return try {
            CachedForecast(
                json.decodeFromString(ForecastDto.serializer(), entity.json),
                entity.fetchedAt
            )
        } catch (e: Exception) {
            cache.clear()
            null
        }
    }

    suspend fun refresh(query: String): Result<CachedForecast> = try {
        val forecast = api.getForecast(query = query, days = 3, aqi = "yes", alerts = "no")
        val now = System.currentTimeMillis()
        cache.upsert(
            ForecastCacheEntity(
                query = query,
                json = json.encodeToString(ForecastDto.serializer(), forecast),
                fetchedAt = now,
            )
        )
        Result.success(CachedForecast(forecast, now))
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(e)
    }
}
