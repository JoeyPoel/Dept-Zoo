package com.example.lionkings.viewmodel

import android.util.Log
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

    fun getAllZones() {
        zoneState.value = Resource.Loading()
        viewModelScope.launch {
            try {
                val result = repository.getAllZones()
                Log.d("ZoneViewModel", "getAllZones() returned: $result")
                if (result.isNullOrEmpty()) {
                    zoneState.value = Resource.Empty()
                } else {
                    zoneState.value = Resource.Success(result)
                }
            } catch (e: Exception) {
                Log.e("ZoneViewModel", "Error in getAllZones(): ${e.message}", e)
                zoneState.value = Resource.Error(e.message)
            }
        }
    }

    fun getZoneByName(name: String) {
        zoneState.value = Resource.Loading()
        viewModelScope.launch {
            try {
                val result = repository.getZoneByName(name)
                Log.d("ZoneViewModel", "getZoneByName(\"$name\") returned: $result")
                if (result != null) {
                    zoneState.value = Resource.Success(listOf(result))
                } else {
                    zoneState.value = Resource.Empty()
                }
            } catch (e: Exception) {
                Log.e("ZoneViewModel", "Error in getZoneByName(): ${e.message}", e)
                zoneState.value = Resource.Error(e.message)
            }
        }
    }
}