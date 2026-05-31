package com.example.assignment1.presentation.navigation

sealed class AppRoutes(val route: String) {
    object Home : AppRoutes("home")
    object PollList : AppRoutes("poll_list")
    object CreatePoll : AppRoutes("create_poll")
    object Results : AppRoutes("results")
    object PollDetails : AppRoutes("poll_details/{pollId}") {
        fun createRoute(pollId: Int) = "poll_details/$pollId"
    }
    object PollResults : AppRoutes("poll_results/{pollId}") {
        fun createRoute(pollId: Int) = "poll_results/$pollId"
    }
    object RemotePosts : AppRoutes("remote_posts")

    object Login : AppRoutes("login")
    object Register : AppRoutes("register")
    object FirestorePolls : AppRoutes("firestore_polls")
}