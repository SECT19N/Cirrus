package dev.section.cirrus.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DayDto(
    @SerialName("maxtemp_c") val maxTempC: Double,
    @SerialName("mintemp_c") val minTempC: Double,
    @SerialName("avgtemp_c") val avgTempC: Double,
    @SerialName("maxwind_kph") val maxWindKph: Double,
    @SerialName("totalprecip_mm") val totalPrecipMm: Double,
    @SerialName("totalsnow_cm") val totalSnowCm: Double,
    @SerialName("avgvis_km") val avgVisKm: Double,
    @SerialName("avghumidity") val avgHumidity: Int,
    @SerialName("daily_will_it_rain") val dailyWillItRain: Int,
    @SerialName("daily_chance_of_rain") val dailyChanceOfRain: Int,
    @SerialName("daily_will_it_snow") val dailyWillItSnow: Int,
    @SerialName("daily_chance_of_snow") val dailyChanceOfSnow: Int,
    val condition: ConditionDto,
    val uv: Double,
)
