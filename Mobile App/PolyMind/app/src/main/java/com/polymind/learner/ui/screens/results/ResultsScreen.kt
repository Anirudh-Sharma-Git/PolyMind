package com.polymind.learner.ui.screens.results

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.polymind.learner.ui.theme.PolyMindTextSecondary

@Composable
fun ResultsScreen() {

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
                text = "Results",
                style = MaterialTheme.typography.headlineMedium
            )

            Text(
                text = "Track your performance and identify areas for improvement.",
                style = MaterialTheme.typography.bodyMedium,
                color = PolyMindTextSecondary
            )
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
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                Text(
                    text = "Overall Performance",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = "65%",
                    style = MaterialTheme.typography.displaySmall
                )

                Text(
                    text = "Current average score",
                    style = MaterialTheme.typography.bodyMedium,
                    color = PolyMindTextSecondary
                )
            }
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Text(
                text = "Recent Results",
                style = MaterialTheme.typography.titleLarge
            )

            ResultCard(
                testName = "Diagnostic Test",
                date = "Today",
                score = 67
            )

            ResultCard(
                testName = "Data Structures",
                date = "Yesterday",
                score = 72
            )

            ResultCard(
                testName = "Algorithms",
                date = "Jul 23",
                score = 58
            )
        }
    }
}

@Composable
private fun ResultCard(
    testName: String,
    date: String,
    score: Int
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 18.dp,
                    vertical = 16.dp
                ),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = testName,
                    style = MaterialTheme.typography.titleSmall
                )

                Text(
                    text = date,
                    style = MaterialTheme.typography.bodySmall,
                    color = PolyMindTextSecondary
                )
            }

            Text(
                text = "$score%",
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}