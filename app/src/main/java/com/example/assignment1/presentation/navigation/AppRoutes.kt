package com.example.assignment1.presentation.navigation

sealed class AppRoutes(val route: String) {
    data object Home : AppRoutes("home")
    data object PollList : AppRoutes("poll_list")
    data object CreatePoll : AppRoutes("create_poll")
    data object Results : AppRoutes("results")

    // Screens that receive a pollId argument
    data object PollDetails : AppRoutes("poll_details/{pollId}") {
        fun createRoute(pollId: Int) = "poll_details/$pollId"
    }

    data object PollResults : AppRoutes("poll_results/{pollId}") {
        fun createRoute(pollId: Int) = "poll_results/$pollId"
    }
}