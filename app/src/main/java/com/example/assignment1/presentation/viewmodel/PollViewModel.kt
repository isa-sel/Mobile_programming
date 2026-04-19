package com.example.assignment1.presentation.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import com.example.assignment1.model.HardcodedData
import com.example.assignment1.model.Poll
import com.example.assignment1.model.PollOption

class PollViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        PollUiState(polls = HardcodedData.samplePolls)
    )
    val uiState: StateFlow<PollUiState> = _uiState.asStateFlow()

    fun onSearchQueryChange(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun onCategorySelected(category: String) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun onQuestionChange(value: String) {
        _uiState.update { it.copy(questionInput = value, questionError = null) }
    }

    fun onOptionOneChange(value: String) {
        _uiState.update { it.copy(optionOneInput = value, optionsError = null) }
    }

    fun onOptionTwoChange(value: String) {
        _uiState.update { it.copy(optionTwoInput = value, optionsError = null) }
    }

    fun selectPoll(pollId: Int) {
        _uiState.update { it.copy(selectedPollId = pollId) }
    }

    fun addPoll() {
        val state = _uiState.value
        val question = state.questionInput.trim()
        val option1 = state.optionOneInput.trim()
        val option2 = state.optionTwoInput.trim()

        var questionError: String? = null
        var optionsError: String? = null

        if (question.isBlank()) questionError = "Question is required"
        if (option1.isBlank() || option2.isBlank()) optionsError = "Both options are required"

        if (questionError != null || optionsError != null) {
            _uiState.update { it.copy(questionError = questionError, optionsError = optionsError) }
            return
        }

        val newPoll = Poll(
            id = (state.polls.maxOfOrNull { it.id } ?: 0) + 1,
            question = question,
            category = "General",
            options = listOf(
                PollOption(id = 1, text = option1, votes = 0),
                PollOption(id = 2, text = option2, votes = 0)
            )
        )

        _uiState.update {
            it.copy(
                polls = it.polls + newPoll,
                questionInput = "",
                optionOneInput = "",
                optionTwoInput = "",
                questionError = null,
                optionsError = null
            )
        }
    }

    fun vote(pollId: Int, optionId: Int) {
        val updatedPolls = _uiState.value.polls.map { poll ->
            if (poll.id == pollId) {
                poll.copy(
                    options = poll.options.map { option ->
                        if (option.id == optionId) option.copy(votes = option.votes + 1)
                        else option
                    }
                )
            } else poll
        }
        _uiState.update { it.copy(polls = updatedPolls) }
    }
}