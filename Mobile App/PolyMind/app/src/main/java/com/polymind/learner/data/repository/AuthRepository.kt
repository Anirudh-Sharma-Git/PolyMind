package com.polymind.learner.data.repository

import com.polymind.learner.domain.model.User

interface AuthRepository {

    suspend fun login(
        email: String,
        password: String
    ): Result<User>

    suspend fun signup(
        name: String,
        email: String,
        password: String
    ): Result<User>
}