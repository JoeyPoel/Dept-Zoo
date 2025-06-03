package com.example.lionkings.repository

import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.api.util.getStartAndEndOfDay
import com.example.lionkings.data.model.Activity
import com.example.lionkings.data.model.Notification
import com.example.lionkings.repository.NotificationRepository
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.QuerySnapshot
import kotlinx.coroutines.tasks.await
import java.util.Date
import java.util.UUID

class ActivityRepository {
    private val _firestore = FirebaseFirestore.getInstance()
    private val _activityCollection = _firestore.collection("Activities")

    /**
     * Retrieves all activity documents from the firestore collection "Activities".
     * @author Rowen Zaal.
     */
    suspend fun getAllActivityItems(): Resource<List<Activity>> {
        return try {
            val snapshot: QuerySnapshot = _activityCollection
                .orderBy("dateTime")
                .get()
                .await()

            val activities: List<Activity> = snapshot.toObjects(Activity::class.java)

            if (activities.isEmpty()) {
                return Resource.Empty()
            }

            Resource.Success(activities)
        } catch(e: Exception) {
            Resource.Error("Failed to load activities: ${e.message}")
        }
    }

    /**
     * Retrieves all activity documents by a specific date from the firestore collection "Activities".
     * @author Rowen Zaal.
     */
    suspend fun getActivityItemsByDate(date: Date): Resource<List<Activity>> {
        return try {
            val dateRange: Pair<Date, Date> = getStartAndEndOfDay(date)

            val snapshot: QuerySnapshot = _activityCollection
                .whereGreaterThanOrEqualTo("dateTime", dateRange.first)
                .whereLessThan("dateTime", dateRange.second)
                .orderBy("dateTime")
                .get()
                .await()

            val activities: List<Activity> = snapshot.toObjects(Activity::class.java)

            if (activities.isEmpty()) {
                return Resource.Empty()
            }

            Resource.Success(activities)
        } catch(e: Exception) {
            Resource.Error("Failed to load activities by date: ${e.message}")
        }
    }

    /**
     * Adds an activity document to the firestore database.
     * @author Rowen Zaal.
     */
    suspend fun addActivityItem(activity: Activity): Resource<Unit> {
        return try {
            _activityCollection.add(activity).await()
            val notificationRepository = NotificationRepository()
            val notification = Notification(
                id = UUID.randomUUID().toString(),
                title = "Nieuwe activiteit toegevoegd",
                message = "De activiteit \"${activity.title}\" is zojuist toegevoegd.",
                timestamp = Timestamp.now(),
                isRead = false,
                activityId = null
            )
            notificationRepository.addNotification(notification)
            Resource.Success(Unit)
        } catch(e: Exception) {
            Resource.Error("Failed to add activity item: ${e.message}")
        }
    }
}