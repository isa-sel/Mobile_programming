package com.example.assignment1.presentation.ui.screens.details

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
import com.example.assignment1.presentation.ui.components.VoteOptionCard
import com.example.assignment1.presentation.view_model.polldetails.PollDetailsUiState
import com.example.assignment1.presentation.view_model.polldetails.PollDetailsViewModel

@Composable
fun PollDetailsScreen(
    onNavigateBack: () -> Unit,
    onNavigateToResults: (Int) -> Unit,
    viewModel: PollDetailsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    PollDetailsScreenContent(
        uiState = uiState,
        onNavigateBack = onNavigateBack,
        onNavigateToResults = onNavigateToResults,
        onVote = { optionId -> viewModel.vote(optionId) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PollDetailsScreenContent(
    uiState: PollDetailsUiState,
    onNavigateBack: () -> Unit,
    onNavigateToResults: (Int) -> Unit,
    onVote: (Int) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Poll Details") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        when (uiState) {
            is PollDetailsUiState.Init, is PollDetailsUiState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentAlignment = Alignment.Center
                ) { CircularProgressIndicator() }
            }
            is PollDetailsUiState.Error -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentAlignment = Alignment.Center
                ) { Text("Error: ${uiState.message}") }
            }
            is PollDetailsUiState.Success -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Text(
                            text = uiState.poll.question,
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = uiState.poll.category,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                    items(uiState.poll.options) { option ->
                        VoteOptionCard(
                            option = option,
                            onVote = { if (!uiState.hasVoted) onVote(option.id) }
                        )
                    }
                    if (uiState.hasVoted) {
                        item {
                            Spacer(modifier = Modifier.height(8.dp))
                            Button(
                                onClick = { onNavigateToResults(uiState.poll.id) },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("See Results")
                            }
                        }
                    }
                }
            }
        }
    }
}