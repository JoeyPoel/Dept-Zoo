package com.example.lionkings.repository

import com.example.lionkings.data.api.util.AnimalDataBackup
import com.example.lionkings.data.model.Animal
import com.example.lionkings.data.model.Habitat
import com.example.lionkings.data.model.Range
import com.example.lionkings.data.model.Weight
import com.example.lionkings.data.model.Zone
import com.google.firebase.firestore.DocumentReference
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class AnimalRepository {
    private val _firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
    private val _zonesDocument = _firestore.collection("Zones")

    suspend fun getAllAnimals(): List<Animal> {
        return try {
            val zoneDocs = _zonesDocument.get().await().documents

            val allAnimals = mutableListOf<Animal>()

            zoneDocs.mapNotNull { zoneDoc ->
                val zoneName = zoneDoc.getString("name") ?: return@mapNotNull null
                val zoneColor = zoneDoc.getString("color") ?: return@mapNotNull null
                val zone = Zone(zoneName, zoneColor)

                val habitatDocs = _zonesDocument.document(zoneName)
                    .collection("Habitats").get().await().documents

                val habitats = habitatDocs.mapNotNull { habitatDoc ->
                    val habitatName = habitatDoc.getString("name") ?: return@mapNotNull null
                    val habitat = Habitat(habitatName, zone)

                    val animalDocs = _zonesDocument.document(zoneName)
                        .collection("Habitats").document(habitatName)
                        .collection("Animals").get().await().documents

                    val animals = animalDocs.mapNotNull { animalDoc ->
                        val name = animalDoc.getString("name") ?: return@mapNotNull null
                        val desc = animalDoc.getString("description") ?: "No description"
                        val image = animalDoc.getString("imageUrl") ?: ""

                        val animalRef = _zonesDocument.document(zoneName)
                            .collection("Habitats").document(habitatName)
                            .collection("Animals").document(name)

                        val weight = getWeight(animalRef)
                        val age = getRange(animalRef, "Age")
                        val rest = getRange(animalRef, "DailyRestHours")

                        val animal = Animal(name, habitat, desc, image, weight, age, rest)
                        allAnimals.add(animal)
                        animal
                    }

                    habitat.animals = animals
                    habitat
                }

                zone.habitats = habitats
                zone
            }

            allAnimals
        } catch (e: Exception) {
            throw Exception("Error fetching animals: ${e.message}")
        }
    }

    private suspend fun getWeight(animalRef: DocumentReference): Weight {
        val male = animalRef.collection("Weight").document("Male").get().await()
        val female = animalRef.collection("Weight").document("Female").get().await()
        return Weight(
            male = Range(male.getDouble("min") ?: 0.0, male.getDouble("max") ?: 0.0),
            female = Range(female.getDouble("min") ?: 0.0, female.getDouble("max") ?: 0.0)
        )
    }

    private suspend fun getRange(animalRef: DocumentReference, type: String): Range {
        val minDoc = animalRef.collection(type).document("Min").get().await()
        val maxDoc = animalRef.collection(type).document("Max").get().await()
        return Range(minDoc.getDouble("value") ?: 0.0, maxDoc.getDouble("value") ?: 0.0)
    }

    suspend fun addAnimals() {
        try {
            // Loop through each zone
            for (zone in AnimalDataBackup().zones) {
                // Add the zone to Firestore
                val zoneRef = _zonesDocument.document(zone.name)
                zoneRef.set(mapOf("name" to zone.name, "color" to zone.color))

                // Loop through each habitat in the zone
                for (habitat in zone.habitats) {
                    val habitatRef = zoneRef.collection("Habitats").document(habitat.name)
                    habitatRef.set(mapOf("name" to habitat.name))

                    // Loop through each animal in the habitat
                    for (animal in habitat.animals) {
                        val animalRef = habitatRef.collection("Animals").document(animal.name)
                        animalRef.set(mapOf(
                            "name" to animal.name,
                            "description" to animal.description,
                            "imageUrl" to animal.imageUrl,
                            "weight" to mapOf(
                                "male" to mapOf("min" to animal.weight.male.min, "max" to animal.weight.male.max),
                                "female" to mapOf("min" to animal.weight.female.min, "max" to animal.weight.female.max)
                            ),
                            "age" to mapOf("min" to animal.age.min, "max" to animal.age.max),
                            "dailyRestHours" to mapOf("min" to animal.dailyRestHours.min, "max" to animal.dailyRestHours.max)
                        ))
                    }
                }
            }
        } catch (e: Exception) {
            throw Exception("Error adding animals: ${e.message}")
        }
    }

}
