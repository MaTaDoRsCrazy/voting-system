package com.example.votingmobile.data.api

import com.example.votingmobile.data.dto.AuthResponseDto
import com.example.votingmobile.data.dto.CurrentUserDto
import com.example.votingmobile.data.dto.LoginRequestDto
import com.example.votingmobile.data.dto.LogoutRequestDto
import com.example.votingmobile.data.dto.RefreshTokenRequestDto
import com.example.votingmobile.data.dto.RegisterRequestDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface AuthApi {
    @POST("/api/auth/register")
    suspend fun register(@Body request: RegisterRequestDto): AuthResponseDto

    @POST("/api/auth/login")
    suspend fun login(@Body request: LoginRequestDto): AuthResponseDto

    @POST("/api/auth/refresh")
    suspend fun refresh(@Body request: RefreshTokenRequestDto): AuthResponseDto

    @POST("/api/auth/logout")
    suspend fun logout(@Body request: LogoutRequestDto)

    @GET("/api/auth/me")
    suspend fun me(): CurrentUserDto
}
