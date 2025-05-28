package com.example.lionkings.data.model

import com.google.firebase.firestore.GeoPoint

data class Facility(
    val name: String = "",
    val location: GeoPoint? = null,
    val type: FacilityType? = null,
)
