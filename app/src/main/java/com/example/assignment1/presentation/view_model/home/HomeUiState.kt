package com.example.assignment1.presentation.view_model.home

import com.example.assignment1.model.Poll

sealed interface HomeUiState {
    data object Init : HomeUiState
    data object Loading : HomeUiState
    data class Success(val polls: List<Poll>, val totalVotes: Int) : HomeUiState
    data class Error(val message: String) : HomeUiState
}