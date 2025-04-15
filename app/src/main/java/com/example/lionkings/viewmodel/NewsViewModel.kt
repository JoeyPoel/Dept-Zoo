package com.example.lionkings.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.lionkings.data.api.util.DummyNewsData
import com.example.lionkings.repository.NewsRepository
import kotlinx.coroutines.launch

class NewsViewModel(application: Application): AndroidViewModel(application) {
    private val _newsRepository = NewsRepository()
    private val _dummyNewsData = DummyNewsData()

    fun addDummyNewsToFirestore() {
        viewModelScope.launch {
            _dummyNewsData.seed(_newsRepository)
        }
    }
}