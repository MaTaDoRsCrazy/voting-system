package com.example.votingmobile.data.dto

data class RegisterRequestDto(
    val email: String,
    val password: String,
    val fullName: String
)

data class LoginRequestDto(
    val email: String,
    val password: String
)

data class RefreshTokenRequestDto(
    val refreshToken: String
)

data class LogoutRequestDto(
    val refreshToken: String
)

data class AuthResponseDto(
    val accessToken: String,
    val refreshToken: String,
    val tokenType: String,
    val user: CurrentUserDto
)

data class CurrentUserDto(
    val id: Long,
    val email: String,
    val fullName: String,
    val role: String,
    val status: String
)
