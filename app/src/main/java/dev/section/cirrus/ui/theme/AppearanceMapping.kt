package dev.section.cirrus.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.materialkolor.PaletteStyle
import dev.section.cirrus.domain.model.AccentScheme
import dev.section.cirrus.domain.model.CardDensity
import dev.section.cirrus.domain.model.ColorPalette

val ColorPalette.seed: Color
    get() = when (this) {
        ColorPalette.Indigo -> CirrusSeed
        ColorPalette.Blue -> Color(0xFF1976D2)
        ColorPalette.Green -> Color(0xFF33691E)
        ColorPalette.Amber -> Color(0xFF8B4A0B)
        ColorPalette.Red -> Color(0xFFB71C1C)
        ColorPalette.Purple -> Color(0xFF6A4FA3)
    }

val AccentScheme.style: PaletteStyle
    get() = when (this) {
        AccentScheme.TonalSpot -> PaletteStyle.TonalSpot
        AccentScheme.Neutral -> PaletteStyle.Neutral
        AccentScheme.Vibrant -> PaletteStyle.Vibrant
        AccentScheme.Expressive -> PaletteStyle.Expressive
        AccentScheme.Rainbow -> PaletteStyle.Rainbow
        AccentScheme.FruitSalad -> PaletteStyle.FruitSalad
        AccentScheme.Monochrome -> PaletteStyle.Monochrome
    }

val CardDensity.padding: Dp
    get() = when (this) {
        CardDensity.Comfortable -> 16.dp
        CardDensity.Compact -> 10.dp
    }

val CardDensity.sectionGap: Dp
    get() = when (this) {
        CardDensity.Comfortable -> 16.dp
        CardDensity.Compact -> 10.dp
    }
