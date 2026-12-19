package dev.section.cirrus.features.today

import android.text.format.DateUtils
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import dev.section.cirrus.ui.CirrusCard
import dev.section.cirrus.ui.WeatherIcon
import dev.section.cirrus.ui.cardPadding
import dev.section.cirrus.ui.icons.air
import dev.section.cirrus.ui.icons.cirrusWeatherIcon
import dev.section.cirrus.ui.sectionGap
import dev.section.cirrus.ui.theme.CirrusTheme
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow

@Composable
fun TodayView(
    contentPadding: PaddingValues,
    viewModel: TodayViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val isRefreshing by viewModel.isRefreshing.collectAsStateWithLifecycle()
    val lifecycleOwner = LocalLifecycleOwner.current
    LaunchedEffect(viewModel, lifecycleOwner) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.observeSystem()
        }
    }
    TodayScreen(
        state = state,
        isRefreshing = isRefreshing,
        onRetry = { viewModel.refresh() },
        onRefresh = { viewModel.refresh(userInitiated = true) },
        errors = viewModel.errors,
        contentPadding = contentPadding,
    )
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun TodayScreen(
    state: TodayUiState,
    onRetry: () -> Unit,
    onRefresh: () -> Unit = onRetry,
    errors: Flow<String> = emptyFlow(),
    isRefreshing: Boolean = false,
    contentPadding: PaddingValues,
) {
    Box(modifier = Modifier.fillMaxSize()) {
        val pullState = rememberPullToRefreshState()
        val snackbarHost = remember { SnackbarHostState() }
        LaunchedEffect(errors) {
            errors.collect { message ->
                snackbarHost.currentSnackbarData?.dismiss()
                snackbarHost.showSnackbar(message)
            }
        }
        when (state) {
            TodayUiState.Loading -> LoadingIndicator(
                Modifier
                    .align(Alignment.Center)
                    .padding(contentPadding)
            )

            is TodayUiState.Error -> Column(
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(contentPadding)
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Text(
                    state.message,
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center
                )
                Button(onClick = onRetry) { Text("Retry") }
            }

            is TodayUiState.Success -> PullToRefreshBox(
                isRefreshing = isRefreshing,
                onRefresh = onRefresh,
                modifier = Modifier.fillMaxSize(),
                indicator = {
                    PullToRefreshDefaults.LoadingIndicator(
                        state = pullState,
                        isRefreshing = isRefreshing,
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .padding(top = contentPadding.calculateTopPadding()),
                    )
                },
                state = pullState,
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(contentPadding)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(sectionGap()),
                ) {
                    val hero = state.content.hero
                    TodayCard(
                        temp = hero.temp,
                        state = hero.condition,
                        feels = hero.feels,
                        code = hero.code,
                        isDay = hero.isDay,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    state.content.updatedAt?.let { UpdatedLabel(it, state.content.now) }
                    HourlyCard(state.content.hours)
                    ForecastSection(state.content.days)
                    StatsSection(state.content.stats)
                    state.content.daylight?.let { DaylightCard(it) }
                }
            }
        }
        SnackbarHost(
            hostState = snackbarHost,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(contentPadding)
                .padding(16.dp),
        )
    }
}

data class DayUi(
    val epoch: Long,
    val label: String,
    val condition: String,
    val code: Int,
    val rainChance: Int,
    val high: String,
    val low: String,
    val details: String,
)

@Composable
fun UpdatedLabel(updatedAt: Long, now: Long, modifier: Modifier = Modifier) {
    val label = DateUtils.getRelativeTimeSpanString(
        updatedAt,
        now,
        DateUtils.MINUTE_IN_MILLIS,
    )
    Text(
        "Updated $label",
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = modifier.padding(horizontal = 4.dp),
    )
}

