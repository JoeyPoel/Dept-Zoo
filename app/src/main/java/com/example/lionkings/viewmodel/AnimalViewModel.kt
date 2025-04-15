package com.example.lionkings.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lionkings.data.model.Animal
import com.example.lionkings.repository.AnimalRepository
import kotlinx.coroutines.launch

class AnimalViewModel : ViewModel() {
    private val repository = AnimalRepository()

    val animals = mutableStateListOf<Animal>()
    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    var searchedAnimal by mutableStateOf<Animal?>(null)

    fun searchAnimalByName(name: String) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            searchedAnimal = null
            try {
                val result = repository.getAnimalByName(name)
                searchedAnimal = result
                if (result == null) {
                    errorMessage = "Animal not found"
                }
            } catch (e: Exception) {
                errorMessage = e.message
            } finally {
                isLoading = false
            }
        }
    }

    fun loadAnimals() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val result = repository.getAllAnimals()
                animals.clear()
                animals.addAll(result)
            } catch (e: Exception) {
                errorMessage = e.message
            } finally {
                isLoading = false
            }
        }
    }

    // Function to add animals
    fun addAnimalsToFirestore() {
        viewModelScope.launch {
            try {
                repository.addAnimals()  // Call the function to add animals
                // Handle success, e.g., show a toast or update UI
            } catch (e: Exception) {
                // Handle error, e.g., show an error message
            }
        }
    }
}

