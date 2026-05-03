package com.example.voting.config

import com.example.voting.users.UserEntity
import com.example.voting.users.UserRepository
import com.example.voting.users.UserRole
import com.example.voting.users.UserStatus
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.CommandLineRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.crypto.password.PasswordEncoder

@Configuration
class AdminSeeder {
    @Bean
    fun seedAdmin(
        userRepository: UserRepository,
        passwordEncoder: PasswordEncoder,
        @Value("\${ADMIN_EMAIL:admin@example.com}") adminEmail: String,
        @Value("\${ADMIN_PASSWORD:admin12345}") adminPassword: String
    ): CommandLineRunner = CommandLineRunner {
        val email = adminEmail.trim().lowercase()
        if (!userRepository.existsByEmail(email)) {
            userRepository.save(
                UserEntity(
                    email = email,
                    passwordHash = passwordEncoder.encode(adminPassword),
                    fullName = "Administrator",
                    role = UserRole.ADMIN,
                    status = UserStatus.ACTIVE
                )
            )
        }
    }
}
