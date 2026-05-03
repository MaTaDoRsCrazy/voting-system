package com.example.votingmobile.presentation.vote

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.votingmobile.data.repository.PollRepository
import com.example.votingmobile.domain.model.Poll
import com.example.votingmobile.domain.model.PollType
import kotlinx.coroutines.launch

class VoteViewModel(
    private val pollRepository: PollRepository
) : ViewModel() {
    var poll by mutableStateOf<Poll?>(null)
        private set
    val selectedOptionIds = mutableStateListOf<Long>()
    var isLoading by mutableStateOf(false)
        private set
    var isSubmitting by mutableStateOf(false)
        private set
    var error by mutableStateOf<String?>(null)
        private set

    fun load(pollId: Long) {
        if (poll?.id == pollId) return
        viewModelScope.launch {
            try {
                isLoading = true
                error = null
                selectedOptionIds.clear()
                poll = pollRepository.getPoll(pollId)
            } catch (caught: Exception) {
                error = caught.message ?: "Unable to load poll"
            } finally {
                isLoading = false
            }
        }
    }

    fun toggleOption(optionId: Long) {
        val currentPoll = poll ?: return
        if (currentPoll.type == PollType.SINGLE_CHOICE) {
            selectedOptionIds.clear()
            selectedOptionIds.add(optionId)
            return
        }

        if (selectedOptionIds.contains(optionId)) {
            selectedOptionIds.remove(optionId)
        } else {
            selectedOptionIds.add(optionId)
        }
    }

    fun submit(onSuccess: () -> Unit) {
        val currentPoll = poll ?: return
        viewModelScope.launch {
            try {
                isSubmitting = true
                error = null
                pollRepository.vote(currentPoll.id, selectedOptionIds.toList())
                onSuccess()
            } catch (caught: Exception) {
                error = caught.message ?: "Unable to submit vote"
            } finally {
                isSubmitting = false
            }
        }
    }
}
