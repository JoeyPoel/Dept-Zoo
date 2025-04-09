package com.example.lionkings.repository

import com.example.lionkings.data.model.Animal
import com.example.lionkings.data.model.Habitat
import com.example.lionkings.data.model.Zone
import com.example.lionkings.data.model.Range
import com.example.lionkings.data.model.Weight
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class AnimalRepository {
    private val _firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
    private val _zonesDocument = _firestore.collection("Zones")

    suspend fun getAllAnimals(): List<Animal> {
        return try {
            val allAnimals = mutableListOf<Animal>()
            val zonesSnapshot = _zonesDocument.get().await()

            for (zoneDocument in zonesSnapshot.documents) {
                val zoneName = zoneDocument.getString("name") ?: continue
                val zoneColor = zoneDocument.getString("color") ?: continue
                val zone = Zone(zoneName, zoneColor)

                val habitatsSnapshot = _zonesDocument.document(zoneName)
                    .collection("Habitats").get().await()

                for (habitatDocument in habitatsSnapshot.documents) {
                    val habitatName = habitatDocument.getString("name") ?: continue
                    val habitat = Habitat(habitatName, zone)

                    val animalsSnapshot = _zonesDocument.document(zoneName)
                        .collection("Habitats").document(habitatName)
                        .collection("Animals").get().await()

                    for (animalDocument in animalsSnapshot.documents) {
                        val animalName = animalDocument.getString("name") ?: continue
                        val description = animalDocument.getString("description") ?: "No description"
                        val imageUrl = animalDocument.getString("imageUrl") ?: ""

                        val animalRef = _zonesDocument.document(zoneName)
                            .collection("Habitats").document(habitatName)
                            .collection("Animals").document(animalName)

                        // Fetch subcollection: Weight
                        val maleWeightDoc = animalRef.collection("Weight").document("Male").get().await()
                        val femaleWeightDoc = animalRef.collection("Weight").document("Female").get().await()
                        val maleWeight = Range(
                            min = maleWeightDoc.getDouble("min") ?: 0.0,
                            max = maleWeightDoc.getDouble("max") ?: 0.0
                        )
                        val femaleWeight = Range(
                            min = femaleWeightDoc.getDouble("min") ?: 0.0,
                            max = femaleWeightDoc.getDouble("max") ?: 0.0
                        )
                        val weight = Weight(maleWeight, femaleWeight)

                        // Fetch subcollection: DailyRestHours
                        val restMinDoc = animalRef.collection("DailyRestHours").document("Min").get().await()
                        val restMaxDoc = animalRef.collection("DailyRestHours").document("Max").get().await()
                        val dailyRest = Range(
                            min = restMinDoc.getDouble("value") ?: 0.0,
                            max = restMaxDoc.getDouble("value") ?: 0.0
                        )

                        // Fetch subcollection: Age
                        val ageMinDoc = animalRef.collection("Age").document("Min").get().await()
                        val ageMaxDoc = animalRef.collection("Age").document("Max").get().await()
                        val age = Range(
                            min = ageMinDoc.getDouble("value") ?: 0.0,
                            max = ageMaxDoc.getDouble("value") ?: 0.0
                        )

                        // Add the fully populated Animal
                        allAnimals.add(
                            Animal(
                                name = animalName,
                                habitat = habitat,
                                description = description,
                                imageUrl = imageUrl,
                                weight = weight,
                                age = age,
                                dailyRestHours = dailyRest
                            )
                        )
                    }
                }
            }

            allAnimals
        } catch (e: Exception) {
            throw Exception("Error retrieving all animals: ${e.message}")
        }
    }

}
