package com.example.lionkings.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lionkings.data.model.Information
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.repository.InformationRepository
import kotlinx.coroutines.launch

/**
 * ViewModel for managing information data. It handles data fetching from Firestore,
 * and the process of adding new information to Firestore.
 *
 * @author Joey van der Poel
 */
class InformationViewModel : ViewModel() {

    private val repository = InformationRepository()

    // LiveData to expose the data to the UI
    var informationList = MutableLiveData<Resource<List<Information>>>(Resource.Empty())
        private set
    var addInformationStatus = MutableLiveData<Resource<Unit>>(Resource.Empty())
        private set

    /**
     * Fetches all information from Firestore and updates the information list.
     *
     * @author Joey van der Poel
     */
    fun getAllInformation() {
        informationList.value = Resource.Loading()
        viewModelScope.launch {
            repository.getAllInformationFromFirebase { resource ->
                informationList.value = resource
            }
        }
    }

    /**
     * Fetches information by category from Firestore and updates the information list.
     *
     * @param category The category of information to fetch.
     * @author Joey van der Poel
     */
    fun getCategoryInformation(category: String) {
        informationList.value = Resource.Loading()
        viewModelScope.launch {
            repository.getCategoryInformationFromFirebase(category) { resource ->
                informationList.value = resource
            }
        }
    }

    /**
     * Adds a list of information to Firestore.
     *
     * @param informationListToAdd The list of information to be added to Firestore.
     * @author Joey van der Poel
     */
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
