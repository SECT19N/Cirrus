package dev.section.cirrus.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CurrentDto(
    val lastUpdatedEpoch: Long,
    val lastUpdated: String,
    val tempC: Double,
    val isDay: Int,
    val condition: ConditionDto,
    val windKph: Double,
    val windDegree: Int,
    val windDir: String,
    val gustKph: Double,
    val pressureMb: Double,
    val precipMm: Double,
    val humidity: Int,
    val cloud: Int,
    @SerialName("feelslike_c") val feelsLikeC: Double,
    @SerialName("windchill_c") val windchillC: Double,
    @SerialName("heatindex_c") val heatIndexC: Double,
    @SerialName("dewpoint_c") val dewPointC: Double,
    val visKm: Double,
    val uv: Double,
    val airQuality: AirQualityDto? = null,
)
