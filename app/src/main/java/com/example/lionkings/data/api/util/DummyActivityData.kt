package com.example.lionkings.data.api.util

import com.example.lionkings.data.model.Activity
import com.example.lionkings.data.model.ActivityCategory
import com.example.lionkings.repository.ActivityRepository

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
                category = ActivityCategory.VOEREN,
                dateTime = createTimestamp(2025, 4, 23, 12, 0),
                durationInMinutes = 60
            ),
            Activity(
                title = "Bonobo apenshow",
                description = "Kom kijken hoe de bonobo's samen gaan klimmmen en klauteren.",
                image = "bonobo.jpg",
                animalIds = listOf(bonoboId),
                category = ActivityCategory.SHOW,
                dateTime = createTimestamp(2025, 4, 23, 10, 30),
                durationInMinutes = 30
            ),
            Activity(
                title = "Workshop dierverzorging",
                description = "Leer hoe onze verzorgers met de dieren omgaan.",
                image = "workshop_zorg.jpg",
                animalIds = emptyList(),
                category = ActivityCategory.WORKSHOP,
                dateTime = createTimestamp(2025, 4, 23, 10, 0),
                durationInMinutes = 150
            ),
            Activity(
                title = "Wedstrijdje rolstoelrollen, winnaar krijgt gratis hamburger.",
                description = "De rolstoelen kunnen nu overal in ons park komen!",
                image = "rolstoel_toegankelijkheid.jpg",
                animalIds = emptyList(),
                category = ActivityCategory.TOEGANKELIJKHEID,
                dateTime = createTimestamp(2025, 4, 23, 10, 0),
                durationInMinutes = 150
            ),
            Activity(
                title = "Voedertijd leeuwen",
                description = "Kom kijken hoe de leeuwen worden gevoerd.",
                image = "lion_feeding.jpg",
                animalIds = listOf(lionId),
                category = ActivityCategory.VOEREN,
                dateTime = createTimestamp(2025, 4, 24, 12, 0),
                durationInMinutes = 60
            ),
            Activity(
                title = "Bonobo apenshow",
                description = "Kom kijken hoe de bonobo's samen gaan klimmmen en klauteren.",
                image = "bonobo.jpg",
                animalIds = listOf(bonoboId),
                category = ActivityCategory.SHOW,
                dateTime = createTimestamp(2025, 4, 24, 10, 30),
                durationInMinutes = 30
            ),
            Activity(
                title = "Workshop dierverzorging",
                description = "Leer hoe onze verzorgers met de dieren omgaan.",
                image = "workshop_zorg.jpg",
                animalIds = emptyList(),
                category = ActivityCategory.WORKSHOP,
                dateTime = createTimestamp(2025, 4, 24, 10, 0),
                durationInMinutes = 150
            ),
            Activity(
                title = "Wedstrijdje rolstoelrollen, winnaar krijgt gratis hamburger.",
                description = "De rolstoelen kunnen nu overal in ons park komen!",
                image = "rolstoel_toegankelijkheid.jpg",
                animalIds = emptyList(),
                category = ActivityCategory.TOEGANKELIJKHEID,
                dateTime = createTimestamp(2025, 4, 24, 10, 0),
                durationInMinutes = 150
            )
        )

        activities.forEach { activity ->
            activityRepository.addActivityItem(activity)
        }
    }
}