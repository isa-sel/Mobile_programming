package com.example.assignment1.presentation.view_model.polldetails

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.assignment1.model.Poll
import com.example.assignment1.model.PollOption
import com.example.assignment1.model.data.local.entity.VoteEntity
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
class PollDetailsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val pollRepository: PollRepository,
    private val categoryRepository: CategoryRepository,
    private val pollOptionRepository: PollOptionRepository,
    private val voteRepository: VoteRepository
) : ViewModel() {

    private val pollId: Int = savedStateHandle.get<Int>("pollId") ?: -1
    private val userId: Int = 1

    private val _uiState = MutableStateFlow<PollDetailsUiState>(PollDetailsUiState.Init)
    val uiState: StateFlow<PollDetailsUiState> = _uiState.asStateFlow()

    init {
        loadPollDetails()
    }

    fun loadPollDetails() {
        viewModelScope.launch {
            _uiState.value = PollDetailsUiState.Loading
            try {
                pollOptionRepository.getOptionsWithVoteCounts(pollId).collect { optionsWithCounts ->
                    val pollWithOptions = pollRepository.getPollWithOptions(pollId)
                    if (pollWithOptions == null) {
                        _uiState.value = PollDetailsUiState.Error("Poll not found")
                        return@collect
                    }
                    val category = categoryRepository.getCategoryById(pollWithOptions.poll.categoryId)
                    val existingVote = voteRepository.getUserVoteForPoll(userId, pollId)
                    _uiState.value = PollDetailsUiState.Success(
                        poll = Poll(
                            id = pollWithOptions.poll.pollId,
                            question = pollWithOptions.poll.question,
                            category = category?.name ?: "General",
                            options = optionsWithCounts.map {
                                PollOption(id = it.optionId, text = it.text, votes = it.voteCount)
                            }
                        ),
                        hasVoted = existingVote != null
                    )
                }
            } catch (e: Exception) {
                _uiState.value = PollDetailsUiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun vote(optionId: Int) {
        viewModelScope.launch {
            try {
                val existingVote = voteRepository.getUserVoteForPoll(userId, pollId)
                if (existingVote == null) {
                    voteRepository.insertVote(VoteEntity(optionId = optionId, userId = userId))
                    loadPollDetails()
                }
            } catch (e: Exception) {
                _uiState.value = PollDetailsUiState.Error(e.message ?: "Failed to vote")
            }
        }
    }
}