package com.example.voting.polls

import org.springframework.data.jpa.repository.JpaRepository

interface PollOptionRepository : JpaRepository<PollOptionEntity, Long> {
    fun findByPollIdOrderBySortOrderAsc(pollId: Long): List<PollOptionEntity>
    fun deleteByPollId(pollId: Long)
}
