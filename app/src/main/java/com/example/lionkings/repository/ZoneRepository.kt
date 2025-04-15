package com.example.lionkings.repository

import com.example.lionkings.data.model.Zone
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class ZoneRepository {
    private val _firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
    private val _zonesDocument = _firestore.collection("Zones")

    suspend fun getAllZones(): List<Zone>? {
        return try {
            // Get all documents from the "Zones" collection
            val querySnapshot = _zonesDocument.get().await()

            // Map the query results to a list of Zone objects (name and color)
            querySnapshot.documents.mapNotNull { document ->
                val zoneName = document.getString("name")
                val zoneColor = document.getString("color")

                // If both fields are present, return a Zone object, else null
                if (zoneName != null && zoneColor != null) {
                    Zone(zoneName, zoneColor)
                } else {
                    null
                }
            }
        } catch (e: Exception) {
            throw Exception("Error retrieving zones: ${e.message}")
        }
    }

    // Use this function to view zones information
    // This will get the zones information by matching his name to id
    suspend fun getZoneByName(zoneName: String): Zone? {
        return try {
            // Query the collection to find the zone by its name
            val querySnapshot = _zonesDocument.whereEqualTo("name", zoneName).get().await()

            // Check if a zone was found
            if (querySnapshot.documents.isNotEmpty()) {
                val document = querySnapshot.documents.first()

                val name = document.getString("name")
                val color = document.getString("color")

                // If both fields are present, return a Zone object, else null
                if (name != null && color != null) {
                    Zone(name, color)
                } else {
                    null
                }
            } else {
                null // No zone with the given name was found
            }
        } catch (e: Exception) {
            throw Exception("Error retrieving zone by name: ${e.message}")
        }
    }
}
