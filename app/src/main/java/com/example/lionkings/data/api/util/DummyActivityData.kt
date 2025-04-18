package com.example.lionkings.data.api.util

import com.example.lionkings.data.model.Activity
import com.example.lionkings.data.model.ActivityCategory
import com.example.lionkings.repository.ActivityRepository
import com.google.firebase.Timestamp
import java.util.Calendar

class DummyActivityData {
    /**
     * This function creates a list of dummy activities and stores it into the firestore database.
     * @author Rowen Zaal.
     */
    suspend fun seed(activityRepository: ActivityRepository) {
        val lionId = "Lion"
        val bonoboId = "Bonobo"

        val activities: List<Activity> = listOf(
            Activity(
                title = "Voedertijd leeuwen",
                description = "Kom kijken hoe de leeuwen worden gevoerd.",
                image = "lion_feeding.jpg",
                animalIds = listOf(lionId),
                category = ActivityCategory.FEEDING,
                dateTime = createTimestamp(2025, 5, 15, 12, 0),
                durationInMinutes = 60
            ),
            Activity(
                title = "Bonobo apenshow",
                description = "Kom kijken hoe de bonobo's samen gaan klimmmen en klauteren.",
                image = "bonobo.jpg",
                animalIds = listOf(bonoboId),
                category = ActivityCategory.SHOW,
                dateTime = createTimestamp(2025, 4, 21, 10, 30),
                durationInMinutes = 30
            ),
            Activity(
                title = "Workshop dierverzorging",
                description = "Leer hoe onze verzorgers met de dieren omgaan.",
                image = "workshop_zorg.jpg",
                animalIds = emptyList(),
                category = ActivityCategory.WORKSHOP,
                dateTime = createTimestamp(2026, 3, 3, 10, 0),
                durationInMinutes = 120
            )
        )

        activities.forEach { activity ->
            activityRepository.addActivityItem(activity)
        }
    }
}

/**
 * Helper to create a Timestamp for a specific date and time.
 * @param year Jaar, bv. 2025.
 * @param month Maand (1 = januari, 12 = december).
 * @param day Dag van de maand.
 * @param hour Uur (24-uurs formaat).
 * @param minute Minuten.
 */
private fun createTimestamp(year: Int, month: Int, day: Int, hour: Int, minute: Int): Timestamp {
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