package com.polymind.learner.ui.screens.tests

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.polymind.learner.ui.theme.PolyMindTextSecondary

data class TestQuestion(
    val question: String,
    val options: List<String>,
    val correctAnswer: Int
)

@Composable
fun TestTakingScreen(
    onBack: () -> Unit,
    onTestComplete: (score: Int) -> Unit
) {
    val questions = listOf(
        TestQuestion(
            question = "Which data structure follows the Last In, First Out (LIFO) principle?",
            options = listOf(
                "Queue",
                "Stack",
                "Linked List",
                "Binary Tree"
            ),
            correctAnswer = 1
        ),
        TestQuestion(
            question = "Which data structure follows the First In, First Out (FIFO) principle?",
            options = listOf(
                "Stack",
                "Queue",
                "Tree",
                "Graph"
            ),
            correctAnswer = 1
        ),
        TestQuestion(
            question = "What is the average time complexity of binary search?",
            options = listOf(
                "O(n)",
                "O(n²)",
                "O(log n)",
                "O(1)"
            ),
            correctAnswer = 2
        )
    )

    val currentQuestion = remember {
        mutableIntStateOf(0)
    }

    val selectedOption = remember {
        mutableStateOf<Int?>(null)
    }

    val correctAnswers = remember {
        mutableIntStateOf(0)
    }

    val question = questions[currentQuestion.intValue]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .drawBehind {
                    drawLine(
                        color = Color(0xFFE5DED0),
                        start = Offset(0f, size.height),
                        end = Offset(size.width, size.height),
                        strokeWidth = 3.dp.toPx()
                    )
                }
                .padding(bottom = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back"
                    )
                }

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "Diagnostic Test",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Text(
                        text = "Question ${currentQuestion.intValue + 1} of ${questions.size}",
                        style = MaterialTheme.typography.bodySmall,
                        color = PolyMindTextSecondary
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Timer,
                        contentDescription = null,
                        tint = PolyMindTextSecondary
                    )

                    Text(
                        text = "14:32",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 2.dp
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {

                Text(
                    text = "Question ${currentQuestion.intValue + 1}",
                    style = MaterialTheme.typography.labelLarge,
                    color = PolyMindTextSecondary
                )

                Text(
                    text = question.question,
                    style = MaterialTheme.typography.titleMedium
                )

                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    question.options.forEachIndexed { index, option ->

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor =
                                    MaterialTheme.colorScheme.background
                            ),
                            onClick = {
                                selectedOption.value = index
                            }
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = selectedOption.value == index,
                                    onClick = {
                                        selectedOption.value = index
                                    }
                                )

                                Text(
                                    text = option,
                                    modifier = Modifier.padding(
                                        vertical = 14.dp,
                                        horizontal = 4.dp
                                    ),
                                    style = MaterialTheme.typography.bodyLarge
                                )
                            }
                        }
                    }
                }
            }
        }

        Button(
            onClick = {

                if (selectedOption.value == question.correctAnswer) {
                    correctAnswers.intValue++
                }

                if (currentQuestion.intValue < questions.lastIndex) {

                    currentQuestion.intValue++
                    selectedOption.value = null

                } else {

                    val score =
                        (correctAnswers.intValue * 100) / questions.size

                    onTestComplete(score)
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = selectedOption.value != null
        ) {
            Text(
                if (currentQuestion.intValue == questions.lastIndex)
                    "Submit Test"
                else
                    "Next Question"
            )
        }
    }
}