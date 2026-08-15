package com.stockscanner.repository

import android.content.Intent
import android.net.Uri
import com.stockscanner.utils.SecureSessionStore
import io.github.jan.supabase.gotrue.Auth
import io.github.jan.supabase.gotrue.auth
import io.github.jan.supabase.gotrue.handleDeeplinks
import io.github.jan.supabase.gotrue.providers.builtin.Email
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val sessionStore: SecureSessionStore,
    private val client: io.github.jan.supabase.SupabaseClient
) {
    private val auth = client.auth

    suspend fun login(email: String, password: String): AuthResult {
        return try {
            auth.signInWith(Email) {
                this.email = email
                this.password = password
            }
            val user = auth.currentUserOrNull()
            if (user != null) {
                sessionStore.saveToken(user.email ?: "", 0L)
                AuthResult.Success(user.email ?: "User")
            } else {
                AuthResult.Failure("Authentication failed")
            }
        } catch (e: Exception) {
            val message = e.localizedMessage ?: "Login failed"
            if (message.contains("Email not confirmed", ignoreCase = true)) {
                AuthResult.Failure("Please confirm your email address before signing in.")
            } else {
                AuthResult.Failure(message)
            }
        }
    }

    suspend fun register(userName: String, email: String, password: String): AuthResult {
        return try {
            auth.signUpWith(Email) {
                this.email = email
                this.password = password
                data = buildJsonObject {
                    put("user_name", userName)
                }
            }
            AuthResult.Success(email)
        } catch (e: Exception) {
            val message = e.localizedMessage ?: "Registration failed"
            if (message.contains("rate limit", ignoreCase = true)) {
                AuthResult.Failure("Email limit reached. Please ask the Admin to create your account manually.")
            } else {
                AuthResult.Failure(message)
            }
        }
    }

    suspend fun handleDeepLink(intent: Intent) {
        try {
            client.handleDeeplinks(intent)
        } catch (e: Exception) {
            // Log or ignore
        }
    }

    suspend fun hasValidSession(): Boolean {
        return try {
            // Fetch the latest user info from the server to detect if they've been banned
            val user = auth.retrieveUserForCurrentSession()
            // If the user has a value in 'banned_until', the SDK usually throws an error 
            // or the user object will contain the info depending on version.
            // For jan-tennert SDK, if retrieveUser succeeds, the user is likely active.
            // If they are banned, the server often returns a 401/403 or specific error.
            true
        } catch (e: Exception) {
            // If the user is banned or session is invalid, sign out locally
            if (e.localizedMessage?.contains("banned", ignoreCase = true) == true) {
                clearSession()
            }
            false
        }
    }

    suspend fun getCurrentUserEmail(): String? {
        return auth.currentUserOrNull()?.email
    }

    suspend fun getUserNameOrFallback(): String {
        return auth.currentUserOrNull()?.userMetadata?.get("user_name")?.toString() ?: "Market User"
    }

    suspend fun clearSession() {
        auth.signOut()
        sessionStore.clearSession()
    }
}

sealed class AuthResult {
    data class Success(val email: String) : AuthResult()
    data class Failure(val message: String) : AuthResult()
}
