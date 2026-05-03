package com.example.votingmobile.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val VotingLightColors = lightColorScheme(
    primary = Color(0xFF155E63),
    onPrimary = Color(0xFFFFFFFF),
    secondary = Color(0xFFCC6A4A),
    tertiary = Color(0xFF6E8B74),
    background = Color(0xFFF6F1E9),
    surface = Color(0xFFFFFBF6),
    onSurface = Color(0xFF20272B),
    onSurfaceVariant = Color(0xFF58626A)
)

private val VotingDarkColors = darkColorScheme(
    primary = Color(0xFF6CC5B5),
    secondary = Color(0xFFF1A07E),
    background = Color(0xFF0F171A),
    surface = Color(0xFF172126)
)

@Composable
fun VotingMobileTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) VotingDarkColors else VotingLightColors,
        content = content
    )
}
