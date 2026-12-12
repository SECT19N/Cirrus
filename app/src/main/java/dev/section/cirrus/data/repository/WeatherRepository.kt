package dev.section.cirrus.data.repository

import dev.section.cirrus.data.remote.WeatherApi
import dev.section.cirrus.data.remote.dto.ForecastDto
import kotlinx.coroutines.CancellationException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WeatherRepository @Inject constructor(
    private val api: WeatherApi,
) {
    /** [query] is a city name or "lat,lon". */
    suspend fun getForecast(query: String): Result<ForecastDto> = try {
        Result.success(api.getForecast(query = query, days = 3, aqi = "yes", alerts = "no"))
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(e)
    }
}
