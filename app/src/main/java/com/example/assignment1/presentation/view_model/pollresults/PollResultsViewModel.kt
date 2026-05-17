package com.example.assignment1.presentation.view_model.pollresults

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.assignment1.model.Poll
import com.example.assignment1.model.PollOption
import com.example.assignment1.model.repository.category.CategoryRepository
import com.example.assignment1.model.repository.poll.PollRepository
import com.example.assignment1.model.repository.polloption.PollOptionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PollResultsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val pollRepository: PollRepository,
    private val categoryRepository: CategoryRepository,
    private val pollOptionRepository: PollOptionRepository
) : ViewModel() {

    private val pollId: Int = savedStateHandle.get<Int>("pollId") ?: -1

    private val _uiState = MutableStateFlow<PollResultsUiState>(PollResultsUiState.Init)
    val uiState: StateFlow<PollResultsUiState> = _uiState.asStateFlow()

    init {
        loadResults()
    }

    fun loadResults() {
        viewModelScope.launch {
            _uiState.value = PollResultsUiState.Loading
            try {
                pollOptionRepository.getOptionsWithVoteCounts(pollId).collect { optionsWithCounts ->
                    val pollWithOptions = pollRepository.getPollWithOptions(pollId)
                    if (pollWithOptions == null) {
                        _uiState.value = PollResultsUiState.Error("Poll not found")
                        return@collect
                    }
                    val category = categoryRepository.getCategoryById(
                        pollWithOptions.poll.categoryId
                    )
                    _uiState.value = PollResultsUiState.Success(
                        poll = Poll(
                            id = pollWithOptions.poll.pollId,
                            question = pollWithOptions.poll.question,
                            category = category?.name ?: "General",
                            options = optionsWithCounts.map {
                                PollOption(id = it.optionId, text = it.text, votes = it.voteCount)
                            }
                        )
                    )
                }
            } catch (e: Exception) {
                _uiState.value = PollResultsUiState.Error(e.message ?: "Failed to load results")
            }
        }
    }
}