package com.example.lionkings.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.lionkings.data.api.util.FacilityDataBackup
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Facility
import com.example.lionkings.repository.FacilityRepository
import kotlinx.coroutines.launch

class FacilityViewModel(application: Application): AndroidViewModel(application) {
    private val _facilityRepository = FacilityRepository()
    private val _facilityDataBackup = FacilityDataBackup()

    private val _facilityResource: MutableLiveData<Resource<List<Facility>>> = MutableLiveData(Resource.Empty())

    val facilityResource: LiveData<Resource<List<Facility>>>
        get() = _facilityResource

    /**
     * Inserts the data into the firestore database.
     * @note: On default this function will not be used.
     * @author Rowen Zaal.
     */
    fun addFacilityDataToFirestore() {
        viewModelScope.launch {
            _facilityDataBackup.seed(_facilityRepository)
        }
    }

    /**
     * Retrieves all facilities from the FacilityRepository.
     * @author Rowen Zaal.
     */
    fun getAllFacilities() {
        _facilityResource.value = Resource.Loading()

        viewModelScope.launch {
            _facilityResource.value = _facilityRepository.getAllFacilities()
        }
    }
}