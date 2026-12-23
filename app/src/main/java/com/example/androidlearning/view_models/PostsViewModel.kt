package com.example.androidlearning.view_models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidlearning.network.PostDto
import com.example.androidlearning.repository.PostRepository
import com.example.androidlearning.sealed_classes.UiState
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PostsViewModel(
    private val repository: PostRepository
) : ViewModel() {

    private val _postsState = MutableStateFlow<UiState<List<PostDto>>>(UiState.Loading)
    val postsState: StateFlow<UiState<List<PostDto>>> = _postsState.asStateFlow()
    private val _events = MutableSharedFlow<String>()
    val events = _events.asSharedFlow()

    init {
        fetchPosts()
    }

    fun fetchPosts(page: Int = 1) {
        viewModelScope.launch {
            _postsState.value = UiState.Loading
            repository.getPosts(page = page)
                .onSuccess { posts -> _postsState.value = UiState.Success(posts) }
                .onFailure { error ->
                    _postsState.value = UiState.Error(error.message ?: "Unknown error")
                }
        }
    }

    fun fetchPostById(id: Int) {
        viewModelScope.launch {
            repository.getPostById(id)
                .onSuccess { post -> _events.emit("Fetched #${post.id}: ${post.title}") }
                .onFailure { error -> _events.emit("Error: ${error.message}") }
        }
    }

    fun createSamplePost() {
        viewModelScope.launch {
            val newPost = PostDto(id = 0, userId = 1, title = "Hello Retrofit", body = "Testing POST")
            repository.createPost(newPost)
                .onSuccess { created -> _events.emit("Created #${created.id}: ${created.title}") }
                .onFailure { error -> _events.emit("Error: ${error.message}") }
        }
    }
}