@Composable
fun ForecastSection(
    days: List<DayUi>,
    modifier: Modifier = Modifier,
) {
    var expandedEpoch by rememberSaveable { mutableStateOf(days.firstOrNull()?.epoch) }

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            "${days.size}-day",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(horizontal = 4.dp),
        )

        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            days.forEachIndexed { index, day ->
                val expanded = day.epoch == expandedEpoch
                val outer = 20.dp
                val inner = 4.dp
                val shape = RoundedCornerShape(
                    topStart = if (index == 0) outer else inner,
                    topEnd = if (index == 0) outer else inner,
                    bottomStart = if (index == days.lastIndex) outer else inner,
                    bottomEnd = if (index == days.lastIndex) outer else inner,
                )

                Surface(
                    onClick = { expandedEpoch = if (expanded) null else day.epoch },
                    shape = shape,
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    modifier = Modifier
                        .fillMaxWidth()
                        .animateContentSize(),
                ) {
                    Column(Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            WeatherIcon(day.code, isDay = true, modifier = Modifier.size(28.dp))
                            Column(Modifier.weight(1f)) {
                                Text(day.label, style = MaterialTheme.typography.titleMedium)
                                Text(
                                    day.condition,
                                    style = MaterialTheme.typography.bodyMedium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.surfaceContainerHighest,
                            ) {
                                Text(
                                    "${day.rainChance}%",
                                    style = MaterialTheme.typography.labelMedium,
                                    modifier = Modifier.padding(
                                        horizontal = 10.dp,
                                        vertical = 4.dp
                                    ),
                                )
                            }
                            Text(
                                "${day.low} / ${day.high}",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                        if (expanded) {
                            Text(
                                day.details,
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(top = 12.dp),
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StatsSection(stats: StatsUi) {
    StatsGrid(
        tiles = listOf(
            { modifier ->
                StatTile("Wind", air, modifier) {
                    Text(stats.windSpeed, style = MaterialTheme.typography.headlineSmall)
                    Text(
                        "${stats.windDir} · ${stats.gust}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            },
            { modifier ->
                StatTile("UV Index", cirrusWeatherIcon(1000), modifier) {
                    Text(stats.uv, style = MaterialTheme.typography.headlineSmall)
                    Text(stats.uvLevel, style = MaterialTheme.typography.bodySmall)
                    LinearProgressIndicator(
                        progress = { stats.uvFraction },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp)
                            .height(12.dp),
                        strokeCap = StrokeCap.Round,
                        gapSize = 2.dp,
                    )
                }
            },
            { modifier ->
                StatTile("Humidity", cirrusWeatherIcon(1063), modifier) {
                    Text(stats.humidity, style = MaterialTheme.typography.headlineSmall)
                    Text(
                        "Dew point ${stats.dewPoint}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            },
            { modifier ->
                StatTile("Pressure", cirrusWeatherIcon(1009), modifier) {
                    Text(stats.pressure, style = MaterialTheme.typography.headlineSmall)
                    Text(
                        "Visibility ${stats.visibility}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            },
        )
    )
}

@Composable
fun StatsGrid(
    tiles: List<@Composable (Modifier) -> Unit>
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        tiles.chunked(2).forEach { pair ->
            Row(
                modifier = Modifier.height(IntrinsicSize.Min),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                pair.forEach { tile ->
                    tile(
                        Modifier
                            .weight(1f)
                            .fillMaxHeight()
                    )
                }
            }
        }
    }
}

@Composable
fun StatTile(
    title: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    CirrusCard(
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(cardPadding()),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )

                Icon(
                    icon,
                    null,
                    modifier = Modifier.size(20.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Column(content = content)
        }
    }
}

data class HourUi(
    val epoch: Long,
    val time: String,
    val temp: String,
    val rainChance: Int,
    val code: Int,
    val isDay: Boolean,
    val isCurrent: Boolean = false,
    val dayLabel: String? = null,
)

@Composable
fun HourlyCard(
    hours: List<HourUi>,
    modifier: Modifier = Modifier,
) {
    val listState = rememberLazyListState()
    val currentIndex = hours.indexOfFirst { it.isCurrent }

    LaunchedEffect(currentIndex) {
        if (currentIndex >= 0) listState.scrollToItem(currentIndex)
    }

    CirrusCard(
        modifier = modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(cardPadding()),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text("Hourly", style = MaterialTheme.typography.titleMedium)

            LazyRow(
                state = listState,
                modifier = Modifier.edgeFade(listState),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(hours, key = { it.epoch }) { hour ->
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (hour.isCurrent) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = if (hour.isCurrent) MaterialTheme.colorScheme.onPrimary
                            else MaterialTheme.colorScheme.onSecondaryContainer,
                        ),
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text(
                                text = if (hour.isCurrent) "Now" else hour.dayLabel ?: hour.time,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = if (hour.isCurrent || hour.dayLabel != null) FontWeight.Bold else FontWeight.Normal,
                            )
                            WeatherIcon(
                                hour.code,
                                hour.isDay,
                                Modifier.size(32.dp),
                                surface = if (hour.isCurrent) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.surfaceContainer,
                            )
                            Text(hour.temp, style = MaterialTheme.typography.titleMedium)
                            Text("${hour.rainChance}%", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }
        }
    }
}

private fun Modifier.edgeFade(state: LazyListState, width: Dp = 24.dp): Modifier =
    graphicsLayer(compositingStrategy = CompositingStrategy.Offscreen)
        .drawWithContent {
            drawContent()
            val fade = width.toPx()
            if (state.canScrollBackward) {
                drawRect(
                    brush = Brush.horizontalGradient(
                        colors = listOf(Color.Transparent, Color.Black),
                        startX = 0f,
                        endX = fade,
                    ),
                    size = Size(fade, size.height),
                    blendMode = BlendMode.DstIn,
                )
            }
            if (state.canScrollForward) {
                drawRect(
                    brush = Brush.horizontalGradient(
                        colors = listOf(Color.Black, Color.Transparent),
                        startX = size.width - fade,
                        endX = size.width,
                    ),
                    topLeft = Offset(size.width - fade, 0f),
                    size = Size(fade, size.height),
                    blendMode = BlendMode.DstIn,
                )
            }
        }

@Composable
fun DaylightCard(
    daylight: DaylightUi,
    modifier: Modifier = Modifier,
) {
    val track = MaterialTheme.colorScheme.outlineVariant
    val accent = MaterialTheme.colorScheme.primary
    val moonAccent = MaterialTheme.colorScheme.tertiary
    val moon = daylight.moon

    CirrusCard(
        modifier = modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(cardPadding()),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("Daylight", style = MaterialTheme.typography.titleMedium)
                Text(
                    daylight.length,
                    style = MaterialTheme.typography.labelLarge,
                    color = accent,
                )
            }

            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(96.dp)
            ) {
                val inset = 16.dp.toPx()
                val left = Offset(inset, size.height * 0.75f)
                val right = Offset(size.width - inset, left.y)
                val control = Offset(size.width / 2f, left.y - 2f * (size.height * 0.6f))
                val stroke = 3.dp.toPx()

                drawLine(
                    color = track,
                    start = Offset(0f, left.y),
                    end = Offset(size.width, left.y),
                    strokeWidth = 1.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 8f)),
                )

                if (moon != null) {
                    val moonControl = Offset(control.x, left.y - 2f * (size.height * 0.35f))
                    val moonArc = Path().apply {
                        moveTo(left.x, left.y)
                        quadraticTo(moonControl.x, moonControl.y, right.x, right.y)
                    }
                    drawPath(
                        moonArc,
                        track,
                        style = Stroke(
                            2.dp.toPx(),
                            cap = StrokeCap.Round,
                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(2f, 10f)),
                        ),
                    )
                    moon.progress?.let { m ->
                        val point = Offset(
                            (1 - m) * (1 - m) * left.x + 2 * (1 - m) * m * moonControl.x + m * m * right.x,
                            (1 - m) * (1 - m) * left.y + 2 * (1 - m) * m * moonControl.y + m * m * right.y,
                        )
                        drawCircle(moonAccent, radius = 5.dp.toPx(), center = point)
                    }
                }

                val full = Path().apply {
                    moveTo(left.x, left.y)
                    quadraticTo(control.x, control.y, right.x, right.y)
                }
                drawPath(full, track, style = Stroke(stroke, cap = StrokeCap.Round))

                val t = daylight.progress
                val mid = Offset(
                    left.x + (control.x - left.x) * t,
                    left.y + (control.y - left.y) * t,
                )
                val end = Offset(
                    (1 - t) * (1 - t) * left.x + 2 * (1 - t) * t * control.x + t * t * right.x,
                    (1 - t) * (1 - t) * left.y + 2 * (1 - t) * t * control.y + t * t * right.y,
                )
                val done = Path().apply {
                    moveTo(left.x, left.y)
                    quadraticTo(mid.x, mid.y, end.x, end.y)
                }
                drawPath(done, accent, style = Stroke(stroke, cap = StrokeCap.Round))
                drawCircle(accent, radius = 6.dp.toPx(), center = end)
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Column {
                    Text(
                        "Sunrise",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        daylight.sunrise,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        "Sunset",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        daylight.sunset,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                    )
                }
            }

            if (moon != null) {
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text("Moon", style = MaterialTheme.typography.titleMedium)
                    Text(
                        "${moon.phase} · ${moon.illumination}",
                        style = MaterialTheme.typography.labelLarge,
                        color = moonAccent,
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Column {
                        Text(
                            "Moonrise",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Text(
                            moon.moonrise,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            "Moonset",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Text(
                            moon.moonset,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun DaylightCardPreview() {
    CirrusTheme {
        DaylightCard(
            DaylightUi(
                "7:09 AM", "4:51 PM", "9h 42m", 0.7f,
                MoonUi("Waxing Crescent", "43%", "9:53 AM", "4:52 PM", 0.5f),
            ),
            Modifier.padding(16.dp),
        )
    }
}

@Preview
@Composable
private fun HourlyCardPreview() {
    val sample = listOf(
        HourUi(1, "1 PM", "11°", 29, 1063, true),
        HourUi(2, "2 PM", "11°", 31, 1240, true, isCurrent = true),
        HourUi(3, "3 PM", "11°", 30, 1240, true),
        HourUi(4, "4 PM", "11°", 24, 1063, false),
        HourUi(5, "5 PM", "10°", 25, 1063, false),
        HourUi(6, "6 PM", "10°", 16, 1006, false),
        HourUi(7, "6 PM", "10°", 16, 1006, false),
        HourUi(8, "6 PM", "10°", 16, 1006, false),
    )
    CirrusTheme { HourlyCard(sample, Modifier.padding(16.dp)) }
}

@Composable
fun TodayCard(
    temp: String,
    state: String,
    feels: String,
    code: Int,
    isDay: Boolean,
    modifier: Modifier = Modifier,
) {
    CirrusCard(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.primaryContainer,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(cardPadding()),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    temp,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(state, style = MaterialTheme.typography.titleMedium)
                Text("Feels $feels", style = MaterialTheme.typography.bodySmall)
            }

            WeatherIcon(code, isDay, Modifier.size(54.dp))
        }
    }
}

@Preview
@Composable
private fun TodayCardPreview() {
    CirrusTheme {
        TodayCard(
            temp = "11°",
            state = "Light rain shower",
            feels = "8° · 12° / 9°",
            code = 1240,
            isDay = true,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun TodayScreenPreview() {
    val hours = listOf(
        HourUi(1, "2 PM", "16°", 25, 1030, true, isCurrent = true),
        HourUi(2, "3 PM", "17°", 20, 1003, true),
        HourUi(3, "4 PM", "18°", 15, 1006, false),
        HourUi(4, "5 PM", "17°", 30, 1063, false),
    )
    val days = listOf(
        DayUi(
            1,
            "Today",
            "Coastal mist",
            1030,
            45,
            "18°",
            "11°",
            "Gusts 44 km/h · UV 3 · Humidity 78%"
        ),
        DayUi(
            2,
            "Tomorrow",
            "Partly cloudy",
            1003,
            15,
            "19°",
            "10°",
            "Gusts 20 km/h · UV 4 · Humidity 70%"
        ),
        DayUi(3, "Tuesday", "Clear", 1000, 5, "21°", "11°", "Gusts 15 km/h · UV 5 · Humidity 60%"),
    )
    CirrusTheme {
        TodayScreen(
            state = TodayUiState.Success(
                TodayContent(
                    HeroUi("16°", "Coastal mist", "14° · 18° / 11°", 1030, true),
                    hours,
                    days,
                    StatsUi(
                        "12 km/h",
                        "Gusts 20 km/h",
                        "NW",
                        "4",
                        "Moderate",
                        4f / 11f,
                        "70%",
                        "8°",
                        "1013 hPa",
                        "10 km"
                    ),
                )
            ),
            onRetry = {},
            contentPadding = PaddingValues(0.dp),
        )
    }
}
