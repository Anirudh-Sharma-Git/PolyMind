package com.polymind.learner.data.repository

import com.polymind.learner.data.local.UserPreferences
import kotlinx.coroutines.flow.Flow

class DataStoreSessionRepository(
    private val userPreferences: UserPreferences
) : SessionRepository {

    override val isLoggedIn: Flow<Boolean>
        get() = userPreferences.isLoggedIn

    override suspend fun setLoggedIn(
        loggedIn: Boolean
    ) {
        userPreferences.setLoggedIn(loggedIn)
    }
}