package com.example.voting.polls

import com.example.voting.common.CurrentUserService
import com.example.voting.users.UserRole
import com.example.voting.votes.VoteRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.Instant

@Service
class PollService(
    private val pollRepository: PollRepository,
    private val pollOptionRepository: PollOptionRepository,
    private val voteRepository: VoteRepository,
    private val currentUserService: CurrentUserService
) {
    fun availablePolls(): List<PollResponse> {
        val user = currentUserService.user()
        return pollRepository.findAvailablePolls(PollStatus.ACTIVE, Instant.now())
            .map { poll -> poll.toResponse(optionsOf(poll), voteRepository.existsByPollIdAndUserId(requireNotNull(poll.id), requireNotNull(user.id))) }
    }

    fun getPoll(id: Long): PollResponse {
        val user = currentUserService.user()
        val poll = pollRepository.findById(id).orElseThrow { NoSuchElementException("Poll not found") }
        return poll.toResponse(optionsOf(poll), voteRepository.existsByPollIdAndUserId(id, requireNotNull(user.id)))
    }

    fun adminPolls(): List<PollResponse> = pollRepository.findAll()
        .sortedByDescending { it.createdAt }
        .map { it.toResponse(optionsOf(it)) }

    @Transactional
    fun createPoll(request: CreatePollRequest): PollResponse {
        require(request.endsAt > request.startsAt) { "endsAt must be after startsAt" }
        val admin = currentUserService.user()
        require(admin.role == UserRole.ADMIN) { "Only admin can create polls" }

        val poll = pollRepository.save(
            PollEntity(
                title = request.title.trim(),
                description = request.description?.trim(),
                type = request.type,
                status = PollStatus.DRAFT,
                isAnonymous = request.isAnonymous,
                isPublic = request.isPublic,
                showResults = request.showResults,
                showResultsAfterFinish = request.showResultsAfterFinish,
                startsAt = request.startsAt,
                endsAt = request.endsAt,
                createdBy = requireNotNull(admin.id)
            )
        )
        val savedOptions = saveOptions(requireNotNull(poll.id), request.options)
        return poll.toResponse(savedOptions)
    }

    @Transactional
    fun updatePoll(id: Long, request: UpdatePollRequest): PollResponse {
        require(request.endsAt > request.startsAt) { "endsAt must be after startsAt" }
        val poll = pollRepository.findById(id).orElseThrow { NoSuchElementException("Poll not found") }
        require(poll.status == PollStatus.DRAFT) { "Only DRAFT polls can be edited" }

        poll.title = request.title.trim()
        poll.description = request.description?.trim()
        poll.type = request.type
        poll.isAnonymous = request.isAnonymous
        poll.isPublic = request.isPublic
        poll.showResults = request.showResults
        poll.showResultsAfterFinish = request.showResultsAfterFinish
        poll.startsAt = request.startsAt
        poll.endsAt = request.endsAt

        pollOptionRepository.deleteByPollId(id)
        val savedOptions = saveOptions(id, request.options)
        return poll.toResponse(savedOptions)
    }

    @Transactional
    fun activatePoll(id: Long): PollResponse {
        val poll = pollRepository.findById(id).orElseThrow { NoSuchElementException("Poll not found") }
        require(pollOptionRepository.findByPollIdOrderBySortOrderAsc(id).size >= 2) { "Poll must have at least two options" }
        poll.status = PollStatus.ACTIVE
        return poll.toResponse(optionsOf(poll))
    }

    @Transactional
    fun finishPoll(id: Long): PollResponse {
        val poll = pollRepository.findById(id).orElseThrow { NoSuchElementException("Poll not found") }
        poll.status = PollStatus.FINISHED
        return poll.toResponse(optionsOf(poll))
    }

    @Transactional
    fun archivePoll(id: Long): PollResponse {
        val poll = pollRepository.findById(id).orElseThrow { NoSuchElementException("Poll not found") }
        poll.status = PollStatus.ARCHIVED
        return poll.toResponse(optionsOf(poll))
    }

    private fun saveOptions(pollId: Long, optionTexts: List<String>): List<PollOptionEntity> {
        val cleanOptions = optionTexts.map { it.trim() }.filter { it.isNotBlank() }
        require(cleanOptions.size >= 2) { "Poll must have at least two options" }
        return pollOptionRepository.saveAll(
            cleanOptions.mapIndexed { index, text ->
                PollOptionEntity(pollId = pollId, text = text, sortOrder = index + 1)
            }
        ).toList()
    }

    private fun optionsOf(poll: PollEntity): List<PollOptionEntity> =
        pollOptionRepository.findByPollIdOrderBySortOrderAsc(requireNotNull(poll.id))
}

fun PollEntity.toResponse(options: List<PollOptionEntity>, alreadyVoted: Boolean? = null): PollResponse = PollResponse(
    id = requireNotNull(id),
    title = title,
    description = description,
    type = type,
    status = status,
    isAnonymous = isAnonymous,
    isPublic = isPublic,
    showResults = showResults,
    showResultsAfterFinish = showResultsAfterFinish,
    startsAt = startsAt,
    endsAt = endsAt,
    options = options.map { option ->
        PollOptionResponse(
            id = requireNotNull(option.id),
            text = option.text,
            sortOrder = option.sortOrder
        )
    },
    alreadyVoted = alreadyVoted
)
