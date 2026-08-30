package com.polymind.learner.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.polymind.learner.data.repository.LocalTestRepository
import com.polymind.learner.data.repository.TestRepository
import com.polymind.learner.domain.model.TestSubmissionResult
import com.polymind.learner.domain.model.TestType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TestViewModel(
    private val repository: TestRepository = LocalTestRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(TestUiState())

    val uiState: StateFlow<TestUiState> =
        _uiState.asStateFlow()

    init {
        loadTest()
    }

    private fun loadTest() {

        try {
            val questions =
                repository.getQuestions(TestType.DIAGNOSTIC)

            _uiState.value = TestUiState(
                questions = questions,
                isLoading = false
            )

        } catch (exception: Exception) {

            _uiState.value = TestUiState(
                isLoading = false,
                error = exception.message
                    ?: "Unable to load test"
            )
        }
    }

    fun selectOption(optionIndex: Int) {

        _uiState.value = _uiState.value.copy(
            selectedOption = optionIndex
        )
    }

    fun submitAnswer(): TestSubmissionResult? {

        val state = _uiState.value
        val question = state.currentQuestion
            ?: return null

        val isCorrect =
            state.selectedOption == question.correctAnswer

        val updatedCorrectAnswers =
            if (isCorrect) {
                state.correctAnswers + 1
            } else {
                state.correctAnswers
            }

        val updatedState = state.copy(
            correctAnswers = updatedCorrectAnswers
        )

        _uiState.value = updatedState

        if (state.isLastQuestion) {

            return TestSubmissionResult(
                scorePercent =
                    if (state.questions.isEmpty()) {
                        0
                    } else {
                        (updatedCorrectAnswers * 100) /
                                state.questions.size
                    },
                correctAnswers = updatedCorrectAnswers,
                totalQuestions = state.questions.size
            )
        }

        return null
    }

    fun moveToNextQuestion() {

        val state = _uiState.value

        if (!state.isLastQuestion) {

            _uiState.value = state.copy(
                currentQuestionIndex =
                    state.currentQuestionIndex + 1,
                selectedOption = null
            )
        }
    }
}