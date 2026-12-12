package com.stockscanner.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.stockscanner.repository.AuthRepository
import com.stockscanner.repository.AuthResult
import com.stockscanner.utils.SmtpConfig
import com.stockscanner.utils.SmtpEmailSender
import com.stockscanner.utils.SmtpResult
import com.stockscanner.utils.UserSessionManager
import dagger.hilt.android.lifecycle.HiltViewModel
import java.security.SecureRandom
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AuthUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val success: Boolean = false,
    val name: String = "",
    val email: String = "",
    val otp: String = "",
    val isOtpSent: Boolean = false,
    val showSmtpConfig: Boolean = false,
    val smtpSenderEmail: String = UserSessionManager.DEFAULT_SENDER_EMAIL,
    val smtpSenderPassword: String = "",
    val infoMessage: String? = null
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repository: AuthRepository,
    private val smtpEmailSender: SmtpEmailSender,
    private val userSessionManager: UserSessionManager
) : ViewModel() {
    private val _state = MutableStateFlow(AuthUiState())
    val state: StateFlow<AuthUiState> = _state.asStateFlow()
    private var pendingOtp: String? = null
    private var pendingOtpExpiresAtMillis = 0L
    private var remainingOtpAttempts = 0
    private val secureRandom = SecureRandom()

    fun onNameChange(name: String) {
        _state.value = _state.value.copy(name = name)
    }

    fun onEmailChange(email: String) {
        _state.value = _state.value.copy(email = email)
    }

    fun onOtpChange(otp: String) {
        _state.value = _state.value.copy(otp = otp.filter(Char::isDigit).take(6), error = null)
    }

    fun onSmtpSenderEmailChange(email: String) {
        _state.value = _state.value.copy(smtpSenderEmail = email)
    }

    fun onSmtpSenderPasswordChange(password: String) {
        _state.value = _state.value.copy(smtpSenderPassword = password)
    }

    fun toggleSmtpConfig() {
        _state.value = _state.value.copy(showSmtpConfig = !_state.value.showSmtpConfig)
    }

    fun sendOtp() {
        viewModelScope.launch {
            val currentState = _state.value
            _state.value = currentState.copy(isLoading = true, error = null, infoMessage = null)
            val otp = secureRandom.nextInt(1_000_000).toString().padStart(6, '0')
            pendingOtp = null
            when (
                val result = smtpEmailSender.sendOtpEmail(
                    recipientEmail = currentState.email.trim(),
                    otpCode = otp,
                    config = SmtpConfig(
                        senderEmail = currentState.smtpSenderEmail,
                        senderPassword = currentState.smtpSenderPassword
                    )
                )
            ) {
                SmtpResult.Success -> {
                    pendingOtp = otp
                    pendingOtpExpiresAtMillis = System.currentTimeMillis() + OTP_LIFETIME_MILLIS
                    remainingOtpAttempts = MAX_OTP_ATTEMPTS
                    _state.value = _state.value.copy(
                        isLoading = false,
                        isOtpSent = true,
                        otp = "",
                        infoMessage = "Verification code sent."
                    )
                }
                is SmtpResult.Error -> {
                    _state.value = _state.value.copy(isLoading = false, error = result.message)
                }
            }
        }
    }

    fun verifyOtp() {
        if (pendingOtp == null || System.currentTimeMillis() >= pendingOtpExpiresAtMillis) {
            clearPendingOtp()
            _state.value = _state.value.copy(error = "The verification code has expired. Request a new one.")
            return
        }

        if (_state.value.otp != pendingOtp) {
            remainingOtpAttempts--
            if (remainingOtpAttempts == 0) clearPendingOtp()
            _state.value = _state.value.copy(error = "The verification code is incorrect.")
            return
        }

        userSessionManager.saveUserAccount(_state.value.name.trim(), _state.value.email.trim())
        clearPendingOtp()
        _state.value = _state.value.copy(success = true, error = null, infoMessage = null)
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)
            when (val result = repository.login(email, password)) {
                is AuthResult.Success -> {
                    _state.value = _state.value.copy(isLoading = false, success = true)
                }
                is AuthResult.Failure -> {
                    _state.value = _state.value.copy(isLoading = false, error = result.message)
                }
            }
        }
    }

    fun register(name: String, email: String, password: String) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)
            when (val result = repository.register(name, email, password)) {
                is AuthResult.Success -> {
                    _state.value = _state.value.copy(isLoading = false, success = true)
                }
                is AuthResult.Failure -> {
                    _state.value = _state.value.copy(isLoading = false, error = result.message)
                }
            }
        }
    }

    fun resetState() {
        clearPendingOtp()
        _state.value = AuthUiState()
    }

    private fun clearPendingOtp() {
        pendingOtp = null
        pendingOtpExpiresAtMillis = 0L
        remainingOtpAttempts = 0
    }

    private companion object {
        const val OTP_LIFETIME_MILLIS = 5 * 60 * 1000L
        const val MAX_OTP_ATTEMPTS = 5
    }
}
