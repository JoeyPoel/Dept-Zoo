package com.example.lionkings.data.model

data class Zone(
    val name: String,
    val color: String? = null,
    var habitats: List<Habitat> = listOf()
)