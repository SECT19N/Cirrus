package dev.section.cirrus.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class ForecastDto(
    val location: LocationDto,
    val current: CurrentDto,
    val forecast: ForecastDaysDto,
)
