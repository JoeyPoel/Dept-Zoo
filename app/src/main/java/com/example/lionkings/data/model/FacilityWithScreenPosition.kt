package com.example.lionkings.data.model

import com.mapbox.maps.ScreenCoordinate

data class FacilityWithScreenPosition(
    val facility: Facility,
    val screenPosition: ScreenCoordinate
)
