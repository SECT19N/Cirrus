package dev.section.cirrus.features.today

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.section.cirrus.ui.WeatherIcon
import dev.section.cirrus.ui.theme.CirrusTheme

@Composable
fun TodayView(
    contentPadding: PaddingValues,
    viewModel: TodayViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    TodayScreen(state = state, onRetry = viewModel::refresh, contentPadding = contentPadding)
}

@Composable
fun TodayScreen(
    state: TodayUiState,
    onRetry: () -> Unit,
    contentPadding: PaddingValues,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding),
    ) {
        when (state) {
            TodayUiState.Loading -> CircularProgressIndicator(Modifier.align(Alignment.Center))

            is TodayUiState.Error -> Column(
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Text(state.message, style = MaterialTheme.typography.bodyLarge, textAlign = TextAlign.Center)
                Button(onClick = onRetry) { Text("Retry") }
            }

            is TodayUiState.Success -> Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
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
                HourlyCard(state.content.hours)
                ForecastSection(state.content.days)
            }
        }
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
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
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

data class HourUi(
    val epoch: Long,
    val time: String,
    val temp: String,
    val rainChance: Int,
    val code: Int,
    val isDay: Boolean,
    val isCurrent: Boolean = false,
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

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(MaterialTheme.colorScheme.surfaceContainer),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text("Hourly", style = MaterialTheme.typography.titleMedium)

            LazyRow(
                state = listState,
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
                                text = if (hour.isCurrent) "Now" else hour.time,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = if (hour.isCurrent) FontWeight.Bold else FontWeight.Normal,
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
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(MaterialTheme.colorScheme.primaryContainer),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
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
        DayUi(1, "Today", "Coastal mist", 1030, 45, "18°", "11°", "Gusts 44 km/h · UV 3 · Humidity 78%"),
        DayUi(2, "Tomorrow", "Partly cloudy", 1003, 15, "19°", "10°", "Gusts 20 km/h · UV 4 · Humidity 70%"),
        DayUi(3, "Tuesday", "Clear", 1000, 5, "21°", "11°", "Gusts 15 km/h · UV 5 · Humidity 60%"),
    )
    CirrusTheme {
        TodayScreen(
            state = TodayUiState.Success(
                TodayContent(HeroUi("16°", "Coastal mist", "14° · 18° / 11°", 1030, true), hours, days)
            ),
            onRetry = {},
            contentPadding = PaddingValues(0.dp),
        )
    }
}
