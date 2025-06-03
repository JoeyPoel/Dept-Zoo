package com.example.lionkings.repository;

import androidx.annotation.NonNull;

import com.example.lionkings.data.model.Notification;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;

public class NotificationRepository {

    private final FirebaseFirestore db = FirebaseFirestore.getInstance();

    public Task<Void> addNotification(@NonNull Notification notification) {
        return db.collection("Notifications")
                .document(notification.getId())
                .set(notification);
    }
}
