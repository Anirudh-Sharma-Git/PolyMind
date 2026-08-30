package com.polymind.learner.data.repository

import com.polymind.learner.domain.model.TestQuestion
import com.polymind.learner.domain.model.TestType

interface TestRepository {

    fun getQuestions(
        testType: TestType
    ): List<TestQuestion>
}