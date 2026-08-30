package com.polymind.learner.ui.viewmodel

import com.polymind.learner.domain.model.TestQuestion

data class TestUiState(
    val questions: List<TestQuestion> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val selectedOption: Int? = null,
    val correctAnswers: Int = 0,
    val isLoading: Boolean = true,
    val error: String? = null
) {
    val currentQuestion: TestQuestion?
        get() = questions.getOrNull(currentQuestionIndex)

    val isLastQuestion: Boolean
        get() = questions.isNotEmpty() &&
                currentQuestionIndex == questions.lastIndex

    val score: Int
        get() = if (questions.isEmpty()) {
            0
        } else {
            (correctAnswers * 100) / questions.size
        }
}