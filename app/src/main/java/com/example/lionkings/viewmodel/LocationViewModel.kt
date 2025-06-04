package com.example.lionkings.viewmodel

import android.app.Application
import android.location.Location
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.google.android.gms.location.*

class LocationViewModel(application: Application) : AndroidViewModel(application) {

    private val fusedLocationClient = LocationServices.getFusedLocationProviderClient(application)
    private val locationRequest = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 10000L)
        .setMinUpdateIntervalMillis(5000L)
        .build()

    private val _locationLiveData = MutableLiveData<Location?>()
    val locationLiveData: LiveData<Location?> = _locationLiveData

    /**
     * Callback for receiving location updates.
     * This callback will be invoked when the location is updated.
     * @author Jasper Schilder
     */
    private val locationCallback = object : LocationCallback() {
        override fun onLocationResult(result: LocationResult) {
            _locationLiveData.postValue(result.lastLocation)
        }
    }

    /**
     * Starts location updates using FusedLocationProviderClient.
     * This method should be called when the ViewModel is active, such as in onStart() of an Activity or Fragment.
     * @author Jasper Schilder
     */
    fun startLocationUpdates() {
        try {
            fusedLocationClient.requestLocationUpdates(locationRequest, locationCallback, null)
        } catch (e: SecurityException) {
            _locationLiveData.postValue(null)
        }
    }

}