package com.polymind.learner.domain.model

data class User(
    val id: String,
    val name: String,
    val email: String,
    val role: UserRole = UserRole.STUDENT,
    val hasOnboarded: Boolean = false
)

enum class UserRole {
    STUDENT
}