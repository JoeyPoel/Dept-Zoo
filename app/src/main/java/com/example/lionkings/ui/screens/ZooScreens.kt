package com.example.lionkings.ui.screens

import androidx.compose.ui.graphics.Color

enum class ZooScreens(val route: String, val label: String, val iconBaseName: String) {
    Map("map", "Kaart", "map"),
    Overview("overview", "Overige", "dots"),
    TestAnimalScreen("testanimalscreen", "Activiteiten", "agenda"),
    TestZoneScreen("testzonescreen", "Home", "home");

    fun iconName(selected: Boolean) = if (selected) "${iconBaseName}_active" else "${iconBaseName}_normal"
    fun backgroundColor(selected: Boolean) = if (selected) Color.Black else Color.White
    fun contentColor(selected: Boolean) = if (selected) Color.White else Color.Black
}