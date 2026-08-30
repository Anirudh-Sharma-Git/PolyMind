package com.polymind.learner.domain.model

data class TestSubmissionResult(
    val scorePercent: Int,
    val correctAnswers: Int,
    val totalQuestions: Int
)