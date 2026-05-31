package com.example.assignment1.presentation.view_model.auth

sealed interface AuthUiState {
    data object Init : AuthUiState
    data object Loading : AuthUiState
    data class Success(val isLoggedIn: Boolean) : AuthUiState
    data class Error(val message: String) : AuthUiState
}