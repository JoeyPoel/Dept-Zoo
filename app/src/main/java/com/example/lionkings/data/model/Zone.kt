package com.example.lionkings.data.model

import com.google.firebase.firestore.GeoPoint

data class Zone(
    val name: String,
    val color: String? = null,
    var habitats: List<Habitat> = listOf(),
    val location: GeoPoint? = null,
    val textColor: String? = null
)