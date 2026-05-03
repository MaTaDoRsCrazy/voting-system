package com.example.votingmobile.presentation.profile

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.votingmobile.data.repository.AuthRepository
import com.example.votingmobile.domain.model.AppUser
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {
    var user by mutableStateOf<AppUser?>(null)
        private set
    var isLoading by mutableStateOf(true)
        private set
    var error by mutableStateOf<String?>(null)
        private set

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            try {
                isLoading = true
                error = null
                user = authRepository.currentUser()
            } catch (caught: Exception) {
                error = caught.message ?: "Unable to load profile"
            } finally {
                isLoading = false
            }
        }
    }

    fun logout(onLoggedOut: () -> Unit) {
        viewModelScope.launch {
            authRepository.logout()
            onLoggedOut()
        }
    }
}
