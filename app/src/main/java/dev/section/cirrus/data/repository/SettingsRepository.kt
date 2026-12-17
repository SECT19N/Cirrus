package dev.section.cirrus.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import dev.section.cirrus.domain.model.AccentScheme
import dev.section.cirrus.domain.model.AppearanceSettings
import dev.section.cirrus.domain.model.CardDensity
import dev.section.cirrus.domain.model.ColorPalette
import dev.section.cirrus.domain.model.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

const val DEFAULT_LOCATION_QUERY = "auto:ip"

@Singleton
class SettingsRepository @Inject constructor(
    private val dataStore: DataStore<Preferences>,
) {
    val locationQuery: Flow<String> =
        dataStore.data.map { it[LOCATION_QUERY] ?: DEFAULT_LOCATION_QUERY }

    suspend fun setLocationQuery(query: String) {
        dataStore.edit { it[LOCATION_QUERY] = query }
    }

    val appearance: Flow<AppearanceSettings> = dataStore.data.map { prefs ->
        AppearanceSettings(
            themeMode = if (prefs[THEME_MODE] == LEGACY_AMOLED) ThemeMode.Dark else prefs[THEME_MODE].toEnum(
                ThemeMode.System
            ),
            amoled = prefs[AMOLED] ?: (prefs[THEME_MODE] == LEGACY_AMOLED),
            palette = prefs[PALETTE].toEnum(ColorPalette.Indigo),
            accentScheme = prefs[ACCENT_SCHEME].toEnum(AccentScheme.TonalSpot),
            dynamicColor = prefs[DYNAMIC_COLOR] ?: false,
            cardDensity = prefs[CARD_DENSITY].toEnum(CardDensity.Comfortable),
        )
    }

    suspend fun setThemeMode(value: ThemeMode) = dataStore.edit { it[THEME_MODE] = value.name }

    suspend fun setAmoled(value: Boolean) = dataStore.edit { it[AMOLED] = value }

    suspend fun setPalette(value: ColorPalette) = dataStore.edit { it[PALETTE] = value.name }

    suspend fun setAccentScheme(value: AccentScheme) =
        dataStore.edit { it[ACCENT_SCHEME] = value.name }

    suspend fun setDynamicColor(value: Boolean) = dataStore.edit { it[DYNAMIC_COLOR] = value }

    suspend fun setCardDensity(value: CardDensity) =
        dataStore.edit { it[CARD_DENSITY] = value.name }

    private companion object {
        val LOCATION_QUERY = stringPreferencesKey("location_query")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        const val LEGACY_AMOLED = "Amoled"
        val AMOLED = booleanPreferencesKey("amoled")
        val PALETTE = stringPreferencesKey("palette")
        val ACCENT_SCHEME = stringPreferencesKey("accent_scheme")
        val DYNAMIC_COLOR = booleanPreferencesKey("dynamic_color")
        val CARD_DENSITY = stringPreferencesKey("card_density")
    }
}

private inline fun <reified T : Enum<T>> String?.toEnum(default: T): T =
    enumValues<T>().firstOrNull { it.name == this } ?: default
