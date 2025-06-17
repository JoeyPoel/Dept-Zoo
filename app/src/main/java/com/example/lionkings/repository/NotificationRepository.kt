package com.example.lionkings.repository

import com.example.lionkings.data.model.Notification
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class NotificationRepository {
    private val db = FirebaseFirestore.getInstance()

    suspend fun addNotification(notification: Notification) {
        // add() so Firestore generate a unique document ID
        db.collection("Notifications")
            .add(notification)
            .await()
    }

    suspend fun getAllNotifications(): List<Notification> {
        val snapshot = db.collection("Notifications").get().await()
        return snapshot.toObjects(Notification::class.java)
    }
}