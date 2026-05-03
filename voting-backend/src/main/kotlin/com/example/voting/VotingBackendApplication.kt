package com.example.voting

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class VotingBackendApplication

fun main(args: Array<String>) {
    runApplication<VotingBackendApplication>(*args)
}
