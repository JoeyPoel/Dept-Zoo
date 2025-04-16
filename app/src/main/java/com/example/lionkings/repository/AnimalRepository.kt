package com.example.lionkings.repository

import com.example.lionkings.data.api.util.AnimalDataBackup
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Animal
import com.example.lionkings.data.model.Habitat
import com.example.lionkings.data.model.Range
import com.example.lionkings.data.model.Weight
import com.example.lionkings.data.model.Zone
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.QuerySnapshot
import kotlinx.coroutines.tasks.await

class AnimalRepository {
    private val _firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
    private val _zonesDocument = _firestore.collection("Zones")

    suspend fun getAllAnimals(): Resource<List<Animal>> {
        return try {
            val animalDocs: QuerySnapshot = _firestore.collection("Animals").get().await()

            if (animalDocs.isEmpty) {
                return Resource.Empty()
            }

            val allAnimals: List<Animal> = animalDocs.documents.mapNotNull { animalDoc ->
                val data = animalDoc.data
                if (data != null) {
                    val animalName = data["name"] as String
                    val description = data["description"] as String
                    val imageUrl = data["imageUrl"] as String

                    val zoneName = data["zoneName"] as String
                    val habitatName = data["habitatName"] as String

                    val weightMaleMin = data["weightMaleMin"] as Double
                    val weightMaleMax = data["weightMaleMax"] as Double
                    val weightFemaleMin = data["weightFemaleMin"] as Double
                    val weightFemaleMax = data["weightFemaleMax"] as Double

                    val ageMin = data["ageMin"] as Double
                    val ageMax = data["ageMax"] as Double

                    val restMin = data["restMin"] as Double
                    val restMax = data["restMax"] as Double

                    // Create Range objects for weight and age
                    val weight = Weight(
                        male = Range(weightMaleMin, weightMaleMax),
                        female = Range(weightFemaleMin, weightFemaleMax)
                    )

                    val age = Range(ageMin, ageMax)
                    val dailyRestHours = Range(restMin, restMax)

                    val zone = Zone(zoneName)
                    val habitat = Habitat(habitatName, zone)

                    Animal(
                        name = animalName,
                        habitat = habitat,
                        description = description,
                        imageUrl = imageUrl,
                        weight = weight,
                        age = age,
                        dailyRestHours = dailyRestHours
                    )
                } else null
            }
            Resource.Success(allAnimals)
        } catch(e: Exception) {
            Resource.Error("Error fetching animals: ${e.message}")
        }
    }

    // Use this function to view animal's detail page
    // This will get the animal's information by matching his name to id
    suspend fun getAnimalByName(name: String): Resource<Animal> {
        return try {
            if (name.isEmpty()) {
                return Resource.Empty()
            }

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

                Resource.Success(
                    Animal(
                        name = name,
                        habitat = habitat,
                        description = description,
                        imageUrl = imageUrl,
                        weight = weight,
                        age = age,
                        dailyRestHours = dailyRestHours
                    )
                )
            }
            Resource.Empty() // No animal found
        } catch (e: Exception) {
            Resource.Error("Error fetching animal: ${e.message}")
        }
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

