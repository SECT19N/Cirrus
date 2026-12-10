package dev.section.cirrus.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CurrentDto(
    val lastUpdatedEpoch: Long,
    val lastUpdated: String,
    val tempC: Double,
    val tempF: Double,
    val isDay: Int,
    val condition: ConditionDto,
    val windMph: Double,
    val windKph: Double,
    val windDegree: Int,
    val windDir: String,
    val gustMph: Double,
    val gustKph: Double,
    val pressureMb: Double,
    val pressureIn: Double,
    val precipMm: Double,
    val precipIn: Double,
    val humidity: Int,
    val cloud: Int,
    @SerialName("feelslike_c") val feelsLikeC: Double,
    @SerialName("feelslike_f") val feelsLikeF: Double,
    val windchillC: Double,
    val windchillF: Double,
    @SerialName("heatindex_c") val heatIndexC: Double,
    @SerialName("heatindex_f") val heatIndexF: Double,
    @SerialName("dewpoint_c") val dewPointC: Double,
    @SerialName("dewpoint_f") val dewPointF: Double,
    val visKm: Double,
    val visMiles: Double,
    val uv: Double,
    val airQuality: AirQualityDto? = null,
    val willItRain: Int,
    val chanceOfRain: Int,
    val willItSnow: Int,
    val chanceOfSnow: Int,
    @SerialName("wetbulb_c") val wetBulbC: Double,
    @SerialName("wetbulb_f") val wetBulbF: Double,
)
