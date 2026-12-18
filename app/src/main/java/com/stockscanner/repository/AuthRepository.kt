package com.stockscanner.repository

import android.content.Intent
import com.stockscanner.utils.UserSessionManager
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.gotrue.Auth
import io.github.jan.supabase.gotrue.auth
import io.github.jan.supabase.gotrue.handleDeeplinks
import io.github.jan.supabase.gotrue.providers.builtin.Email
import kotlinx.coroutines.CancellationException
import javax.inject.Inject
import javax.inject.Singleton

sealed class AuthResult {
    data object Success : AuthResult()
    data class Failure(val message: String) : AuthResult()
}

@Singleton
class AuthRepository @Inject constructor(
    private val auth: Auth,
    private val supabaseClient: SupabaseClient,
    private val userSessionManager: UserSessionManager
) {
    suspend fun login(email: String, password: String): AuthResult = try {
        auth.signInWith(Email) {
            this.email = email.trim()
            this.password = password
        }
        userSessionManager.saveUserAccount(
            name = email.substringBefore("@"),
            email = email.trim()
        )
        AuthResult.Success
    } catch (exception: CancellationException) {
        throw exception
    } catch (exception: Exception) {
        AuthResult.Failure(exception.localizedMessage ?: "Unable to sign in.")
    }

    suspend fun register(name: String, email: String, password: String): AuthResult = try {
        auth.signUpWith(Email) {
            this.email = email.trim()
            this.password = password
        }
        userSessionManager.saveUserAccount(name.trim(), email.trim())
        AuthResult.Success
    } catch (exception: CancellationException) {
        throw exception
    } catch (exception: Exception) {
        AuthResult.Failure(exception.localizedMessage ?: "Unable to create account.")
    }

    fun hasValidSession(): Boolean = auth.currentSessionOrNull() != null

    suspend fun clearSession() {
        try {
            auth.signOut()
        } finally {
            userSessionManager.clearSession()
        }
    }

    fun getUserNameOrFallback(): String =
        userSessionManager.getUserName().ifBlank {
            userSessionManager.getUserEmail().substringBefore("@").ifBlank { "Trader" }
        }

    fun handleDeepLink(intent: Intent) {
        supabaseClient.handleDeeplinks(intent)
    }
}
