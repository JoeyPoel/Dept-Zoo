package com.example.lionkings.data.model

data class Animal(
    val name: String,
    val habitat: Habitat,
    val description: String,
    val imageUrl: String,
    val weight: Weight,
    val age: Range,
    val dailyRestHours: Range
)
