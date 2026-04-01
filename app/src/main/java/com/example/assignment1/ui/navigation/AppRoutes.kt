package com.example.assignment1.ui.navigation

sealed class AppRoutes(val route: String) {
    data object Home : AppRoutes("home")
    data object PollList : AppRoutes("poll_list")
    data object CreatePoll : AppRoutes("create_poll")
    data object PollDetails : AppRoutes("poll_details")
    data object Results : AppRoutes("results")
}