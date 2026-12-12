package dev.section.cirrus.ui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import com.materialkolor.dynamicColorScheme
import dev.section.cirrus.ui.icons.WeatherIconPalette
import dev.section.cirrus.ui.theme.CirrusSeed
import org.junit.Assert.assertTrue
import org.junit.Test

class WeatherIconPaletteTest {

    private fun contrast(a: Color, b: Color): Double {
        val l1 = a.luminance().toDouble()
        val l2 = b.luminance().toDouble()
        return (maxOf(l1, l2) + 0.05) / (minOf(l1, l2) + 0.05)
    }

    private fun WeatherIconPalette.glyphs() = mapOf(
        "sun" to sun, "cloud" to cloud, "cloudAlt" to cloudAlt, "rain" to rain, "ice" to ice,
        "bolt" to bolt, "wind1" to wind1, "wind2" to wind2, "wind3" to wind3, "moon" to moon,
        "dust" to dust, "sand" to sand, "smoke" to smoke, "snow" to snow,
    )

    @Test
    fun iconsAreVisibleOnEverySurfaceTheyAreDrawnOn() {
        val failures = mutableListOf<String>()
        for (dark in listOf(false, true)) {
            val scheme = dynamicColorScheme(CirrusSeed, isDark = dark)
            val surfaces = mapOf(
                "surfaceContainer" to scheme.surfaceContainer,
                "secondaryContainer" to scheme.secondaryContainer,
                "primaryContainer" to scheme.primaryContainer,
                "primary" to scheme.primary,
            )
            for ((name, surface) in surfaces) {
                val palette = WeatherIconPalette.fromTheme(
                    scheme, if (name == "primary") surface else scheme.surfaceContainer
                )
                palette.glyphs().forEach { (glyph, color) ->
                    val ratio = contrast(color, surface)
                    println("dark=$dark on=$name $glyph ${"%.1f".format(ratio)}")
                    if (ratio < 3.0) failures += "dark=$dark on $name: $glyph ${"%.2f".format(ratio)}:1"
                }
            }
        }
        assertTrue("Low contrast: $failures", failures.isEmpty())
    }
}
