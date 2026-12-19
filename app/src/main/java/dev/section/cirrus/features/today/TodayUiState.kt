package dev.section.cirrus.features.today

data class HeroUi(
    val temp: String,
    val condition: String,
    val feels: String,
    val code: Int,
    val isDay: Boolean,
)

data class StatsUi(
    val windSpeed: String,
    val gust: String,
    val windDir: String,
    val uv: String,
    val uvLevel: String,
    val uvFraction: Float,
    val humidity: String,
    val dewPoint: String,
    val pressure: String,
    val visibility: String,
)

data class DaylightUi(
    val sunrise: String,
    val sunset: String,
    val length: String,
    val progress: Float,
    val moon: MoonUi? = null,
)

data class MoonUi(
    val phase: String,
    val illumination: String,
    val moonrise: String,
    val moonset: String,
    val progress: Float?,
)

data class TodayContent(
    val hero: HeroUi,
    val hours: List<HourUi>,
    val days: List<DayUi>,
    val stats: StatsUi,
    val daylight: DaylightUi? = null,
    val updatedAt: Long? = null,
    val now: Long = 0,
)

sealed interface TodayUiState {
    data object Loading : TodayUiState
    data class Success(val content: TodayContent) : TodayUiState
    data class Error(val message: String) : TodayUiState
}
