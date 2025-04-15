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
            val animalDocs = _firestore.collection("Animals").get().await().documents
            val allAnimals = mutableListOf<Animal>()

            animalDocs.mapNotNull { animalDoc ->
                val animalName = animalDoc.getString("name") ?: return@mapNotNull null
                val description = animalDoc.getString("description") ?: "No description"
                val imageUrl = animalDoc.getString("imageUrl") ?: ""

                val zoneName = animalDoc.getString("zoneName") ?: ""
                val habitatName = animalDoc.getString("habitatName") ?: ""

                val weightMaleMin = animalDoc.getDouble("weightMaleMin") ?: 0.0
                val weightMaleMax = animalDoc.getDouble("weightMaleMax") ?: 0.0
                val weightFemaleMin = animalDoc.getDouble("weightFemaleMin") ?: 0.0
                val weightFemaleMax = animalDoc.getDouble("weightFemaleMax") ?: 0.0
                val ageMin = animalDoc.getDouble("ageMin") ?: 0.0
                val ageMax = animalDoc.getDouble("ageMax") ?: 0.0
                val restMin = animalDoc.getDouble("restMin") ?: 0.0
                val restMax = animalDoc.getDouble("restMax") ?: 0.0

                // Create Range objects for weight and age
                val weight = Weight(
                    male = Range(weightMaleMin, weightMaleMax),
                    female = Range(weightFemaleMin, weightFemaleMax)
                )

                val age = Range(ageMin, ageMax)
                val dailyRestHours = Range(restMin, restMax)

                val zone = Zone(zoneName)
                val habitat = Habitat(habitatName, zone)

                val animal = Animal(
                    name = animalName,
                    habitat = habitat,
                    description = description,
                    imageUrl = imageUrl,
                    weight = weight,
                    age = age,
                    dailyRestHours = dailyRestHours
                )

                allAnimals.add(animal)
                animal
            }

            allAnimals
        } catch (e: Exception) {
            throw Exception("Error fetching animals: ${e.message}")
        }
    }

    // Use this function to view animal's detail page
    // This will get the animal's information by matching his name to id
    suspend fun getAnimalByName(name: String): Animal? {
        return try {
            val animalDoc = _firestore.collection("Animals")
                .document(name) // Using the animal name as the document ID
                .get().await()

            if (animalDoc.exists()) {
                val description = animalDoc.getString("description") ?: "No description"
                val imageUrl = animalDoc.getString("imageUrl") ?: ""

                val zoneName = animalDoc.getString("zoneName") ?: ""
                val habitatName = animalDoc.getString("habitatName") ?: ""

                val weightMaleMin = animalDoc.getDouble("weightMaleMin") ?: 0.0
                val weightMaleMax = animalDoc.getDouble("weightMaleMax") ?: 0.0
                val weightFemaleMin = animalDoc.getDouble("weightFemaleMin") ?: 0.0
                val weightFemaleMax = animalDoc.getDouble("weightFemaleMax") ?: 0.0
                val ageMin = animalDoc.getDouble("ageMin") ?: 0.0
                val ageMax = animalDoc.getDouble("ageMax") ?: 0.0
                val restMin = animalDoc.getDouble("restMin") ?: 0.0
                val restMax = animalDoc.getDouble("restMax") ?: 0.0

                // Create Range objects for weight and age
                val weight = Weight(
                    male = Range(weightMaleMin, weightMaleMax),
                    female = Range(weightFemaleMin, weightFemaleMax)
                )

                val age = Range(ageMin, ageMax)
                val dailyRestHours = Range(restMin, restMax)

                val zone = Zone(zoneName)
                val habitat = Habitat(habitatName, zone)

                return Animal(
                    name = name,
                    habitat = habitat,
                    description = description,
                    imageUrl = imageUrl,
                    weight = weight,
                    age = age,
                    dailyRestHours = dailyRestHours
                )
            }

            null // Not found
        } catch (e: Exception) {
            throw Exception("Error fetching animal: ${e.message}")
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

    fun addAnimals() {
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
                                "male" to mapOf("min" to animal.weight?.male?.min, "max" to animal.weight?.male?.max),
                                "female" to mapOf("min" to animal.weight?.female?.min, "max" to animal.weight?.female?.max)
                            ),
                            "age" to mapOf("min" to animal.age?.min, "max" to animal.age?.max),
                            "dailyRestHours" to mapOf("min" to animal.dailyRestHours?.min, "max" to animal.dailyRestHours?.max)
                        ))

                        // Save the animal to the flat collection
                        saveAnimalToFlatCollection(animal)
                    }
                }
            }
        } catch (e: Exception) {
            throw Exception("Error adding animals: ${e.message}")
        }
    }

    // Save animal to the flat collection
    private fun saveAnimalToFlatCollection(animal: Animal) {
        try {
            val flatAnimal = hashMapOf(
                "name" to animal.name,
                "description" to animal.description,
                "imageUrl" to animal.imageUrl,
                "zoneName" to animal.habitat.zone.name,
                "habitatName" to animal.habitat.name,
                "weightMaleMin" to animal.weight?.male?.min,
                "weightMaleMax" to animal.weight?.male?.max,
                "weightFemaleMin" to animal.weight?.female?.min,
                "weightFemaleMax" to animal.weight?.female?.max,
                "ageMin" to animal.age?.min,
                "ageMax" to animal.age?.max,
                "restMin" to animal.dailyRestHours?.min,
                "restMax" to animal.dailyRestHours?.max
            )

            _firestore.collection("Animals")
                .document(animal.name) // Using the animal name as the document ID
                .set(flatAnimal)
        } catch (e: Exception) {
            throw Exception("Error saving animal to flat collection: ${e.message}")
        }
    }
}

