package com.example.lionkings.data.model


data class Animal(
    val name: String,
    val habitat: Habitat,
    val description: String? = null,
    val imageUrl: String? = null,
    val weight: Weight? = null,
    val age: Range? = null,
    val dailyRestHours: Range? = null,
)
