package com.example.voting.users

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/admin/users")
class AdminUserController(
    private val userRepository: UserRepository
) {
    @GetMapping
    fun list(): List<UserAdminResponse> = userRepository.findAll()
        .sortedByDescending { it.createdAt }
        .map { it.toAdminResponse() }

    @PostMapping("/{id}/block")
    fun block(@PathVariable id: Long): UserAdminResponse {
        val user = userRepository.findById(id).orElseThrow { NoSuchElementException("User not found") }
        user.status = UserStatus.BLOCKED
        return userRepository.save(user).toAdminResponse()
    }

    @PostMapping("/{id}/unblock")
    fun unblock(@PathVariable id: Long): UserAdminResponse {
        val user = userRepository.findById(id).orElseThrow { NoSuchElementException("User not found") }
        user.status = UserStatus.ACTIVE
        return userRepository.save(user).toAdminResponse()
    }
}

data class UserAdminResponse(
    val id: Long,
    val email: String,
    val fullName: String,
    val role: UserRole,
    val status: UserStatus
)

fun UserEntity.toAdminResponse(): UserAdminResponse = UserAdminResponse(
    id = requireNotNull(id),
    email = email,
    fullName = fullName,
    role = role,
    status = status
)
