package com.example.assignment1.presentation.ui.screens.results

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.assignment1.presentation.ui.components.PollCard
import com.example.assignment1.presentation.view_model.results.ResultsUiState
import com.example.assignment1.presentation.view_model.results.ResultsViewModel

@Composable
fun ResultsScreen(
    onNavigateBack: () -> Unit,
    onNavigateToPollResults: (Int) -> Unit,
    viewModel: ResultsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    ResultsScreenContent(
        uiState = uiState,
        onNavigateBack = onNavigateBack,
        onNavigateToPollResults = onNavigateToPollResults
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ResultsScreenContent(
    uiState: ResultsUiState,
    onNavigateBack: () -> Unit,
    onNavigateToPollResults: (Int) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Results") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        when (uiState) {
            is ResultsUiState.Init, is ResultsUiState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentAlignment = Alignment.Center
                ) { CircularProgressIndicator() }
            }
            is ResultsUiState.Error -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentAlignment = Alignment.Center
                ) { Text("Error: ${uiState.message}") }
            }
            is ResultsUiState.Success -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(uiState.polls) { poll ->
                        PollCard(
                            poll = poll,
                            onClick = { onNavigateToPollResults(poll.id) }
                        )
                    }
                }
            }
        }
    }
}