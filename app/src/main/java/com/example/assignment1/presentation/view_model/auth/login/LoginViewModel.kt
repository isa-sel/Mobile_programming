package com.example.assignment1.presentation.view_model.auth.login

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.assignment1.model.repository.auth.AuthRepository
import com.example.assignment1.presentation.util.GoogleAuthClient
import com.example.assignment1.presentation.view_model.auth.AuthUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val googleAuthClient: GoogleAuthClient
) : ViewModel() {

    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Init)
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            try {
                if (email.isBlank() || password.isBlank()) {
                    _uiState.value = AuthUiState.Error("Email and password are required")
                    return@launch
                }
                val user = authRepository.login(email.trim(), password)
                _uiState.value = AuthUiState.Success(isLoggedIn = user != null)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = AuthUiState.Error(e.message ?: "Login failed")
            }
        }
    }

    fun onGoogleLoginClick(context: Context) {
        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            try {
                val idToken = googleAuthClient.getGoogleIdToken(context)
                val user = authRepository.signInWithGoogle(idToken)
                _uiState.value = AuthUiState.Success(isLoggedIn = user != null)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = AuthUiState.Error(e.message ?: "Google sign-in failed")
            }
        }
    }

    fun resetUiState() {
        _uiState.value = AuthUiState.Init
    }
}