package com.example.lionkings.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lionkings.data.model.Information
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.repository.InformationRepository
import kotlinx.coroutines.launch

class InformationViewModel : ViewModel() {

    private val repository = InformationRepository()

    // LiveData to expose the data to the UI
    var informationList = MutableLiveData<Resource<List<Information>>>(Resource.Empty())
        private set
    var addInformationStatus = MutableLiveData<Resource<Unit>>(Resource.Empty())
        private set

    // Function to fetch all information from Firestore
    fun getAllInformation() {
        informationList.value = Resource.Loading()
        viewModelScope.launch {
            repository.getAllInformationFromFirebase { resource ->
                informationList.value = resource
            }
        }
    }

    fun getCategoryInformation(category: String) {
        informationList.value = Resource.Loading()
        viewModelScope.launch {
            repository.getCategoryInformationFromFirebase(category) { resource ->
                informationList.value = resource
            }
        }
    }

    // Function to add a list of information to Firebase
    fun addInformationList(informationListToAdd: List<Information>) {
        addInformationStatus.value = Resource.Loading()
        viewModelScope.launch {
            try {
                repository.addInformationListToFirebase(informationListToAdd)
                addInformationStatus.value = Resource.Success(Unit)
            } catch (e: Exception) {
                addInformationStatus.value = Resource.Error("Error adding information")
            }
        }
    }
}
