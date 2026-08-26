package com.polymind.learner.ui.screens.tests

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.polymind.learner.ui.components.TestHistoryCard
import com.polymind.learner.ui.components.TestOverviewCard
import com.polymind.learner.ui.theme.PolyMindTextSecondary

@Composable
fun TestsScreen(
    onStartDiagnosticTest: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(
                horizontal = 24.dp,
                vertical = 24.dp
            ),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "Tests",
                style = MaterialTheme.typography.headlineMedium
            )

            Text(
                text = "Measure your understanding and discover where to focus next.",
                style = MaterialTheme.typography.bodyMedium,
                color = PolyMindTextSecondary
            )
        }

        TestOverviewCard(
            title = "Diagnostic Test",
            description = "Find your current knowledge level across the core concepts.",
            questions = 20,
            duration = "15 min",
            onClick = onStartDiagnosticTest
        )

        TestOverviewCard(
            title = "Adaptive Test",
            description = "A personalized test based on your current mastery.",
            questions = 15,
            duration = "12 min",
            onClick = {}
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Recent tests",
                style = MaterialTheme.typography.titleLarge
            )

            TestHistoryCard(
                testName = "Data Structures",
                date = "Today",
                score = 72
            )

            TestHistoryCard(
                testName = "Algorithms",
                date = "Yesterday",
                score = 58
            )

            TestHistoryCard(
                testName = "Programming Fundamentals",
                date = "Jul 23",
                score = 64
            )
        }
    }
}