package com.example.lionkings.data.model

import com.google.firebase.firestore.GeoPoint

data class Habitat(
    val name: String,
    var zone: Zone,
    val location: GeoPoint? = null,
    var animals: List<Animal> = listOf()
)