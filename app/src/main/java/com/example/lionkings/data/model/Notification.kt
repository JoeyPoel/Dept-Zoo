package com.example.lionkings.data.model

import com.google.firebase.Timestamp

data class Notification(
    val id: String,
    val title: String,
    val message: String,
    val timestamp: Timestamp,
    val isRead: Boolean = false,
    val type: NotificationType = NotificationType.GENERAL,
    val activityId: String? = null
)

enum class NotificationType {
    GENERAL,
    ANIMAL_UPDATE,
    ACTIVITY_REMINDER,
    NEWS_ALERT,
    SYSTEM
}