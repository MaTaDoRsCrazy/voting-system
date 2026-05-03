package com.example.voting.auth

import com.example.voting.security.JwtService
import com.example.voting.users.UserEntity
import com.example.voting.users.UserRepository
import com.example.voting.users.UserRole
import com.example.voting.users.UserStatus
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.nio.charset.StandardCharsets
import java.security.MessageDigest
import java.security.SecureRandom
import java.time.Instant
import java.util.Base64

@Service
class AuthService(
    private val userRepository: UserRepository,
    private val refreshTokenRepository: RefreshTokenRepository,
    private val passwordEncoder: PasswordEncoder,
    private val authenticationManager: AuthenticationManager,
    private val jwtService: JwtService
) {
    @Transactional
    fun register(request: RegisterRequest): AuthResponse {
        val email = request.email.trim().lowercase()
        require(!userRepository.existsByEmail(email)) { "Email is already registered" }

        val user = userRepository.save(
            UserEntity(
                email = email,
                passwordHash = passwordEncoder.encode(request.password),
                fullName = request.fullName.trim(),
                role = UserRole.USER,
                status = UserStatus.ACTIVE
            )
        )
        return buildAuthResponse(user)
    }

    fun login(request: LoginRequest): AuthResponse {
        val email = request.email.trim().lowercase()
        authenticationManager.authenticate(
            UsernamePasswordAuthenticationToken(email, request.password)
        )
        val user = userRepository.findByEmail(email) ?: error("User not found")
        require(user.status == UserStatus.ACTIVE) { "User is blocked" }
        return buildAuthResponse(user)
    }

    @Transactional
    fun refresh(request: RefreshTokenRequest): AuthResponse {
        val refreshToken = refreshTokenRepository.findByTokenHash(hashToken(request.refreshToken))
            ?: throw IllegalArgumentException("Invalid refresh token")
        require(refreshToken.revokedAt == null) { "Refresh token is revoked" }
        require(refreshToken.expiresAt.isAfter(Instant.now())) { "Refresh token expired" }

        val user = userRepository.findById(refreshToken.userId).orElseThrow { NoSuchElementException("User not found") }
        require(user.status == UserStatus.ACTIVE) { "User is blocked" }

        refreshToken.revokedAt = Instant.now()
        refreshTokenRepository.save(refreshToken)
        return buildAuthResponse(user)
    }

    @Transactional
    fun logout(request: RefreshTokenRequest): LogoutResponse {
        val refreshToken = refreshTokenRepository.findByTokenHash(hashToken(request.refreshToken))
        if (refreshToken != null && refreshToken.revokedAt == null) {
            refreshToken.revokedAt = Instant.now()
            refreshTokenRepository.save(refreshToken)
        }
        return LogoutResponse()
    }

    fun currentUser(): CurrentUserResponse {
        val email = SecurityContextHolder.getContext().authentication.name
        val user = userRepository.findByEmail(email) ?: error("User not found")
        return user.toCurrentUserResponse()
    }

    private fun buildAuthResponse(user: UserEntity): AuthResponse {
        val refreshToken = issueRefreshToken(requireNotNull(user.id))
        return AuthResponse(
            accessToken = jwtService.generateToken(user),
            refreshToken = refreshToken,
            user = user.toCurrentUserResponse()
        )
    }

    private fun issueRefreshToken(userId: Long): String {
        val rawToken = generateRefreshToken()
        refreshTokenRepository.save(
            RefreshTokenEntity(
                userId = userId,
                tokenHash = hashToken(rawToken),
                expiresAt = Instant.now().plusMillis(jwtService.refreshExpirationMs())
            )
        )
        return rawToken
    }

    private fun generateRefreshToken(): String {
        val bytes = ByteArray(32)
        secureRandom.nextBytes(bytes)
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes)
    }

    private fun hashToken(token: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        return digest.digest(token.trim().toByteArray(StandardCharsets.UTF_8))
            .joinToString("") { "%02x".format(it) }
    }

    companion object {
        private val secureRandom = SecureRandom()
    }
}

fun UserEntity.toCurrentUserResponse(): CurrentUserResponse = CurrentUserResponse(
    id = requireNotNull(id),
    email = email,
    fullName = fullName,
    role = role.name,
    status = status.name
)
