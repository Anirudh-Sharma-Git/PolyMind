package com.polymind.learner.ui.screens.splash

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.polymind.learner.ui.theme.PolyMindPrimary
import com.polymind.learner.ui.theme.PolyMindTextSecondary
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onFinished: () -> Unit
) {
    var logoVisible by remember {
        mutableStateOf(false)
    }

    var titleVisible by remember {
        mutableStateOf(false)
    }

    var subtitleVisible by remember {
        mutableStateOf(false)
    }

    val logoScale by animateFloatAsState(
        targetValue = if (logoVisible) 1f else 0.3f,
        animationSpec = tween(
            durationMillis = 900,
            easing = FastOutSlowInEasing
        ),
        label = "logoScale"
    )

    LaunchedEffect(Unit) {

        logoVisible = true

        delay(400)

        titleVisible = true

        delay(300)

        subtitleVisible = true

        delay(1500)

        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // Logo
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .scale(logoScale)
                    .clip(CircleShape)
                    .background(
                        PolyMindPrimary.copy(alpha = 0.10f)
                    ),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = "P",
                    style = MaterialTheme.typography.displayLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = PolyMindPrimary
                    )
                )
            }

            Spacer(
                modifier = Modifier.height(32.dp)
            )

            // App name
            AnimatedVisibility(
                visible = titleVisible,
                enter = fadeIn(
                    animationSpec = tween(
                        durationMillis = 800,
                        easing = FastOutSlowInEasing
                    )
                ) + scaleIn(
                    initialScale = 0.9f,
                    animationSpec = tween(
                        durationMillis = 800,
                        easing = FastOutSlowInEasing
                    )
                )
            ) {

                Text(
                    text = "PolyMind",
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    ),
                    textAlign = TextAlign.Center
                )
            }

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            // Subtitle
            AnimatedVisibility(
                visible = subtitleVisible,
                enter = fadeIn(
                    animationSpec = tween(
                        durationMillis = 600,
                        easing = FastOutSlowInEasing
                    )
                )
            ) {

                Text(
                    text = "Learn smarter. Grow faster.",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = PolyMindTextSecondary
                    ),
                    textAlign = TextAlign.Center
                )
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            // Loading dots
            AnimatedVisibility(
                visible = subtitleVisible,
                enter = fadeIn(
                    animationSpec = tween(
                        durationMillis = 500
                    )
                )
            ) {
                LoadingDots()
            }
        }
    }
}

@Composable
private fun LoadingDots() {

    val dotStates = listOf(
        remember { mutableStateOf(false) },
        remember { mutableStateOf(false) },
        remember { mutableStateOf(false) }
    )

    LaunchedEffect(Unit) {

        while (true) {

            dotStates.forEach { state ->

                state.value = true

                delay(300)

                state.value = false

                delay(300)
            }
        }
    }

    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        dotStates.forEach { state ->

            val scale by animateFloatAsState(
                targetValue = if (state.value) 1.2f else 0.8f,
                animationSpec = tween(
                    durationMillis = 300,
                    easing = FastOutSlowInEasing
                ),
                label = "dotScale"
            )

            val alpha by animateFloatAsState(
                targetValue = if (state.value) 1f else 0.4f,
                animationSpec = tween(
                    durationMillis = 300,
                    easing = FastOutSlowInEasing
                ),
                label = "dotAlpha"
            )

            Box(
                modifier = Modifier
                    .size(8.dp)
                    .scale(scale)
                    .clip(CircleShape)
                    .background(
                        PolyMindPrimary.copy(alpha = alpha)
                    )
            )
        }
    }
}