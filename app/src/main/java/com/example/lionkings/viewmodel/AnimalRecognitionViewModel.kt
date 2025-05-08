package com.example.lionkings.viewmodel

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.repository.AnimalRecognitionRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for animal recognition. It handles communication between the UI and the repository,
 * managing the state of the detected animal result.
 *
 * @author Joey van der Poel
 */
class AnimalRecognitionViewModel : ViewModel() {

    private val _animalRecognitionRepository = AnimalRecognitionRepository()

    private val _detectedAnimal = MutableStateFlow<Resource<String>?>(null)
    val detectedAnimal: StateFlow<Resource<String>?> = _detectedAnimal

    /**
     * Calls the repository's animal recognition function and updates the detected animal state.
     * @param uri The URI of the image to be analyzed.
     * @param bitmap The Bitmap of the image to be analyzed.
     * @param context The application context used for image processing.
     */
    fun detectAnimal(uri: Uri?, bitmap: Bitmap?, context: Context, navController: NavController) {
        _detectedAnimal.value = Resource.Loading()

        viewModelScope.launch(Dispatchers.IO) {
            _animalRecognitionRepository.detectAnimal(uri, bitmap, context, navController) { result ->
                _detectedAnimal.value = result
            }
        }
    }

    /**
     * Resets the detected animal after successfull recognition
     *
     */
    fun resetDetectedAnimal() {
        _detectedAnimal.value = null
    }
}

