package com.example.lionkings.data.model

import com.google.firebase.Timestamp

data class Activity(
    val id: String = "",
    override val title: String = "",
    override val description: String = "",
    override val image: String = "",
    override val animalIds: List<String>? = null,
    val category: ActivityCategory = ActivityCategory.ALGEMEEN,
    val dateTime: Timestamp = Timestamp.now(),
    val durationInMinutes: Int = 0,
    val notificationsEnabled: Boolean = false
) : Item(title, description, image, animalIds)
