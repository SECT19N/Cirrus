package dev.section.cirrus.features.settings.appearance

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.section.cirrus.data.repository.SettingsRepository
import dev.section.cirrus.domain.model.AccentScheme
import dev.section.cirrus.domain.model.AppearanceSettings
import dev.section.cirrus.domain.model.CardDensity
import dev.section.cirrus.domain.model.ColorPalette
import dev.section.cirrus.domain.model.ThemeMode
import dev.section.cirrus.ui.theme.isDynamicColorSupported
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AppearanceUiState(
    val settings: AppearanceSettings = AppearanceSettings(),
    val dynamicColorSupported: Boolean = isDynamicColorSupported,
)

@HiltViewModel
class AppearanceViewModel @Inject constructor(
    private val repository: SettingsRepository,
) : ViewModel() {

    val state: StateFlow<AppearanceUiState> = repository.appearance
        .map { AppearanceUiState(settings = it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), AppearanceUiState())

    fun setThemeMode(value: ThemeMode) = launch { repository.setThemeMode(value) }
    fun setAmoled(value: Boolean) = launch { repository.setAmoled(value) }
    fun setPalette(value: ColorPalette) = launch { repository.setPalette(value) }
    fun setAccentScheme(value: AccentScheme) = launch { repository.setAccentScheme(value) }
    fun setDynamicColor(value: Boolean) = launch { repository.setDynamicColor(value) }
    fun setCardDensity(value: CardDensity) = launch { repository.setCardDensity(value) }

    private fun launch(block: suspend () -> Unit) {
        viewModelScope.launch { block() }
    }
}
