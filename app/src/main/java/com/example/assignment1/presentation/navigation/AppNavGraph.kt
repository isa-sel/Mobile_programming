package com.example.assignment1.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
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
import com.example.assignment1.presentation.viewmodel.PollViewModel

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    val pollViewModel: PollViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = AppRoutes.Home.route
    ) {
        composable(AppRoutes.Home.route) {
            HomeScreen(
                viewModel = pollViewModel,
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
                onPollClick = { pollId ->
                    pollViewModel.selectPoll(pollId)
                    navController.navigate(AppRoutes.PollDetails.createRoute(pollId))
                }
            )
        }

        composable(AppRoutes.CreatePoll.route) {
            CreatePollScreen(
                viewModel = pollViewModel,
                onBack = { navController.popBackStack() },
                onPollCreated = { navController.popBackStack() }
            )
        }

        // PollDetails receives pollId as a route argument
        composable(
            route = AppRoutes.PollDetails.route,
            arguments = listOf(
                navArgument("pollId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val pollId = backStackEntry.arguments?.getInt("pollId") ?: return@composable
            pollViewModel.selectPoll(pollId)
            PollDetailsScreen(
                viewModel = pollViewModel,
                onBack = { navController.popBackStack() },
                onViewResults = {
                    navController.navigate(AppRoutes.PollResults.createRoute(pollId))
                }
            )
        }

        // PollResults receives pollId as a route argument
        composable(
            route = AppRoutes.PollResults.route,
            arguments = listOf(
                navArgument("pollId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val pollId = backStackEntry.arguments?.getInt("pollId") ?: return@composable
            pollViewModel.selectPoll(pollId)
            PollResultsScreen(
                viewModel = pollViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        // Results overview — shows all polls
        composable(AppRoutes.Results.route) {
            ResultsScreen(
                viewModel = pollViewModel,
                onBack = { navController.popBackStack() },
                onPollClick = { pollId ->
                    pollViewModel.selectPoll(pollId)
                    navController.navigate(AppRoutes.PollResults.createRoute(pollId))
                }
            )
        }
    }
}