package com.example.assignment1.presentation.view_model.results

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
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ResultsViewModel @Inject constructor(
    private val pollRepository: PollRepository,
    private val categoryRepository: CategoryRepository,
    private val pollOptionRepository: PollOptionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<ResultsUiState>(ResultsUiState.Init)
    val uiState: StateFlow<ResultsUiState> = _uiState.asStateFlow()

    init {
        loadResults()
    }

    fun loadResults() {
        viewModelScope.launch {
            _uiState.value = ResultsUiState.Loading
            try {
                pollRepository.getAllPollsWithOptions().collect { pollsWithOptions ->
                    val polls = pollsWithOptions.map { pollWithOptions ->
                        val category = categoryRepository.getCategoryById(
                            pollWithOptions.poll.categoryId
                        )
                        val optionsWithCounts = pollOptionRepository
                            .getOptionsWithVoteCounts(pollWithOptions.poll.pollId).first()
                        Poll(
                            id = pollWithOptions.poll.pollId,
                            question = pollWithOptions.poll.question,
                            category = category?.name ?: "General",
                            options = optionsWithCounts.map {
                                PollOption(id = it.optionId, text = it.text, votes = it.voteCount)
                            }
                        )
                    }
                    _uiState.value = ResultsUiState.Success(polls = polls)
                }
            } catch (e: Exception) {
                _uiState.value = ResultsUiState.Error(e.message ?: "Unknown error")
            }
        }
    }
}