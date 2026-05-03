package com.example.votingmobile.presentation.polls

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.votingmobile.data.repository.PollRepository
import com.example.votingmobile.domain.model.Poll
import kotlinx.coroutines.launch

class PollListViewModel(
    private val pollRepository: PollRepository
) : ViewModel() {
    var polls by mutableStateOf<List<Poll>>(emptyList())
        private set
    var isLoading by mutableStateOf(true)
        private set
    var error by mutableStateOf<String?>(null)
        private set

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            try {
                isLoading = true
                error = null
                polls = pollRepository.getPolls()
            } catch (caught: Exception) {
                error = caught.message ?: "Unable to load polls"
            } finally {
                isLoading = false
            }
        }
    }
}
