package dev.section.cirrus.data.remote

import dev.section.cirrus.data.remote.dto.ForecastDto
import dev.section.cirrus.data.remote.dto.SearchResultDto
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {
    @GET("forecast.json")
    suspend fun getForecast(
        @Query("q") query: String,
        @Query("days") days: Int = 7,
        @Query("aqi") aqi: String = "yes",
        @Query("alerts") alerts: String = "yes",
    ): ForecastDto

    @GET("search.json")
    suspend fun searchLocations(
        @Query("q") query: String,
    ): List<SearchResultDto>
}