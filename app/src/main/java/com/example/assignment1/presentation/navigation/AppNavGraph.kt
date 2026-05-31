package com.example.assignment1.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.assignment1.presentation.ui.screens.auth.LoginScreen
import com.example.assignment1.presentation.ui.screens.auth.RegistrationScreen
import com.example.assignment1.presentation.ui.screens.createpoll.CreatePollScreen
import com.example.assignment1.presentation.ui.screens.details.PollDetailsScreen
import com.example.assignment1.presentation.ui.screens.firestorepoll.FirestorePollScreen
import com.example.assignment1.presentation.ui.screens.home.HomeScreen
import com.example.assignment1.presentation.ui.screens.polls.PollListScreen
import com.example.assignment1.presentation.ui.screens.remotepoll.RemotePostScreen
import com.example.assignment1.presentation.ui.screens.results.PollResultsScreen
import com.example.assignment1.presentation.ui.screens.results.ResultsScreen
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    val startDestination = if (Firebase.auth.currentUser != null) {
        AppRoutes.Home.route
    } else {
        AppRoutes.Login.route
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(AppRoutes.Home.route) {
            HomeScreen(
                onNavigateToPollList = { navController.navigate(AppRoutes.PollList.route) },
                onNavigateToCreatePoll = { navController.navigate(AppRoutes.CreatePoll.route) },
                onNavigateToPollDetails = { pollId ->
                    navController.navigate(AppRoutes.PollDetails.createRoute(pollId))
                },
                onNavigateToRemotePosts = { navController.navigate(AppRoutes.RemotePosts.route) },
                onNavigateToFirestorePolls = { navController.navigate(AppRoutes.FirestorePolls.route) },
                onLogout = {
                    navController.navigate(AppRoutes.Login.route) {
                        popUpTo(0) { inclusive = true }  // wipe the back stack
                    }
                }
            )
        }

        composable(AppRoutes.PollList.route) {
            PollListScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToCreatePoll = { navController.navigate(AppRoutes.CreatePoll.route) },
                onNavigateToPollDetails = { pollId ->
                    navController.navigate(AppRoutes.PollDetails.createRoute(pollId))
                }
            )
        }

        composable(AppRoutes.CreatePoll.route) {
            CreatePollScreen(
                onNavigateBack = { navController.popBackStack() },
                onPollCreated = { navController.popBackStack() }
            )
        }

        composable(AppRoutes.Results.route) {
            ResultsScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToPollResults = { pollId ->
                    navController.navigate(AppRoutes.PollResults.createRoute(pollId))
                }
            )
        }

        composable(
            route = AppRoutes.PollDetails.route,
            arguments = listOf(navArgument("pollId") { type = NavType.IntType })
        ) {
            PollDetailsScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToResults = { pollId ->
                    navController.navigate(AppRoutes.PollResults.createRoute(pollId))
                }
            )
        }

        composable(
            route = AppRoutes.PollResults.route,
            arguments = listOf(navArgument("pollId") { type = NavType.IntType })
        ) {
            PollResultsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(AppRoutes.RemotePosts.route) {
            RemotePostScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(AppRoutes.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(AppRoutes.Home.route) {
                        popUpTo(AppRoutes.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = { navController.navigate(AppRoutes.Register.route) }
            )
        }

        composable(AppRoutes.Register.route) {
            RegistrationScreen(
                onRegisterSuccess = {
                    navController.navigate(AppRoutes.Home.route) {
                        popUpTo(AppRoutes.Register.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = { navController.popBackStack() }
            )
        }

        composable(AppRoutes.FirestorePolls.route) {
            FirestorePollScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}