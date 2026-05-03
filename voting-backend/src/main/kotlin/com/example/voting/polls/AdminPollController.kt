package com.example.voting.polls

import com.example.voting.votes.PollResultResponse
import com.example.voting.votes.VoteService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/admin/polls")
class AdminPollController(
    private val pollService: PollService,
    private val voteService: VoteService
) {
    @GetMapping
    fun list(): List<PollResponse> = pollService.adminPolls()

    @PostMapping
    fun create(@Valid @RequestBody request: CreatePollRequest): PollResponse = pollService.createPoll(request)

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @Valid @RequestBody request: UpdatePollRequest
    ): PollResponse = pollService.updatePoll(id, request)

    @PostMapping("/{id}/start")
    fun start(@PathVariable id: Long): PollResponse = pollService.activatePoll(id)

    @PostMapping("/{id}/finish")
    fun finish(@PathVariable id: Long): PollResponse = pollService.finishPoll(id)

    @PostMapping("/{id}/archive")
    fun archive(@PathVariable id: Long): PollResponse = pollService.archivePoll(id)

    @GetMapping("/{id}/results")
    fun results(@PathVariable id: Long): PollResultResponse = voteService.results(id)
}
