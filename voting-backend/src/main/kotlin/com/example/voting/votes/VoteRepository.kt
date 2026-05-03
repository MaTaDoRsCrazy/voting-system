package com.example.voting.votes

import org.springframework.data.jpa.repository.JpaRepository

interface VoteRepository : JpaRepository<VoteEntity, Long> {
    fun existsByPollIdAndUserId(pollId: Long, userId: Long): Boolean
    fun countByPollId(pollId: Long): Long
}
