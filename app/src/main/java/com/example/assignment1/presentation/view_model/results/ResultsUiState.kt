package com.example.assignment1.presentation.view_model.results

import com.example.assignment1.model.Poll

sealed interface ResultsUiState {
    data object Init : ResultsUiState
    data object Loading : ResultsUiState
    data class Success(val polls: List<Poll>) : ResultsUiState
    data class Error(val message: String) : ResultsUiState
}