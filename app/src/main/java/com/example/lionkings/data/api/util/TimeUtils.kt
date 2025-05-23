package com.example.lionkings.data.api.util

import com.google.firebase.Timestamp
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

/**
 * Helper to create a Timestamp for a specific date and time.
 * @param year of the Timestamp.
 * @param month of the year (1 = january, 12 = december).
 * @param day of the month.
 * @param hour of the day (24-hours format).
 * @param minute of the hour.
 * @return a Timestamp of a specific date and time.
 */
fun createTimestamp(year: Int, month: Int, day: Int, hour: Int, minute: Int): Timestamp {
    val calendar = Calendar.getInstance().apply {
        set(Calendar.YEAR, year)
        set(Calendar.MONTH, month - 1)
        set(Calendar.DAY_OF_MONTH, day)
        set(Calendar.HOUR_OF_DAY, hour)
        set(Calendar.MINUTE, minute)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }
    return Timestamp(calendar.time)
}

/**
 * Helper to create a Date.
 * @param year of the Date.
 * @param month of the year (1 = january, 12 = december).
 * @param day of the month.
 * @return a Date with a set year, month and day.
 */
fun createDate(year: Int, month: Int, day: Int): Date {
    return createTimestamp(year, month, day, 0, 0).toDate()
}

/**
 * Helper to calculate the start time and end time of a specific date.
 * @param date is the day of which the time gets calculated.
 * @return a Pair of the start time and end time of the given date.
 */
fun getStartAndEndOfDay(date: Date): Pair<Date, Date> {
    val calendar = Calendar.getInstance().apply {
        time = date
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }
    val startOfDay = calendar.time

    calendar.add(Calendar.DAY_OF_MONTH, 1)
    calendar.add(Calendar.MILLISECOND, -1)
    val endOfDay = calendar.time

    return Pair(startOfDay, endOfDay)
}

/**
 * Helper to format the time range of a startTime and duration.
 * @param startTime is a Timestamp which needs to be formatted.
 * @param durationInMinutes is used to calculate the end time.
 * @return a formatted time range ('10:00 - 12:00' if durationMinutes is '120').
 */
fun formatTimeRange(startTime: Timestamp, durationInMinutes: Int): String {
    val startDate = startTime.toDate()

    val calendar = Calendar.getInstance().apply {
        time = startDate
    }

    val endCalendar = Calendar.getInstance().apply {
        time = startDate
        add(Calendar.MINUTE, durationInMinutes)
    }

    val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
    val start = timeFormat.format(calendar.time)
    val end = timeFormat.format(endCalendar.time)

    return "$start - $end"
}

/**
 * Helper to format a Date to dd-MM-yyyy format.
 * @param date is the Date to be formatted.
 * @return a String formatted as 'dd-MM-yyyy'.
 */
fun formatDateToDayMonthYear(date: Date): String {
    val formatter = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault())
    return formatter.format(date)
}

/**
 * Helper to format a Date to EEEE d MMMM yyyy format.
 * @param date is the Date to be formatted.
 * @return a String formatted as 'EEEE d MMMM yyyy'.
 */
fun formatDutchDate(date: Date): String {
    val formatter = SimpleDateFormat("EEEE d MMMM yyyy", Locale("nl"))
    return formatter.format(date).replaceFirstChar { it.uppercaseChar() }
}

/**
 * Helper to format a Date for the news items.
 * @param date is the Date to be formatted.
 * Today → "Vandaag om HH:mm"
 * Yesterday → "Gisteren om HH:mm"
 * Other → "HH:mm - d MMMM yyyy"
 * @return a String formatted as 'HH:mm - EEEE d MMMM yyyy'.
 */
fun formatNewsItemDateTime(date: Date): String {
    val now = Calendar.getInstance()
    val cal = Calendar.getInstance().apply { time = date }

    val timeFormat = SimpleDateFormat("HH:mm", Locale("nl"))
    val fullDateFormat = SimpleDateFormat("d MMMM yyyy", Locale("nl"))

    return when {
        isSameDay(now, cal) -> "Vandaag om ${timeFormat.format(date)}"
        isYesterday(now, cal) -> "Gisteren om ${timeFormat.format(date)}"
        else -> "${timeFormat.format(date)} - ${fullDateFormat.format(date)}"
    }
}

/**
 * Helper to format a Date for the news lists.
 * @param date is the Date to be formatted.
 * Today → "Vandaag om HH:mm"
 * Yesterday → "Gisteren om HH:mm"
 * Other → "d MMMM yyyy"
 * @return a String formatted as 'HH:mm - EEEE d MMMM yyyy'.
 */
fun formatNewsListDateTime(date: Date): String {
    val now = Calendar.getInstance()
    val cal = Calendar.getInstance().apply { time = date }

    val timeFormat = SimpleDateFormat("HH:mm", Locale("nl"))
    val fullDateFormat = SimpleDateFormat("d MMMM yyyy", Locale("nl"))

    return when {
        isSameDay(now, cal) -> "Vandaag om ${timeFormat.format(date)}"
        isYesterday(now, cal) -> "Gisteren om ${timeFormat.format(date)}"
        else -> "${fullDateFormat.format(date)}"
    }
}

private fun isSameDay(a: Calendar, b: Calendar): Boolean {
    return a.get(Calendar.YEAR) == b.get(Calendar.YEAR) &&
            a.get(Calendar.DAY_OF_YEAR) == b.get(Calendar.DAY_OF_YEAR)
}

private fun isYesterday(today: Calendar, other: Calendar): Boolean {
    val yesterday = Calendar.getInstance().apply {
        time = today.time
        add(Calendar.DAY_OF_YEAR, -1)
    }
    return isSameDay(yesterday, other)
}