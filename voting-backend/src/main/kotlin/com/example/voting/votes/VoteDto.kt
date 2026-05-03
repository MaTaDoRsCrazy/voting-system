package com.example.voting.votes

import jakarta.validation.constraints.NotEmpty

data class VoteRequest(
    @field:NotEmpty
    val optionIds: List<Long>
)

data class VoteResponse(
    val message: String = "Vote accepted"
)

data class ResultOptionResponse(
    val optionId: Long,
    val text: String,
    val votes: Long,
    val percent: Double
)

data class PollResultResponse(
    val pollId: Long,
    val totalVotes: Long,
    val options: List<ResultOptionResponse>
)
