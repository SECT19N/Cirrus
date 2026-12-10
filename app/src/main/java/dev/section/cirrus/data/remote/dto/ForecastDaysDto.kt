package dev.section.cirrus.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ForecastDaysDto(
    @SerialName("forecastday") val forecastDay: List<ForecastDayDto>,
)
