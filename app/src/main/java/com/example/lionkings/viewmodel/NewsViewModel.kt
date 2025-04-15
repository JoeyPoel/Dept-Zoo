package com.example.lionkings.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.lionkings.data.api.util.DummyNewsData
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.News
import com.example.lionkings.repository.NewsRepository
import kotlinx.coroutines.launch

class NewsViewModel(application: Application): AndroidViewModel(application) {
    private val _newsRepository = NewsRepository()
    private val _dummyNewsData = DummyNewsData()

    private val _newsResource: MutableLiveData<Resource<List<News>>> = MutableLiveData(Resource.Empty())

    val newsResource: LiveData<Resource<List<News>>>
        get() = _newsResource

    /**
     * Inserts dummy data into the firestore database.
     * @note: On default this function will not be used.
     * @author Rowen Zaal.
     */
    fun addDummyNewsToFirestore() {
        viewModelScope.launch {
            _dummyNewsData.seed(_newsRepository)
        }
    }

    /**
     * Retrieves all news items from the NewsRepository.
     * @author Rowen Zaal.
     */
    fun getAllNewsItems() {
        _newsResource.value = Resource.Loading()

        viewModelScope.launch {
            _newsResource.value = _newsRepository.getAllNewsItems()
        }
    }
}