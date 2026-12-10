package dev.section.cirrus.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class ForecastDayDto(
    val date: String,
    val dateEpoch: Long,
    val day: DayDto,
    val astro: AstroDto,
    val hour: List<HourDto>,
)
