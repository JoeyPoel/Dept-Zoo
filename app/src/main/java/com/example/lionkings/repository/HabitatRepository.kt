package com.example.lionkings.repository

import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Animal
import com.example.lionkings.data.model.Habitat
import com.example.lionkings.data.model.Zone
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class HabitatRepository {
    private val _firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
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
                val zoneLocation = zoneDoc.getGeoPoint("location")

                val zone = Zone(
                    name = zoneName,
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
                        .collection("Animals")
                        .get()
                        .await()

                    val animals = animalsSnapshot.documents.mapNotNull { animalDoc ->
                        val animalName = animalDoc.getString("name") ?: return@mapNotNull null
                        val imageUrl = animalDoc.getString("imageUrl") ?: return@mapNotNull null

                        Animal(
                            name = animalName,
                            imageUrl = imageUrl,
                            habitat = Habitat(habitatName, zone, habitatLocation), // reference to current habitat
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