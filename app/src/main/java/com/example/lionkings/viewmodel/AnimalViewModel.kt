package com.example.lionkings.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Animal
import com.example.lionkings.repository.AnimalRepository
import kotlinx.coroutines.launch

class AnimalViewModel : ViewModel() {
    private val repository = AnimalRepository()

    var animalListState = mutableStateOf<Resource<List<Animal>>>(Resource.Empty())
        private set

    var searchedAnimalState = mutableStateOf<Resource<Animal>>(Resource.Empty())
        private set

    fun loadAnimals() {
        animalListState.value = Resource.Loading()
        viewModelScope.launch {
            try {
                val result = repository.getAllAnimals()
                if (result.isEmpty()) {
                    animalListState.value = Resource.Empty()
                } else {
                    animalListState.value = Resource.Success(result)
                }
            } catch (e: Exception) {
                animalListState.value = Resource.Error(e.message)
            }
        }
    }

    // Use this function to view animal's detail page
    // This will get the animal's information by matching his name to id
    fun searchAnimalByName(name: String) {
        searchedAnimalState.value = Resource.Loading()
        viewModelScope.launch {
            try {
                val result = repository.getAnimalByName(name)
                if (result != null) {
                    searchedAnimalState.value = Resource.Success(result)
                } else {
                    searchedAnimalState.value = Resource.Empty()
                }
            } catch (e: Exception) {
                searchedAnimalState.value = Resource.Error(e.message)
            }
        }
    }

    fun addAnimalsToFirestore() {
        viewModelScope.launch {
            try {
                repository.addAnimals()
            } catch (_: Exception) {}
        }
    }
}
