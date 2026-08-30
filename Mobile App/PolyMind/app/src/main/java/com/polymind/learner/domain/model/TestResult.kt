package com.polymind.learner.domain.model

data class TestResult(
    val attemptId: String,
    val testType: TestType,
    val coursework: String,
    val scorePercent: Float,
    val totalQuestions: Int,
    val correctAnswers: Int
)