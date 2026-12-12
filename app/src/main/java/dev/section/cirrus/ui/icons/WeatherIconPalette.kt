package dev.section.cirrus.ui.icons

import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.addPathNodes
import androidx.compose.ui.unit.dp
import com.materialkolor.hct.Hct
import com.materialkolor.ktx.from
import com.materialkolor.ktx.harmonize
import com.materialkolor.ktx.toColor

data class WeatherIconPalette(
    val sun: Color,
    val ray: Color,
    val cloud: Color,
    val cloudAlt: Color,
    val rain: Color,
    val snow: Color,
    val ice: Color,
    val bolt: Color,
    val wind1: Color,
    val wind2: Color,
    val wind3: Color,
    val moon: Color,
    val dust: Color,
    val sand: Color,
    val smoke: Color,
) {
    companion object {
        fun fromTheme(scheme: ColorScheme, surface: Color): WeatherIconPalette {
            val seed = scheme.primary
            val surfaceTone = Hct.from(surface).tone
            val onDark = surfaceTone < 50
            val lift = if (onDark) 1.0 else -1.0
            val main = if (onDark) minOf(surfaceTone + 68, 90.0) else maxOf(surfaceTone - 46, 12.0)

            fun tinted(base: Long, tone: Double = main): Color =
                Hct.from(Color(base).harmonize(seed)).withTone(tone.coerceIn(4.0, 98.0)).toColor()

            fun neutral(chroma: Double, tone: Double = main): Color =
                Hct.from(seed).withChroma(chroma).withTone(tone.coerceIn(4.0, 98.0)).toColor()

            return WeatherIconPalette(
                sun = tinted(0xFFFBBF24),
                ray = tinted(0xFFF59E0B),
                cloud = neutral(28.0),
                cloudAlt = neutral(28.0, main + lift * 12),
                rain = tinted(0xFF38BDF8),
                snow = neutral(14.0, if (onDark) main + 10 else main),
                ice = tinted(0xFF22D3EE),
                bolt = tinted(0xFFFACC15),
                wind1 = tinted(0xFF38BDF8),
                wind2 = tinted(0xFF14B8A6),
                wind3 = tinted(0xFF818CF8),
                moon = tinted(0xFF8B5CF6),
                dust = tinted(0xFFFB923C),
                sand = tinted(0xFFE0B25A),
                smoke = neutral(6.0),
            )
        }

        val LightInk = WeatherIconPalette(
            sun = Color(0xFFFBBF24),
            ray = Color(0xFFFDE68A),
            cloud = Color(0xFFE2E8F0),
            cloudAlt = Color(0xFFCBD5E1),
            rain = Color(0xFF7DD3FC),
            snow = Color(0xFFF0F9FF),
            ice = Color(0xFF67E8F9),
            bolt = Color(0xFFFDE047),
            wind1 = Color(0xFFBAE6FD),
            wind2 = Color(0xFF99F6E4),
            wind3 = Color(0xFFE0E7FF),
            moon = Color(0xFFDDD6FE),
            dust = Color(0xFFFDBA74),
            sand = Color(0xFFFCD34D),
            smoke = Color(0xFFD1D5DB),
        )

        val DarkInk = WeatherIconPalette(
            sun = Color(0xFF92400E),
            ray = Color(0xFF9A3412),
            cloud = Color(0xFF1D4ED8),
            cloudAlt = Color(0xFF1E3A8A),
            rain = Color(0xFF0369A1),
            snow = Color(0xFF0F172A),
            ice = Color(0xFF0E7490),
            bolt = Color(0xFF854D0E),
            wind1 = Color(0xFF1E40AF),
            wind2 = Color(0xFF0F766E),
            wind3 = Color(0xFF312E81),
            moon = Color(0xFF6D28D9),
            dust = Color(0xFF9A3412),
            sand = Color(0xFF854D0E),
            smoke = Color(0xFF374151),
        )
    }
}

