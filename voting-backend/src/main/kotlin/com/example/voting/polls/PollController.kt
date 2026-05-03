package com.example.voting.polls

import com.example.voting.votes.PollResultResponse
import com.example.voting.votes.VoteRequest
import com.example.voting.votes.VoteResponse
import com.example.voting.votes.VoteService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/polls")
class PollController(
    private val pollService: PollService,
    private val voteService: VoteService
) {
    @GetMapping
    fun list(): List<PollResponse> = pollService.availablePolls()

    @GetMapping("/{id}")
    fun get(@PathVariable id: Long): PollResponse = pollService.getPoll(id)

    @PostMapping("/{id}/vote")
    fun vote(
        @PathVariable id: Long,
        @Valid @RequestBody request: VoteRequest
    ): VoteResponse = voteService.vote(id, request)

    @GetMapping("/{id}/results")
    fun results(@PathVariable id: Long): PollResultResponse = voteService.results(id)
}
