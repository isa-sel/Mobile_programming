package com.example.assignment1.presentation.view_model.remotepoll

import com.example.assignment1.model.RemotePost

sealed interface RemotePostUiState {
    data object Init : RemotePostUiState
    data object Loading : RemotePostUiState
    data class Success(val posts: List<RemotePost>) : RemotePostUiState
    data class Error(val message: String) : RemotePostUiState
}