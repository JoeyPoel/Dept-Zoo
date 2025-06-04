package com.example.lionkings.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Animal
import com.example.lionkings.data.model.AnimalByHabitat
import com.example.lionkings.repository.AnimalRepository
import kotlinx.coroutines.launch

/**
 * ViewModel for managing animal data. It communicates with the AnimalRepository to load,
 * search, and add animal data, and updates the UI state accordingly.
 *
 * @author Joey van der Poel
 */
class AnimalViewModel : ViewModel() {
    private val repository = AnimalRepository()

    private val _animalsByHabitatResource: MutableLiveData<Resource<List<AnimalByHabitat>>> = MutableLiveData(Resource.Empty())

    var animalListState = mutableStateOf<Resource<List<Animal>>>(Resource.Empty())
        private set

    var searchedAnimalState = mutableStateOf<Resource<Animal>>(Resource.Empty())
        private set

    val animalsByHabitatResource: LiveData<Resource<List<AnimalByHabitat>>>
        get() = _animalsByHabitatResource

    /**
     * Loads the list of animals from the repository and updates the state.
     *
     * @author Joey van der Poel
     */
    fun loadAnimals() {
        animalListState.value = Resource.Loading()

        viewModelScope.launch {
            animalListState.value = repository.getAllAnimals()
        }
    }

    /**
     * Searches for an animal by its name and updates the state with its details.
     *
     * @param name The name of the animal to search for.
     * @author Joey van der Poel
     */
    fun searchAnimalByName(name: String) {
        searchedAnimalState.value = Resource.Loading()

        viewModelScope.launch {
            searchedAnimalState.value = repository.getAnimalByName(name)
        }
    }

    /**
     * Adds the animals to Firestore.
     *
     * @author Joey van der Poel
     */
    fun addAnimalsToFirestore() {
        viewModelScope.launch {
            repository.addAnimals()
        }
    }

    /**
     * Retrieves animals by habitat name.
     * @author Rowen Zaal
     */
    fun getAnimalsByHabitatName(habitatName: String) {
        _animalsByHabitatResource.value = Resource.Loading()

        viewModelScope.launch {
            _animalsByHabitatResource.value = repository.getAnimalsByHabitatName(habitatName)
        }
    }
}
