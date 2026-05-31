package com.example.assignment1.presentation.view_model.remotepoll

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.assignment1.model.repository.remotepoll.RemotePostRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RemotePostViewModel @Inject constructor(
    private val repository: RemotePostRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<RemotePostUiState>(RemotePostUiState.Init)
    val uiState: StateFlow<RemotePostUiState> = _uiState.asStateFlow()

    init { loadPosts() }

    fun loadPosts() {
        viewModelScope.launch {
            _uiState.value = RemotePostUiState.Loading
            try {
                _uiState.value = RemotePostUiState.Success(repository.getPosts())
            } catch (e: CancellationException) { throw e
            } catch (e: Exception) {
                _uiState.value = RemotePostUiState.Error(e.message ?: "Failed to load posts")
            }
        }
    }

    fun createPost(title: String, body: String) {
        viewModelScope.launch {
            _uiState.value = RemotePostUiState.Loading
            try {
                repository.createPost(userId = 1, title = title, body = body)
                loadPosts()
            } catch (e: CancellationException) { throw e
            } catch (e: Exception) {
                _uiState.value = RemotePostUiState.Error(e.message ?: "Failed to create post")
            }
        }
    }

    fun deletePost(id: Int) {
        viewModelScope.launch {
            _uiState.value = RemotePostUiState.Loading
            try {
                repository.deletePost(id)
                loadPosts()
            } catch (e: CancellationException) { throw e
            } catch (e: Exception) {
                _uiState.value = RemotePostUiState.Error(e.message ?: "Failed to delete post")
            }
        }
    }
}