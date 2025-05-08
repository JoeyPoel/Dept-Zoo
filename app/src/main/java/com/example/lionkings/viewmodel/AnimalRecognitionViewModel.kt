package com.example.lionkings.viewmodel

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.repository.AnimalRecognitionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class AnimalRecognitionViewModel : ViewModel() {
    private val _animalRecognitionRepository = AnimalRecognitionRepository()

    private val _detectedAnimal = MutableStateFlow<Resource<String>>(Resource.Loading()) // of Resource.Success("") als default
    val detectedAnimal: StateFlow<Resource<String>> = _detectedAnimal

    fun detectAnimal(bitmap: Bitmap, context: Context) {
        _animalRecognitionRepository.detectAnimal(bitmap, context) { result ->
            _detectedAnimal.value = result
        }
    }

    fun detectAnimal(uri: Uri, context: Context) {
        _animalRecognitionRepository.detectAnimal(uri, context) { result ->
            _detectedAnimal.value = result
        }
    }

}
