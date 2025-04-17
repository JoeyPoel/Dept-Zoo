package com.example.lionkings.viewmodel

import android.content.Context
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.lionkings.repository.AnimalRecognitionRepository

class AnimalRecognitionViewModel : ViewModel() {
    private val _animalRecognitionRepository = AnimalRecognitionRepository()

    var detectedAnimal by mutableStateOf<String?>(null)
        private set

    fun detectAnimal(image: Uri, context: Context) {
        _animalRecognitionRepository.detectAnimal(image, context) { result ->
            detectedAnimal = result
        }
    }
}

