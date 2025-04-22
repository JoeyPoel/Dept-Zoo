package com.example.lionkings.data.api.util

import com.google.firebase.Timestamp
import java.util.Calendar
import java.util.Date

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