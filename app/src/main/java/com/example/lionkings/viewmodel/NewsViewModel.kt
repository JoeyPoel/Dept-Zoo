package com.example.lionkings.viewmodel

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.lionkings.data.api.util.DummyNewsData
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.News
import com.example.lionkings.repository.NewsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class NewsViewModel(application: Application): AndroidViewModel(application) {
    private val _newsRepository = NewsRepository()
    private val _dummyNewsData = DummyNewsData()

    private val _newsResource: MutableLiveData<Resource<List<News>>> = MutableLiveData(Resource.Empty())
    private val _selectedNewsItem = mutableStateOf<News?>(null)

    private val _latestNews = MutableStateFlow<Resource<List<News>>>(Resource.Empty())
    val latestNews: StateFlow<Resource<List<News>>> = _latestNews

    val newsResource: LiveData<Resource<List<News>>>
        get() = _newsResource

    val selectedNewsItem = _selectedNewsItem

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

    /**
     * Method which selects an news item to show it on the news detail page.
     * @author Rowen Zaal.
     */
    fun selectNewsItem(newsItem: News) {
        _selectedNewsItem.value = newsItem
    }

    /**
     * Method which selects an news item to show it on the news detail page.
     * @author Soumaya ikli.
     */

    init {
        loadLatestNews()
    }

    private fun loadLatestNews() {
        viewModelScope.launch {
            _latestNews.value = Resource.Loading()
            _latestNews.value = _newsRepository.getLatestNewsItems()
        }
    }

}