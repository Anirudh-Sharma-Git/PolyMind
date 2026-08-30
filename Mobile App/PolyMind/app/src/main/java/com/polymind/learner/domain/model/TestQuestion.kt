package com.polymind.learner.domain.model

data class TestQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctAnswer: Int,
    val conceptName: String,
    val difficulty: Float
)