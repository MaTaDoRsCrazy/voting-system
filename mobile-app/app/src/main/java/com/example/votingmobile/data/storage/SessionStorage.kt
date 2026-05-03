package com.example.votingmobile.data.storage

import android.content.Context
import com.example.votingmobile.data.dto.AuthResponseDto

class SessionStorage(context: Context) {
    private val prefs = context.getSharedPreferences("voting_session", Context.MODE_PRIVATE)

    fun saveSession(response: AuthResponseDto) {
        prefs.edit()
            .putString(KEY_ACCESS_TOKEN, response.accessToken)
            .putString(KEY_REFRESH_TOKEN, response.refreshToken)
            .apply()
    }

    fun accessToken(): String? = prefs.getString(KEY_ACCESS_TOKEN, null)

    fun refreshToken(): String? = prefs.getString(KEY_REFRESH_TOKEN, null)

    fun hasSession(): Boolean = !accessToken().isNullOrBlank()

    fun clear() {
        prefs.edit().clear().apply()
    }

    private companion object {
        const val KEY_ACCESS_TOKEN = "access_token"
        const val KEY_REFRESH_TOKEN = "refresh_token"
    }
}
