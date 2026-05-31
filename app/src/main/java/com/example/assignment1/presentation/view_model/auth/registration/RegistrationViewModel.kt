package com.example.assignment1.presentation.view_model.auth.registration

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.assignment1.model.repository.auth.AuthRepository
import com.example.assignment1.presentation.view_model.auth.AuthUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegistrationViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Init)
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun register(email: String, password: String, confirmPassword: String) {
        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            try {
                if (email.isBlank() || password.isBlank()) {
                    _uiState.value = AuthUiState.Error("Email and password are required")
                    return@launch
                }
                if (password.length < 6) {
                    _uiState.value = AuthUiState.Error("Password must be at least 6 characters")
                    return@launch
                }
                if (password != confirmPassword) {
                    _uiState.value = AuthUiState.Error("Passwords do not match")
                    return@launch
                }
                val user = authRepository.register(email.trim(), password)
                _uiState.value = AuthUiState.Success(isLoggedIn = user != null)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = AuthUiState.Error(e.message ?: "Registration failed")
            }
        }
    }

    fun resetUiState() {
        _uiState.value = AuthUiState.Init
    }
}