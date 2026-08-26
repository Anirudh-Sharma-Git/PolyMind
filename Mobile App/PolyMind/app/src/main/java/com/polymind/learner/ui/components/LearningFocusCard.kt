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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Text(
                text = "Continue learning",
                style = MaterialTheme.typography.titleMedium
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = topic,
                        style = MaterialTheme.typography.titleLarge
                    )

                    Text(
                        text = "Root-cause focus",
                        style = MaterialTheme.typography.bodySmall,
                        color = PolyMindTextSecondary
                    )
                }

                Text(
                    text = "$mastery%",
                    style = MaterialTheme.typography.titleMedium,
                    color = PolyMindOrange
                )
            }

            Text(
                text = "Master the call stack and recursive thinking.",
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