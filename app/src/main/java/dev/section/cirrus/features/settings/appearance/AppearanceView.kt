package dev.section.cirrus.features.settings.appearance

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.ToggleButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.materialkolor.PaletteStyle
import com.materialkolor.dynamicColorScheme
import dev.section.cirrus.domain.model.AccentScheme
import dev.section.cirrus.domain.model.CardDensity
import dev.section.cirrus.domain.model.ColorPalette
import dev.section.cirrus.domain.model.ThemeMode
import dev.section.cirrus.ui.CirrusCard
import dev.section.cirrus.ui.icons.arrowBack
import dev.section.cirrus.ui.icons.check
import dev.section.cirrus.ui.theme.CirrusTheme
import dev.section.cirrus.ui.theme.seed
import dev.section.cirrus.ui.theme.style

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
        onAmoled = viewModel::setAmoled,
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
    onAmoled: (Boolean) -> Unit,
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

        val toggles = listOf(
            ToggleItem(
                title = "AMOLED dark",
                supporting = null,
                checked = settings.amoled,
                enabled = settings.themeMode != ThemeMode.Light,
                onChange = onAmoled,
            ),
            ToggleItem(
                title = "Dynamic color",
                supporting = if (state.dynamicColorSupported) null else "Android 12+",
                checked = settings.dynamicColor && state.dynamicColorSupported,
                enabled = state.dynamicColorSupported,
                onChange = onDynamicColor,
            ),
        )
        ToggleGroup(toggles)

        SectionCard(
            title = "Color palette",
            trailing = settings.palette.label,
            modifier = Modifier.alpha(if (seededEnabled) 1f else 0.4f),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                ColorPalette.entries.forEach { palette ->
                    PaletteSwatch(
                        palette = palette,
                        style = settings.accentScheme.style,
                        selected = palette == settings.palette,
                        enabled = seededEnabled,
                        onClick = { onPalette(palette) },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }

        SectionCard(
            title = "Accent scheme",
            modifier = Modifier.alpha(if (seededEnabled) 1f else 0.4f),
        ) {
            AccentSchemePicker(
                selected = settings.accentScheme,
                enabled = seededEnabled,
                onSelect = onAccentScheme,
            )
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

private data class ToggleItem(
    val title: String,
    val supporting: String?,
    val checked: Boolean,
    val enabled: Boolean,
    val onChange: (Boolean) -> Unit,
)

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun ToggleGroup(items: List<ToggleItem>) {
    Column(verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap)) {
        items.forEachIndexed { index, item ->
            SegmentedListItem(
                checked = item.checked,
                onCheckedChange = item.onChange,
                enabled = item.enabled,
                shapes = ListItemDefaults.segmentedShapes(index = index, count = items.size),
                colors = ListItemDefaults.segmentedColors(),
                verticalAlignment = Alignment.CenterVertically,
                supportingContent = item.supporting?.let { { Text(it) } },
                trailingContent = {
                    Switch(
                        checked = item.checked,
                        onCheckedChange = null,
                        enabled = item.enabled,
                    )
                },
            ) {
                Text(item.title, style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

@Composable
private fun PaletteSwatch(
    palette: ColorPalette,
    style: PaletteStyle,
    selected: Boolean,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    val scheme = remember(palette, style, isDark) {
        dynamicColorScheme(seedColor = palette.seed, isDark = isDark, style = style)
    }
    val corner by animateDpAsState(if (selected) 28.dp else 14.dp, label = "swatchCorner")
    val shape = RoundedCornerShape(corner)

    Box(
        modifier = modifier
            .aspectRatio(1f)
            .clip(shape)
            .then(
                if (selected) Modifier.border(3.dp, MaterialTheme.colorScheme.onSurface, shape)
                else Modifier
            )
            .clickable(enabled = enabled, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(Modifier.fillMaxSize()) {
            drawRect(scheme.primary, size = Size(size.width / 2f, size.height))
            drawRect(
                scheme.tertiaryContainer,
                topLeft = Offset(size.width / 2f, 0f),
                size = Size(size.width / 2f, size.height / 2f),
            )
            drawRect(
                scheme.secondaryContainer,
                topLeft = Offset(size.width / 2f, size.height / 2f),
                size = Size(size.width / 2f, size.height / 2f),
            )
        }
        if (selected) {
            Box(
                modifier = Modifier
                    .size(22.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surface),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    check,
                    contentDescription = palette.label,
                    modifier = Modifier.size(16.dp),
                    tint = MaterialTheme.colorScheme.onSurface,
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AccentSchemePicker(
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
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent,
            ),
            modifier = Modifier
                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                .fillMaxWidth(),
        )
        DropdownMenu(
            expanded = expanded && enabled,
            onDismissRequest = { expanded = false },
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.exposedDropdownSize(),
        ) {
            AccentScheme.entries.forEach { scheme ->
                DropdownMenuItem(
                    text = { Text(scheme.label) },
                    trailingIcon = {
                        if (scheme == selected) Icon(check, contentDescription = null, modifier = Modifier.size(18.dp))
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
            onAmoled = {},
            onPalette = {},
            onAccentScheme = {},
            onDynamicColor = {},
            onCardDensity = {},
            contentPadding = PaddingValues(0.dp),
        )
    }
}
