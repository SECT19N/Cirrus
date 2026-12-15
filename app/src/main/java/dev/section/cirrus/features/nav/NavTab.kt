package dev.section.cirrus.features.nav

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FloatingToolbarDefaults
import androidx.compose.material3.HorizontalFloatingToolbar
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.ToggleButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import dev.section.cirrus.ui.icons.air
import dev.section.cirrus.ui.icons.airFilled
import dev.section.cirrus.ui.icons.map
import dev.section.cirrus.ui.icons.mapFilled
import dev.section.cirrus.ui.icons.search
import dev.section.cirrus.ui.icons.settings
import dev.section.cirrus.ui.icons.settingsFilled
import dev.section.cirrus.ui.icons.today
import dev.section.cirrus.ui.icons.todayFilled

data class NavTab(
    val route: CirrusRoute,
    val label: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector
)

private val primaryTabs = listOf(
    NavTab(CirrusRoute.Today, "Today", today, todayFilled),
    NavTab(CirrusRoute.Map, "Map", map, mapFilled),
    NavTab(CirrusRoute.Environment, "Sky & Sea", air, airFilled),
    NavTab(CirrusRoute.Settings, "Settings", settings, settingsFilled),
)

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun CirrusFloatingNav(
    currentRoute: CirrusRoute,
    onSelectRoute: (CirrusRoute) -> Unit,
    onSearchClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.weight(1f),
            contentAlignment = Alignment.Center
        ) {
            HorizontalFloatingToolbar(
                expanded = true,
                colors = FloatingToolbarDefaults.standardFloatingToolbarColors()
            ) {
                primaryTabs.forEach { tab ->
                    val selected = currentRoute == tab.route
                    ToggleButton(
                        checked = selected,
                        onCheckedChange = { if (!selected) onSelectRoute(tab.route) },
                        shapes = ToggleButtonDefaults.shapesFor(ToggleButtonDefaults.size).copy(
                            shape = CircleShape,
                            pressedShape = RoundedCornerShape(8.dp),
                            checkedShape = CircleShape,
                        )
                    ) {
                        Icon(
                            imageVector = if (selected) tab.selectedIcon else tab.icon,
                            contentDescription = tab.label,
                            modifier = Modifier.size(20.dp)
                        )
                        AnimatedVisibility(visible = selected) {
                            Row {
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = tab.label,
                                    style = MaterialTheme.typography.labelLarge,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }
        }

        FilledTonalButton(
            onClick = onSearchClick,
            modifier = Modifier.size(56.dp),
            shape = RoundedCornerShape(18.dp),
            contentPadding = PaddingValues(0.dp),
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            )
        ) {
            Icon(
                imageVector = search,
                contentDescription = "Search Cities",
                modifier = Modifier.size(20.dp)
            )
        }
    }
}