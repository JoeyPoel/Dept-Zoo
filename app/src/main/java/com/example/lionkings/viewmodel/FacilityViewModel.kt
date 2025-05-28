package com.example.lionkings.viewmodel

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.lionkings.data.api.util.FacilityDataBackup
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Facility
import com.example.lionkings.data.model.FacilityWithScreenPosition
import com.example.lionkings.repository.FacilityRepository
import com.mapbox.maps.ScreenCoordinate
import kotlinx.coroutines.launch

class FacilityViewModel(application: Application): AndroidViewModel(application) {
    private val _facilityRepository = FacilityRepository()
    private val _facilityDataBackup = FacilityDataBackup()

    private val _facilityResource: MutableLiveData<Resource<List<Facility>>> = MutableLiveData(Resource.Empty())
    private val _selectedFacility = mutableStateOf<FacilityWithScreenPosition?>(null)

    val facilityResource: LiveData<Resource<List<Facility>>>
        get() = _facilityResource

    val selectedFacility = _selectedFacility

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

    /**
     * Method which selects a facility.
     * @author Rowen Zaal.
     */
    fun selectFacility(facility: Facility, screenPosition: ScreenCoordinate) {
        _selectedFacility.value = FacilityWithScreenPosition(facility, screenPosition)
    }

    /**
     * Method to clear the selectedFacility.
     * @author Rowen Zaal.
     */
    fun clearSelectedFacility() {
        _selectedFacility.value = null
    }
}