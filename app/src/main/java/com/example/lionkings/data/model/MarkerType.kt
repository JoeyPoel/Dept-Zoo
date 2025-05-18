package com.example.lionkings.data.model

/**
 * Enum representing different types of map markers that can be filtered and displayed on the map.
 *
 * @property label A human-readable label in dutch for the marker type.
 *
 * @author Joey van der Poel
 */
enum class MarkerType(val label: String) {
    ANIMALS("Dieren"),
    ZONES("Themagebieden"),
    RESTAURANTS("Restaurants"),
    TOILETS("Toilets"),
    SHOPS("Winkels"),
    PLAYGROUNDS("Speeltuinen")
}