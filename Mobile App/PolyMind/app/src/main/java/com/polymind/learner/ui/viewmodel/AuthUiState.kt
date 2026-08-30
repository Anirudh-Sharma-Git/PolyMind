package com.polymind.learner.ui.viewmodel

import com.polymind.learner.domain.model.User

data class AuthUiState(
    val isLoading: Boolean = true,
    val user: User? = null,
    val error: String? = null,
    val sessionChecked: Boolean = false
) {
    val isLoggedIn: Boolean
        get() = user != null
}