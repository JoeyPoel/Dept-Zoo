package com.example.lionkings.repository

import android.util.Log
import com.example.lionkings.data.model.Information
import com.example.lionkings.data.api.util.Resource
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.toObject

class InformationRepository {

    private val _firestore = FirebaseFirestore.getInstance()
    private val _informationCollection = _firestore.collection("Information")

    // Add a list of Information documents to Firebase
    fun addInformationListToFirebase(informationList: List<Information>) {
        informationList.forEach { info ->
            _informationCollection.add(info)
        }
    }

    // Retrieve all information documents from Firebase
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
