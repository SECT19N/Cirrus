package dev.section.cirrus.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AirQualityDto(
    val co: Double,
    val no2: Double,
    val o3: Double,
    val so2: Double,
    @SerialName("pm2_5") val pm25: Double,
    val pm10: Double,
    @SerialName("us-epa-index") val usEpaIndex: Int,
    @SerialName("gb-defra-index") val gbDefraIndex: Int,
)
