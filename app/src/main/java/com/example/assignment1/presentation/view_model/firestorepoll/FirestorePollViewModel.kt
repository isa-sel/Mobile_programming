package com.example.assignment1.presentation.view_model.firestorepoll

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.assignment1.model.repository.auth.AuthRepository
import com.example.assignment1.model.repository.poll.FirestorePollRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FirestorePollViewModel @Inject constructor(
    private val firestorePollRepository: FirestorePollRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<FirestorePollUiState>(FirestorePollUiState.Init)
    val uiState: StateFlow<FirestorePollUiState> = _uiState.asStateFlow()

    init {
        loadPolls()
    }

    private fun loadPolls() {
        val userId = authRepository.getCurrentUserId()
        if (userId == null) {
            _uiState.value = FirestorePollUiState.Error("Not signed in")
            return
        }

        viewModelScope.launch {
            _uiState.value = FirestorePollUiState.Loading
            firestorePollRepository.getPolls(userId)
                .catch { e ->
                    _uiState.value = FirestorePollUiState.Error(e.message ?: "Failed to load")
                }
                .collect { polls ->
                    // Real-time: every snapshot from Firestore lands here automatically
                    _uiState.value = FirestorePollUiState.Success(polls)
                }
        }
    }

    fun addPoll(question: String) {
        val userId = authRepository.getCurrentUserId() ?: return
        viewModelScope.launch {
            try {
                firestorePollRepository.addPoll(userId, question.trim())
                // No reload needed — the snapshot listener will push the update automatically
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = FirestorePollUiState.Error(e.message ?: "Failed to add")
            }
        }
    }

    fun deletePoll(pollId: String) {
        viewModelScope.launch {
            try {
                firestorePollRepository.deletePoll(pollId)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = FirestorePollUiState.Error(e.message ?: "Failed to delete")
            }
        }
    }
}