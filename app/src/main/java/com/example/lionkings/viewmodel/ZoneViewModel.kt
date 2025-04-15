package com.example.lionkings.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lionkings.data.model.Zone
import com.example.lionkings.repository.ZoneRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ZoneViewModel : ViewModel() {

    private val repository = ZoneRepository()

    var zones = mutableStateOf<List<Zone>>(emptyList())
        private set

    var error = mutableStateOf<String?>(null)
        private set

    var isLoading = mutableStateOf(false)
        private set

    fun getAllZones() {
        isLoading.value = true
        viewModelScope.launch {
            try {
                val result = withContext(Dispatchers.IO) {
                    repository.getAllZones()
                }
                zones.value = result ?: emptyList()
                error.value = null
            } catch (e: Exception) {
                error.value = e.message
                zones.value = emptyList()
            } finally {
                isLoading.value = false
            }
        }
    }

    fun getZoneByName(name: String) {
        isLoading.value = true
        viewModelScope.launch {
            try {
                val result = withContext(Dispatchers.IO) {
                    repository.getZoneByName(name)
                }
                zones.value = if (result != null) listOf(result) else emptyList()
                error.value = if (result == null) "Zone '$name' not found." else null
            } catch (e: Exception) {
                error.value = e.message
                zones.value = emptyList()
            } finally {
                isLoading.value = false
            }
        }
    }
}
