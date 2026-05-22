package com.example.assignment1.presentation.view_model.createpoll

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.assignment1.model.data.local.entity.PollEntity
import com.example.assignment1.model.data.local.entity.PollOptionEntity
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
class CreatePollViewModel @Inject constructor(
    private val pollRepository: PollRepository,
    private val categoryRepository: CategoryRepository,
    private val pollOptionRepository: PollOptionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<CreatePollUiState>(CreatePollUiState.Init)
    val uiState: StateFlow<CreatePollUiState> = _uiState.asStateFlow()

    init {
        loadCategories()
    }

    fun loadCategories() {
        viewModelScope.launch {
            _uiState.value = CreatePollUiState.Loading
            try {
                categoryRepository.getAllCategories().collect { categories ->
                    _uiState.value = CreatePollUiState.Success(categories = categories)
                }
            } catch (e: Exception) {
                _uiState.value = CreatePollUiState.Error(e.message ?: "Failed to load categories")
            }
        }
    }

    fun createPoll(question: String, categoryId: Int, options: List<String>) {
        viewModelScope.launch {
            try {
                if (question.isBlank()) {
                    _uiState.value = CreatePollUiState.Error("Question cannot be empty")
                    return@launch
                }
                if (options.size < 2) {
                    _uiState.value = CreatePollUiState.Error("At least 2 options are required")
                    return@launch
                }
                val pollId = pollRepository.insertPoll(
                    PollEntity(question = question, categoryId = categoryId)
                )
                options.forEach { optionText ->
                    pollOptionRepository.insertOption(
                        PollOptionEntity(pollId = pollId.toInt(), text = optionText)
                    )
                }
                _uiState.value = CreatePollUiState.PollCreated
            } catch (e: Exception) {
                _uiState.value = CreatePollUiState.Error(e.message ?: "Failed to create poll")
            }
        }
    }
}