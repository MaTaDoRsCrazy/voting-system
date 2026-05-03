package com.example.votingmobile.presentation.auth

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.votingmobile.data.repository.AuthRepository
import kotlinx.coroutines.launch

class RegisterViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {
    var fullName by mutableStateOf("")
        private set
    var email by mutableStateOf("")
        private set
    var password by mutableStateOf("")
        private set
    var isLoading by mutableStateOf(false)
        private set
    var error by mutableStateOf<String?>(null)
        private set

    fun onFullNameChanged(value: String) {
        fullName = value
    }

    fun onEmailChanged(value: String) {
        email = value
    }

    fun onPasswordChanged(value: String) {
        password = value
    }

    fun register(onSuccess: () -> Unit) {
        viewModelScope.launch {
            try {
                isLoading = true
                error = null
                authRepository.register(fullName = fullName, email = email, password = password)
                onSuccess()
            } catch (caught: Exception) {
                error = caught.message ?: "Unable to register"
            } finally {
                isLoading = false
            }
        }
    }
}
