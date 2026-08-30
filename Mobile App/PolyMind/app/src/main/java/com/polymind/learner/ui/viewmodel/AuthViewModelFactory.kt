package com.polymind.learner.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.polymind.learner.data.repository.AuthRepository
import com.polymind.learner.data.repository.SessionRepository

class AuthViewModelFactory(
    private val authRepository: AuthRepository,
    private val sessionRepository: SessionRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (
            modelClass.isAssignableFrom(
                AuthViewModel::class.java
            )
        ) {

            return AuthViewModel(
                authRepository = authRepository,
                sessionRepository = sessionRepository
            ) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class"
        )
    }
}