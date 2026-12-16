package dev.section.cirrus.features.nav

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

interface CirrusRoute : NavKey {
    @Serializable
    data object Today : CirrusRoute

    @Serializable
    data object Map : CirrusRoute

    @Serializable
    data object Environment : CirrusRoute

    @Serializable
    data object Settings : CirrusRoute

    @Serializable
    data object Search : CirrusRoute

    @Serializable
    data object Appearance : CirrusRoute
}