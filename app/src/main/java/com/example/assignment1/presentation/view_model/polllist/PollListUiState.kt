package com.example.assignment1.presentation.view_model.polllist

import com.example.assignment1.model.Poll

sealed interface PollListUiState {
    data object Init : PollListUiState
    data object Loading : PollListUiState
    data class Success(val polls: List<Poll>) : PollListUiState
    data class Error(val message: String) : PollListUiState
}