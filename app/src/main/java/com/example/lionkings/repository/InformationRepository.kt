package com.example.lionkings.repository

import com.example.lionkings.data.model.Information
import com.example.lionkings.data.api.util.Resource
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.toObject

class InformationRepository {

    private val _firestore = FirebaseFirestore.getInstance()
    private val _informationCollection = _firestore.collection("Information")

    /**
     * Adds a list of Information objects to the Firestore "Information" collection.
     * Each object in the list is added as a separate document.
     * @author Joey van der Poel
     */
    fun addInformationListToFirebase(informationList: List<Information>) {
        informationList.forEach { info ->
            _informationCollection.add(info)
        }
    }

    /**
     * Retrieves all Information documents from the Firestore "Information" collection.
     * Returns a Resource containing a list of Information or an appropriate status/error message via callback.
     * @author Joey van der Poel
     */
    fun getAllInformationFromFirebase(onResult: (Resource<List<Information>>) -> Unit) {
        onResult(Resource.Loading())
        _informationCollection.get()
            .addOnSuccessListener { result ->
                val informationList = result.map { document -> document.toObject<Information>() }
                if (informationList.isNotEmpty()) {
                    onResult(Resource.Success(informationList))
                } else {
                    onResult(Resource.Empty())
                }
            }
            .addOnFailureListener { e ->
                onResult(Resource.Error("Error fetching data"))
            }
    }

    /**
     * Retrieves Information documents from Firestore filtered by a specific category.
     * Returns a Resource with a list of Information that matches the category or an error/empty state via callback.
     * @author Joey van der Poel
     */
    fun getCategoryInformationFromFirebase(
        category: String,
        onResult: (Resource<List<Information>>) -> Unit
    ) {
        onResult(Resource.Loading())
        _informationCollection
            .whereEqualTo("category", category)
            .get()
            .addOnSuccessListener { result ->
                val informationList = result.mapNotNull { document ->
                    document.toObject(Information::class.java)
                }
                if (informationList.isNotEmpty()) {
                    onResult(Resource.Success(informationList))
                } else {
                    onResult(Resource.Empty())
                }
            }
            .addOnFailureListener { exception ->
                onResult(Resource.Error("Error fetching data: ${exception.message}"))
            }
    }
}
