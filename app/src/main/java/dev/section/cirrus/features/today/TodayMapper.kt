package dev.section.cirrus.features.today

import dev.section.cirrus.data.remote.dto.AstroDto
import dev.section.cirrus.data.remote.dto.CurrentDto
import dev.section.cirrus.data.remote.dto.ForecastDayDto
import dev.section.cirrus.data.remote.dto.ForecastDto
import dev.section.cirrus.domain.format.asClockLabel
import dev.section.cirrus.domain.format.asDuration
import dev.section.cirrus.domain.format.asTemp
import dev.section.cirrus.domain.format.isMidnight
import dev.section.cirrus.domain.format.parseClock12h
import dev.section.cirrus.domain.format.toHourLabel
import dev.section.cirrus.domain.format.toWeekday
import dev.section.cirrus.domain.format.toWeekdayShort
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone
import kotlin.math.roundToInt

private const val HOURS_SHOWN = 24
private const val UV_SCALE_MAX = 11f
private const val MINUTES_PER_DAY = 24 * 60

fun ForecastDto.toTodayContent(nowEpochSeconds: Long = location.localtimeEpoch): TodayContent {
    val zone = TimeZone.getTimeZone(location.tzId)
    val localNow = Calendar.getInstance(zone, Locale.US)
        .apply { timeInMillis = nowEpochSeconds * 1000 }
    val todayDate = localNow.toIsoDate()
    val tomorrowDate = (localNow.clone() as Calendar)
        .apply { add(Calendar.DAY_OF_MONTH, 1) }
        .toIsoDate()
    val minutesNow = localNow.get(Calendar.HOUR_OF_DAY) * 60 + localNow.get(Calendar.MINUTE)

    val days = forecast.forecastDay
        .filter { it.date >= todayDate }
        .ifEmpty { forecast.forecastDay.takeLast(1) }
    val today = days.first().day

    val hero = HeroUi(
        temp = current.tempC.asTemp(),
        condition = current.condition.text,
        feels = "${current.feelsLikeC.asTemp()} · ${today.maxTempC.asTemp()} / ${today.minTempC.asTemp()}",
        code = current.condition.code,
        isDay = current.isDay == 1,
    )

    val allHours = days.flatMap { it.hour }
    val currentIndex =
        allHours.indexOfLast { it.timeEpoch <= nowEpochSeconds }.coerceAtLeast(0)
    val hours = allHours.drop(currentIndex).take(HOURS_SHOWN).mapIndexed { index, hour ->
        HourUi(
            epoch = hour.timeEpoch,
            time = hour.time.toHourLabel(),
            temp = hour.tempC.asTemp(),
            rainChance = hour.chanceOfRain,
            code = hour.condition.code,
            isDay = hour.isDay == 1,
            isCurrent = index == 0,
            dayLabel = if (index > 0 && hour.time.isMidnight()) hour.time.toWeekdayShort() else null,
        )
    }

    return TodayContent(
        hero = hero,
        hours = hours,
        days = days.map { day ->
            val label = when (day.date) {
                todayDate -> "Today"
                tomorrowDate -> "Tomorrow"
                else -> day.dateEpoch.toWeekday()
            }
            day.toDayUi(label)
        },
        stats = current.toStatsUi(),
        daylight = days.first().astro.toDaylightUi(minutesNow),
    )
}

private fun Calendar.toIsoDate(): String = String.format(
    Locale.US,
    "%04d-%02d-%02d",
    get(Calendar.YEAR),
    get(Calendar.MONTH) + 1,
    get(Calendar.DAY_OF_MONTH),
)

private fun ForecastDayDto.toDayUi(label: String): DayUi {
    val gusts = hour.maxOf { it.gustKph }.roundToInt()
    return DayUi(
        epoch = dateEpoch,
        label = label,
        condition = day.condition.text,
        code = day.condition.code,
        rainChance = day.dailyChanceOfRain,
        high = day.maxTempC.asTemp(),
        low = day.minTempC.asTemp(),
        details = "Gusts $gusts km/h · UV ${day.uv.roundToInt()} · Humidity ${day.avgHumidity}%",
    )
}

private fun CurrentDto.toStatsUi(): StatsUi = StatsUi(
    windSpeed = "${windKph.roundToInt()} km/h",
    gust = "Gusts ${gustKph.roundToInt()} km/h",
    windDir = windDir,
    uv = uv.roundToInt().toString(),
    uvLevel = uv.toUvLevel(),
    uvFraction = (uv.toFloat() / UV_SCALE_MAX).coerceIn(0f, 1f),
    humidity = "$humidity%",
    dewPoint = dewPointC.asTemp(),
    pressure = "${pressureMb.roundToInt()} hPa",
    visibility = "${visKm.roundToInt()} km",
)

private fun Double.toUvLevel(): String = when (roundToInt()) {
    in 0..2 -> "Low"
    in 3..5 -> "Moderate"
    in 6..7 -> "High"
    in 8..10 -> "Very high"
    else -> "Extreme"
}

private fun AstroDto.toDaylightUi(now: Int): DaylightUi? {
    val rise = sunrise.parseClock12h() ?: return null
    val set = sunset.parseClock12h() ?: return null
    val span = set - rise
    if (span <= 0) return null
    return DaylightUi(
        sunrise = sunrise.asClockLabel(),
        sunset = sunset.asClockLabel(),
        length = span.asDuration(),
        progress = ((now - rise).toFloat() / span).coerceIn(0f, 1f),
        moon = toMoonUi(now),
    )
}

private fun AstroDto.toMoonUi(now: Int): MoonUi? {
    val rise = moonrise.parseClock12h()
    val set = moonset.parseClock12h()
    val progress = if (rise != null && set != null) {
        val span = (set - rise + MINUTES_PER_DAY) % MINUTES_PER_DAY
        val elapsed = (now - rise + MINUTES_PER_DAY) % MINUTES_PER_DAY
        if (span > 0 && elapsed <= span) elapsed.toFloat() / span else null
    } else null
    return MoonUi(
        phase = moonPhase,
        illumination = "$moonIllumination%",
        moonrise = if (rise != null) moonrise.asClockLabel() else "None",
        moonset = if (set != null) moonset.asClockLabel() else "None",
        progress = progress,
    )
}
