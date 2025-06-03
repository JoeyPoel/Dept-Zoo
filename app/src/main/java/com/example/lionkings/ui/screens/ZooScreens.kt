package com.example.lionkings.ui.screens

import androidx.compose.ui.graphics.Color
import com.example.lionkings.R

enum class ZooScreens(val route: String, val labelResId: Int, val iconBaseName: String) {
    Map("map", R.string.nav_map, "map"),
    Overview("overview", R.string.nav_overview, "dots"),
    TestZoneScreen("testzonescreen", R.string.nav_home, "home"),
    TestNewsScreen("testnewsscreen", 1, "news"),
    TestInformationScreen("testInformationScreen", 1, "info"),
    TestAnimalScreen("testAnimalScreen", 1, "testAnimalScreen"),
    AnimalRecogntionScreen("AnimalRecognitionScreen", 1, "AnimalRecognition"),
    ActivityScreen("activityscreen", R.string.nav_activities, "agenda"),
    ActivityDetailScreen("activitydetailscreen", R.string.nav_activities, "agenda"),
    NewsListScreen("newsListScreen",1,"nieuwsList"),
    NewsDetailScreen("newsDetailScreen", 1, "nieuwsDetails"),
    AnimalDetailScreen("animalDetail/{animalName}",1,"AnimalDetail"),
    BlogDetailScreen("blogDetailScreen/{blogId}", 1, "blogDetail"),
    HomeScreen("homescreen", R.string.nav_home,"home"),
    ChatbotScreen("chatBotScreen", 1, "chatbot"),
    NotificationScreen("notificationScreen", 1,"Notification"),
    InformationScreen("InformationScreen", R.string.nav_information, "dots");

    fun iconName(selected: Boolean) = if (selected) "${iconBaseName}_active" else "${iconBaseName}_normal"
    fun backgroundColor(selected: Boolean) = if (selected) Color.Black else Color.White
    fun contentColor(selected: Boolean) = if (selected) Color.White else Color.Black
}