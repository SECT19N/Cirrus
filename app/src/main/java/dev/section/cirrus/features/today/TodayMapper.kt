package dev.section.cirrus.features.today

import dev.section.cirrus.data.remote.dto.ForecastDayDto
import dev.section.cirrus.data.remote.dto.ForecastDto
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import kotlin.math.roundToInt

private const val HOURS_SHOWN = 24

fun ForecastDto.toTodayContent(): TodayContent {
    val days = forecast.forecastDay
    val today = days.first().day

    val hero = HeroUi(
        temp = current.tempC.asTemp(),
        condition = current.condition.text,
        feels = "${current.feelsLikeC.asTemp()} · ${today.maxTempC.asTemp()} / ${today.minTempC.asTemp()}",
        code = current.condition.code,
        isDay = current.isDay == 1,
    )

    val allHours = days.flatMap { it.hour }
    val currentIndex = allHours.indexOfLast { it.timeEpoch <= location.localtimeEpoch }.coerceAtLeast(0)
    val hours = allHours.drop(currentIndex).take(HOURS_SHOWN).mapIndexed { index, hour ->
        HourUi(
            epoch = hour.timeEpoch,
            time = hour.time.toHourLabel(),
            temp = hour.tempC.asTemp(),
            rainChance = hour.chanceOfRain,
            code = hour.condition.code,
            isDay = hour.isDay == 1,
            isCurrent = index == 0,
        )
    }

    return TodayContent(
        hero = hero,
        hours = hours,
        days = days.mapIndexed { index, day -> day.toDayUi(index) },
    )
}

private fun ForecastDayDto.toDayUi(index: Int): DayUi {
    val gusts = hour.maxOf { it.gustKph }.roundToInt()
    return DayUi(
        epoch = dateEpoch,
        label = when (index) {
            0 -> "Today"
            1 -> "Tomorrow"
            else -> dateEpoch.toWeekday()
        },
        condition = day.condition.text,
        code = day.condition.code,
        rainChance = day.dailyChanceOfRain,
        high = day.maxTempC.asTemp(),
        low = day.minTempC.asTemp(),
        details = "Gusts $gusts km/h · UV ${day.uv.roundToInt()} · Humidity ${day.avgHumidity}%",
    )
}

private fun Double.asTemp(): String = "${roundToInt()}°"

private fun String.toHourLabel(): String {
    val hour24 = substringAfter(' ').substringBefore(':').toInt()
    val hour12 = if (hour24 % 12 == 0) 12 else hour24 % 12
    return "$hour12 ${if (hour24 < 12) "AM" else "PM"}"
}

private fun Long.toWeekday(): String =
    SimpleDateFormat("EEEE", Locale.getDefault())
        .apply { timeZone = TimeZone.getTimeZone("UTC") }
        .format(Date(this * 1000))
