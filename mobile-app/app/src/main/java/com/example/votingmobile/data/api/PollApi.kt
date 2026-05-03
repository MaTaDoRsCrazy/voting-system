package com.example.votingmobile.data.api

import com.example.votingmobile.data.dto.PollResponseDto
import com.example.votingmobile.data.dto.PollResultResponseDto
import com.example.votingmobile.data.dto.VoteRequestDto
import com.example.votingmobile.data.dto.VoteResponseDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface PollApi {
    @GET("/api/polls")
    suspend fun getPolls(): List<PollResponseDto>

    @GET("/api/polls/{id}")
    suspend fun getPoll(@Path("id") id: Long): PollResponseDto

    @POST("/api/polls/{id}/vote")
    suspend fun vote(@Path("id") id: Long, @Body request: VoteRequestDto): VoteResponseDto

    @GET("/api/polls/{id}/results")
    suspend fun getResults(@Path("id") id: Long): PollResultResponseDto
}
