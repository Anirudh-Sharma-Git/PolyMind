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
import com.polymind.learner.ui.theme.PolyMindGreen
import com.polymind.learner.ui.theme.PolyMindOrange
import com.polymind.learner.ui.theme.PolyMindTextSecondary

@Composable
fun MasteryOverviewCard(
    overallMastery: Int = 62,
    conceptsMastered: Int = 13,
    conceptsLearning: Int = 5,
    conceptsWeak: Int = 2
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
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
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Overall mastery",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = "Across all concepts",
                        style = MaterialTheme.typography.bodySmall,
                        color = PolyMindTextSecondary
                    )
                }

                Text(
                    text = "$overallMastery%",
                    style = MaterialTheme.typography.headlineSmall,
                    color = PolyMindGreen
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                MasteryStat(
                    value = conceptsMastered,
                    label = "Mastered",
                    color = PolyMindGreen
                )

                MasteryStat(
                    value = conceptsLearning,
                    label = "Learning",
                    color = PolyMindOrange
                )

                MasteryStat(
                    value = conceptsWeak,
                    label = "Needs focus",
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
private fun MasteryStat(
    value: Int,
    label: String,
    color: androidx.compose.ui.graphics.Color
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(3.dp)
    ) {
        Text(
            text = value.toString(),
            style = MaterialTheme.typography.titleLarge,
            color = color
        )

        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = PolyMindTextSecondary
        )
    }
}