package com.polymind.learner.data.repository

import com.polymind.learner.domain.model.User
import com.polymind.learner.domain.model.UserRole

class LocalAuthRepository : AuthRepository {

    override suspend fun login(
        email: String,
        password: String
    ): Result<User> {

        if (
            email.isBlank() ||
            password.isBlank()
        ) {
            return Result.failure(
                IllegalArgumentException(
                    "Email and password are required"
                )
            )
        }

        val user = User(
            id = "local-user-001",
            name = "Learner",
            email = email,
            role = UserRole.STUDENT
        )

        return Result.success(user)
    }

    override suspend fun signup(
        name: String,
        email: String,
        password: String
    ): Result<User> {

        if (
            name.isBlank() ||
            email.isBlank() ||
            password.isBlank()
        ) {
            return Result.failure(
                IllegalArgumentException(
                    "All fields are required"
                )
            )
        }

        val user = User(
            id = "local-user-001",
            name = name,
            email = email,
            role = UserRole.STUDENT
        )

        return Result.success(user)
    }
}