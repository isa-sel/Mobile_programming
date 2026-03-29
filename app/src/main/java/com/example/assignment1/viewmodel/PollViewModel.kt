package com.example.assignment1.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import com.example.assignment1.model.Poll
import com.example.assignment1.model.PollOption

class PollViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        PollUiState(
            polls = samplePolls()
        )
    )
    val uiState: StateFlow<PollUiState> = _uiState.asStateFlow()

    fun onQuestionChange(value: String) {
        _uiState.update {
            it.copy(
                questionInput = value,
                questionError = null
            )
        }
    }

    fun onOptionOneChange(value: String) {
        _uiState.update {
            it.copy(
                optionOneInput = value,
                optionsError = null
            )
        }
    }

    fun onOptionTwoChange(value: String) {
        _uiState.update {
            it.copy(
                optionTwoInput = value,
                optionsError = null
            )
        }
    }

    fun selectPoll(pollId: Int) {
        val poll = _uiState.value.polls.find { it.id == pollId }
        _uiState.update { it.copy(selectedPoll = poll) }
    }

    fun addPoll() {
        val question = _uiState.value.questionInput.trim()
        val option1 = _uiState.value.optionOneInput.trim()
        val option2 = _uiState.value.optionTwoInput.trim()

        var questionError: String? = null
        var optionsError: String? = null

        if (question.isBlank()) {
            questionError = "Question is required"
        }

        if (option1.isBlank() || option2.isBlank()) {
            optionsError = "Both options are required"
        }

        if (questionError != null || optionsError != null) {
            _uiState.update {
                it.copy(
                    questionError = questionError,
                    optionsError = optionsError
                )
            }
            return
        }

        val newPoll = Poll(
            id = (_uiState.value.polls.maxOfOrNull { it.id } ?: 0) + 1,
            question = question,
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

        val updatedSelectedPoll = updatedPolls.find { it.id == _uiState.value.selectedPoll?.id }

        _uiState.update {
            it.copy(
                polls = updatedPolls,
                selectedPoll = updatedSelectedPoll
            )
        }
    }

    fun isCreatePollValid(): Boolean {
        return _uiState.value.questionInput.trim().isNotEmpty() &&
                _uiState.value.optionOneInput.trim().isNotEmpty() &&
                _uiState.value.optionTwoInput.trim().isNotEmpty()
    }

    private fun samplePolls(): List<Poll> {
        return listOf(
            Poll(
                id = 1,
                question = "What is your favorite mobile platform?",
                options = listOf(
                    PollOption(id = 1, text = "Android", votes = 3),
                    PollOption(id = 2, text = "iOS", votes = 2)
                )
            ),
            Poll(
                id = 2,
                question = "Which feature matters most?",
                options = listOf(
                    PollOption(id = 1, text = "Design", votes = 1),
                    PollOption(id = 2, text = "Performance", votes = 4)
                )
            )
        )
    }
}