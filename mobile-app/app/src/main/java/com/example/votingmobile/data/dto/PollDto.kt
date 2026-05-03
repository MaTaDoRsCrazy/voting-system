package com.example.votingmobile.data.dto

data class PollOptionDto(
    val id: Long,
    val text: String,
    val sortOrder: Int
)

data class PollResponseDto(
    val id: Long,
    val title: String,
    val description: String?,
    val type: String,
    val status: String,
    val isAnonymous: Boolean,
    val isPublic: Boolean,
    val showResults: Boolean,
    val showResultsAfterFinish: Boolean,
    val startsAt: String,
    val endsAt: String,
    val options: List<PollOptionDto>,
    val alreadyVoted: Boolean?
)

data class VoteRequestDto(
    val optionIds: List<Long>
)

data class VoteResponseDto(
    val message: String
)

data class ResultOptionDto(
    val optionId: Long,
    val text: String,
    val votes: Long,
    val percent: Double
)

data class PollResultResponseDto(
    val pollId: Long,
    val totalVotes: Long,
    val options: List<ResultOptionDto>
)
