package com.example.votingmobile

import com.example.votingmobile.data.api.ApiClient
import com.example.votingmobile.data.repository.AuthRepository
import com.example.votingmobile.data.repository.PollRepository
import com.example.votingmobile.data.storage.SessionStorage

class AppContainer(
    val sessionStorage: SessionStorage
) {
    private val apiClient = ApiClient(sessionStorage)

    val authRepository = AuthRepository(
        authApi = apiClient.authApi,
        sessionStorage = sessionStorage
    )

    val pollRepository = PollRepository(
        pollApi = apiClient.pollApi
    )
}
