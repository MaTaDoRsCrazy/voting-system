package com.example.voting.votes

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.Instant

@Entity
@Table(name = "vote_items")
open class VoteItemEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(name = "vote_id", nullable = false)
    var voteId: Long = 0,

    @Column(name = "option_id", nullable = false)
    var optionId: Long = 0,

    @Column(name = "created_at", nullable = false)
    var createdAt: Instant = Instant.now()
)
