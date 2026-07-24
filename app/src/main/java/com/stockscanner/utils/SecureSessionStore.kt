package com.stockscanner.utils

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SecureSessionStore @Inject constructor(
    @ApplicationContext context: Context
) {
    private val prefs = EncryptedSharedPreferences.create(
        context,
        "secure_session",
        MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(),
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    suspend fun saveToken(accessToken: String, expiryMillis: Long) = withContext(Dispatchers.IO) {
        prefs.edit()
            .putString(KEY_ACCESS_TOKEN, accessToken)
            .putLong(KEY_TOKEN_EXPIRY, expiryMillis)
            .apply()
    }

    suspend fun saveOauthConfig(clientId: String, redirectUri: String, clientSecret: String) =
        withContext(Dispatchers.IO) {
            prefs.edit()
                .putString(KEY_CLIENT_ID, clientId)
                .putString(KEY_REDIRECT_URI, redirectUri)
                .putString(KEY_CLIENT_SECRET, clientSecret)
                .apply()
        }

    suspend fun clearSession() = withContext(Dispatchers.IO) {
        prefs.edit().clear().apply()
    }

    fun getToken(): String? = prefs.getString(KEY_ACCESS_TOKEN, null)
    fun getTokenExpiryMillis(): Long = prefs.getLong(KEY_TOKEN_EXPIRY, 0L)
    fun getClientId(): String? = prefs.getString(KEY_CLIENT_ID, null)
    fun getRedirectUri(): String = prefs.getString(KEY_REDIRECT_URI, DEFAULT_REDIRECT_URI) ?: DEFAULT_REDIRECT_URI
    fun getClientSecret(): String = prefs.getString(KEY_CLIENT_SECRET, "") ?: ""

    companion object {
        const val DEFAULT_REDIRECT_URI = "https://stockscanner.com/callback"
        private const val KEY_ACCESS_TOKEN = "access_token"
        private const val KEY_TOKEN_EXPIRY = "token_expiry"
        private const val KEY_CLIENT_ID = "client_id"
        private const val KEY_REDIRECT_URI = "redirect_uri"
        private const val KEY_CLIENT_SECRET = "client_secret"
    }
}
