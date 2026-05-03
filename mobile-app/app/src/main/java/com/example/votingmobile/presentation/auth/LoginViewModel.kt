package com.example.votingmobile.presentation.auth

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.votingmobile.data.repository.AuthRepository
import kotlinx.coroutines.launch

class LoginViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {
    var email by mutableStateOf("")
        private set
    var password by mutableStateOf("")
        private set
    var isLoading by mutableStateOf(false)
        private set
    var error by mutableStateOf<String?>(null)
        private set

    fun onEmailChanged(value: String) {
        email = value
    }

    fun onPasswordChanged(value: String) {
        password = value
    }

    fun login(onSuccess: () -> Unit) {
        viewModelScope.launch {
            runRequest(onSuccess) {
                authRepository.login(email = email, password = password)
            }
        }
    }

    private suspend fun runRequest(onSuccess: () -> Unit, block: suspend () -> Unit) {
        try {
            isLoading = true
            error = null
            block()
            onSuccess()
        } catch (caught: Exception) {
            error = caught.message ?: "Unable to sign in"
        } finally {
            isLoading = false
        }
    }
}
