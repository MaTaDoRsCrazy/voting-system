package com.example.voting.common

import com.example.voting.users.UserEntity
import com.example.voting.users.UserRepository
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Service

@Service
class CurrentUserService(
    private val userRepository: UserRepository
) {
    fun user(): UserEntity {
        val email = SecurityContextHolder.getContext().authentication.name
        return userRepository.findByEmail(email) ?: throw NoSuchElementException("User not found")
    }
}
