package com.example.lionkings.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Zone
import com.example.lionkings.repository.ZoneRepository
import kotlinx.coroutines.launch

class ZoneViewModel : ViewModel() {

    private val repository = ZoneRepository()

    var zoneState = mutableStateOf<Resource<List<Zone>>>(Resource.Empty())
        private set

    var zoneByName = mutableStateOf<Resource<Zone>>(Resource.Empty())
        private set

    fun getAllZones() {
        zoneState.value = Resource.Loading()

        viewModelScope.launch {
            zoneState.value = repository.getAllZones()
        }
    }

    fun getZoneByName(name: String) {
        zoneByName.value = Resource.Loading()

        viewModelScope.launch {
            zoneByName.value = repository.getZoneByName(name)
        }
    }
}