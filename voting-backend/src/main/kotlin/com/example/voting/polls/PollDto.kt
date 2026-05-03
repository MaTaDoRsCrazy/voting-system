package com.example.voting.polls

import jakarta.validation.constraints.Future
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.Size
import java.time.Instant

data class PollOptionResponse(
    val id: Long,
    val text: String,
    val sortOrder: Int
)

data class PollResponse(
    val id: Long,
    val title: String,
    val description: String?,
    val type: PollType,
    val status: PollStatus,
    val isAnonymous: Boolean,
    val isPublic: Boolean,
    val showResults: Boolean,
    val showResultsAfterFinish: Boolean,
    val startsAt: Instant,
    val endsAt: Instant,
    val options: List<PollOptionResponse>,
    val alreadyVoted: Boolean? = null
)

data class CreatePollRequest(
    @field:NotBlank
    val title: String,
    val description: String? = null,
    val type: PollType = PollType.SINGLE_CHOICE,
    val isAnonymous: Boolean = false,
    val isPublic: Boolean = true,
    val showResults: Boolean = true,
    val showResultsAfterFinish: Boolean = false,
    val startsAt: Instant,
    @field:Future
    val endsAt: Instant,
    @field:NotEmpty
    @field:Size(min = 2)
    val options: List<String>
)

data class UpdatePollRequest(
    @field:NotBlank
    val title: String,
    val description: String? = null,
    val type: PollType = PollType.SINGLE_CHOICE,
    val isAnonymous: Boolean = false,
    val isPublic: Boolean = true,
    val showResults: Boolean = true,
    val showResultsAfterFinish: Boolean = false,
    val startsAt: Instant,
    @field:Future
    val endsAt: Instant,
    @field:NotEmpty
    @field:Size(min = 2)
    val options: List<String>
)
