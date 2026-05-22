package com.example.assignment1.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.assignment1.presentation.ui.screens.createpoll.CreatePollScreen
import com.example.assignment1.presentation.ui.screens.details.PollDetailsScreen
import com.example.assignment1.presentation.ui.screens.home.HomeScreen
import com.example.assignment1.presentation.ui.screens.polls.PollListScreen
import com.example.assignment1.presentation.ui.screens.results.PollResultsScreen
import com.example.assignment1.presentation.ui.screens.results.ResultsScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppRoutes.Home.route
    ) {
        composable(AppRoutes.Home.route) {
            HomeScreen(
                onNavigateToPollList = { navController.navigate(AppRoutes.PollList.route) },
                onNavigateToCreatePoll = { navController.navigate(AppRoutes.CreatePoll.route) },
                onNavigateToPollDetails = { pollId ->
                    navController.navigate(AppRoutes.PollDetails.createRoute(pollId))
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
    }
}