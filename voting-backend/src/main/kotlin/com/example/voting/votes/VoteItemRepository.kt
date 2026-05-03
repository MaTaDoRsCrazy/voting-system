package com.example.voting.votes

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param

interface VoteItemRepository : JpaRepository<VoteItemEntity, Long> {
    @Query(
        value = """
            select vi.option_id, count(vi.id)
            from vote_items vi
            join votes v on v.id = vi.vote_id
            where v.poll_id = :pollId
            group by vi.option_id
        """,
        nativeQuery = true
    )
    fun countOptionsByPollId(@Param("pollId") pollId: Long): List<Array<Any>>
}
