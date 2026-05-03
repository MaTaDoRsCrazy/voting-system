package com.example.voting.common

import java.time.Instant

data class ApiError(
    val message: String,
    val timestamp: Instant = Instant.now()
)
