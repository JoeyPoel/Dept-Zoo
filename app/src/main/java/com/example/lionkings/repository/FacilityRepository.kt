package com.example.lionkings.repository

import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Facility
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.QuerySnapshot
import kotlinx.coroutines.tasks.await

class FacilityRepository {
    private val _firestore = FirebaseFirestore.getInstance()
    private val _facilityCollection = _firestore.collection("Facilities")

    /**
     * Retrieves all facilities from the firestore collection "Facilities".
     * @author Rowen Zaal.
     */
    suspend fun getAllFacilities(): Resource<List<Facility>> {
        return try {
            val snapshot: QuerySnapshot = _facilityCollection.get().await()

            val facilities: List<Facility> = snapshot.toObjects(Facility::class.java)

            if (facilities.isEmpty()) return Resource.Empty()

            Resource.Success(facilities)
        } catch(e: Exception) {
            Resource.Error("Failed to load facilities: ${e.message}")
        }
    }

    /**
     * Adds a Facility document to the firestore database.
     * @author Rowen Zaal.
     */
    suspend fun addFacility(facility: Facility): Resource<Unit> {
        return try {
            _facilityCollection.add(facility).await()
            Resource.Success(Unit)
        } catch (e: Exception) {
            Resource.Error("Failed to add news item: ${e.message}")
        }
    }
}