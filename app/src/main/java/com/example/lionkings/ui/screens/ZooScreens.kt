package com.example.lionkings.ui.screens

import androidx.compose.ui.graphics.Color
import com.example.lionkings.R

enum class ZooScreens(val route: String, val labelResId: Int, val iconBaseName: String) {
    Map("map", R.string.nav_map, "map"),
    Overview("overview", R.string.nav_overview, "dots"),
    TestAnimalScreen("testanimalscreen", 1, "animals"),
    TestZoneScreen("testzonescreen", R.string.nav_home, "home"),
    TestNewsScreen("testnewsscreen", 1, "news"),
    TestInformationScreen("testInformationScreen", 1, "info"),
    ActivityScreen("activityscreen", R.string.nav_activities, "agenda"),
    ActivityDetailScreen("activitydetailscreen", R.string.nav_activities, "agenda");

    fun iconName(selected: Boolean) = if (selected) "${iconBaseName}_active" else "${iconBaseName}_normal"
    fun backgroundColor(selected: Boolean) = if (selected) Color.Black else Color.White
    fun contentColor(selected: Boolean) = if (selected) Color.White else Color.Black
enum class ZooScreens(val route: String) {
    Map("map"),
    Overview("overview"),
    NewsListScreen("newslistscreen"),
    TestAnimalScreen("testanimalscreen"),
    TestZoneScreen("testzonescreen"),
    TestNewsScreen("testnewsscreen"),
    TestInformationScreen("testInformationScreen"),
    NewsDetailScreen("newsdetailscreen")
}