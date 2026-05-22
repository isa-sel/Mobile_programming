package com.example.assignment1.presentation.view_model.pollresults

import com.example.assignment1.model.Poll

sealed interface PollResultsUiState {
    data object Init : PollResultsUiState
    data object Loading : PollResultsUiState
    data class Success(val poll: Poll) : PollResultsUiState
    data class Error(val message: String) : PollResultsUiState
}