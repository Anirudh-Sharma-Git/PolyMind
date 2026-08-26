package com.polymind.learner.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.polymind.learner.ui.theme.PolyMindOrange
import com.polymind.learner.ui.theme.PolyMindTextSecondary

@Composable
fun LearningFocusCard(
    topic: String = "Recursion",
    mastery: Int = 38,
    onContinue: () -> Unit = {}
) {
    Card(
        onClick = onContinue,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            Text(
                text = "Continue learning",
                style = MaterialTheme.typography.titleMedium,
                color = PolyMindTextSecondary
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Text(
                        text = topic,
                        style = MaterialTheme.typography.headlineSmall
                    )

                    Text(
                        text = "Current focus",
                        style = MaterialTheme.typography.bodySmall,
                        color = PolyMindTextSecondary
                    )
                }

                Text(
                    text = "$mastery%",
                    style = MaterialTheme.typography.headlineSmall,
                    color = PolyMindOrange
                )
            }

            Text(
                text = "Build a stronger understanding of recursive thinking and the call stack.",
                style = MaterialTheme.typography.bodyMedium,
                color = PolyMindTextSecondary
            )

            Text(
                text = "Continue  →",
                style = MaterialTheme.typography.labelLarge,
                color = PolyMindOrange
            )
        }
    }
}