package com.example.assignment1.presentation.view_model.polllist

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
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PollListViewModel @Inject constructor(
    private val pollRepository: PollRepository,
    private val categoryRepository: CategoryRepository,
    private val pollOptionRepository: PollOptionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<PollListUiState>(PollListUiState.Init)
    val uiState: StateFlow<PollListUiState> = _uiState.asStateFlow()

    init {
        loadPolls()
    }

    fun loadPolls() {
        viewModelScope.launch {
            _uiState.value = PollListUiState.Loading
            try {
                pollRepository.getAllPollsWithOptions().collect { pollsWithOptions ->
                    val polls = pollsWithOptions.map { pollWithOptions ->
                        val category = categoryRepository.getCategoryById(
                            pollWithOptions.poll.categoryId
                        )
                        val optionsWithCounts = pollOptionRepository
                            .getOptionsWithVoteCounts(pollWithOptions.poll.pollId)
                        Poll(
                            id = pollWithOptions.poll.pollId,
                            question = pollWithOptions.poll.question,
                            category = category?.name ?: "General",
                            options = pollWithOptions.options.map { option ->
                                PollOption(id = option.optionId, text = option.text, votes = 0)
                            }
                        )
                    }
                    _uiState.value = PollListUiState.Success(polls = polls)
                }
            } catch (e: Exception) {
                _uiState.value = PollListUiState.Error(e.message ?: "Unknown error")
            }
        }
    }
}