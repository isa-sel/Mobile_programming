package com.example.assignment1.presentation.view_model.firestorepoll

import com.example.assignment1.model.FirestorePoll

sealed interface FirestorePollUiState {
    data object Init : FirestorePollUiState
    data object Loading : FirestorePollUiState
    data class Success(val polls: List<FirestorePoll>) : FirestorePollUiState
    data class Error(val message: String) : FirestorePollUiState
}