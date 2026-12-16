package dev.section.cirrus.features.settings.appearance

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.ToggleButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.section.cirrus.domain.model.AccentScheme
import dev.section.cirrus.domain.model.CardDensity
import dev.section.cirrus.domain.model.ColorPalette
import dev.section.cirrus.domain.model.ThemeMode
import dev.section.cirrus.ui.CirrusCard
import dev.section.cirrus.ui.icons.arrowBack
import dev.section.cirrus.ui.icons.check
import dev.section.cirrus.ui.theme.CirrusTheme
import dev.section.cirrus.ui.theme.seed

@Composable
fun AppearanceView(
    onBack: () -> Unit,
    contentPadding: PaddingValues,
    viewModel: AppearanceViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    AppearanceScreen(
        state = state,
        onBack = onBack,
        onThemeMode = viewModel::setThemeMode,
        onPalette = viewModel::setPalette,
        onAccentScheme = viewModel::setAccentScheme,
        onDynamicColor = viewModel::setDynamicColor,
        onCardDensity = viewModel::setCardDensity,
        contentPadding = contentPadding,
    )
}

@Composable
fun AppearanceScreen(
    state: AppearanceUiState,
    onBack: () -> Unit,
    onThemeMode: (ThemeMode) -> Unit,
    onPalette: (ColorPalette) -> Unit,
    onAccentScheme: (AccentScheme) -> Unit,
    onDynamicColor: (Boolean) -> Unit,
    onCardDensity: (CardDensity) -> Unit,
    contentPadding: PaddingValues,
) {
    val settings = state.settings
    val seededEnabled = !(settings.dynamicColor && state.dynamicColorSupported)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(contentPadding)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            IconButton(onClick = onBack) {
                Icon(arrowBack, contentDescription = "Back")
            }
            Text("Appearance", style = MaterialTheme.typography.headlineSmall)
        }

        SectionCard(title = "Theme") {
            ChoiceGroup(
                options = ThemeMode.entries,
                selected = settings.themeMode,
                label = { it.label },
                onSelect = onThemeMode,
            )
        }

        SectionCard(
            title = "Color palette",
            trailing = settings.palette.label,
            modifier = Modifier.alpha(if (seededEnabled) 1f else 0.4f),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                ColorPalette.entries.forEach { palette ->
                    PaletteSwatch(
                        palette = palette,
                        selected = palette == settings.palette,
                        enabled = seededEnabled,
                        onClick = { onPalette(palette) },
                    )
                }
            }
        }

        SectionCard(
            title = "Accent scheme",
            modifier = Modifier.alpha(if (seededEnabled) 1f else 0.4f),
        ) {
            AccentSchemeDropdown(
                selected = settings.accentScheme,
                enabled = seededEnabled,
                onSelect = onAccentScheme,
            )
        }

        CirrusCard(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Dynamic color", style = MaterialTheme.typography.titleMedium)
                    if (!state.dynamicColorSupported) {
                        Text(
                            "Needs Android 12 or newer",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                Switch(
                    checked = settings.dynamicColor && state.dynamicColorSupported,
                    onCheckedChange = onDynamicColor,
                    enabled = state.dynamicColorSupported,
                )
            }
        }

        SectionCard(title = "Card density") {
            ChoiceGroup(
                options = CardDensity.entries,
                selected = settings.cardDensity,
                label = { it.label },
                onSelect = onCardDensity,
            )
        }
    }
}

@Composable
private fun SectionCard(
    title: String,
    modifier: Modifier = Modifier,
    trailing: String? = null,
    content: @Composable () -> Unit,
) {
    CirrusCard(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                if (trailing != null) {
                    Text(
                        trailing,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
            }
            content()
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun <T> ChoiceGroup(
    options: List<T>,
    selected: T,
    label: (T) -> String,
    onSelect: (T) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween),
    ) {
        options.forEachIndexed { index, option ->
            val shapes = when (index) {
                0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                options.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
            }
            ToggleButton(
                checked = option == selected,
                onCheckedChange = { onSelect(option) },
                modifier = Modifier.weight(1f),
                shapes = shapes,
            ) {
                Text(label(option), maxLines = 1)
            }
        }
    }
}

@Composable
private fun PaletteSwatch(
    palette: ColorPalette,
    selected: Boolean,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    val shape = RoundedCornerShape(16.dp)
    Box(
        modifier = Modifier
            .size(width = 44.dp, height = 40.dp)
            .then(
                if (selected) Modifier.border(
                    BorderStroke(2.dp, MaterialTheme.colorScheme.onSurface),
                    shape,
                ) else Modifier
            )
            .padding(if (selected) 4.dp else 0.dp)
            .clip(shape)
            .background(palette.seed)
            .clickable(enabled = enabled, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        if (selected) {
            Icon(
                check,
                contentDescription = palette.label,
                modifier = Modifier.size(18.dp),
                tint = androidx.compose.ui.graphics.Color.White,
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AccentSchemeDropdown(
    selected: AccentScheme,
    enabled: Boolean,
    onSelect: (AccentScheme) -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded && enabled,
        onExpandedChange = { if (enabled) expanded = it },
    ) {
        TextField(
            value = selected.label,
            onValueChange = {},
            readOnly = true,
            enabled = enabled,
            singleLine = true,
            shape = RoundedCornerShape(24.dp),
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = androidx.compose.ui.graphics.Color.Transparent,
                unfocusedIndicatorColor = androidx.compose.ui.graphics.Color.Transparent,
                disabledIndicatorColor = androidx.compose.ui.graphics.Color.Transparent,
            ),
            modifier = Modifier
                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                .fillMaxWidth(),
        )
        DropdownMenu(
            expanded = expanded && enabled,
            onDismissRequest = { expanded = false },
            modifier = Modifier.exposedDropdownSize(),
        ) {
            AccentScheme.entries.forEach { scheme ->
                DropdownMenuItem(
                    text = {
                        Text(
                            scheme.label,
                            fontWeight = if (scheme == selected) FontWeight.Bold else FontWeight.Normal,
                        )
                    },
                    onClick = {
                        onSelect(scheme)
                        expanded = false
                    },
                )
            }
        }
    }
}

@Preview
@Composable
private fun AppearanceScreenPreview() {
    CirrusTheme {
        AppearanceScreen(
            state = AppearanceUiState(dynamicColorSupported = true),
            onBack = {},
            onThemeMode = {},
            onPalette = {},
            onAccentScheme = {},
            onDynamicColor = {},
            onCardDensity = {},
            contentPadding = PaddingValues(0.dp),
        )
    }
}
