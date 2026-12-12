package dev.section.cirrus.features.today

data class HeroUi(
    val temp: String,
    val condition: String,
    val feels: String,
    val code: Int,
    val isDay: Boolean,
)

data class TodayContent(
    val hero: HeroUi,
    val hours: List<HourUi>,
    val days: List<DayUi>,
)

sealed interface TodayUiState {
    data object Loading : TodayUiState
    data class Success(val content: TodayContent) : TodayUiState
    data class Error(val message: String) : TodayUiState
}
