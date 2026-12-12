package dev.section.cirrus.ui

import androidx.compose.foundation.Image
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.luminance
import dev.section.cirrus.ui.icons.WeatherIconPalette
import dev.section.cirrus.ui.icons.cirrusWeatherIcon

@Composable
fun WeatherIcon(
    code: Int,
    isDay: Boolean,
    modifier: Modifier = Modifier,
    // Follows the surface the icon sits on: light content color means a dark surface, so use the pastel palette
    palette: WeatherIconPalette = if (LocalContentColor.current.luminance() > 0.5f) WeatherIconPalette.LightInk
    else WeatherIconPalette.DarkInk
) {
    val icon = remember(code, isDay, palette) {
        cirrusWeatherIcon(code, !isDay, palette)
    }

    Image(imageVector = icon, contentDescription = null, modifier = modifier)
}