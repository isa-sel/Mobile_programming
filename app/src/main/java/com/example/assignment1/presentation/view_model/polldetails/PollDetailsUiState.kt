package com.example.assignment1.presentation.view_model.polldetails

import com.example.assignment1.model.Poll

sealed interface PollDetailsUiState {
    data object Init : PollDetailsUiState
    data object Loading : PollDetailsUiState
    data class Success(val poll: Poll, val hasVoted: Boolean) : PollDetailsUiState
    data class Error(val message: String) : PollDetailsUiState
}