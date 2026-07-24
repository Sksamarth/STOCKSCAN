package com.stockscanner.repository

import com.stockscanner.utils.SecureSessionStore
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val sessionStore: SecureSessionStore
) {
    fun buildAuthorizationUrl(clientId: String, redirectUri: String): String = ""

    suspend fun saveOauthConfig(clientId: String, redirectUri: String, clientSecret: String) {
        sessionStore.saveOauthConfig(clientId, redirectUri, clientSecret)
    }

    suspend fun saveManualToken(accessToken: String, expiryMillis: Long) {
        sessionStore.saveToken(accessToken, expiryMillis)
    }

    fun exchangeAuthorizationCode(code: String) {}

    fun hasValidSession(): Boolean = true

    suspend fun getUserNameOrFallback(): String = "Market User"

    fun getAccessToken(): String = "market"

    suspend fun clearSession() {
        sessionStore.clearSession()
    }
}
