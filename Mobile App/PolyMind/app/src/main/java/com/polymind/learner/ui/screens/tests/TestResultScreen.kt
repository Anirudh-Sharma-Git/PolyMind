package com.polymind.learner.ui.screens.tests

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TestResultScreen(
    score: Int,
    onDone: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Test Completed",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "$score%",
            style = MaterialTheme.typography.displayMedium,
            modifier = Modifier.padding(vertical = 16.dp)
        )

        Text(
            text = "Your diagnostic test has been completed.",
            style = MaterialTheme.typography.bodyLarge
        )

        Button(
            onClick = onDone,
            modifier = Modifier.padding(top = 24.dp)
        ) {
            Text("Back to Tests")
        }
    }
}