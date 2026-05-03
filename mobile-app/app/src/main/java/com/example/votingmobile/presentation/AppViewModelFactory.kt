package com.example.votingmobile.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.votingmobile.AppContainer
import com.example.votingmobile.presentation.auth.LoginViewModel
import com.example.votingmobile.presentation.auth.RegisterViewModel
import com.example.votingmobile.presentation.polls.PollDetailsViewModel
import com.example.votingmobile.presentation.polls.PollListViewModel
import com.example.votingmobile.presentation.profile.ProfileViewModel
import com.example.votingmobile.presentation.results.ResultsViewModel
import com.example.votingmobile.presentation.vote.VoteViewModel

class AppViewModelFactory(
    private val container: AppContainer
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when (modelClass) {
            LoginViewModel::class.java -> LoginViewModel(container.authRepository) as T
            RegisterViewModel::class.java -> RegisterViewModel(container.authRepository) as T
            PollListViewModel::class.java -> PollListViewModel(container.pollRepository) as T
            PollDetailsViewModel::class.java -> PollDetailsViewModel(container.pollRepository) as T
            VoteViewModel::class.java -> VoteViewModel(container.pollRepository) as T
            ResultsViewModel::class.java -> ResultsViewModel(container.pollRepository) as T
            ProfileViewModel::class.java -> ProfileViewModel(container.authRepository) as T
            else -> error("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
