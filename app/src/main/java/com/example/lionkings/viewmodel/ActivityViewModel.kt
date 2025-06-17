package com.example.lionkings.viewmodel

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.lionkings.data.api.util.DummyActivityData
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Activity
import com.example.lionkings.repository.ActivityRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import java.util.Date

class ActivityViewModel(application: Application): AndroidViewModel(application) {
    private val _activityRepository = ActivityRepository()
    private val _dummyActivityData = DummyActivityData()

    private val _activityResource: MutableLiveData<Resource<List<Activity>>> = MutableLiveData(Resource.Empty())
    private val _selectedActivity = mutableStateOf<Activity?>(null)

    private val _latestActivity = MutableStateFlow<Resource<List<Activity>>>(Resource.Empty())
    val latestActivity: MutableStateFlow<Resource<List<Activity>>> = _latestActivity


    val activityResource: LiveData<Resource<List<Activity>>>
        get() = _activityResource

    val selectedActivity = _selectedActivity

    private val _selectedDate = mutableStateOf(Date())
    val selectedDate = _selectedDate

    // State for controlling the visibility of the date picker
    private val _showDatePicker = mutableStateOf(false)
    val showDatePicker = _showDatePicker

    fun setShowDatePicker(show: Boolean) {
        _showDatePicker.value = show
    }

    fun updateSelectedDate(newDate: Date) {
        _selectedDate.value = newDate
        getActivityItemsByDate(newDate)
    }

    /**
     * Inserts dummy data into the firestore database.
     * @note: On default this function will not be used.
     * @author Rowen Zaal.
     */
    fun addDummyActivitiesToFirestore() {
        viewModelScope.launch {
            _dummyActivityData.seed(_activityRepository)
        }
    }

    /**
     * Retrieves all activities from the ActivityRepository.
     * @author Rowen Zaal.
     */
    fun getAllActivityItems() {
        _activityResource.value = Resource.Loading()

        viewModelScope.launch {
            _activityResource.value = _activityRepository.getAllActivityItems()
        }
    }

    /**
     * Retrieves the activities by a specific date from the ActivityRepository.
     * @author Rowen Zaal.
     */
    fun getActivityItemsByDate(date: Date) {
        _activityResource.value = Resource.Loading()

        viewModelScope.launch {
            _activityResource.value = _activityRepository.getActivityItemsByDate(date)
        }
    }

    /**
     * Method which selects an activity to show it on the activity detail page.
     * @author Rowen Zaal.
     */
    fun selectActivity(activity: Activity) {
        _selectedActivity.value = activity
    }

    /**
     * Method which selects an activity item to show it on the activity home page.
     * @author Soumaya ikli.
     */

    init {
        loadLatestActivity()
    }

    fun loadLatestActivity(date: Date = Date()) {
        viewModelScope.launch {
            _latestActivity.value = Resource.Loading()
            _latestActivity.value = _activityRepository.getLatestActivityItems(date = date)
        }
    }

}