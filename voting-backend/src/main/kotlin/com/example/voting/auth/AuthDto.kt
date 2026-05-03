package com.example.voting.auth

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class RegisterRequest(
    @field:Email
    @field:NotBlank
    val email: String,

    @field:Size(min = 6)
    val password: String,

    @field:NotBlank
    val fullName: String
)

data class LoginRequest(
    @field:Email
    @field:NotBlank
    val email: String,

    @field:NotBlank
    val password: String
)

data class AuthResponse(
    val accessToken: String,
    val refreshToken: String,
    val tokenType: String = "Bearer",
    val user: CurrentUserResponse
)

data class RefreshTokenRequest(
    @field:NotBlank
    val refreshToken: String
)

data class LogoutResponse(
    val message: String = "Logged out"
)

data class CurrentUserResponse(
    val id: Long,
    val email: String,
    val fullName: String,
    val role: String,
    val status: String
)
