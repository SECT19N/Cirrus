package dev.section.cirrus.domain.model

enum class ThemeMode(val label: String) {
    System("System"),
    Light("Light"),
    Dark("Dark"),
}

enum class ColorPalette(val label: String) {
    Indigo("Indigo"),
    Blue("Blue"),
    Green("Green"),
    Amber("Amber"),
    Red("Red"),
    Purple("Purple"),
}

enum class AccentScheme(val label: String) {
    TonalSpot("Tonal Spot"),
    Neutral("Neutral"),
    Vibrant("Vibrant"),
    Expressive("Expressive"),
    Rainbow("Rainbow"),
    FruitSalad("Fruit Salad"),
    Monochrome("Monochrome"),
}

enum class CardDensity(val label: String) {
    Comfortable("Comfortable"),
    Compact("Compact"),
}

data class AppearanceSettings(
    val themeMode: ThemeMode = ThemeMode.System,
    val amoled: Boolean = false,
    val palette: ColorPalette = ColorPalette.Indigo,
    val accentScheme: AccentScheme = AccentScheme.TonalSpot,
    val dynamicColor: Boolean = false,
    val cardDensity: CardDensity = CardDensity.Comfortable,
)
