package com.example.lionkings.repository

import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Activity
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.QuerySnapshot
import kotlinx.coroutines.tasks.await

class ActivityRepository {
    private val _firestore = FirebaseFirestore.getInstance()
    private val _activityCollection = _firestore.collection("Activities")

    /**
     * Retrieves all activity documents from the firestore collection "Activities".
     * @author Rowen Zaal.
     */
    suspend fun getAllActivityItems(): Resource<List<Activity>> {
        return try {
            val snapshot: QuerySnapshot = _activityCollection.orderBy("dateTime", Query.Direction.DESCENDING).get().await()

            if (snapshot.isEmpty) {
                return Resource.Empty()
            }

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
     * Adds an activity document to the firestore database.
     * @author Rowen Zaal.
     */
    suspend fun addActivityItem(activity: Activity): Resource<Unit> {
        return try {
            _activityCollection.add(activity).await()
            Resource.Success(Unit)
        } catch(e: Exception) {
            Resource.Error("Failed to add activity item: ${e.message}")
        }
    }
}