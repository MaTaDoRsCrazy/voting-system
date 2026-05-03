package com.example.voting.votes

import com.example.voting.common.CurrentUserService
import com.example.voting.polls.PollOptionRepository
import com.example.voting.polls.PollRepository
import com.example.voting.polls.PollStatus
import com.example.voting.polls.PollType
import com.example.voting.users.UserStatus
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.math.BigDecimal
import java.math.RoundingMode
import java.time.Instant

@Service
class VoteService(
    private val pollRepository: PollRepository,
    private val pollOptionRepository: PollOptionRepository,
    private val voteRepository: VoteRepository,
    private val voteItemRepository: VoteItemRepository,
    private val currentUserService: CurrentUserService
) {
    @Transactional
    fun vote(pollId: Long, request: VoteRequest): VoteResponse {
        val user = currentUserService.user()
        require(user.status == UserStatus.ACTIVE) { "User is blocked" }

        val poll = pollRepository.findById(pollId).orElseThrow { NoSuchElementException("Poll not found") }
        val now = Instant.now()
        require(poll.status == PollStatus.ACTIVE) { "Poll is not active" }
        require(!now.isBefore(poll.startsAt) && !now.isAfter(poll.endsAt)) { "Poll is outside voting period" }
        require(!voteRepository.existsByPollIdAndUserId(pollId, requireNotNull(user.id))) { "User has already voted" }

        val selectedIds = request.optionIds.distinct()
        require(selectedIds.isNotEmpty()) { "Select at least one option" }
        if (poll.type == PollType.SINGLE_CHOICE) {
            require(selectedIds.size == 1) { "This poll allows only one option" }
        }

        val options = pollOptionRepository.findByPollIdOrderBySortOrderAsc(pollId)
        val allowedOptionIds = options.map { requireNotNull(it.id) }.toSet()
        require(selectedIds.all { it in allowedOptionIds }) { "One or more options do not belong to this poll" }

        val vote = voteRepository.save(
            VoteEntity(
                pollId = pollId,
                userId = requireNotNull(user.id)
            )
        )
        voteItemRepository.saveAll(
            selectedIds.map { optionId ->
                VoteItemEntity(voteId = requireNotNull(vote.id), optionId = optionId)
            }
        )
        return VoteResponse()
    }

    fun results(pollId: Long): PollResultResponse {
        val poll = pollRepository.findById(pollId).orElseThrow { NoSuchElementException("Poll not found") }
        require(poll.showResults || poll.status == PollStatus.FINISHED) { "Results are hidden" }
        if (poll.showResultsAfterFinish) {
            require(poll.status == PollStatus.FINISHED) { "Results will be available after poll finish" }
        }

        val totalVotes = voteRepository.countByPollId(pollId)
        val counts = voteItemRepository.countOptionsByPollId(pollId).associate { row ->
            val optionId = (row[0] as Number).toLong()
            val count = (row[1] as Number).toLong()
            optionId to count
        }

        val options = pollOptionRepository.findByPollIdOrderBySortOrderAsc(pollId)
        return PollResultResponse(
            pollId = pollId,
            totalVotes = totalVotes,
            options = options.map { option ->
                val votes = counts[requireNotNull(option.id)] ?: 0L
                ResultOptionResponse(
                    optionId = requireNotNull(option.id),
                    text = option.text,
                    votes = votes,
                    percent = percent(votes, totalVotes)
                )
            }
        )
    }

    private fun percent(votes: Long, totalVotes: Long): Double {
        if (totalVotes == 0L) return 0.0
        return BigDecimal(votes * 100.0 / totalVotes)
            .setScale(2, RoundingMode.HALF_UP)
            .toDouble()
    }
}
