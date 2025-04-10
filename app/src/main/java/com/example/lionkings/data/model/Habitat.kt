package com.example.lionkings.data.model

data class Habitat(
    val name: String,
    var zone: Zone,
    var animals: List<Animal> = listOf()
)