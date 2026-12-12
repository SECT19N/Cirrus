package dev.section.cirrus.ui

import androidx.compose.foundation.Image
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import dev.section.cirrus.ui.icons.WeatherIconPalette
import dev.section.cirrus.ui.icons.cirrusWeatherIcon

@Composable
fun WeatherIcon(
    code: Int,
    isDay: Boolean,
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
    surface: Color = MaterialTheme.colorScheme.surfaceContainer,
    palette: WeatherIconPalette? = null,
) {
    val scheme = MaterialTheme.colorScheme
    val resolved = palette ?: remember(scheme, surface) {
        WeatherIconPalette.fromTheme(scheme, surface)
    }
    val icon = remember(code, isDay, resolved) {
        cirrusWeatherIcon(code, !isDay, resolved)
    }

    Image(imageVector = icon, contentDescription = contentDescription, modifier = modifier)
}
