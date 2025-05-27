package com.example.lionkings.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.lionkings.data.api.util.FacilityDataBackup
import com.example.lionkings.repository.FacilityRepository
import kotlinx.coroutines.launch

class FacilityViewModel(application: Application): AndroidViewModel(application) {
    private val _facilityRepository = FacilityRepository()
    private val _facilityDataBackup = FacilityDataBackup()

    /**
     * Inserts the data into the firestore database.
     * @note: On default this function will not be used.
     * @author Rowen Zaal.
     */
    fun addFacilityDataToFirestore() {
        viewModelScope.launch {
            _facilityDataBackup.seed(_facilityRepository)
        }
    }
}