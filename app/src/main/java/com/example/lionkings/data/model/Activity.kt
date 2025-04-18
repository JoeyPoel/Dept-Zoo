package com.example.lionkings.data.model

import com.google.firebase.Timestamp

data class Activity(
    override val title: String,
    override val description: String,
    override val image: String,
    override val animalIds: List<String>? = null,
    val category: ActivityCategory,
    val startTime: Timestamp,
    val durationInMinutes: Int
): Item(title, description, image, animalIds)
