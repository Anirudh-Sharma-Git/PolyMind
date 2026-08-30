package com.polymind.learner.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.polymind.learner.PolyMindApplication
import com.polymind.learner.ui.components.PolyMindBottomBar
import com.polymind.learner.ui.screens.auth.LoginScreen
import com.polymind.learner.ui.screens.auth.SignupScreen
import com.polymind.learner.ui.screens.home.HomeScreen
import com.polymind.learner.ui.screens.profile.ProfileScreen
import com.polymind.learner.ui.screens.results.ResultsScreen
import com.polymind.learner.ui.screens.splash.SplashScreen
import com.polymind.learner.ui.screens.tests.TestResultScreen
import com.polymind.learner.ui.screens.tests.TestTakingScreen
import com.polymind.learner.ui.screens.tests.TestsScreen
import com.polymind.learner.ui.viewmodel.AuthViewModel
import com.polymind.learner.ui.viewmodel.AuthViewModelFactory

@Composable
fun PolyMindApp() {

    val navController = rememberNavController()

    // Get the application-level dependency container.
    val context = LocalContext.current

    val appContainer =
        (context.applicationContext as PolyMindApplication)
            .appContainer

    // Auth ViewModel receives its dependencies from AppContainer.
    val authViewModel: AuthViewModel = viewModel(
        factory = AuthViewModelFactory(
            authRepository = appContainer.authRepository,
            sessionRepository = appContainer.sessionRepository
        )
    )

    val authState by authViewModel
        .uiState
        .collectAsStateWithLifecycle()

    val backStackEntry =
        navController.currentBackStackEntryAsState()

    val currentRoute =
        backStackEntry.value?.destination?.route

    val showBottomBar =
        currentRoute == Screen.Home.route ||
                currentRoute == Screen.Tests.route ||
                currentRoute == Screen.Results.route ||
                currentRoute == Screen.Profile.route

    Scaffold(
        bottomBar = {

            if (showBottomBar) {

                PolyMindBottomBar(
                    currentRoute = currentRoute,
                    onNavigate = { route ->

                        navController.navigate(route) {

                            launchSingleTop = true
                        }
                    }
                )
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = "splash",
            modifier = Modifier.padding(innerPadding)
        ) {

            // ─────────────────────────────
            // Splash
            // ─────────────────────────────

            composable("splash") {

                SplashScreen(
                    onFinished = {

                        if (authState.isLoggedIn) {

                            navController.navigate(
                                Screen.Home.route
                            ) {

                                popUpTo("splash") {
                                    inclusive = true
                                }
                            }

                        } else {

                            navController.navigate("login") {

                                popUpTo("splash") {
                                    inclusive = true
                                }
                            }
                        }
                    }
                )
            }

            // ─────────────────────────────
            // Login
            // ─────────────────────────────

            composable("login") {

                LoginScreen(
                    uiState = authState,

                    onLogin = { email, password ->

                        authViewModel.login(
                            email = email,
                            password = password,
                            onSuccess = {

                                navController.navigate(
                                    Screen.Home.route
                                ) {

                                    popUpTo("login") {
                                        inclusive = true
                                    }
                                }
                            }
                        )
                    },

                    onSignup = {

                        authViewModel.clearError()

                        navController.navigate("signup")
                    }
                )
            }

            // ─────────────────────────────
            // Signup
            // ─────────────────────────────

            composable("signup") {

                SignupScreen(
                    uiState = authState,

                    onSignup = { name, email, password ->

                        authViewModel.signup(
                            name = name,
                            email = email,
                            password = password,
                            onSuccess = {

                                navController.navigate(
                                    Screen.Home.route
                                ) {

                                    popUpTo("signup") {
                                        inclusive = true
                                    }
                                }
                            }
                        )
                    },

                    onLogin = {

                        authViewModel.clearError()

                        navController.popBackStack()
                    }
                )
            }

            // ─────────────────────────────
            // Home
            // ─────────────────────────────

            composable(Screen.Home.route) {

                HomeScreen()
            }

            // ─────────────────────────────
            // Tests
            // ─────────────────────────────

            composable(Screen.Tests.route) {

                TestsScreen(
                    onStartDiagnosticTest = {

                        navController.navigate(
                            "test_taking"
                        )
                    }
                )
            }

            // ─────────────────────────────
            // Test Taking
            // ─────────────────────────────

            composable("test_taking") {

                TestTakingScreen(
                    onBack = {

                        navController.popBackStack()
                    },

                    onTestComplete = { score ->

                        navController.navigate(
                            "test_result/$score"
                        )
                    }
                )
            }

            // ─────────────────────────────
            // Test Result
            // ─────────────────────────────

            composable("test_result/{score}") { backStackEntry ->

                val score =
                    backStackEntry.arguments
                        ?.getString("score")
                        ?.toIntOrNull()
                        ?: 0

                TestResultScreen(
                    score = score,

                    onDone = {

                        navController.navigate(
                            Screen.Tests.route
                        ) {

                            popUpTo("test_taking") {
                                inclusive = true
                            }
                        }
                    }
                )
            }

            // ─────────────────────────────
            // Results
            // ─────────────────────────────

            composable(Screen.Results.route) {

                ResultsScreen()
            }

            // ─────────────────────────────
            // Profile
            // ─────────────────────────────

            composable(Screen.Profile.route) {

                ProfileScreen()
            }
        }
    }
}