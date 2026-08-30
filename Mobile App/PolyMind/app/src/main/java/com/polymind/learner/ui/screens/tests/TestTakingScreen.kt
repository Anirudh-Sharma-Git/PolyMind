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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.polymind.learner.ui.theme.PolyMindTextSecondary
import com.polymind.learner.ui.viewmodel.TestViewModel

@Composable
fun TestTakingScreen(
    onBack: () -> Unit,
    onTestComplete: (score: Int) -> Unit,
    testViewModel: TestViewModel = viewModel()
) {

    val uiState by testViewModel.uiState
        .collectAsStateWithLifecycle()

    when {

        uiState.isLoading -> {

            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                CircularProgressIndicator()

                Text(
                    text = "Loading test...",
                    modifier = Modifier.padding(top = 12.dp)
                )
            }
        }

        uiState.error != null -> {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Text(
                    text = uiState.error
                        ?: "Something went wrong",
                    style = MaterialTheme.typography.bodyLarge
                )

                Button(
                    onClick = onBack,
                    modifier = Modifier.padding(top = 16.dp)
                ) {
                    Text("Go Back")
                }
            }
        }

        uiState.currentQuestion != null -> {

            val question =
                uiState.currentQuestion!!

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(
                        rememberScrollState()
                    )
                    .padding(24.dp),
                verticalArrangement =
                    Arrangement.spacedBy(20.dp)
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .drawBehind {

                            drawLine(
                                color = Color(0xFFE5DED0),
                                start = Offset(
                                    0f,
                                    size.height
                                ),
                                end = Offset(
                                    size.width,
                                    size.height
                                ),
                                strokeWidth = 3.dp.toPx()
                            )
                        }
                        .padding(bottom = 16.dp)
                ) {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {

                        IconButton(
                            onClick = onBack
                        ) {

                            Icon(
                                imageVector =
                                    Icons.Default.ArrowBack,
                                contentDescription = "Back"
                            )
                        }

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {

                            Text(
                                text = "Diagnostic Test",
                                style =
                                    MaterialTheme.typography.titleLarge
                            )

                            Text(
                                text =
                                    "Question ${uiState.currentQuestionIndex + 1} of ${uiState.questions.size}",
                                style =
                                    MaterialTheme.typography.bodySmall,
                                color =
                                    PolyMindTextSecondary
                            )
                        }

                        Row(
                            verticalAlignment =
                                Alignment.CenterVertically,
                            horizontalArrangement =
                                Arrangement.spacedBy(4.dp)
                        ) {

                            Icon(
                                imageVector =
                                    Icons.Default.Timer,
                                contentDescription = null,
                                tint =
                                    PolyMindTextSecondary
                            )

                            Text(
                                text = "14:32",
                                style =
                                    MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor =
                            MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 2.dp
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement =
                            Arrangement.spacedBy(20.dp)
                    ) {

                        Text(
                            text =
                                "Question ${uiState.currentQuestionIndex + 1}",
                            style =
                                MaterialTheme.typography.labelLarge,
                            color =
                                PolyMindTextSecondary
                        )

                        Text(
                            text = question.question,
                            style =
                                MaterialTheme.typography.titleMedium
                        )

                        Column(
                            verticalArrangement =
                                Arrangement.spacedBy(8.dp)
                        ) {

                            question.options
                                .forEachIndexed { index, option ->

                                    Card(
                                        modifier =
                                            Modifier.fillMaxWidth(),
                                        shape =
                                            RoundedCornerShape(12.dp),
                                        colors =
                                            CardDefaults.cardColors(
                                                containerColor =
                                                    MaterialTheme
                                                        .colorScheme
                                                        .background
                                            ),
                                        onClick = {
                                            testViewModel
                                                .selectOption(index)
                                        }
                                    ) {

                                        Row(
                                            modifier =
                                                Modifier
                                                    .fillMaxWidth()
                                                    .padding(
                                                        horizontal = 8.dp
                                                    ),
                                            verticalAlignment =
                                                Alignment.CenterVertically
                                        ) {

                                            RadioButton(
                                                selected =
                                                    uiState.selectedOption
                                                            == index,
                                                onClick = {
                                                    testViewModel
                                                        .selectOption(index)
                                                }
                                            )

                                            Text(
                                                text = option,
                                                modifier =
                                                    Modifier.padding(
                                                        vertical = 14.dp,
                                                        horizontal = 4.dp
                                                    ),
                                                style =
                                                    MaterialTheme
                                                        .typography
                                                        .bodyLarge
                                            )
                                        }
                                    }
                                }
                        }
                    }
                }

                Button(
                    onClick = {

                        val result =
                            testViewModel.submitAnswer()

                        if (result != null) {

                            onTestComplete(
                                result.scorePercent
                            )

                        } else {

                            testViewModel.moveToNextQuestion()
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = uiState.selectedOption != null
                ) {

                    Text(
                        text =
                            if (uiState.isLastQuestion)
                                "Submit Test"
                            else
                                "Next Question"
                    )
                }
            }
        }
    }
}