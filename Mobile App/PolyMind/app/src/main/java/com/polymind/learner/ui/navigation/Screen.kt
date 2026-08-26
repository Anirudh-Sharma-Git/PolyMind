package com.polymind.learner.ui.navigation

sealed class Screen(
    val route: String
) {
    data object Home : Screen("home")
    data object Tests : Screen("tests")
    data object Results : Screen("results")
    data object KnowledgeGraph : Screen("knowledge_graph")
    data object AIReport : Screen("ai_report")
    data object Chatbot : Screen("chatbot")
    data object Resources : Screen("resources")
    data object Roadmap : Screen("roadmap")
    data object Profile : Screen("profile")
}