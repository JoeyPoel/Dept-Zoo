package com.example.lionkings.repository

import android.util.Log
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Animal
import com.example.lionkings.data.model.Habitat
import com.example.lionkings.data.model.Zone
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.GeoPoint
import kotlinx.coroutines.tasks.await

class ZoneRepository {
    private val _firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
    private val _zonesDocument = _firestore.collection("Zones")
    /**
     * Retrieves all zones from the Firestore "Zones" collection.
     * Returns a Resource containing a list of Zone objects or an error message.
     * @author
     */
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

    /**
     * Retrieves a single zone from Firestore by matching its name.
     * Returns a Resource containing the Zone object or an error message if not found or on failure.
     * @author Joey van der Poel
     */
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

    /**
     * Retrieves all habitats from the Firestore "Habitats" collection.
     * Returns a Resource containing a list of Zone objects or an error message.
     * @author
     */
    suspend fun getHabitats(): Resource<List<Habitat>> {
        return try {
            val zonesSnapshot = _firestore
                .collection("Zones")
                .get()
                .await()

            val allHabitats = mutableListOf<Habitat>()

            for (zoneDoc in zonesSnapshot.documents) {
                val zoneName = zoneDoc.getString("name") ?: continue
                val zoneColor = zoneDoc.getString("color")
                val zoneTextColor = zoneDoc.getString("textColor")
                val zoneLocation = zoneDoc.getGeoPoint("location")

                val zone = Zone(
                    name = zoneName,
                    color = zoneColor,
                    textColor = zoneTextColor,
                    location = zoneLocation
                )

                // Now access the "Habitats" subcollection of this zone
                val habitatsSnapshot = zoneDoc.reference
                    .collection("Habitats")
                    .get()
                    .await()

                for (habitatDoc in habitatsSnapshot.documents) {
                    val habitatName = habitatDoc.getString("name") ?: continue
                    val habitatLocation = habitatDoc.getGeoPoint("location")

                    // Now get the "animals" subcollection for this habitat
                    val animalsSnapshot = habitatDoc.reference
                        .collection("animals")
                        .get()
                        .await()

                    val animals = animalsSnapshot.documents.mapNotNull { animalDoc ->
                        val animalName = animalDoc.getString("name") ?: return@mapNotNull null
                        val description = animalDoc.getString("description")
                        val imageUrl = animalDoc.getString("imageUrl")

                        Animal(
                            name = animalName,
                            habitat = Habitat(habitatName, zone, habitatLocation), // reference to current habitat
                            description = description,
                            imageUrl = imageUrl
                        )
                    }

                    val habitat = Habitat(
                        name = habitatName,
                        location = habitatLocation,
                        zone = zone,
                        animals = animals
                    )

                    allHabitats.add(habitat)
                }
            }

            if (allHabitats.isEmpty()) {
                Resource.Empty()
            } else {
                Resource.Success(allHabitats)
            }

        } catch (e: Exception) {
            Resource.Error("Failed to fetch habitats: ${e.message}")
        }
    }


}
