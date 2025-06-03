package com.example.lionkings.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Notification
import com.example.lionkings.repository.NotificationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class NotificationViewModel : ViewModel() {

    private val repository = NotificationRepository()

    private val _notifications = MutableStateFlow<Resource<List<Notification>>>(Resource.Loading())
    val notifications: StateFlow<Resource<List<Notification>>> = _notifications

    fun loadNotifications() {
        viewModelScope.launch {
            try {
                val result = repository.getAllNotifications()
                _notifications.value = Resource.Success(result)
            } catch (e: Exception) {
                _notifications.value = Resource.Error(e.message ?: "Fout bij laden meldingen")
            }
        }
    }
}