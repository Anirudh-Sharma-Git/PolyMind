package com.polymind.learner.domain.model

data class TestAttempt(
    val id: String,
    val testType: TestType,
    val coursework: String,
    val questions: List<TestQuestion>,
    val currentQuestionIndex: Int = 0,
    val correctAnswers: Int = 0,
    val completed: Boolean = false
)

enum class TestType {
    DIAGNOSTIC,
    TOPIC_PRACTICE,
    ADAPTIVE
}