fun cirrusWeatherIcon(
    code: Int,
    isNight: Boolean = false,
    palette: WeatherIconPalette = WeatherIconPalette.LightInk,
): ImageVector {
    val builder = ImageVector.Builder(
        name = "Cirrus_${code}_${if (isNight) "Night" else "Day"}",
        defaultWidth = 32.dp,
        defaultHeight = 32.dp,
        viewportWidth = 32f,
        viewportHeight = 32f,
    )
    with(builder) {
        when (code) {
            1000 -> { // Sunny / Clear
                if (isNight) {
                    addPath(
                        pathData = addPathNodes("M20.5 22A8.5 8.5 0 0 1 11 10a8.5 8.5 0 1 0 11 11.5 8 8 0 0 1-1.5.5Z"),
                        fill = SolidColor(palette.moon)
                    )
                    addPath(
                        pathData = addPathNodes("M 21.00 9.00 A 1.50 1.50 0 1 0 24.00 9.00 A 1.50 1.50 0 1 0 21.00 9.00 Z"),
                        fill = SolidColor(palette.ray)
                    )
                } else {
                    addPath(
                        pathData = addPathNodes("M 9.20 16.00 A 6.80 6.80 0 1 0 22.80 16.00 A 6.80 6.80 0 1 0 9.20 16.00 Z"),
                        fill = SolidColor(palette.sun)
                    )
                    addPath(
                        pathData = addPathNodes("M 16 3 L 16 6"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 2.1f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 16 26 L 16 29"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 2.1f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 3 16 L 6 16"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 2.1f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 26 16 L 29 16"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 2.1f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 6.8 6.8 L 9 9"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 2.1f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 23 23 L 25.2 25.2"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 2.1f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 25.2 6.8 L 23 9"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 2.1f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 9 23 L 6.8 25.2"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 2.1f,
                        strokeLineCap = StrokeCap.Round
                    )
                }
            }

            1003 -> { // Partly cloudy
                if (isNight) {
                    addPath(
                        pathData = addPathNodes("M13 14.5A5.5 5.5 0 0 1 8.5 6.5a5.5 5.5 0 1 0 7 7.5 5 5 0 0 1-2.5.5Z"),
                        fill = SolidColor(palette.moon)
                    )
                    addPath(
                        pathData = addPathNodes("M 14.50 6.00 A 1.00 1.00 0 1 0 16.50 6.00 A 1.00 1.00 0 1 0 14.50 6.00 Z"),
                        fill = SolidColor(palette.ray)
                    )
                    addPath(
                        pathData = addPathNodes("M8 22.5h16a4.8 4.8 0 0 0 .5-9.55A6.8 6.8 0 0 0 11 14a4.2 4.2 0 0 0-3 8.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                } else {
                    addPath(
                        pathData = addPathNodes("M 6.50 11.50 A 5.00 5.00 0 1 0 16.50 11.50 A 5.00 5.00 0 1 0 6.50 11.50 Z"),
                        fill = SolidColor(palette.sun)
                    )
                    addPath(
                        pathData = addPathNodes("M 11.5 4 L 11.5 5.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 4 11.5 L 5.5 11.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 6.2 6.2 L 7.4 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 16.8 6.2 L 15.6 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M8 22.5h16a4.8 4.8 0 0 0 .5-9.55A6.8 6.8 0 0 0 11 14a4.2 4.2 0 0 0-3 8.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                }
            }

            1006 -> { // Cloudy
                addPath(
                    pathData = addPathNodes("M8 22.5h16a4.8 4.8 0 0 0 .5-9.55A6.8 6.8 0 0 0 11 14a4.2 4.2 0 0 0-3 8.5Z"),
                    fill = SolidColor(palette.cloud)
                )
            }

            1009 -> { // Overcast
                addPath(
                    pathData = addPathNodes("M11 16h13a3.8 3.8 0 0 0 .4-7.55A5.4 5.4 0 0 0 13.8 9.2a3.4 3.4 0 0 0-2.8 6.8Z"),
                    fill = SolidColor(palette.cloudAlt)
                )
                addPath(
                    pathData = addPathNodes("M8 22.5h16a4.8 4.8 0 0 0 .5-9.55A6.8 6.8 0 0 0 11 14a4.2 4.2 0 0 0-3 8.5Z"),
                    fill = SolidColor(palette.cloud)
                )
            }

            1012 -> { // Haze
                if (isNight) {
                    addPath(
                        pathData = addPathNodes("M18.5 16.5A5 5 0 0 1 13 9.5a5 5 0 1 0 6.5 6.8 4.5 4.5 0 0 1-1 .2Z"),
                        fill = SolidColor(palette.moon)
                    )
                    addPath(
                        pathData = addPathNodes("M 5 19 L 27 19"),
                        stroke = SolidColor(palette.dust),
                        strokeLineWidth = 2.2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 7 23 L 25 23"),
                        stroke = SolidColor(palette.dust),
                        strokeLineWidth = 2.2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 9 27 L 23 27"),
                        stroke = SolidColor(palette.dust),
                        strokeLineWidth = 2.2f,
                        strokeLineCap = StrokeCap.Round
                    )
                } else {
                    addPath(
                        pathData = addPathNodes("M 11.00 12.00 A 5.00 5.00 0 1 0 21.00 12.00 A 5.00 5.00 0 1 0 11.00 12.00 Z"),
                        fill = SolidColor(palette.sun)
                    )
                    addPath(
                        pathData = addPathNodes("M 5 19 L 27 19"),
                        stroke = SolidColor(palette.dust),
                        strokeLineWidth = 2.2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 7 23 L 25 23"),
                        stroke = SolidColor(palette.dust),
                        strokeLineWidth = 2.2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 9 27 L 23 27"),
                        stroke = SolidColor(palette.dust),
                        strokeLineWidth = 2.2f,
                        strokeLineCap = StrokeCap.Round
                    )
                }
            }

            1015 -> { // Dust haze
                addPath(
                    pathData = addPathNodes("M 5 12 L 24 12"),
                    stroke = SolidColor(palette.dust),
                    strokeLineWidth = 2.2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 8 17 L 27 17"),
                    stroke = SolidColor(palette.dust),
                    strokeLineWidth = 2.2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 6 22 L 22 22"),
                    stroke = SolidColor(palette.dust),
                    strokeLineWidth = 2.2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 23.60 11.00 A 1.40 1.40 0 1 0 26.40 11.00 A 1.40 1.40 0 1 0 23.60 11.00 Z"),
                    fill = SolidColor(palette.sand)
                )
                addPath(
                    pathData = addPathNodes("M 24.60 22.00 A 1.40 1.40 0 1 0 27.40 22.00 A 1.40 1.40 0 1 0 24.60 22.00 Z"),
                    fill = SolidColor(palette.sand)
                )
                addPath(
                    pathData = addPathNodes("M 9.60 26.00 A 1.40 1.40 0 1 0 12.40 26.00 A 1.40 1.40 0 1 0 9.60 26.00 Z"),
                    fill = SolidColor(palette.dust)
                )
            }

            1018 -> { // Blowing dust
                addPath(
                    pathData = addPathNodes("M5 12h15a2.8 2.8 0 1 0-2.8-2.8"),
                    stroke = SolidColor(palette.dust),
                    strokeLineWidth = 2.2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M5 17h18a2.8 2.8 0 1 1-2.8 2.8"),
                    stroke = SolidColor(palette.sand),
                    strokeLineWidth = 2.2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 23.50 12.00 A 1.50 1.50 0 1 0 26.50 12.00 A 1.50 1.50 0 1 0 23.50 12.00 Z"),
                    fill = SolidColor(palette.dust)
                )
                addPath(
                    pathData = addPathNodes("M 9.50 24.00 A 1.50 1.50 0 1 0 12.50 24.00 A 1.50 1.50 0 1 0 9.50 24.00 Z"),
                    fill = SolidColor(palette.sand)
                )
                addPath(
                    pathData = addPathNodes("M 15.70 25.00 A 1.30 1.30 0 1 0 18.30 25.00 A 1.30 1.30 0 1 0 15.70 25.00 Z"),
                    fill = SolidColor(palette.dust)
                )
            }

            1021 -> { // Dust storm
                addPath(
                    pathData = addPathNodes("M4 11h16a3 3 0 1 0-3-3"),
                    stroke = SolidColor(palette.dust),
                    strokeLineWidth = 2.3f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M5 17h20a3 3 0 1 1-3 3"),
                    stroke = SolidColor(palette.sand),
                    strokeLineWidth = 2.3f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M6 23h12"),
                    stroke = SolidColor(palette.dust),
                    strokeLineWidth = 2.3f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 23.40 11.00 A 1.60 1.60 0 1 0 26.60 11.00 A 1.60 1.60 0 1 0 23.40 11.00 Z"),
                    fill = SolidColor(palette.sand)
                )
                addPath(
                    pathData = addPathNodes("M 20.40 24.00 A 1.60 1.60 0 1 0 23.60 24.00 A 1.60 1.60 0 1 0 20.40 24.00 Z"),
                    fill = SolidColor(palette.dust)
                )
                addPath(
                    pathData = addPathNodes("M 24.70 22.00 A 1.30 1.30 0 1 0 27.30 22.00 A 1.30 1.30 0 1 0 24.70 22.00 Z"),
                    fill = SolidColor(palette.sand)
                )
            }

            1024 -> { // Sandstorm
                addPath(
                    pathData = addPathNodes("M7 18.5h15a4 4 0 0 0 .5-7.95A5.8 5.8 0 0 0 10.5 11.5a3.5 3.5 0 0 0-3.5 7Z"),
                    fill = SolidColor(palette.sand)
                )
                addPath(
                    pathData = addPathNodes("M 5 22.5 L 26 22.5"),
                    stroke = SolidColor(palette.dust),
                    strokeLineWidth = 2.2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 8 26.5 L 24 26.5"),
                    stroke = SolidColor(palette.dust),
                    strokeLineWidth = 2.2f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1027 -> { // Severe sandstorm
                addPath(
                    pathData = addPathNodes("M6 17h16a4.2 4.2 0 0 0 .5-8.35A6 6 0 0 0 10 9.8a3.7 3.7 0 0 0-4 7.2Z"),
                    fill = SolidColor(palette.dust)
                )
                addPath(
                    pathData = addPathNodes("M 4 21 L 27 21"),
                    stroke = SolidColor(palette.sand),
                    strokeLineWidth = 2.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 6 25 L 25 25"),
                    stroke = SolidColor(palette.sand),
                    strokeLineWidth = 2.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 9 28.5 L 21 28.5"),
                    stroke = SolidColor(palette.sand),
                    strokeLineWidth = 2.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 24.50 13.00 A 1.50 1.50 0 1 0 27.50 13.00 A 1.50 1.50 0 1 0 24.50 13.00 Z"),
                    fill = SolidColor(palette.sand)
                )
            }

            1030 -> { // Mist
                addPath(
                    pathData = addPathNodes("M 6 11 L 24 11"),
                    stroke = SolidColor(palette.cloudAlt),
                    strokeLineWidth = 2.2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 8 16 L 26 16"),
                    stroke = SolidColor(palette.cloudAlt),
                    strokeLineWidth = 2.2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 5 21 L 22 21"),
                    stroke = SolidColor(palette.cloudAlt),
                    strokeLineWidth = 2.2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 9 26 L 25 26"),
                    stroke = SolidColor(palette.cloudAlt),
                    strokeLineWidth = 2.2f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1033 -> { // Smoke
                addPath(
                    pathData = addPathNodes("M11 26c-2-2.5-1.5-5 1-6.8 2.2-1.5 2-4.2 0-6.2"),
                    stroke = SolidColor(palette.smoke),
                    strokeLineWidth = 2.3f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M18 26c-2-2.5-1.5-5 1-6.8 2.2-1.5 2-4.2 0-6.2"),
                    stroke = SolidColor(palette.cloudAlt),
                    strokeLineWidth = 2.3f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M14.5 11c-1.5-1.8-1-3.6 1-5"),
                    stroke = SolidColor(palette.smoke),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1036 -> { // Smoky haze
                addPath(
                    pathData = addPathNodes("M11 19c-1.8-2-1.2-4 1-5.5 2-1.3 1.8-3.5 0-5"),
                    stroke = SolidColor(palette.smoke),
                    strokeLineWidth = 2.2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M19 19c-1.8-2-1.2-4 1-5.5 2-1.3 1.8-3.5 0-5"),
                    stroke = SolidColor(palette.smoke),
                    strokeLineWidth = 2.2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 5 22.5 L 27 22.5"),
                    stroke = SolidColor(palette.dust),
                    strokeLineWidth = 2.2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 8 26.5 L 24 26.5"),
                    stroke = SolidColor(palette.dust),
                    strokeLineWidth = 2.2f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1039 -> { // Smog
                addPath(
                    pathData = addPathNodes("M8 18h15a4 4 0 0 0 .5-7.95A5.8 5.8 0 0 0 11.5 11a3.5 3.5 0 0 0-3.5 7Z"),
                    fill = SolidColor(palette.smoke)
                )
                addPath(
                    pathData = addPathNodes("M 5 22 L 27 22"),
                    stroke = SolidColor(palette.cloudAlt),
                    strokeLineWidth = 2.2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 7 26 L 24 26"),
                    stroke = SolidColor(palette.cloudAlt),
                    strokeLineWidth = 2.2f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1042 -> { // Severe smog
                addPath(
                    pathData = addPathNodes("M7 16.5h16a4.2 4.2 0 0 0 .5-8.35A6 6 0 0 0 10.5 9.2a3.7 3.7 0 0 0-3.5 7.3Z"),
                    fill = SolidColor(palette.smoke)
                )
                addPath(
                    pathData = addPathNodes("M 4 20.5 L 28 20.5"),
                    stroke = SolidColor(palette.dust),
                    strokeLineWidth = 2.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 6 24.5 L 26 24.5"),
                    stroke = SolidColor(palette.dust),
                    strokeLineWidth = 2.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 8 28 L 23 28"),
                    stroke = SolidColor(palette.dust),
                    strokeLineWidth = 2.4f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1045 -> { // Saharan dust
                if (isNight) {
                    addPath(
                        pathData = addPathNodes("M18.5 16A5 5 0 0 1 13 9a5 5 0 1 0 6.5 6.8 4.5 4.5 0 0 1-1 .2Z"),
                        fill = SolidColor(palette.moon)
                    )
                    addPath(
                        pathData = addPathNodes("M 5 19 L 27 19"),
                        stroke = SolidColor(palette.dust),
                        strokeLineWidth = 2.2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 7 23.5 L 25 23.5"),
                        stroke = SolidColor(palette.dust),
                        strokeLineWidth = 2.2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 8.60 27.00 A 1.40 1.40 0 1 0 11.40 27.00 A 1.40 1.40 0 1 0 8.60 27.00 Z"),
                        fill = SolidColor(palette.sand)
                    )
                    addPath(
                        pathData = addPathNodes("M 14.60 27.00 A 1.40 1.40 0 1 0 17.40 27.00 A 1.40 1.40 0 1 0 14.60 27.00 Z"),
                        fill = SolidColor(palette.dust)
                    )
                    addPath(
                        pathData = addPathNodes("M 20.60 27.00 A 1.40 1.40 0 1 0 23.40 27.00 A 1.40 1.40 0 1 0 20.60 27.00 Z"),
                        fill = SolidColor(palette.sand)
                    )
                } else {
                    addPath(
                        pathData = addPathNodes("M 11.00 11.50 A 5.00 5.00 0 1 0 21.00 11.50 A 5.00 5.00 0 1 0 11.00 11.50 Z"),
                        fill = SolidColor(palette.sand)
                    )
                    addPath(
                        pathData = addPathNodes("M 5 19 L 27 19"),
                        stroke = SolidColor(palette.dust),
                        strokeLineWidth = 2.2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 7 23.5 L 25 23.5"),
                        stroke = SolidColor(palette.dust),
                        strokeLineWidth = 2.2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 8.60 27.00 A 1.40 1.40 0 1 0 11.40 27.00 A 1.40 1.40 0 1 0 8.60 27.00 Z"),
                        fill = SolidColor(palette.sand)
                    )
                    addPath(
                        pathData = addPathNodes("M 14.60 27.00 A 1.40 1.40 0 1 0 17.40 27.00 A 1.40 1.40 0 1 0 14.60 27.00 Z"),
                        fill = SolidColor(palette.dust)
                    )
                    addPath(
                        pathData = addPathNodes("M 20.60 27.00 A 1.40 1.40 0 1 0 23.40 27.00 A 1.40 1.40 0 1 0 20.60 27.00 Z"),
                        fill = SolidColor(palette.sand)
                    )
                }
            }

            1048 -> { // Dust
                addPath(
                    pathData = addPathNodes("M 8.00 12.00 A 2.00 2.00 0 1 0 12.00 12.00 A 2.00 2.00 0 1 0 8.00 12.00 Z"),
                    fill = SolidColor(palette.dust)
                )
                addPath(
                    pathData = addPathNodes("M 15.40 9.50 A 1.60 1.60 0 1 0 18.60 9.50 A 1.60 1.60 0 1 0 15.40 9.50 Z"),
                    fill = SolidColor(palette.sand)
                )
                addPath(
                    pathData = addPathNodes("M 21.00 13.00 A 2.00 2.00 0 1 0 25.00 13.00 A 2.00 2.00 0 1 0 21.00 13.00 Z"),
                    fill = SolidColor(palette.dust)
                )
                addPath(
                    pathData = addPathNodes("M 11.20 18.00 A 1.80 1.80 0 1 0 14.80 18.00 A 1.80 1.80 0 1 0 11.20 18.00 Z"),
                    fill = SolidColor(palette.sand)
                )
                addPath(
                    pathData = addPathNodes("M 18.50 19.00 A 1.50 1.50 0 1 0 21.50 19.00 A 1.50 1.50 0 1 0 18.50 19.00 Z"),
                    fill = SolidColor(palette.dust)
                )
                addPath(
                    pathData = addPathNodes("M 7.40 24.00 A 1.60 1.60 0 1 0 10.60 24.00 A 1.60 1.60 0 1 0 7.40 24.00 Z"),
                    fill = SolidColor(palette.sand)
                )
                addPath(
                    pathData = addPathNodes("M 15.00 25.00 A 2.00 2.00 0 1 0 19.00 25.00 A 2.00 2.00 0 1 0 15.00 25.00 Z"),
                    fill = SolidColor(palette.dust)
                )
                addPath(
                    pathData = addPathNodes("M 22.50 24.00 A 1.50 1.50 0 1 0 25.50 24.00 A 1.50 1.50 0 1 0 22.50 24.00 Z"),
                    fill = SolidColor(palette.sand)
                )
            }

            1135 -> { // Fog
                addPath(
                    pathData = addPathNodes("M8 18.5h15.5a4.2 4.2 0 0 0 .5-8.35A6 6 0 0 0 11.5 11.2a3.7 3.7 0 0 0-3.5 7.3Z"),
                    fill = SolidColor(palette.cloud)
                )
                addPath(
                    pathData = addPathNodes("M 6 22 L 26 22"),
                    stroke = SolidColor(palette.cloudAlt),
                    strokeLineWidth = 2.2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 8 26 L 24 26"),
                    stroke = SolidColor(palette.cloudAlt),
                    strokeLineWidth = 2.2f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1147 -> { // Freezing fog
                addPath(
                    pathData = addPathNodes("M8 18.5h15.5a4.2 4.2 0 0 0 .5-8.35A6 6 0 0 0 11.5 11.2a3.7 3.7 0 0 0-3.5 7.3Z"),
                    fill = SolidColor(palette.cloud)
                )
                addPath(
                    pathData = addPathNodes("M 5 22 L 19 22"),
                    stroke = SolidColor(palette.ice),
                    strokeLineWidth = 2.2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 7 26 L 18 26"),
                    stroke = SolidColor(palette.ice),
                    strokeLineWidth = 2.2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 23.5 22.5 L 23.5 27.5"),
                    stroke = SolidColor(palette.ice),
                    strokeLineWidth = 1.5f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 21.3 23.8 L 25.7 26.2"),
                    stroke = SolidColor(palette.ice),
                    strokeLineWidth = 1.5f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 21.3 26.2 L 25.7 23.8"),
                    stroke = SolidColor(palette.ice),
                    strokeLineWidth = 1.5f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1063 -> { // Patchy rain possible
                if (isNight) {
                    addPath(
                        pathData = addPathNodes("M13 14.5A5.5 5.5 0 0 1 8.5 6.5a5.5 5.5 0 1 0 7 7.5 5 5 0 0 1-2.5.5Z"),
                        fill = SolidColor(palette.moon)
                    )
                    addPath(
                        pathData = addPathNodes("M 14.50 6.00 A 1.00 1.00 0 1 0 16.50 6.00 A 1.00 1.00 0 1 0 14.50 6.00 Z"),
                        fill = SolidColor(palette.ray)
                    )
                    addPath(
                        pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                    addPath(
                        pathData = addPathNodes("M 13 22.5 L 11.7 26"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 18.5 22.5 L 17.2 26"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                } else {
                    addPath(
                        pathData = addPathNodes("M 6.50 11.50 A 5.00 5.00 0 1 0 16.50 11.50 A 5.00 5.00 0 1 0 6.50 11.50 Z"),
                        fill = SolidColor(palette.sun)
                    )
                    addPath(
                        pathData = addPathNodes("M 11.5 4 L 11.5 5.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 4 11.5 L 5.5 11.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 6.2 6.2 L 7.4 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 16.8 6.2 L 15.6 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                    addPath(
                        pathData = addPathNodes("M 13 22.5 L 11.7 26"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 18.5 22.5 L 17.2 26"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                }
            }

            1150 -> { // Patchy light drizzle
                addPath(
                    pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                    fill = SolidColor(palette.cloud)
                )
                addPath(
                    pathData = addPathNodes("M 11.15 24.00 A 1.35 1.35 0 1 0 13.85 24.00 A 1.35 1.35 0 1 0 11.15 24.00 Z"),
                    fill = SolidColor(palette.rain)
                )
                addPath(
                    pathData = addPathNodes("M 17.15 25.00 A 1.35 1.35 0 1 0 19.85 25.00 A 1.35 1.35 0 1 0 17.15 25.00 Z"),
                    fill = SolidColor(palette.rain)
                )
            }

            1153 -> { // Light drizzle
                addPath(
                    pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                    fill = SolidColor(palette.cloud)
                )
                addPath(
                    pathData = addPathNodes("M 9.65 24.00 A 1.35 1.35 0 1 0 12.35 24.00 A 1.35 1.35 0 1 0 9.65 24.00 Z"),
                    fill = SolidColor(palette.rain)
                )
                addPath(
                    pathData = addPathNodes("M 14.65 25.50 A 1.35 1.35 0 1 0 17.35 25.50 A 1.35 1.35 0 1 0 14.65 25.50 Z"),
                    fill = SolidColor(palette.rain)
                )
                addPath(
                    pathData = addPathNodes("M 19.65 24.00 A 1.35 1.35 0 1 0 22.35 24.00 A 1.35 1.35 0 1 0 19.65 24.00 Z"),
                    fill = SolidColor(palette.rain)
                )
            }

            1168 -> { // Freezing drizzle
                addPath(
                    pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                    fill = SolidColor(palette.cloud)
                )
                addPath(
                    pathData = addPathNodes("M 9.65 24.00 A 1.35 1.35 0 1 0 12.35 24.00 A 1.35 1.35 0 1 0 9.65 24.00 Z"),
                    fill = SolidColor(palette.rain)
                )
                addPath(
                    pathData = addPathNodes("M 14.65 25.50 A 1.35 1.35 0 1 0 17.35 25.50 A 1.35 1.35 0 1 0 14.65 25.50 Z"),
                    fill = SolidColor(palette.rain)
                )
                addPath(
                    pathData = addPathNodes("M 23.5 22.5 L 23.5 27.5"),
                    stroke = SolidColor(palette.ice),
                    strokeLineWidth = 1.5f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 21.3 23.8 L 25.7 26.2"),
                    stroke = SolidColor(palette.ice),
                    strokeLineWidth = 1.5f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 21.3 26.2 L 25.7 23.8"),
                    stroke = SolidColor(palette.ice),
                    strokeLineWidth = 1.5f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1171 -> { // Heavy freezing drizzle
                addPath(
                    pathData = addPathNodes("M7.5 19h16.5a4.4 4.4 0 0 0 .5-8.75A6.4 6.4 0 0 0 11.5 11.2a3.9 3.9 0 0 0-4 7.8Z"),
                    fill = SolidColor(palette.cloudAlt)
                )
                addPath(
                    pathData = addPathNodes("M 8.65 23.50 A 1.35 1.35 0 1 0 11.35 23.50 A 1.35 1.35 0 1 0 8.65 23.50 Z"),
                    fill = SolidColor(palette.rain)
                )
                addPath(
                    pathData = addPathNodes("M 13.15 26.00 A 1.35 1.35 0 1 0 15.85 26.00 A 1.35 1.35 0 1 0 13.15 26.00 Z"),
                    fill = SolidColor(palette.rain)
                )
                addPath(
                    pathData = addPathNodes("M 17.65 23.50 A 1.35 1.35 0 1 0 20.35 23.50 A 1.35 1.35 0 1 0 17.65 23.50 Z"),
                    fill = SolidColor(palette.rain)
                )
                addPath(
                    pathData = addPathNodes("M 23.5 22.5 L 23.5 27.5"),
                    stroke = SolidColor(palette.ice),
                    strokeLineWidth = 1.5f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 21.3 23.8 L 25.7 26.2"),
                    stroke = SolidColor(palette.ice),
                    strokeLineWidth = 1.5f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 21.3 26.2 L 25.7 23.8"),
                    stroke = SolidColor(palette.ice),
                    strokeLineWidth = 1.5f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1180 -> { // Patchy light rain
                if (isNight) {
                    addPath(
                        pathData = addPathNodes("M13 14.5A5.5 5.5 0 0 1 8.5 6.5a5.5 5.5 0 1 0 7 7.5 5 5 0 0 1-2.5.5Z"),
                        fill = SolidColor(palette.moon)
                    )
                    addPath(
                        pathData = addPathNodes("M 14.50 6.00 A 1.00 1.00 0 1 0 16.50 6.00 A 1.00 1.00 0 1 0 14.50 6.00 Z"),
                        fill = SolidColor(palette.ray)
                    )
                    addPath(
                        pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                    addPath(
                        pathData = addPathNodes("M 12.5 22 L 11.2 26.5"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 18 22 L 16.7 26.5"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                } else {
                    addPath(
                        pathData = addPathNodes("M 6.50 11.50 A 5.00 5.00 0 1 0 16.50 11.50 A 5.00 5.00 0 1 0 6.50 11.50 Z"),
                        fill = SolidColor(palette.sun)
                    )
                    addPath(
                        pathData = addPathNodes("M 11.5 4 L 11.5 5.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 4 11.5 L 5.5 11.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 6.2 6.2 L 7.4 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 16.8 6.2 L 15.6 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                    addPath(
                        pathData = addPathNodes("M 12.5 22 L 11.2 26.5"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 18 22 L 16.7 26.5"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                }
            }

            1183 -> { // Light rain
                addPath(
                    pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                    fill = SolidColor(palette.cloud)
                )
                addPath(
                    pathData = addPathNodes("M 13 22 L 11.7 26.5"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 18.5 22 L 17.2 26.5"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1186 -> { // Moderate rain at times
                if (isNight) {
                    addPath(
                        pathData = addPathNodes("M13 14.5A5.5 5.5 0 0 1 8.5 6.5a5.5 5.5 0 1 0 7 7.5 5 5 0 0 1-2.5.5Z"),
                        fill = SolidColor(palette.moon)
                    )
                    addPath(
                        pathData = addPathNodes("M 14.50 6.00 A 1.00 1.00 0 1 0 16.50 6.00 A 1.00 1.00 0 1 0 14.50 6.00 Z"),
                        fill = SolidColor(palette.ray)
                    )
                    addPath(
                        pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                    addPath(
                        pathData = addPathNodes("M 11 22 L 9.7 26.5"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 15.8 22 L 14.5 26.5"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 20.5 22 L 19.2 26.5"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                } else {
                    addPath(
                        pathData = addPathNodes("M 6.50 11.50 A 5.00 5.00 0 1 0 16.50 11.50 A 5.00 5.00 0 1 0 6.50 11.50 Z"),
                        fill = SolidColor(palette.sun)
                    )
                    addPath(
                        pathData = addPathNodes("M 11.5 4 L 11.5 5.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 4 11.5 L 5.5 11.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 6.2 6.2 L 7.4 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 16.8 6.2 L 15.6 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                    addPath(
                        pathData = addPathNodes("M 11 22 L 9.7 26.5"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 15.8 22 L 14.5 26.5"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 20.5 22 L 19.2 26.5"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                }
            }

            1189 -> { // Moderate rain
                addPath(
                    pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                    fill = SolidColor(palette.cloud)
                )
                addPath(
                    pathData = addPathNodes("M 11 22 L 9.7 26.5"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 15.8 22 L 14.5 26.5"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 20.5 22 L 19.2 26.5"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1192 -> { // Heavy rain at times
                addPath(
                    pathData = addPathNodes("M7.5 19h16.5a4.4 4.4 0 0 0 .5-8.75A6.4 6.4 0 0 0 11.5 11.2a3.9 3.9 0 0 0-4 7.8Z"),
                    fill = SolidColor(palette.cloudAlt)
                )
                addPath(
                    pathData = addPathNodes("M 9.5 21 L 8.2 27"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 13.8 21 L 12.5 27"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 18.1 21 L 16.8 27"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 22.4 21 L 21.099999999999998 27"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1195 -> { // Heavy rain
                addPath(
                    pathData = addPathNodes("M7.5 19h16.5a4.4 4.4 0 0 0 .5-8.75A6.4 6.4 0 0 0 11.5 11.2a3.9 3.9 0 0 0-4 7.8Z"),
                    fill = SolidColor(palette.cloudAlt)
                )
                addPath(
                    pathData = addPathNodes("M 9 21 L 7.7 27.5"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 13.3 21 L 12 27.5"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 17.6 21 L 16.3 27.5"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 22 21 L 20.7 27.5"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1198 -> { // Light freezing rain
                addPath(
                    pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                    fill = SolidColor(palette.cloud)
                )
                addPath(
                    pathData = addPathNodes("M 11.5 22 L 10.2 26.5"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 16.5 22 L 15.2 26.5"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 23.5 22.5 L 23.5 27.5"),
                    stroke = SolidColor(palette.ice),
                    strokeLineWidth = 1.5f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 21.3 23.8 L 25.7 26.2"),
                    stroke = SolidColor(palette.ice),
                    strokeLineWidth = 1.5f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 21.3 26.2 L 25.7 23.8"),
                    stroke = SolidColor(palette.ice),
                    strokeLineWidth = 1.5f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1201 -> { // Moderate or heavy freezing rain
                addPath(
                    pathData = addPathNodes("M7.5 19h16.5a4.4 4.4 0 0 0 .5-8.75A6.4 6.4 0 0 0 11.5 11.2a3.9 3.9 0 0 0-4 7.8Z"),
                    fill = SolidColor(palette.cloudAlt)
                )
                addPath(
                    pathData = addPathNodes("M 10 21.5 L 8.7 27"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 14.5 21.5 L 13.2 27"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 18.8 21.5 L 17.5 27"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 23.5 22.5 L 23.5 27.5"),
                    stroke = SolidColor(palette.ice),
                    strokeLineWidth = 1.5f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 21.3 23.8 L 25.7 26.2"),
                    stroke = SolidColor(palette.ice),
                    strokeLineWidth = 1.5f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 21.3 26.2 L 25.7 23.8"),
                    stroke = SolidColor(palette.ice),
                    strokeLineWidth = 1.5f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1240 -> { // Light rain shower
                if (isNight) {
                    addPath(
                        pathData = addPathNodes("M13 14.5A5.5 5.5 0 0 1 8.5 6.5a5.5 5.5 0 1 0 7 7.5 5 5 0 0 1-2.5.5Z"),
                        fill = SolidColor(palette.moon)
                    )
                    addPath(
                        pathData = addPathNodes("M 14.50 6.00 A 1.00 1.00 0 1 0 16.50 6.00 A 1.00 1.00 0 1 0 14.50 6.00 Z"),
                        fill = SolidColor(palette.ray)
                    )
                    addPath(
                        pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                    addPath(
                        pathData = addPathNodes("M 13 22 L 11.7 26"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 18 22 L 16.7 26"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                } else {
                    addPath(
                        pathData = addPathNodes("M 6.50 11.50 A 5.00 5.00 0 1 0 16.50 11.50 A 5.00 5.00 0 1 0 6.50 11.50 Z"),
                        fill = SolidColor(palette.sun)
                    )
                    addPath(
                        pathData = addPathNodes("M 11.5 4 L 11.5 5.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 4 11.5 L 5.5 11.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 6.2 6.2 L 7.4 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 16.8 6.2 L 15.6 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                    addPath(
                        pathData = addPathNodes("M 13 22 L 11.7 26"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 18 22 L 16.7 26"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                }
            }

            1243 -> { // Moderate or heavy rain shower
                if (isNight) {
                    addPath(
                        pathData = addPathNodes("M13 14.5A5.5 5.5 0 0 1 8.5 6.5a5.5 5.5 0 1 0 7 7.5 5 5 0 0 1-2.5.5Z"),
                        fill = SolidColor(palette.moon)
                    )
                    addPath(
                        pathData = addPathNodes("M 14.50 6.00 A 1.00 1.00 0 1 0 16.50 6.00 A 1.00 1.00 0 1 0 14.50 6.00 Z"),
                        fill = SolidColor(palette.ray)
                    )
                    addPath(
                        pathData = addPathNodes("M7.5 19h16.5a4.4 4.4 0 0 0 .5-8.75A6.4 6.4 0 0 0 11.5 11.2a3.9 3.9 0 0 0-4 7.8Z"),
                        fill = SolidColor(palette.cloudAlt)
                    )
                    addPath(
                        pathData = addPathNodes("M 10.5 21.5 L 9.2 27"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 14.8 21.5 L 13.5 27"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 19.2 21.5 L 17.9 27"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 23 21.5 L 21.7 27"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                } else {
                    addPath(
                        pathData = addPathNodes("M 6.50 11.50 A 5.00 5.00 0 1 0 16.50 11.50 A 5.00 5.00 0 1 0 6.50 11.50 Z"),
                        fill = SolidColor(palette.sun)
                    )
                    addPath(
                        pathData = addPathNodes("M 11.5 4 L 11.5 5.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 4 11.5 L 5.5 11.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 6.2 6.2 L 7.4 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 16.8 6.2 L 15.6 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M7.5 19h16.5a4.4 4.4 0 0 0 .5-8.75A6.4 6.4 0 0 0 11.5 11.2a3.9 3.9 0 0 0-4 7.8Z"),
                        fill = SolidColor(palette.cloudAlt)
                    )
                    addPath(
                        pathData = addPathNodes("M 10.5 21.5 L 9.2 27"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 14.8 21.5 L 13.5 27"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 19.2 21.5 L 17.9 27"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 23 21.5 L 21.7 27"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                }
            }

            1246 -> { // Torrential rain shower
                addPath(
                    pathData = addPathNodes("M7.5 19h16.5a4.4 4.4 0 0 0 .5-8.75A6.4 6.4 0 0 0 11.5 11.2a3.9 3.9 0 0 0-4 7.8Z"),
                    fill = SolidColor(palette.cloudAlt)
                )
                addPath(
                    pathData = addPathNodes("M 8.5 21 L 7.2 28"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 12.2 21 L 10.899999999999999 28"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 16 21 L 14.7 28"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 19.8 21 L 18.5 28"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 23.5 21 L 22.2 28"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1069 -> { // Patchy sleet possible
                if (isNight) {
                    addPath(
                        pathData = addPathNodes("M13 14.5A5.5 5.5 0 0 1 8.5 6.5a5.5 5.5 0 1 0 7 7.5 5 5 0 0 1-2.5.5Z"),
                        fill = SolidColor(palette.moon)
                    )
                    addPath(
                        pathData = addPathNodes("M 14.50 6.00 A 1.00 1.00 0 1 0 16.50 6.00 A 1.00 1.00 0 1 0 14.50 6.00 Z"),
                        fill = SolidColor(palette.ray)
                    )
                    addPath(
                        pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                    addPath(
                        pathData = addPathNodes("M 12.5 22 L 11.2 26"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 19 22.4 L 19 26.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 17.2 23.4 L 20.8 25.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 17.2 25.6 L 20.8 23.4"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                } else {
                    addPath(
                        pathData = addPathNodes("M 6.50 11.50 A 5.00 5.00 0 1 0 16.50 11.50 A 5.00 5.00 0 1 0 6.50 11.50 Z"),
                        fill = SolidColor(palette.sun)
                    )
                    addPath(
                        pathData = addPathNodes("M 11.5 4 L 11.5 5.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 4 11.5 L 5.5 11.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 6.2 6.2 L 7.4 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 16.8 6.2 L 15.6 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                    addPath(
                        pathData = addPathNodes("M 12.5 22 L 11.2 26"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 19 22.4 L 19 26.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 17.2 23.4 L 20.8 25.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 17.2 25.6 L 20.8 23.4"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                }
            }

            1072 -> { // Patchy freezing drizzle possible
                addPath(
                    pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                    fill = SolidColor(palette.cloud)
                )
                addPath(
                    pathData = addPathNodes("M 11.15 24.50 A 1.35 1.35 0 1 0 13.85 24.50 A 1.35 1.35 0 1 0 11.15 24.50 Z"),
                    fill = SolidColor(palette.rain)
                )
                addPath(
                    pathData = addPathNodes("M 23.5 22.5 L 23.5 27.5"),
                    stroke = SolidColor(palette.ice),
                    strokeLineWidth = 1.5f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 21.3 23.8 L 25.7 26.2"),
                    stroke = SolidColor(palette.ice),
                    strokeLineWidth = 1.5f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 21.3 26.2 L 25.7 23.8"),
                    stroke = SolidColor(palette.ice),
                    strokeLineWidth = 1.5f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1204 -> { // Light sleet
                addPath(
                    pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                    fill = SolidColor(palette.cloud)
                )
                addPath(
                    pathData = addPathNodes("M 12.5 22 L 11.2 26.5"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 19.5 22.4 L 19.5 26.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 17.7 23.4 L 21.3 25.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 17.7 25.6 L 21.3 23.4"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1207 -> { // Moderate or heavy sleet
                addPath(
                    pathData = addPathNodes("M7.5 19h16.5a4.4 4.4 0 0 0 .5-8.75A6.4 6.4 0 0 0 11.5 11.2a3.9 3.9 0 0 0-4 7.8Z"),
                    fill = SolidColor(palette.cloudAlt)
                )
                addPath(
                    pathData = addPathNodes("M 10.5 21.5 L 9.2 26.5"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 15.5 22.4 L 15.5 26.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 13.7 23.4 L 17.3 25.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 13.7 25.6 L 17.3 23.4"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 20 21.5 L 18.7 26.5"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 24 22.4 L 24 26.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 22.2 23.4 L 25.8 25.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 22.2 25.6 L 25.8 23.4"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1249 -> { // Light sleet showers
                if (isNight) {
                    addPath(
                        pathData = addPathNodes("M13 14.5A5.5 5.5 0 0 1 8.5 6.5a5.5 5.5 0 1 0 7 7.5 5 5 0 0 1-2.5.5Z"),
                        fill = SolidColor(palette.moon)
                    )
                    addPath(
                        pathData = addPathNodes("M 14.50 6.00 A 1.00 1.00 0 1 0 16.50 6.00 A 1.00 1.00 0 1 0 14.50 6.00 Z"),
                        fill = SolidColor(palette.ray)
                    )
                    addPath(
                        pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                    addPath(
                        pathData = addPathNodes("M 12.5 22 L 11.2 26.5"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 19.5 22.4 L 19.5 26.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 17.7 23.4 L 21.3 25.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 17.7 25.6 L 21.3 23.4"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                } else {
                    addPath(
                        pathData = addPathNodes("M 6.50 11.50 A 5.00 5.00 0 1 0 16.50 11.50 A 5.00 5.00 0 1 0 6.50 11.50 Z"),
                        fill = SolidColor(palette.sun)
                    )
                    addPath(
                        pathData = addPathNodes("M 11.5 4 L 11.5 5.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 4 11.5 L 5.5 11.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 6.2 6.2 L 7.4 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 16.8 6.2 L 15.6 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                    addPath(
                        pathData = addPathNodes("M 12.5 22 L 11.2 26.5"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 19.5 22.4 L 19.5 26.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 17.7 23.4 L 21.3 25.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 17.7 25.6 L 21.3 23.4"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                }
            }

            1252 -> { // Moderate or heavy sleet showers
                if (isNight) {
                    addPath(
                        pathData = addPathNodes("M13 14.5A5.5 5.5 0 0 1 8.5 6.5a5.5 5.5 0 1 0 7 7.5 5 5 0 0 1-2.5.5Z"),
                        fill = SolidColor(palette.moon)
                    )
                    addPath(
                        pathData = addPathNodes("M 14.50 6.00 A 1.00 1.00 0 1 0 16.50 6.00 A 1.00 1.00 0 1 0 14.50 6.00 Z"),
                        fill = SolidColor(palette.ray)
                    )
                    addPath(
                        pathData = addPathNodes("M7.5 19h16.5a4.4 4.4 0 0 0 .5-8.75A6.4 6.4 0 0 0 11.5 11.2a3.9 3.9 0 0 0-4 7.8Z"),
                        fill = SolidColor(palette.cloudAlt)
                    )
                    addPath(
                        pathData = addPathNodes("M 10.5 21.5 L 9.2 26.5"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 16 22.4 L 16 26.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 14.2 23.4 L 17.8 25.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 14.2 25.6 L 17.8 23.4"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 21 21.5 L 19.7 26.5"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                } else {
                    addPath(
                        pathData = addPathNodes("M 6.50 11.50 A 5.00 5.00 0 1 0 16.50 11.50 A 5.00 5.00 0 1 0 6.50 11.50 Z"),
                        fill = SolidColor(palette.sun)
                    )
                    addPath(
                        pathData = addPathNodes("M 11.5 4 L 11.5 5.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 4 11.5 L 5.5 11.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 6.2 6.2 L 7.4 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 16.8 6.2 L 15.6 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M7.5 19h16.5a4.4 4.4 0 0 0 .5-8.75A6.4 6.4 0 0 0 11.5 11.2a3.9 3.9 0 0 0-4 7.8Z"),
                        fill = SolidColor(palette.cloudAlt)
                    )
                    addPath(
                        pathData = addPathNodes("M 10.5 21.5 L 9.2 26.5"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 16 22.4 L 16 26.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 14.2 23.4 L 17.8 25.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 14.2 25.6 L 17.8 23.4"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 21 21.5 L 19.7 26.5"),
                        stroke = SolidColor(palette.rain),
                        strokeLineWidth = 2f,
                        strokeLineCap = StrokeCap.Round
                    )
                }
            }

            1237 -> { // Ice pellets
                addPath(
                    pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                    fill = SolidColor(palette.cloud)
                )
                addPath(
                    pathData = addPathNodes("M 11.5 22.3 L 13.5 24.5 L 11.5 26.7 L 9.5 24.5 Z"),
                    fill = SolidColor(palette.ice)
                )
                addPath(
                    pathData = addPathNodes("M 16.5 23.8 L 18.5 26 L 16.5 28.2 L 14.5 26 Z"),
                    fill = SolidColor(palette.ice)
                )
                addPath(
                    pathData = addPathNodes("M 21.5 22.3 L 23.5 24.5 L 21.5 26.7 L 19.5 24.5 Z"),
                    fill = SolidColor(palette.ice)
                )
            }

            1261 -> { // Light showers of ice pellets
                if (isNight) {
                    addPath(
                        pathData = addPathNodes("M13 14.5A5.5 5.5 0 0 1 8.5 6.5a5.5 5.5 0 1 0 7 7.5 5 5 0 0 1-2.5.5Z"),
                        fill = SolidColor(palette.moon)
                    )
                    addPath(
                        pathData = addPathNodes("M 14.50 6.00 A 1.00 1.00 0 1 0 16.50 6.00 A 1.00 1.00 0 1 0 14.50 6.00 Z"),
                        fill = SolidColor(palette.ray)
                    )
                    addPath(
                        pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                    addPath(
                        pathData = addPathNodes("M 13 22.3 L 15 24.5 L 13 26.7 L 11 24.5 Z"),
                        fill = SolidColor(palette.ice)
                    )
                    addPath(
                        pathData = addPathNodes("M 19 23.3 L 21 25.5 L 19 27.7 L 17 25.5 Z"),
                        fill = SolidColor(palette.ice)
                    )
                } else {
                    addPath(
                        pathData = addPathNodes("M 6.50 11.50 A 5.00 5.00 0 1 0 16.50 11.50 A 5.00 5.00 0 1 0 6.50 11.50 Z"),
                        fill = SolidColor(palette.sun)
                    )
                    addPath(
                        pathData = addPathNodes("M 11.5 4 L 11.5 5.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 4 11.5 L 5.5 11.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 6.2 6.2 L 7.4 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 16.8 6.2 L 15.6 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                    addPath(
                        pathData = addPathNodes("M 13 22.3 L 15 24.5 L 13 26.7 L 11 24.5 Z"),
                        fill = SolidColor(palette.ice)
                    )
                    addPath(
                        pathData = addPathNodes("M 19 23.3 L 21 25.5 L 19 27.7 L 17 25.5 Z"),
                        fill = SolidColor(palette.ice)
                    )
                }
            }

            1264 -> { // Moderate or heavy showers of ice pellets
                addPath(
                    pathData = addPathNodes("M7.5 19h16.5a4.4 4.4 0 0 0 .5-8.75A6.4 6.4 0 0 0 11.5 11.2a3.9 3.9 0 0 0-4 7.8Z"),
                    fill = SolidColor(palette.cloudAlt)
                )
                addPath(
                    pathData = addPathNodes("M 10 21.8 L 12 24 L 10 26.2 L 8 24 Z"),
                    fill = SolidColor(palette.ice)
                )
                addPath(
                    pathData = addPathNodes("M 14.5 24.3 L 16.5 26.5 L 14.5 28.7 L 12.5 26.5 Z"),
                    fill = SolidColor(palette.ice)
                )
                addPath(
                    pathData = addPathNodes("M 19 21.8 L 21 24 L 19 26.2 L 17 24 Z"),
                    fill = SolidColor(palette.ice)
                )
                addPath(
                    pathData = addPathNodes("M 23 24.3 L 25 26.5 L 23 28.7 L 21 26.5 Z"),
                    fill = SolidColor(palette.ice)
                )
            }

            1066 -> { // Patchy snow possible
                if (isNight) {
                    addPath(
                        pathData = addPathNodes("M13 14.5A5.5 5.5 0 0 1 8.5 6.5a5.5 5.5 0 1 0 7 7.5 5 5 0 0 1-2.5.5Z"),
                        fill = SolidColor(palette.moon)
                    )
                    addPath(
                        pathData = addPathNodes("M 14.50 6.00 A 1.00 1.00 0 1 0 16.50 6.00 A 1.00 1.00 0 1 0 14.50 6.00 Z"),
                        fill = SolidColor(palette.ray)
                    )
                    addPath(
                        pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                    addPath(
                        pathData = addPathNodes("M 13 22.4 L 13 26.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 11.2 23.4 L 14.8 25.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 11.2 25.6 L 14.8 23.4"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 19.5 22.9 L 19.5 27.1"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 17.7 23.9 L 21.3 26.1"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 17.7 26.1 L 21.3 23.9"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                } else {
                    addPath(
                        pathData = addPathNodes("M 6.50 11.50 A 5.00 5.00 0 1 0 16.50 11.50 A 5.00 5.00 0 1 0 6.50 11.50 Z"),
                        fill = SolidColor(palette.sun)
                    )
                    addPath(
                        pathData = addPathNodes("M 11.5 4 L 11.5 5.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 4 11.5 L 5.5 11.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 6.2 6.2 L 7.4 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 16.8 6.2 L 15.6 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                    addPath(
                        pathData = addPathNodes("M 13 22.4 L 13 26.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 11.2 23.4 L 14.8 25.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 11.2 25.6 L 14.8 23.4"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 19.5 22.9 L 19.5 27.1"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 17.7 23.9 L 21.3 26.1"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 17.7 26.1 L 21.3 23.9"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                }
            }

            1114 -> { // Blowing snow
                addPath(
                    pathData = addPathNodes("M5 12h15a2.8 2.8 0 1 0-2.8-2.8"),
                    stroke = SolidColor(palette.wind1),
                    strokeLineWidth = 2.2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M5 17h18a2.8 2.8 0 1 1-2.8 2.8"),
                    stroke = SolidColor(palette.wind2),
                    strokeLineWidth = 2.2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 12 22.4 L 12 26.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 10.2 23.4 L 13.8 25.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 10.2 25.6 L 13.8 23.4"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 20 22.4 L 20 26.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 18.2 23.4 L 21.8 25.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 18.2 25.6 L 21.8 23.4"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1117 -> { // Blizzard
                addPath(
                    pathData = addPathNodes("M4 11h17a2.8 2.8 0 1 0-2.8-2.8"),
                    stroke = SolidColor(palette.wind1),
                    strokeLineWidth = 2.3f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M5 16.5h20a2.8 2.8 0 1 1-2.8 2.8"),
                    stroke = SolidColor(palette.wind2),
                    strokeLineWidth = 2.3f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 9.5 21.9 L 9.5 26.1"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 7.7 22.9 L 11.3 25.1"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 7.7 25.1 L 11.3 22.9"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 16 23.9 L 16 28.1"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 14.2 24.9 L 17.8 27.1"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 14.2 27.1 L 17.8 24.9"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 22.5 21.9 L 22.5 26.1"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 20.7 22.9 L 24.3 25.1"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 20.7 25.1 L 24.3 22.9"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1210 -> { // Patchy light snow
                if (isNight) {
                    addPath(
                        pathData = addPathNodes("M13 14.5A5.5 5.5 0 0 1 8.5 6.5a5.5 5.5 0 1 0 7 7.5 5 5 0 0 1-2.5.5Z"),
                        fill = SolidColor(palette.moon)
                    )
                    addPath(
                        pathData = addPathNodes("M 14.50 6.00 A 1.00 1.00 0 1 0 16.50 6.00 A 1.00 1.00 0 1 0 14.50 6.00 Z"),
                        fill = SolidColor(palette.ray)
                    )
                    addPath(
                        pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                    addPath(
                        pathData = addPathNodes("M 11.50 24.50 A 1.50 1.50 0 1 0 14.50 24.50 A 1.50 1.50 0 1 0 11.50 24.50 Z"),
                        fill = SolidColor(palette.snow)
                    )
                    addPath(
                        pathData = addPathNodes("M 17.50 25.00 A 1.50 1.50 0 1 0 20.50 25.00 A 1.50 1.50 0 1 0 17.50 25.00 Z"),
                        fill = SolidColor(palette.snow)
                    )
                } else {
                    addPath(
                        pathData = addPathNodes("M 6.50 11.50 A 5.00 5.00 0 1 0 16.50 11.50 A 5.00 5.00 0 1 0 6.50 11.50 Z"),
                        fill = SolidColor(palette.sun)
                    )
                    addPath(
                        pathData = addPathNodes("M 11.5 4 L 11.5 5.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 4 11.5 L 5.5 11.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 6.2 6.2 L 7.4 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 16.8 6.2 L 15.6 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                    addPath(
                        pathData = addPathNodes("M 11.50 24.50 A 1.50 1.50 0 1 0 14.50 24.50 A 1.50 1.50 0 1 0 11.50 24.50 Z"),
                        fill = SolidColor(palette.snow)
                    )
                    addPath(
                        pathData = addPathNodes("M 17.50 25.00 A 1.50 1.50 0 1 0 20.50 25.00 A 1.50 1.50 0 1 0 17.50 25.00 Z"),
                        fill = SolidColor(palette.snow)
                    )
                }
            }

            1213 -> { // Light snow
                addPath(
                    pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                    fill = SolidColor(palette.cloud)
                )
                addPath(
                    pathData = addPathNodes("M 13 22.4 L 13 26.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 11.2 23.4 L 14.8 25.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 11.2 25.6 L 14.8 23.4"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 19.5 22.4 L 19.5 26.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 17.7 23.4 L 21.3 25.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 17.7 25.6 L 21.3 23.4"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1216 -> { // Patchy moderate snow
                if (isNight) {
                    addPath(
                        pathData = addPathNodes("M13 14.5A5.5 5.5 0 0 1 8.5 6.5a5.5 5.5 0 1 0 7 7.5 5 5 0 0 1-2.5.5Z"),
                        fill = SolidColor(palette.moon)
                    )
                    addPath(
                        pathData = addPathNodes("M 14.50 6.00 A 1.00 1.00 0 1 0 16.50 6.00 A 1.00 1.00 0 1 0 14.50 6.00 Z"),
                        fill = SolidColor(palette.ray)
                    )
                    addPath(
                        pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                    addPath(
                        pathData = addPathNodes("M 11 22.4 L 11 26.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 9.2 23.4 L 12.8 25.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 9.2 25.6 L 12.8 23.4"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 16.5 23.9 L 16.5 28.1"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 14.7 24.9 L 18.3 27.1"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 14.7 27.1 L 18.3 24.9"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 22 22.4 L 22 26.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 20.2 23.4 L 23.8 25.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 20.2 25.6 L 23.8 23.4"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                } else {
                    addPath(
                        pathData = addPathNodes("M 6.50 11.50 A 5.00 5.00 0 1 0 16.50 11.50 A 5.00 5.00 0 1 0 6.50 11.50 Z"),
                        fill = SolidColor(palette.sun)
                    )
                    addPath(
                        pathData = addPathNodes("M 11.5 4 L 11.5 5.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 4 11.5 L 5.5 11.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 6.2 6.2 L 7.4 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 16.8 6.2 L 15.6 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                    addPath(
                        pathData = addPathNodes("M 11 22.4 L 11 26.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 9.2 23.4 L 12.8 25.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 9.2 25.6 L 12.8 23.4"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 16.5 23.9 L 16.5 28.1"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 14.7 24.9 L 18.3 27.1"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 14.7 27.1 L 18.3 24.9"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 22 22.4 L 22 26.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 20.2 23.4 L 23.8 25.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 20.2 25.6 L 23.8 23.4"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                }
            }

            1219 -> { // Moderate snow
                addPath(
                    pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                    fill = SolidColor(palette.cloud)
                )
                addPath(
                    pathData = addPathNodes("M 11 22.4 L 11 26.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 9.2 23.4 L 12.8 25.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 9.2 25.6 L 12.8 23.4"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 16.5 23.9 L 16.5 28.1"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 14.7 24.9 L 18.3 27.1"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 14.7 27.1 L 18.3 24.9"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 22 22.4 L 22 26.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 20.2 23.4 L 23.8 25.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 20.2 25.6 L 23.8 23.4"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1222 -> { // Patchy heavy snow
                addPath(
                    pathData = addPathNodes("M7.5 19h16.5a4.4 4.4 0 0 0 .5-8.75A6.4 6.4 0 0 0 11.5 11.2a3.9 3.9 0 0 0-4 7.8Z"),
                    fill = SolidColor(palette.cloudAlt)
                )
                addPath(
                    pathData = addPathNodes("M 10 21.4 L 10 25.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 8.2 22.4 L 11.8 24.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 8.2 24.6 L 11.8 22.4"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 15.5 24.4 L 15.5 28.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 13.7 25.4 L 17.3 27.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 13.7 27.6 L 17.3 25.4"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 21 21.4 L 21 25.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 19.2 22.4 L 22.8 24.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 19.2 24.6 L 22.8 22.4"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 24 24.4 L 24 28.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 22.2 25.4 L 25.8 27.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 22.2 27.6 L 25.8 25.4"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1225 -> { // Heavy snow
                addPath(
                    pathData = addPathNodes("M7.5 19h16.5a4.4 4.4 0 0 0 .5-8.75A6.4 6.4 0 0 0 11.5 11.2a3.9 3.9 0 0 0-4 7.8Z"),
                    fill = SolidColor(palette.cloudAlt)
                )
                addPath(
                    pathData = addPathNodes("M 9.5 21.4 L 9.5 25.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 7.7 22.4 L 11.3 24.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 7.7 24.6 L 11.3 22.4"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 14 24.7 L 14 28.900000000000002"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 12.2 25.7 L 15.8 27.900000000000002"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 12.2 27.900000000000002 L 15.8 25.7"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 18.5 21.4 L 18.5 25.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 16.7 22.4 L 20.3 24.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 16.7 24.6 L 20.3 22.4"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 23 24.7 L 23 28.900000000000002"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 21.2 25.7 L 24.8 27.900000000000002"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 21.2 27.900000000000002 L 24.8 25.7"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1255 -> { // Light snow showers
                if (isNight) {
                    addPath(
                        pathData = addPathNodes("M13 14.5A5.5 5.5 0 0 1 8.5 6.5a5.5 5.5 0 1 0 7 7.5 5 5 0 0 1-2.5.5Z"),
                        fill = SolidColor(palette.moon)
                    )
                    addPath(
                        pathData = addPathNodes("M 14.50 6.00 A 1.00 1.00 0 1 0 16.50 6.00 A 1.00 1.00 0 1 0 14.50 6.00 Z"),
                        fill = SolidColor(palette.ray)
                    )
                    addPath(
                        pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                    addPath(
                        pathData = addPathNodes("M 13 22.4 L 13 26.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 11.2 23.4 L 14.8 25.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 11.2 25.6 L 14.8 23.4"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 19.5 22.9 L 19.5 27.1"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 17.7 23.9 L 21.3 26.1"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 17.7 26.1 L 21.3 23.9"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                } else {
                    addPath(
                        pathData = addPathNodes("M 6.50 11.50 A 5.00 5.00 0 1 0 16.50 11.50 A 5.00 5.00 0 1 0 6.50 11.50 Z"),
                        fill = SolidColor(palette.sun)
                    )
                    addPath(
                        pathData = addPathNodes("M 11.5 4 L 11.5 5.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 4 11.5 L 5.5 11.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 6.2 6.2 L 7.4 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 16.8 6.2 L 15.6 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                    addPath(
                        pathData = addPathNodes("M 13 22.4 L 13 26.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 11.2 23.4 L 14.8 25.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 11.2 25.6 L 14.8 23.4"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 19.5 22.9 L 19.5 27.1"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 17.7 23.9 L 21.3 26.1"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 17.7 26.1 L 21.3 23.9"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                }
            }

            1258 -> { // Moderate or heavy snow showers
                if (isNight) {
                    addPath(
                        pathData = addPathNodes("M13 14.5A5.5 5.5 0 0 1 8.5 6.5a5.5 5.5 0 1 0 7 7.5 5 5 0 0 1-2.5.5Z"),
                        fill = SolidColor(palette.moon)
                    )
                    addPath(
                        pathData = addPathNodes("M 14.50 6.00 A 1.00 1.00 0 1 0 16.50 6.00 A 1.00 1.00 0 1 0 14.50 6.00 Z"),
                        fill = SolidColor(palette.ray)
                    )
                    addPath(
                        pathData = addPathNodes("M7.5 19h16.5a4.4 4.4 0 0 0 .5-8.75A6.4 6.4 0 0 0 11.5 11.2a3.9 3.9 0 0 0-4 7.8Z"),
                        fill = SolidColor(palette.cloudAlt)
                    )
                    addPath(
                        pathData = addPathNodes("M 10.5 21.9 L 10.5 26.1"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 8.7 22.9 L 12.3 25.1"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 8.7 25.1 L 12.3 22.9"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 16 24.4 L 16 28.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 14.2 25.4 L 17.8 27.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 14.2 27.6 L 17.8 25.4"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 21.5 21.9 L 21.5 26.1"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 19.7 22.9 L 23.3 25.1"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 19.7 25.1 L 23.3 22.9"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                } else {
                    addPath(
                        pathData = addPathNodes("M 6.50 11.50 A 5.00 5.00 0 1 0 16.50 11.50 A 5.00 5.00 0 1 0 6.50 11.50 Z"),
                        fill = SolidColor(palette.sun)
                    )
                    addPath(
                        pathData = addPathNodes("M 11.5 4 L 11.5 5.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 4 11.5 L 5.5 11.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 6.2 6.2 L 7.4 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 16.8 6.2 L 15.6 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M7.5 19h16.5a4.4 4.4 0 0 0 .5-8.75A6.4 6.4 0 0 0 11.5 11.2a3.9 3.9 0 0 0-4 7.8Z"),
                        fill = SolidColor(palette.cloudAlt)
                    )
                    addPath(
                        pathData = addPathNodes("M 10.5 21.9 L 10.5 26.1"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 8.7 22.9 L 12.3 25.1"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 8.7 25.1 L 12.3 22.9"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 16 24.4 L 16 28.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 14.2 25.4 L 17.8 27.6"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 14.2 27.6 L 17.8 25.4"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 21.5 21.9 L 21.5 26.1"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 19.7 22.9 L 23.3 25.1"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 19.7 25.1 L 23.3 22.9"),
                        stroke = SolidColor(palette.snow),
                        strokeLineWidth = 1.4f,
                        strokeLineCap = StrokeCap.Round
                    )
                }
            }

            1087 -> { // Thundery outbreaks possible
                if (isNight) {
                    addPath(
                        pathData = addPathNodes("M13 14.5A5.5 5.5 0 0 1 8.5 6.5a5.5 5.5 0 1 0 7 7.5 5 5 0 0 1-2.5.5Z"),
                        fill = SolidColor(palette.moon)
                    )
                    addPath(
                        pathData = addPathNodes("M 14.50 6.00 A 1.00 1.00 0 1 0 16.50 6.00 A 1.00 1.00 0 1 0 14.50 6.00 Z"),
                        fill = SolidColor(palette.ray)
                    )
                    addPath(
                        pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                    addPath(
                        pathData = addPathNodes("M17.2 18.5h-3l2.2 5h-2.2l-1.7 5 5.3-6.4h-2.4l1.8-3.6Z"),
                        fill = SolidColor(palette.bolt)
                    )
                } else {
                    addPath(
                        pathData = addPathNodes("M 6.50 11.50 A 5.00 5.00 0 1 0 16.50 11.50 A 5.00 5.00 0 1 0 6.50 11.50 Z"),
                        fill = SolidColor(palette.sun)
                    )
                    addPath(
                        pathData = addPathNodes("M 11.5 4 L 11.5 5.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 4 11.5 L 5.5 11.5"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 6.2 6.2 L 7.4 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M 16.8 6.2 L 15.6 7.4"),
                        stroke = SolidColor(palette.ray),
                        strokeLineWidth = 1.6f,
                        strokeLineCap = StrokeCap.Round
                    )
                    addPath(
                        pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                        fill = SolidColor(palette.cloud)
                    )
                    addPath(
                        pathData = addPathNodes("M17.2 18.5h-3l2.2 5h-2.2l-1.7 5 5.3-6.4h-2.4l1.8-3.6Z"),
                        fill = SolidColor(palette.bolt)
                    )
                }
            }

            1273 -> { // Patchy light rain with thunder
                addPath(
                    pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                    fill = SolidColor(palette.cloud)
                )
                addPath(
                    pathData = addPathNodes("M 10.5 21.5 L 9.2 26"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M17.2 18.5h-3l2.2 5h-2.2l-1.7 5 5.3-6.4h-2.4l1.8-3.6Z"),
                    fill = SolidColor(palette.bolt)
                )
                addPath(
                    pathData = addPathNodes("M 21.5 21.5 L 20.2 26"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1276 -> { // Moderate or heavy rain with thunder
                addPath(
                    pathData = addPathNodes("M7.5 19h16.5a4.4 4.4 0 0 0 .5-8.75A6.4 6.4 0 0 0 11.5 11.2a3.9 3.9 0 0 0-4 7.8Z"),
                    fill = SolidColor(palette.cloudAlt)
                )
                addPath(
                    pathData = addPathNodes("M 9 21 L 7.7 26.5"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 12.2 21 L 10.899999999999999 26.5"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M17.2 18.5h-3l2.2 5h-2.2l-1.7 5 5.3-6.4h-2.4l1.8-3.6Z"),
                    fill = SolidColor(palette.bolt)
                )
                addPath(
                    pathData = addPathNodes("M 21 21 L 19.7 26.5"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 24 21 L 22.7 26.5"),
                    stroke = SolidColor(palette.rain),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1279 -> { // Patchy light snow with thunder
                addPath(
                    pathData = addPathNodes("M8 20.5h15.5a4.3 4.3 0 0 0 .5-8.55A6.2 6.2 0 0 0 11.5 13a3.8 3.8 0 0 0-3.5 7.5Z"),
                    fill = SolidColor(palette.cloud)
                )
                addPath(
                    pathData = addPathNodes("M 10.5 22.4 L 10.5 26.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 8.7 23.4 L 12.3 25.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 8.7 25.6 L 12.3 23.4"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M17.2 18.5h-3l2.2 5h-2.2l-1.7 5 5.3-6.4h-2.4l1.8-3.6Z"),
                    fill = SolidColor(palette.bolt)
                )
                addPath(
                    pathData = addPathNodes("M 21.5 22.4 L 21.5 26.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 19.7 23.4 L 23.3 25.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 19.7 25.6 L 23.3 23.4"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            1282 -> { // Moderate or heavy snow with thunder
                addPath(
                    pathData = addPathNodes("M7.5 19h16.5a4.4 4.4 0 0 0 .5-8.75A6.4 6.4 0 0 0 11.5 11.2a3.9 3.9 0 0 0-4 7.8Z"),
                    fill = SolidColor(palette.cloudAlt)
                )
                addPath(
                    pathData = addPathNodes("M 9.5 21.9 L 9.5 26.1"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 7.7 22.9 L 11.3 25.1"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 7.7 25.1 L 11.3 22.9"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M17.2 18.5h-3l2.2 5h-2.2l-1.7 5 5.3-6.4h-2.4l1.8-3.6Z"),
                    fill = SolidColor(palette.bolt)
                )
                addPath(
                    pathData = addPathNodes("M 22.5 21.9 L 22.5 26.1"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 20.7 22.9 L 24.3 25.1"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 20.7 25.1 L 24.3 22.9"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 11 25.4 L 11 29.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 9.2 26.4 L 12.8 28.6"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
                addPath(
                    pathData = addPathNodes("M 9.2 28.6 L 12.8 26.4"),
                    stroke = SolidColor(palette.snow),
                    strokeLineWidth = 1.4f,
                    strokeLineCap = StrokeCap.Round
                )
            }

            else -> {
                addPath(
                    pathData = addPathNodes("M8 22.5h16a4.8 4.8 0 0 0 .5-9.55A6.8 6.8 0 0 0 11 14a4.2 4.2 0 0 0-3 8.5Z"),
                    fill = SolidColor(palette.cloud)
                )
            }
        }
    }
    return builder.build()
}

