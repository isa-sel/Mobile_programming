package com.example.assignment1.presentation.view_model.createpoll

import com.example.assignment1.model.data.local.entity.CategoryEntity

sealed interface CreatePollUiState {
    data object Init : CreatePollUiState
    data object Loading : CreatePollUiState
    data class Success(val categories: List<CategoryEntity>) : CreatePollUiState
    data object PollCreated : CreatePollUiState
    data class Error(val message: String) : CreatePollUiState
}