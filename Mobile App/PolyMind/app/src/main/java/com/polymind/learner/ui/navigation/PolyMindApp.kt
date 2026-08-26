package com.polymind.learner.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.polymind.learner.ui.components.PolyMindBottomBar
import com.polymind.learner.ui.screens.home.HomeScreen
import com.polymind.learner.ui.screens.tests.TestsScreen
import com.polymind.learner.ui.screens.results.ResultsScreen
import com.polymind.learner.ui.screens.profile.ProfileScreen

@Composable
fun PolyMindApp() {

    val navController = rememberNavController()

    val backStackEntry =
        navController.currentBackStackEntryAsState()

    val currentRoute =
        backStackEntry.value?.destination?.route

    Scaffold(
        bottomBar = {
            PolyMindBottomBar(
                currentRoute = currentRoute,
                onNavigate = { route ->
                    navController.navigate(route)
                }
            )
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {

            composable(Screen.Home.route) {
                HomeScreen()
            }

            composable(Screen.Tests.route) {
                TestsScreen()
            }

            composable(Screen.Results.route) {
                ResultsScreen()
            }

            composable(Screen.Profile.route) {
                ProfileScreen()
            }
        }
    }
}