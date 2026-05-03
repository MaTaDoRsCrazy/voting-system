package com.example.voting.polls

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.PreUpdate
import jakarta.persistence.Table
import java.time.Instant

@Entity
@Table(name = "polls")
open class PollEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(nullable = false)
    var title: String = "",

    @Column(columnDefinition = "TEXT")
    var description: String? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var type: PollType = PollType.SINGLE_CHOICE,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var status: PollStatus = PollStatus.DRAFT,

    @Column(name = "is_anonymous", nullable = false)
    var isAnonymous: Boolean = false,

    @Column(name = "is_public", nullable = false)
    var isPublic: Boolean = true,

    @Column(name = "show_results", nullable = false)
    var showResults: Boolean = true,

    @Column(name = "show_results_after_finish", nullable = false)
    var showResultsAfterFinish: Boolean = false,

    @Column(name = "starts_at", nullable = false)
    var startsAt: Instant = Instant.now(),

    @Column(name = "ends_at", nullable = false)
    var endsAt: Instant = Instant.now(),

    @Column(name = "created_by", nullable = false)
    var createdBy: Long = 0,

    @Column(name = "created_at", nullable = false)
    var createdAt: Instant = Instant.now(),

    @Column(name = "updated_at", nullable = false)
    var updatedAt: Instant = Instant.now()
) {
    @PreUpdate
    fun onUpdate() {
        updatedAt = Instant.now()
    }
}
