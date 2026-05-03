package com.example.votingmobile.data.repository

import com.example.votingmobile.data.api.AuthApi
import com.example.votingmobile.data.dto.CurrentUserDto
import com.example.votingmobile.data.dto.LoginRequestDto
import com.example.votingmobile.data.dto.LogoutRequestDto
import com.example.votingmobile.data.dto.RefreshTokenRequestDto
import com.example.votingmobile.data.dto.RegisterRequestDto
import com.example.votingmobile.data.storage.SessionStorage
import com.example.votingmobile.domain.model.AppUser

class AuthRepository(
    private val authApi: AuthApi,
    private val sessionStorage: SessionStorage
) {
    suspend fun login(email: String, password: String): AppUser {
        val response = authApi.login(LoginRequestDto(email = email.trim(), password = password))
        sessionStorage.saveSession(response)
        return response.user.toModel()
    }

    suspend fun register(fullName: String, email: String, password: String): AppUser {
        val response = authApi.register(
            RegisterRequestDto(
                email = email.trim(),
                password = password,
                fullName = fullName.trim()
            )
        )
        sessionStorage.saveSession(response)
        return response.user.toModel()
    }

    suspend fun refreshIfPossible() {
        val token = sessionStorage.refreshToken() ?: return
        val response = authApi.refresh(RefreshTokenRequestDto(token))
        sessionStorage.saveSession(response)
    }

    suspend fun currentUser(): AppUser = authApi.me().toModel()

    suspend fun logout() {
        val token = sessionStorage.refreshToken()
        if (!token.isNullOrBlank()) {
            runCatching {
                authApi.logout(LogoutRequestDto(token))
            }
        }
        sessionStorage.clear()
    }

    fun hasSession(): Boolean = sessionStorage.hasSession()
}

private fun CurrentUserDto.toModel(): AppUser = AppUser(
    id = id,
    email = email,
    fullName = fullName,
    role = role,
    status = status
)
