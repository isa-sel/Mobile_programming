package com.example.assignment1.presentation.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.assignment1.presentation.ui.components.PollCard
import com.example.assignment1.presentation.ui.components.StatCard
import com.example.assignment1.presentation.view_model.auth.LogoutViewModel
import com.example.assignment1.presentation.view_model.home.HomeUiState
import com.example.assignment1.presentation.view_model.home.HomeViewModel

@Composable
fun HomeScreen(
    onNavigateToPollList: () -> Unit,
    onNavigateToCreatePoll: () -> Unit,
    onNavigateToPollDetails: (Int) -> Unit,
    onNavigateToRemotePosts: () -> Unit,
    onNavigateToFirestorePolls: () -> Unit,
    onLogout: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel(),
    logoutViewModel: LogoutViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    HomeScreenContent(
        uiState = uiState,
        onNavigateToPollList = onNavigateToPollList,
        onNavigateToCreatePoll = onNavigateToCreatePoll,
        onNavigateToPollDetails = onNavigateToPollDetails,
        onNavigateToRemotePosts = onNavigateToRemotePosts,
        onNavigateToFirestorePolls = onNavigateToFirestorePolls,
        onLogout = {
            logoutViewModel.logout()
            onLogout()
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeScreenContent(
    uiState: HomeUiState,
    onNavigateToPollList: () -> Unit,
    onNavigateToCreatePoll: () -> Unit,
    onNavigateToPollDetails: (Int) -> Unit,
    onNavigateToRemotePosts: () -> Unit,
    onNavigateToFirestorePolls: () -> Unit,
    onLogout: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Polling App") },
                actions = {
                    IconButton(onClick = onLogout) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                            contentDescription = "Logout"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onNavigateToCreatePoll) {
                Icon(Icons.Default.Add, contentDescription = "Create Poll")
            }
        }
    ) { padding ->
        when (uiState) {
            is HomeUiState.Init, is HomeUiState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentAlignment = Alignment.Center
                ) { CircularProgressIndicator() }
            }
            is HomeUiState.Error -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentAlignment = Alignment.Center
                ) { Text("Error: ${uiState.message}") }
            }
            is HomeUiState.Success -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            StatCard(
                                modifier = Modifier.weight(1f),
                                label = "Total Polls",
                                value = uiState.polls.size.toString()
                            )
                            StatCard(
                                modifier = Modifier.weight(1f),
                                label = "Total Votes",
                                value = uiState.totalVotes.toString()
                            )
                        }
                    }
                    item {
                        OutlinedButton(
                            onClick = onNavigateToRemotePosts,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Remote Posts (API)")
                        }
                    }
                    item {
                        OutlinedButton(
                            onClick = onNavigateToFirestorePolls,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Cloud Polls (Firestore)")
                        }
                    }
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Recent Polls", style = MaterialTheme.typography.titleMedium)
                            TextButton(onClick = onNavigateToPollList) { Text("See All") }
                        }
                    }
                    items(uiState.polls.take(3)) { poll ->
                        PollCard(poll = poll, onClick = { onNavigateToPollDetails(poll.id) })
                    }
                }
            }
        }
    }
}