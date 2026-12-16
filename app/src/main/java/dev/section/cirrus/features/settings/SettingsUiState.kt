package dev.section.cirrus.features.settings

enum class SettingsDestination { SavedLocations, Preferences, Appearance }

data class SettingsItemUi(
    val destination: SettingsDestination,
    val summary: String,
)

data class ApiKeyUi(
    val usingCustomKey: Boolean,
    val maskedKey: String?,
)

data class SettingsUiState(
    val items: List<SettingsItemUi>,
    val apiKey: ApiKeyUi,
)
