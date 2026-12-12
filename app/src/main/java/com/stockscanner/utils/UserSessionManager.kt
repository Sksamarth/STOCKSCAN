package com.stockscanner.utils

import android.content.Context
import android.content.SharedPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

data class SmtpConfig(
    val senderEmail: String = UserSessionManager.DEFAULT_SENDER_EMAIL,
    val senderPassword: String = UserSessionManager.DEFAULT_SENDER_PASSWORD,
    val host: String = "smtp.gmail.com",
    val port: String = "465"
)

@Singleton
class UserSessionManager @Inject constructor(
    @ApplicationContext context: Context
) {
    private val prefs: SharedPreferences = context.getSharedPreferences("user_session_prefs", Context.MODE_PRIVATE)

    fun isLoggedIn(): Boolean = prefs.getBoolean(KEY_IS_LOGGED_IN, false)

    fun getUserName(): String = prefs.getString(KEY_USER_NAME, "") ?: ""

    fun getUserEmail(): String = prefs.getString(KEY_USER_EMAIL, "") ?: ""

    fun saveUserAccount(name: String, email: String) {
        prefs.edit()
            .putBoolean(KEY_IS_LOGGED_IN, true)
            .putString(KEY_USER_NAME, name)
            .putString(KEY_USER_EMAIL, email)
            .apply()
    }

    fun getSmtpConfig(): SmtpConfig {
        val savedEmail = prefs.getString(KEY_SMTP_SENDER_EMAIL, null)
        val savedPass = prefs.getString(KEY_SMTP_SENDER_PASSWORD, null)
        val email = savedEmail?.takeIf { it.isNotBlank() } ?: DEFAULT_SENDER_EMAIL
        val pass = savedPass?.takeIf { it.isNotBlank() } ?: DEFAULT_SENDER_PASSWORD
        val host = prefs.getString(KEY_SMTP_HOST, null)?.takeIf { it.isNotBlank() } ?: "smtp.gmail.com"
        val port = prefs.getString(KEY_SMTP_PORT, null)?.takeIf { it.isNotBlank() } ?: "465"
        return SmtpConfig(email, pass, host, port)
    }

    fun saveSmtpConfig(senderEmail: String, senderPassword: String, host: String = "smtp.gmail.com", port: String = "465") {
        prefs.edit()
            .putString(KEY_SMTP_SENDER_EMAIL, senderEmail)
            .putString(KEY_SMTP_SENDER_PASSWORD, senderPassword)
            .putString(KEY_SMTP_HOST, host)
            .putString(KEY_SMTP_PORT, port)
            .apply()
    }

    fun clearSession() {
        prefs.edit()
            .putBoolean(KEY_IS_LOGGED_IN, false)
            .remove(KEY_USER_NAME)
            .remove(KEY_USER_EMAIL)
            .apply()
    }

    companion object {
        const val DEFAULT_SENDER_EMAIL = "marketflowwwwww@gmail.com"
        const val DEFAULT_SENDER_PASSWORD = "dccmuagjmvorchna"
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
        private const val KEY_USER_NAME = "user_name"
        private const val KEY_USER_EMAIL = "user_email"
        private const val KEY_SMTP_SENDER_EMAIL = "smtp_sender_email"
        private const val KEY_SMTP_SENDER_PASSWORD = "smtp_sender_password"
        private const val KEY_SMTP_HOST = "smtp_host"
        private const val KEY_SMTP_PORT = "smtp_port"
    }
}
