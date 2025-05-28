package com.example.lionkings.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Habitat
import kotlinx.coroutines.launch

class HabitatViewModel : ViewModel() {
    private val repository = com.example.lionkings.repository.HabitatRepository()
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
}