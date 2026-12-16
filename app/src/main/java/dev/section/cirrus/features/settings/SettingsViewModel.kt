package dev.section.cirrus.features.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.section.cirrus.data.repository.ApiKeyRepository
import dev.section.cirrus.data.repository.DEFAULT_LOCATION_QUERY
import dev.section.cirrus.data.repository.SettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

private const val MASK_VISIBLE_CHARS = 4

@HiltViewModel
class SettingsViewModel @Inject constructor(
    settings: SettingsRepository,
    private val apiKeys: ApiKeyRepository,
) : ViewModel() {

    val state: StateFlow<SettingsUiState> = combine(
        settings.locationQuery,
        settings.appearance,
        apiKeys.customKey,
    ) { query, appearance, customKey ->
        SettingsUiState(
            items = listOf(
                SettingsItemUi(
                    SettingsDestination.SavedLocations,
                    if (query == DEFAULT_LOCATION_QUERY) "Current location (IP)" else query,
                ),
                SettingsItemUi(SettingsDestination.Preferences, "°C, km/h, hPa"),
                SettingsItemUi(
                    SettingsDestination.Appearance,
                    "${appearance.themeMode.label}, ${appearance.palette.label}",
                ),
            ),
            apiKey = ApiKeyUi(
                usingCustomKey = customKey != null,
                maskedKey = customKey?.let { "••••" + it.takeLast(MASK_VISIBLE_CHARS) },
            ),
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), INITIAL)

    fun saveApiKey(key: String) {
        viewModelScope.launch { apiKeys.save(key) }
    }

    fun resetApiKey() {
        viewModelScope.launch { apiKeys.reset() }
    }

    private companion object {
        val INITIAL = SettingsUiState(
            items = emptyList(),
            apiKey = ApiKeyUi(usingCustomKey = false, maskedKey = null),
        )
    }
}
