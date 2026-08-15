package com.stockscanner.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.stockscanner.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class AuthState {
    data object Loading : AuthState()
    data object Authenticated : AuthState()
    data object Unauthenticated : AuthState()
}

@HiltViewModel
class MainViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {
    private val _authState = MutableStateFlow<AuthState>(AuthState.Loading)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    init {
        checkAuth()
        startPeriodicSessionCheck()
    }

    private fun startPeriodicSessionCheck() {
        viewModelScope.launch {
            while (true) {
                kotlinx.coroutines.delay(30000) // Check every 30 seconds
                if (_authState.value == AuthState.Authenticated) {
                    if (!authRepository.hasValidSession()) {
                        _authState.value = AuthState.Unauthenticated
                    }
                }
            }
        }
    }

    fun checkAuth() {
        viewModelScope.launch {
            if (authRepository.hasValidSession()) {
                _authState.value = AuthState.Authenticated
            } else {
                _authState.value = AuthState.Unauthenticated
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            authRepository.clearSession()
            _authState.value = AuthState.Unauthenticated
        }
    }
}
