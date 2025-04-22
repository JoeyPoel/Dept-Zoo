package com.example.lionkings.data.api.util

import com.google.firebase.Timestamp
import java.util.Calendar

/**
 * Helper to create a Timestamp for a specific date and time.
 * @param year Jaar, bv. 2025.
 * @param month Maand (1 = januari, 12 = december).
 * @param day Dag van de maand.
 * @param hour Uur (24-uurs formaat).
 * @param minute Minuten.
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