package com.example.voting.polls

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import java.time.Instant

interface PollRepository : JpaRepository<PollEntity, Long> {
    @Query("""
        select p from PollEntity p
        where p.status = :status
          and p.startsAt <= :now
          and p.endsAt >= :now
        order by p.createdAt desc
    """)
    fun findAvailablePolls(
        @Param("status") status: PollStatus,
        @Param("now") now: Instant
    ): List<PollEntity>

    fun countByStatus(status: PollStatus): Long
}
