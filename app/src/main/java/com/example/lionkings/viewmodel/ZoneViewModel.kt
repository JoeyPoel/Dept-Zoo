package com.example.lionkings.viewmodel

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Habitat
import com.example.lionkings.data.model.Zone
import com.example.lionkings.repository.ZoneRepository
import kotlinx.coroutines.launch

/**
 * ViewModel for managing zone data. It handles the fetching of all zones
 * or a specific zone by name from the repository.
 *
 * @author Joey van der Poel
 */
class ZoneViewModel : ViewModel() {

    private val repository = ZoneRepository()

    var zoneState = mutableStateOf<Resource<List<Zone>>>(Resource.Empty())
        private set

    var zoneByName = mutableStateOf<Resource<Zone>>(Resource.Empty())
        private set

    /**
     * Fetches all zones from the repository and updates the zoneState.
     *
     * @author Joey van der Poel
     */
    fun getAllZones() {
        zoneState.value = Resource.Loading()

        viewModelScope.launch {
            zoneState.value = repository.getAllZones()
        }
    }

    /**
     * Fetches a zone by its name from the repository and updates the zoneByName.
     *
     * @param name The name of the zone to fetch.
     * @author Joey van der Poel
     */
    fun getZoneByName(name: String) {
        zoneByName.value = Resource.Loading()

        viewModelScope.launch {
            zoneByName.value = repository.getZoneByName(name)
        }
    }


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
            Log.d("ZoneViewModel", "Fetched habitats result: $result")
            habitatState.value = result
        }
    }
}


