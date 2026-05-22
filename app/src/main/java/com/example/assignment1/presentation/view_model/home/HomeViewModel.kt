package com.example.assignment1.presentation.view_model.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.assignment1.model.Poll
import com.example.assignment1.model.PollOption
import com.example.assignment1.model.repository.category.CategoryRepository
import com.example.assignment1.model.repository.poll.PollRepository
import com.example.assignment1.model.repository.polloption.PollOptionRepository
import com.example.assignment1.model.repository.vote.VoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val pollRepository: PollRepository,
    private val categoryRepository: CategoryRepository,
    private val pollOptionRepository: PollOptionRepository,
    private val voteRepository: VoteRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Init)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadHomeData()
        observeVotes()
    }

    fun loadHomeData() {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading
            try {
                pollRepository.getAllPollsWithOptions().collect { pollsWithOptions ->
                    val totalVotes = voteRepository.getTotalVoteCount().first()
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
                    _uiState.value = HomeUiState.Success(polls = polls, totalVotes = totalVotes)
                }
            } catch (e: Exception) {
                _uiState.value = HomeUiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    private fun observeVotes() {
        viewModelScope.launch {
            voteRepository.getTotalVoteCount().collect { totalVotes ->
                val current = _uiState.value
                if (current is HomeUiState.Success) {
                    _uiState.value = current.copy(totalVotes = totalVotes)
                }
            }
        }
    }
}