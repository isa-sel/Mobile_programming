package com.example.assignment1.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.assignment1.ui.screens.createpoll.CreatePollScreen
import com.example.assignment1.ui.screens.details.PollDetailsScreen
import com.example.assignment1.ui.screens.home.HomeScreen
import com.example.assignment1.ui.screens.polls.PollListScreen
import com.example.assignment1.ui.screens.results.ResultsScreen
import com.example.assignment1.viewmodel.PollViewModel

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    // Single shared ViewModel instance so state is consistent across all screens
    val pollViewModel: PollViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = AppRoutes.Home.route
    ) {
        composable(AppRoutes.Home.route) {
            HomeScreen(
                onGoToPolls = { navController.navigate(AppRoutes.PollList.route) },
                onGoToCreatePoll = { navController.navigate(AppRoutes.CreatePoll.route) },
                onGoToResults = { navController.navigate(AppRoutes.Results.route) }
            )
        }

        composable(AppRoutes.PollList.route) {
            PollListScreen(
                viewModel = pollViewModel,
                onBack = { navController.popBackStack() },
                onAddPoll = { navController.navigate(AppRoutes.CreatePoll.route) },
                onPollClick = { navController.navigate(AppRoutes.PollDetails.route) }
            )
        }

        composable(AppRoutes.CreatePoll.route) {
            CreatePollScreen(
                viewModel = pollViewModel,
                onBack = { navController.popBackStack() },
                onPollCreated = { navController.popBackStack() }
            )
        }

        composable(AppRoutes.PollDetails.route) {
            PollDetailsScreen(
                viewModel = pollViewModel,
                onBack = { navController.popBackStack() },
                onViewResults = { navController.navigate(AppRoutes.Results.route) }
            )
        }

        composable(AppRoutes.Results.route) {
            ResultsScreen(
                viewModel = pollViewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}