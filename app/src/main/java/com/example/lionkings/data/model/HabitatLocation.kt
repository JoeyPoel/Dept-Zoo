package com.example.lionkings.data.model

import com.google.firebase.firestore.GeoPoint

data class HabitatLocation(
    val location: GeoPoint? = null,
    val name: String? = null
)
