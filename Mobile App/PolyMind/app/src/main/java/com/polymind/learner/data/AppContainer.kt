package com.polymind.learner.data

import android.content.Context
import com.polymind.learner.data.local.UserPreferences
import com.polymind.learner.data.repository.AuthRepository
import com.polymind.learner.data.repository.DataStoreSessionRepository
import com.polymind.learner.data.repository.LocalAuthRepository
import com.polymind.learner.data.repository.LocalTestRepository
import com.polymind.learner.data.repository.SessionRepository
import com.polymind.learner.data.repository.TestRepository

class AppContainer(
    context: Context
) {

    private val userPreferences =
        UserPreferences(context)

    val authRepository: AuthRepository =
        LocalAuthRepository()

    val sessionRepository: SessionRepository =
        DataStoreSessionRepository(
            userPreferences
        )

    val testRepository: TestRepository =
        LocalTestRepository()
}