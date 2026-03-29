package com.example.assignment1.viewmodel

import com.example.assignment1.model.Poll

data class PollUiState(
    val polls: List<Poll> = emptyList(),
    val questionInput: String = "",
    val optionOneInput: String = "",
    val optionTwoInput: String = "",
    val questionError: String? = null,
    val optionsError: String? = null,
    val selectedPoll: Poll? = null
)