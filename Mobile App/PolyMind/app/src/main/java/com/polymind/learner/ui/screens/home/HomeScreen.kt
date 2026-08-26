package com.polymind.learner.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.polymind.learner.ui.components.HomeHeader
import com.polymind.learner.ui.components.HomeProgressCard
import com.polymind.learner.ui.components.LearningFocusCard
import com.polymind.learner.ui.components.QuickActionCard
import com.polymind.learner.ui.components.RecentActivityCard
import com.polymind.learner.ui.theme.PolyMindTextSecondary

@Composable
fun HomeScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(
                rememberScrollState()
            )
            .padding(
                top = 24.dp,
                bottom = 28.dp
            ),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        HomeHeader(
            userName = "Learner"
        )

        HomeProgressCard(
            progress = 0.65f,
            completed = 13,
            total = 20
        )

        LearningFocusCard(
            topic = "Recursion",
            mastery = 38,
            onContinue = {}
        )

        QuickActionCard(
            title = "Start a Test",
            description = "Test your knowledge and discover your weak areas.",
            onClick = {}
        )

        Column(
            modifier = Modifier.padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "Recent activity",
                style = MaterialTheme.typography.titleLarge
            )

            Text(
                text = "Your latest learning progress",
                style = MaterialTheme.typography.bodySmall,
                color = PolyMindTextSecondary
            )
        }

        RecentActivityCard(
            title = "Recent Test",
            subtitle = "Dynamic Programming • Jul 23",
            score = "40%"
        )
    }
}