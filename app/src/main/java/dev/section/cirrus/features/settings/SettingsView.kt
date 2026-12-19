package dev.section.cirrus.features.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.section.cirrus.ui.CirrusCard
import dev.section.cirrus.ui.icons.air
import dev.section.cirrus.ui.icons.chevronRight
import dev.section.cirrus.ui.icons.map
import dev.section.cirrus.ui.icons.settings
import dev.section.cirrus.ui.theme.CirrusTheme

@Composable
fun SettingsView(
    contentPadding: PaddingValues,
    onOpen: (SettingsDestination) -> Unit,
    viewModel: SettingsViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    SettingsScreen(
        state = state,
        onOpen = onOpen,
        onSaveApiKey = viewModel::saveApiKey,
        onResetApiKey = viewModel::resetApiKey,
        contentPadding = contentPadding,
    )
}

private val SettingsDestination.title: String
    get() = when (this) {
        SettingsDestination.SavedLocations -> "Saved locations"
        SettingsDestination.Preferences -> "Preferences"
        SettingsDestination.Appearance -> "Appearance"
    }

private val SettingsDestination.icon: ImageVector
    get() = when (this) {
        SettingsDestination.SavedLocations -> map
        SettingsDestination.Preferences -> settings
        SettingsDestination.Appearance -> air
    }

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun SettingsScreen(
    state: SettingsUiState,
    onOpen: (SettingsDestination) -> Unit,
    onSaveApiKey: (String) -> Unit,
    onResetApiKey: () -> Unit,
    contentPadding: PaddingValues,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(contentPadding)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            "Settings",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(horizontal = 4.dp, vertical = 8.dp),
        )

        Column(verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap)) {
            state.items.forEachIndexed { index, item ->
                SegmentedListItem(
                    onClick = { onOpen(item.destination) },
                    shapes = ListItemDefaults.segmentedShapes(
                        index = index,
                        count = state.items.size
                    ),
                    colors = ListItemDefaults.segmentedColors(),
                    leadingContent = {
                        Icon(
                            item.destination.icon,
                            contentDescription = null,
                            modifier = Modifier.size(24.dp),
                            tint = MaterialTheme.colorScheme.primary,
                        )
                    },
                    supportingContent = { Text(item.summary) },
                    trailingContent = {
                        Icon(
                            chevronRight,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    },
                ) {
                    Text(item.destination.title, style = MaterialTheme.typography.titleMedium)
                }
            }
        }

        ApiKeyCard(
            apiKey = state.apiKey,
            onSaveApiKey = onSaveApiKey,
            onResetApiKey = onResetApiKey,
        )
    }
}

@Composable
fun ApiKeyCard(
    apiKey: ApiKeyUi,
    onSaveApiKey: (String) -> Unit,
    onResetApiKey: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var input by rememberSaveable { mutableStateOf("") }

    CirrusCard(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Icon(
                    air,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                    tint = MaterialTheme.colorScheme.primary,
                )
                Text("WeatherAPI key", style = MaterialTheme.typography.titleMedium)
            }

            Text(
                "API key",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                TextField(
                    value = input,
                    onValueChange = { input = it },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    shape = RoundedCornerShape(24.dp),
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                    ),
                )
                Button(
                    onClick = {
                        onSaveApiKey(input)
                        input = ""
                    },
                    enabled = input.isNotBlank(),
                ) { Text("Save key") }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    if (apiKey.usingCustomKey) "Using your key ${apiKey.maskedKey}" else "Using the bundled key",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                if (apiKey.usingCustomKey) {
                    TextButton(onClick = onResetApiKey) { Text("Use default") }
                }
            }
        }
    }
}

@Preview
@Composable
private fun SettingsScreenPreview() {
    CirrusTheme {
        SettingsScreen(
            state = SettingsUiState(
                items = listOf(
                    SettingsItemUi(SettingsDestination.SavedLocations, "3 cities, GPS fallback"),
                    SettingsItemUi(SettingsDestination.Preferences, "°C, km/h, hPa, English"),
                    SettingsItemUi(SettingsDestination.Appearance, "Light, Material You"),
                ),
                apiKey = ApiKeyUi(usingCustomKey = true, maskedKey = "••••a1b2"),
            ),
            onOpen = {},
            onSaveApiKey = {},
            onResetApiKey = {},
            contentPadding = PaddingValues(0.dp),
        )
    }
}
