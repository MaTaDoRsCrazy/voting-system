package com.example.votingmobile.domain.model

enum class PollType {
    SINGLE_CHOICE,
    MULTIPLE_CHOICE
}

enum class PollStatus {
    DRAFT,
    ACTIVE,
    FINISHED,
    ARCHIVED
}

data class AppUser(
    val id: Long,
    val email: String,
    val fullName: String,
    val role: String,
    val status: String
)

data class PollOption(
    val id: Long,
    val text: String,
    val sortOrder: Int
)

data class Poll(
    val id: Long,
    val title: String,
    val description: String?,
    val type: PollType,
    val status: PollStatus,
    val isAnonymous: Boolean,
    val isPublic: Boolean,
    val showResults: Boolean,
    val showResultsAfterFinish: Boolean,
    val startsAt: String,
    val endsAt: String,
    val options: List<PollOption>,
    val alreadyVoted: Boolean?
)

data class ResultOption(
    val optionId: Long,
    val text: String,
    val votes: Long,
    val percent: Double
)

data class PollResult(
    val pollId: Long,
    val totalVotes: Long,
    val options: List<ResultOption>
)
