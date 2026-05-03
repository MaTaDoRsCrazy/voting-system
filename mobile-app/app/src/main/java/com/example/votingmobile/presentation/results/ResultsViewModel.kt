package com.example.votingmobile.presentation.results

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.votingmobile.data.repository.PollRepository
import com.example.votingmobile.domain.model.Poll
import com.example.votingmobile.domain.model.PollResult
import kotlinx.coroutines.launch

class ResultsViewModel(
    private val pollRepository: PollRepository
) : ViewModel() {
    var poll by mutableStateOf<Poll?>(null)
        private set
    var results by mutableStateOf<PollResult?>(null)
        private set
    var isLoading by mutableStateOf(false)
        private set
    var error by mutableStateOf<String?>(null)
        private set

    fun load(pollId: Long) {
        if (results?.pollId == pollId) return
        viewModelScope.launch {
            try {
                isLoading = true
                error = null
                poll = pollRepository.getPoll(pollId)
                results = pollRepository.getResults(pollId)
            } catch (caught: Exception) {
                error = caught.message ?: "Unable to load results"
            } finally {
                isLoading = false
            }
        }
    }
}
