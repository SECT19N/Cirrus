package dev.section.cirrus.domain.format

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import kotlin.math.roundToInt

fun Double.asTemp(): String = "${roundToInt()}°"

fun String.toHourLabel(): String {
    val hour24 = substringAfter(' ').substringBefore(':').toInt()
    val hour12 = if (hour24 % 12 == 0) 12 else hour24 % 12
    return "$hour12 ${if (hour24 < 12) "AM" else "PM"}"
}

fun String.isMidnight(): Boolean = substringAfter(' ').substringBefore(':').toInt() == 0

fun Long.toWeekday(): String = formatUtc("EEEE", this * 1000)

fun String.toWeekdayShort(): String {
    val epoch = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        .apply { timeZone = TimeZone.getTimeZone("UTC") }
        .parse(substringBefore(' '))?.time ?: return ""
    return formatUtc("EEE", epoch)
}

fun String.parseClock12h(): Int? {
    val match = Regex("""(\d{1,2}):(\d{2})\s*([AP]M)""", RegexOption.IGNORE_CASE)
        .matchEntire(trim()) ?: return null
    val (h, m, marker) = match.destructured
    val hour = h.toInt() % 12 + if (marker.equals("PM", ignoreCase = true)) 12 else 0
    return hour * 60 + m.toInt()
}

fun String.parseClock24h(): Int? {
    val parts = split(':')
    val h = parts.getOrNull(0)?.toIntOrNull() ?: return null
    val m = parts.getOrNull(1)?.toIntOrNull() ?: return null
    return h * 60 + m
}

fun Int.asDuration(): String = "${this / 60}h ${this % 60}m"

fun String.asClockLabel(): String = trimStart('0')

private fun formatUtc(pattern: String, millis: Long): String =
    SimpleDateFormat(pattern, Locale.getDefault())
        .apply { timeZone = TimeZone.getTimeZone("UTC") }
        .format(Date(millis))
