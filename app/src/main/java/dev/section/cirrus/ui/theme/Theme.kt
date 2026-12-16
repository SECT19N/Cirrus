package dev.section.cirrus.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.materialkolor.rememberDynamicColorScheme
import dev.section.cirrus.domain.model.AppearanceSettings
import dev.section.cirrus.domain.model.CardDensity
import dev.section.cirrus.domain.model.ThemeMode

val LocalCardDensity = compositionLocalOf { CardDensity.Comfortable }

val isDynamicColorSupported: Boolean
    get() = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

@Composable
fun CirrusTheme(
    appearance: AppearanceSettings = AppearanceSettings(),
    content: @Composable () -> Unit
) {
    val darkTheme = when (appearance.themeMode) {
        ThemeMode.System -> isSystemInDarkTheme()
        ThemeMode.Light -> false
        ThemeMode.Amoled -> true
    }
    val amoled = appearance.themeMode == ThemeMode.Amoled
    val context = LocalContext.current

    val seeded = rememberDynamicColorScheme(
        seedColor = appearance.palette.seed,
        isDark = darkTheme,
        isAmoled = amoled,
        style = appearance.accentScheme.style,
    )
    val colorScheme = if (appearance.dynamicColor && isDynamicColorSupported) {
        val base =
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        if (amoled) base.asAmoled() else base
    } else {
        seeded
    }

    CompositionLocalProvider(LocalCardDensity provides appearance.cardDensity) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}

private fun ColorScheme.asAmoled(): ColorScheme = copy(
    background = Color.Black,
    surface = Color.Black,
    surfaceDim = Color.Black,
    surfaceContainerLowest = Color.Black,
    surfaceContainerLow = Color(0xFF0A0A0A),
    surfaceContainer = Color(0xFF121212),
    surfaceContainerHigh = Color(0xFF1A1A1A),
    surfaceContainerHighest = Color(0xFF222222),
)
