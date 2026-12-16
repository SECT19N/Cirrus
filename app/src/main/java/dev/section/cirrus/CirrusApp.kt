package dev.section.cirrus

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import dev.section.cirrus.features.environment.EnvironmentView
import dev.section.cirrus.features.map.MapView
import dev.section.cirrus.features.nav.CirrusFloatingNav
import dev.section.cirrus.features.nav.CirrusRoute
import dev.section.cirrus.features.search.SearchView
import dev.section.cirrus.features.settings.SettingsDestination
import dev.section.cirrus.features.settings.SettingsView
import dev.section.cirrus.features.settings.appearance.AppearanceView
import dev.section.cirrus.features.today.TodayView

@Composable
fun CirrusApp() {
    val backStack = rememberNavBackStack(CirrusRoute.Today)
    val currentRoute = backStack.lastOrNull() as? CirrusRoute ?: CirrusRoute.Today

    Scaffold(
        bottomBar = {
            if (currentRoute != CirrusRoute.Search && currentRoute != CirrusRoute.Appearance) {
                CirrusFloatingNav(
                    currentRoute = currentRoute,
                    onSelectRoute = { target ->
                        backStack.removeAll { it != CirrusRoute.Today }
                        if (target != CirrusRoute.Today) {
                            backStack.add(target)
                        }
                    },
                    onSearchClick = {
                        if (currentRoute != CirrusRoute.Search) {
                            backStack.add(CirrusRoute.Search)
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        NavDisplay(
            backStack = backStack,
            onBack = { backStack.removeLastOrNull() },
            modifier = Modifier.fillMaxSize(),
            entryProvider = entryProvider {
                entry<CirrusRoute.Today> {
                    TodayView(contentPadding = innerPadding)
                }
                entry<CirrusRoute.Map> {
                    MapView(contentPadding = innerPadding)
                }
                entry<CirrusRoute.Environment> {
                    EnvironmentView(contentPadding = innerPadding)
                }
                entry<CirrusRoute.Settings> {
                    SettingsView(
                        contentPadding = innerPadding,
                        onOpen = { destination ->
                            if (destination == SettingsDestination.Appearance) {
                                backStack.add(CirrusRoute.Appearance)
                            }
                        },
                    )
                }
                entry<CirrusRoute.Appearance> {
                    AppearanceView(
                        onBack = { backStack.removeLastOrNull() },
                        contentPadding = innerPadding,
                    )
                }
                entry<CirrusRoute.Search> {
                    SearchView(onBack = { backStack.removeLastOrNull() })
                }
            }
        )
    }
}
