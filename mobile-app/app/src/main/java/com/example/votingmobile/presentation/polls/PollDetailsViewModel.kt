package com.example.votingmobile.presentation.polls

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.votingmobile.data.repository.PollRepository
import com.example.votingmobile.domain.model.Poll
import kotlinx.coroutines.launch

class PollDetailsViewModel(
    private val pollRepository: PollRepository
) : ViewModel() {
    var poll by mutableStateOf<Poll?>(null)
        private set
    var isLoading by mutableStateOf(false)
        private set
    var error by mutableStateOf<String?>(null)
        private set

    fun load(pollId: Long) {
        if (poll?.id == pollId) return
        viewModelScope.launch {
            try {
                isLoading = true
                error = null
                poll = pollRepository.getPoll(pollId)
            } catch (caught: Exception) {
                error = caught.message ?: "Unable to load poll"
            } finally {
                isLoading = false
            }
        }
    }
}
