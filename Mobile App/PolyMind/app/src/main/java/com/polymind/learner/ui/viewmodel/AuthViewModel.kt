package com.polymind.learner.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.polymind.learner.data.repository.AuthRepository
import com.polymind.learner.data.repository.SessionRepository
import com.polymind.learner.domain.model.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthViewModel(
    private val authRepository: AuthRepository,
    private val sessionRepository: SessionRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(AuthUiState())

    val uiState: StateFlow<AuthUiState> =
        _uiState.asStateFlow()

    init {
        checkSession()
    }

    private fun checkSession() {

        viewModelScope.launch {

            sessionRepository
                .isLoggedIn
                .collect { loggedIn ->

                    if (loggedIn) {

                        _uiState.value =
                            AuthUiState(
                                isLoading = false,
                                user = User(
                                    id = "local-user-001",
                                    name = "Learner",
                                    email = "learner@polymind.com"
                                ),
                                sessionChecked = true
                            )

                    } else {

                        _uiState.value =
                            AuthUiState(
                                isLoading = false,
                                sessionChecked = true
                            )
                    }
                }
        }
    }

    fun login(
        email: String,
        password: String,
        onSuccess: () -> Unit
    ) {

        viewModelScope.launch {

            _uiState.value =
                _uiState.value.copy(
                    isLoading = true,
                    error = null
                )

            val result =
                authRepository.login(
                    email,
                    password
                )

            if (result.isSuccess) {

                val user =
                    result.getOrNull()

                sessionRepository.setLoggedIn(true)

                _uiState.value =
                    AuthUiState(
                        isLoading = false,
                        user = user,
                        sessionChecked = true
                    )

                onSuccess()

            } else {

                _uiState.value =
                    _uiState.value.copy(
                        isLoading = false,
                        error =
                            result.exceptionOrNull()
                                ?.message
                                ?: "Login failed"
                    )
            }
        }
    }

    fun signup(
        name: String,
        email: String,
        password: String,
        onSuccess: () -> Unit
    ) {

        viewModelScope.launch {

            _uiState.value =
                _uiState.value.copy(
                    isLoading = true,
                    error = null
                )

            val result =
                authRepository.signup(
                    name,
                    email,
                    password
                )

            if (result.isSuccess) {

                val user =
                    result.getOrNull()

                sessionRepository.setLoggedIn(true)

                _uiState.value =
                    AuthUiState(
                        isLoading = false,
                        user = user,
                        sessionChecked = true
                    )

                onSuccess()

            } else {

                _uiState.value =
                    _uiState.value.copy(
                        isLoading = false,
                        error =
                            result.exceptionOrNull()
                                ?.message
                                ?: "Signup failed"
                    )
            }
        }
    }

    fun clearError() {

        _uiState.value =
            _uiState.value.copy(
                error = null
            )
    }

    fun logout() {

        viewModelScope.launch {

            sessionRepository.setLoggedIn(false)

            _uiState.value =
                AuthUiState(
                    isLoading = false,
                    user = null,
                    sessionChecked = true
                )
        }
    }
}