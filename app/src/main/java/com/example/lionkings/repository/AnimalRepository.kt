package com.example.lionkings.repository

import com.example.lionkings.data.api.util.AnimalDataBackup
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Animal
import com.example.lionkings.data.model.AnimalByHabitat
import com.example.lionkings.data.model.Habitat
import com.example.lionkings.data.model.Range
import com.example.lionkings.data.model.Weight
import com.example.lionkings.data.model.Zone
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.GeoPoint
import com.google.firebase.firestore.QuerySnapshot
import kotlinx.coroutines.tasks.await

class AnimalRepository {
    private val _firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
    private val _zonesDocument = _firestore.collection("Zones")

    /**
     * Retrieves all animal documents from Firestore and maps them to a list of Animal objects.
     * Returns a Resource with the list or an error/empty status accordingly.
     * @author Joey van der Poel
     */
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
                    val zoneColor = data["zoneColor"] as String
                    val zoneTextColor = data["zoneTextColor"] as String
                    val habitatName = data["habitatName"] as String
                    val habitatLocation = data["location"] as GeoPoint?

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

                    val zone = Zone(name = zoneName, color = zoneColor, textColor = zoneTextColor)
                    val habitat = Habitat(habitatName, zone, habitatLocation)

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

    /**
     * Retrieves a specific animal from Firestore by using its name as the document ID.
     * Returns a Resource containing the Animal object or appropriate error/empty state if not found.
     * @author Joey van der Poel
     */
    suspend fun getAnimalByName(name: String): Resource<Animal> {
        return try {
            if (name.isEmpty()) {
                return Resource.Empty()
            }

            val animalDoc = _firestore.collection("Animals")
                .document(name) // Using the animal name as the document ID
                .get().await()

            val data = animalDoc.data
            if (data != null) {
                val name = data["name"] as String
                val description = data["description"] as String
                val imageUrl = data["imageUrl"] as String

                val zoneName = data["zoneName"] as String
                val zoneColor = data["zoneColor"] as String
                val zoneTextColor = data["zoneTextColor"] as String
                val habitatName = data["habitatName"] as String
                val habitatLocation = data["location"] as GeoPoint?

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

                val zone = Zone(name = zoneName, color = zoneColor, textColor = zoneTextColor)
                val habitat = Habitat(habitatName ,zone, habitatLocation)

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
            } else Resource.Empty() // No animal found
        } catch (e: Exception) {
            Resource.Error("Error fetching animal: ${e.message}")
        }
    }

    /**
     * Adds zones, habitats, and animals to Firestore using the AnimalDataBackup class.
     * Also saves animals to a flat "Animals" collection for easier querying.
     * Throws an exception if the operation fails during the process.
     * @author Joey van der Poel
     */
    fun addAnimals() {
        try {
            for (zone in AnimalDataBackup().zones) {
                val zoneRef = _zonesDocument.document(zone.name)

                // Prepare zone data map and add location only if not null
                val zoneData = mutableMapOf<String, Any?>(
                    "name" to zone.name,
                    "color" to zone.color,
                    "textColor" to zone.textColor
                )
                zone.location?.let { zoneData["location"] = it }

                zoneRef.set(zoneData)

                for (habitat in zone.habitats) {
                    val habitatRef = zoneRef.collection("Habitats").document(habitat.name)
                    val habitatData = mutableMapOf<String, Any>(
                        "name" to habitat.name
                    )

                    habitat.location?.let {
                        habitatData["location"] = GeoPoint(it.latitude, it.longitude)
                    }

                    habitatRef.set(habitatData)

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

                        saveAnimalToFlatCollection(animal)
                    }
                }
            }
        } catch (e: Exception) {
            throw Exception("Error adding animals: ${e.message}")
        }
    }
    /**
     * Saves a single Animal object to the flat "Animals" collection in Firestore.
     * This structure simplifies retrieval by flattening nested data.
     * Throws an exception if the save operation fails.
     * @author Joey van der Poel
     */
    private fun saveAnimalToFlatCollection(animal: Animal) {
        try {
            val flatAnimal = hashMapOf(
                "name" to animal.name,
                "description" to animal.description,
                "imageUrl" to animal.imageUrl,
                "zoneName" to animal.habitat.zone.name,
                "zoneColor" to animal.habitat.zone.color,
                "zoneTextColor" to animal.habitat.zone.textColor,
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

    /**
     * Retrieves animals by habitat name.
     * @author Rowen Zaal
     */
    suspend fun getAnimalsByHabitatName(habitatName: String): Resource<List<AnimalByHabitat>> {
        return try {
            val snapshot: QuerySnapshot = _firestore.collection("Animals")
                .whereEqualTo("habitatName", habitatName).get().await()

            val animals: List<AnimalByHabitat> = snapshot.documents.mapNotNull { document ->
                val data = document.data
                if (data != null) {
                    val name = data["name"] as String
                    val imageUrl = data["imageUrl"] as String
                    val habitatName = data["habitatName"] as String

                    AnimalByHabitat(name, imageUrl, habitatName)
                } else null
            }

            if (animals.isEmpty()) return Resource.Empty()

            Resource.Success(animals)

        } catch(e: Exception) {
            Resource.Error("Failed to retrieve animals by habitat name: ${e.message}")
        }
    }
}

