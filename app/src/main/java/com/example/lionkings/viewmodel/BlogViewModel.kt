package com.example.lionkings.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Blog
import com.example.lionkings.repository.BlogRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel responsible for managing blog data for the UI layer.
 * Communicates with the BlogRepository to fetch and add blog entries.
 *
 * @author Joey van der Poel
 */
class BlogViewModel(private val repository: BlogRepository = BlogRepository()) : ViewModel() {

    private val _latestBlog = MutableStateFlow<Resource<Blog>>(Resource.Empty())
    val latestBlog: StateFlow<Resource<Blog>> = _latestBlog

    private val _allBlogs = MutableStateFlow<Resource<List<Blog>>>(Resource.Empty())
    val allBlogs: StateFlow<Resource<List<Blog>>> = _allBlogs

    private val _addBlogResult = MutableStateFlow<Resource<Unit>>(Resource.Empty())
    val addBlogResult: StateFlow<Resource<Unit>> = _addBlogResult

    private val _blogById = MutableStateFlow<Resource<Blog>>(Resource.Empty())
    val blogById: StateFlow<Resource<Blog>> = _blogById

    /**
     * Fetches the most recent blog entry from Firestore and stores it in a StateFlow.
     */
    fun fetchLatestBlog() {
        viewModelScope.launch {
            _latestBlog.value = Resource.Loading()
            _latestBlog.value = repository.getLatestBlogItem()
        }
    }

    /**
     * Fetches all blog entries from Firestore, ordered by date descending.
     */
    fun getAllBlogs() {
        viewModelScope.launch {
            _allBlogs.value = Resource.Loading()
            _allBlogs.value = repository.getAllBlogItems()
        }
    }

    /**
     * Adds a new blog entry to the Firestore database.
     *
     * @param blog The blog object to be added.
     */
    fun addBlog(blog: Blog) {
        viewModelScope.launch {
            _addBlogResult.value = Resource.Loading()
            _addBlogResult.value = repository.addBlogItem(blog)
        }
    }

    /**
     * Adds a list of blogs to the Firestore database.
     *
     * @param blog The blog object to be added.
     */
    fun addBlogs(blogs: List<Blog>) {
        viewModelScope.launch {
            blogs.forEach { blog ->
                addBlog(blog)
            }
        }
    }

    /**
     * Fetches the blog by id from Firestore and stores it in a StateFlow.
     */
    suspend fun getBlogById(blogId: String): Resource<Blog> {
        return repository.getBlogById(blogId)
    }

}
