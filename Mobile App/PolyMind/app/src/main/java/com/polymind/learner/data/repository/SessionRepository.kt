package com.polymind.learner.data.repository

import kotlinx.coroutines.flow.Flow

interface SessionRepository {

    val isLoggedIn: Flow<Boolean>

    suspend fun setLoggedIn(
        loggedIn: Boolean
    )
}