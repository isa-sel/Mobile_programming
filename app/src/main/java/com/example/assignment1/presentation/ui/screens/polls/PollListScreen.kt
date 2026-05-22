package com.example.assignment1.presentation.ui.screens.polls

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.assignment1.presentation.ui.components.PollCard
import com.example.assignment1.presentation.view_model.polllist.PollListUiState
import com.example.assignment1.presentation.view_model.polllist.PollListViewModel

@Composable
fun PollListScreen(
    onNavigateBack: () -> Unit,
    onNavigateToCreatePoll: () -> Unit,
    onNavigateToPollDetails: (Int) -> Unit,
    viewModel: PollListViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    PollListScreenContent(
        uiState = uiState,
        onNavigateBack = onNavigateBack,
        onNavigateToCreatePoll = onNavigateToCreatePoll,
        onNavigateToPollDetails = onNavigateToPollDetails
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PollListScreenContent(
    uiState: PollListUiState,
    onNavigateBack: () -> Unit,
    onNavigateToCreatePoll: () -> Unit,
    onNavigateToPollDetails: (Int) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("All Polls") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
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
            is PollListUiState.Init, is PollListUiState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentAlignment = Alignment.Center
                ) { CircularProgressIndicator() }
            }
            is PollListUiState.Error -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentAlignment = Alignment.Center
                ) { Text("Error: ${uiState.message}") }
            }
            is PollListUiState.Success -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(uiState.polls) { poll ->
                        PollCard(poll = poll, onClick = { onNavigateToPollDetails(poll.id) })
                    }
                }
            }
        }
    }
}