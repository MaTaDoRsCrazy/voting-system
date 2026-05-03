package com.example.voting.admin

import com.example.voting.polls.PollRepository
import com.example.voting.polls.PollStatus
import com.example.voting.users.UserRepository
import com.example.voting.users.UserStatus
import com.example.voting.votes.VoteRepository
import org.springframework.stereotype.Service

@Service
class AdminDashboardService(
    private val userRepository: UserRepository,
    private val pollRepository: PollRepository,
    private val voteRepository: VoteRepository
) {
    fun dashboard(): AdminDashboardResponse = AdminDashboardResponse(
        totalUsers = userRepository.count(),
        activeUsers = userRepository.countByStatus(UserStatus.ACTIVE),
        blockedUsers = userRepository.countByStatus(UserStatus.BLOCKED),
        activePolls = pollRepository.countByStatus(PollStatus.ACTIVE),
        finishedPolls = pollRepository.countByStatus(PollStatus.FINISHED),
        archivedPolls = pollRepository.countByStatus(PollStatus.ARCHIVED),
        totalVotes = voteRepository.count()
    )
}

data class AdminDashboardResponse(
    val totalUsers: Long,
    val activeUsers: Long,
    val blockedUsers: Long,
    val activePolls: Long,
    val finishedPolls: Long,
    val archivedPolls: Long,
    val totalVotes: Long
)
