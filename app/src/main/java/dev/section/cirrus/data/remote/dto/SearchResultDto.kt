package dev.section.cirrus.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class SearchResultDto(
    val id: Int,
    val name: String,
    val region: String,
    val country: String,
    val lat: Double,
    val lon: Double,
    val url: String,
)
