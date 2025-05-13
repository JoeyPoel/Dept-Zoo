package com.example.lionkings.repository

import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Zone
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.GeoPoint
import kotlinx.coroutines.tasks.await

class ZoneRepository {
    private val _firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
    private val _zonesDocument = _firestore.collection("Zones")

    suspend fun getAllZones(): Resource<List<Zone>> {
        return try {
            // Get all documents from the "Zones" collection
            val querySnapshot = _zonesDocument.get().await()

            if (querySnapshot.isEmpty) {
                return Resource.Empty()
            }

            // Map the query results to a list of Zone objects (name and color)
            val zoneList: List<Zone> = querySnapshot.documents.mapNotNull { document ->
                val data = document.data
                if (data != null) {
                    val zoneName = data["name"] as String
                    val zoneLocation = data["location"] as GeoPoint
                    val zoneColor = document.getString("color")
                    val zoneTextColor = document.getString("textColor")

                    Zone(name = zoneName, color = zoneColor, location = GeoPoint(zoneLocation.latitude, zoneLocation.longitude), textColor = zoneTextColor)
                } else null
            }
            Resource.Success(zoneList)
        } catch (e: Exception) {
            Resource.Error("Error retrieving zones: ${e.message}")
        }
    }

    // Use this function to view zones information
    // This will get the zones information by matching his name to id
    suspend fun getZoneByName(zoneName: String): Resource<Zone> {
        return try {
            // Query the collection to find the zone by its name
            val querySnapshot = _zonesDocument.whereEqualTo("name", zoneName).get().await()

            if (querySnapshot.isEmpty) {
                return Resource.Empty()
            }

            val document = querySnapshot.documents.first()
            val data = document.data
            if (data != null) {
                val name = data["name"] as String
                val color = data["color"] as String
                val zoneLocation = data["location"] as GeoPoint
                val zoneTextColor = data["textColor"] as String

                Resource.Success(Zone(name = name, color = color, location = zoneLocation))
            } else Resource.Empty() // No zone with the given name was found
        } catch (e: Exception) {
            Resource.Error("Error retrieving zone by name: ${e.message}")
        }
    }
}
