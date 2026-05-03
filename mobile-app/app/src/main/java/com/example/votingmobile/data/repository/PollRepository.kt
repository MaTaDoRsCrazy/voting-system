package com.example.votingmobile.data.repository

import com.example.votingmobile.data.api.PollApi
import com.example.votingmobile.data.dto.PollResponseDto
import com.example.votingmobile.data.dto.PollResultResponseDto
import com.example.votingmobile.data.dto.ResultOptionDto
import com.example.votingmobile.data.dto.VoteRequestDto
import com.example.votingmobile.domain.model.Poll
import com.example.votingmobile.domain.model.PollOption
import com.example.votingmobile.domain.model.PollResult
import com.example.votingmobile.domain.model.PollStatus
import com.example.votingmobile.domain.model.PollType
import com.example.votingmobile.domain.model.ResultOption

class PollRepository(
    private val pollApi: PollApi
) {
    suspend fun getPolls(): List<Poll> = pollApi.getPolls().map { it.toModel() }

    suspend fun getPoll(id: Long): Poll = pollApi.getPoll(id).toModel()

    suspend fun vote(id: Long, optionIds: List<Long>): String =
        pollApi.vote(id, VoteRequestDto(optionIds)).message

    suspend fun getResults(id: Long): PollResult = pollApi.getResults(id).toModel()
}

private fun PollResponseDto.toModel(): Poll = Poll(
    id = id,
    title = title,
    description = description,
    type = PollType.valueOf(type),
    status = PollStatus.valueOf(status),
    isAnonymous = isAnonymous,
    isPublic = isPublic,
    showResults = showResults,
    showResultsAfterFinish = showResultsAfterFinish,
    startsAt = startsAt,
    endsAt = endsAt,
    options = options.map { option ->
        PollOption(
            id = option.id,
            text = option.text,
            sortOrder = option.sortOrder
        )
    },
    alreadyVoted = alreadyVoted
)

private fun PollResultResponseDto.toModel(): PollResult = PollResult(
    pollId = pollId,
    totalVotes = totalVotes,
    options = options.map(ResultOptionDto::toModel)
)

private fun ResultOptionDto.toModel(): ResultOption = ResultOption(
    optionId = optionId,
    text = text,
    votes = votes,
    percent = percent
)
