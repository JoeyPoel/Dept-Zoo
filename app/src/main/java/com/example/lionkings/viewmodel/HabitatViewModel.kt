package com.example.lionkings.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Habitat
import com.example.lionkings.data.model.HabitatLocation
import kotlinx.coroutines.launch

class HabitatViewModel : ViewModel() {
    private val repository = com.example.lionkings.repository.HabitatRepository()
    private val _habitatLocationResource: MutableLiveData<Resource<List<HabitatLocation>>> = MutableLiveData(Resource.Empty())

    private val _selectedHabitat = mutableStateOf<HabitatLocation?>(null)

    val habitatLocationResource: LiveData<Resource<List<HabitatLocation>>>
        get() = _habitatLocationResource

    val selectedHabitat = _selectedHabitat

    /**
     * Fetches all habitats from the repository and updates the habitatState.
     *
     * @author Jasper Schilder
     */
    var habitatState = mutableStateOf<Resource<List<Habitat>>>(Resource.Loading())
        private set

    fun getAllHabitats() {
        viewModelScope.launch {
            val result = repository.getHabitats()
            habitatState.value = result
        }
    }

    /**
     * Retrieves all habitat locations from the repository and updates the habitatLocationResource.
     */
    fun getAllHabitatLocations() {
        habitatState.value = Resource.Loading()

        viewModelScope.launch {
            _habitatLocationResource.value = repository.getAllHabitatLocations()
        }
    }

    /**
     * Method which selects a habitat.
     * @author Rowen Zaal.
     */
    fun selectHabitat(habitat: HabitatLocation) {
        _selectedHabitat.value = habitat
    }

    /**
     * Method to clear the selected habitat.
     * @author Rowen Zaal.
     */
    fun clearSelectedHabitat() {
        _selectedHabitat.value = null
    }
}