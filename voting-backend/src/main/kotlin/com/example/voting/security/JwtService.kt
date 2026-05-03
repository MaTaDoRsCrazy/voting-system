package com.example.voting.security

import com.example.voting.users.UserEntity
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import java.util.Date
import javax.crypto.SecretKey

@Service
class JwtService(
    @Value("\${app.jwt.secret}") private val secret: String,
    @Value("\${app.jwt.expiration-ms}") private val expirationMs: Long,
    @Value("\${app.jwt.refresh-expiration-ms}") private val refreshExpirationMs: Long
) {
    private val key: SecretKey by lazy {
        require(secret.toByteArray().size >= 32) { "JWT secret must be at least 32 bytes" }
        Keys.hmacShaKeyFor(secret.toByteArray())
    }

    fun generateToken(user: UserEntity): String {
        val now = Date()
        val expiration = Date(now.time + expirationMs)
        return Jwts.builder()
            .subject(user.email)
            .claim("role", user.role.name)
            .issuedAt(now)
            .expiration(expiration)
            .signWith(key)
            .compact()
    }

    fun extractEmail(token: String): String {
        return Jwts.parser()
            .verifyWith(key)
            .build()
            .parseSignedClaims(token)
            .payload
            .subject
    }

    fun refreshExpirationMs(): Long = refreshExpirationMs
}
