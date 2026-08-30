package com.polymind.learner.data.repository

import com.polymind.learner.domain.model.TestQuestion
import com.polymind.learner.domain.model.TestType

class LocalTestRepository : TestRepository {

    override fun getQuestions(
        testType: TestType
    ): List<TestQuestion> {

        return listOf(

            TestQuestion(
                id = "q1",
                question = "Which data structure follows the Last In, First Out (LIFO) principle?",
                options = listOf(
                    "Queue",
                    "Stack",
                    "Linked List",
                    "Binary Tree"
                ),
                correctAnswer = 1,
                conceptName = "Stacks",
                difficulty = 1.0f
            ),

            TestQuestion(
                id = "q2",
                question = "Which data structure follows the First In, First Out (FIFO) principle?",
                options = listOf(
                    "Stack",
                    "Queue",
                    "Tree",
                    "Graph"
                ),
                correctAnswer = 1,
                conceptName = "Queues",
                difficulty = 1.0f
            ),

            TestQuestion(
                id = "q3",
                question = "What is the average time complexity of binary search?",
                options = listOf(
                    "O(n)",
                    "O(n²)",
                    "O(log n)",
                    "O(1)"
                ),
                correctAnswer = 2,
                conceptName = "Searching",
                difficulty = 1.0f
            )
        )
    }
}