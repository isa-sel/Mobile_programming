package com.example.assignment1.presentation.ui.screens.firestorepoll

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.assignment1.model.FirestorePoll
import com.example.assignment1.presentation.view_model.firestorepoll.FirestorePollUiState
import com.example.assignment1.presentation.view_model.firestorepoll.FirestorePollViewModel

@Composable
fun FirestorePollScreen(
    onNavigateBack: () -> Unit,
    viewModel: FirestorePollViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    FirestorePollScreenContent(
        uiState = uiState,
        onNavigateBack = onNavigateBack,
        onAddPoll = { question -> viewModel.addPoll(question) },
        onDeletePoll = { id -> viewModel.deletePoll(id) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun FirestorePollScreenContent(
    uiState: FirestorePollUiState,
    onNavigateBack: () -> Unit,
    onAddPoll: (String) -> Unit,
    onDeletePoll: (String) -> Unit
) {
    var question by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Cloud Polls (Firestore)") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = question,
                onValueChange = { question = it },
                label = { Text("Poll question") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = {
                    onAddPoll(question)
                    question = ""
                },
                enabled = question.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add poll to cloud")
            }

            Spacer(modifier = Modifier.height(16.dp))

            when (uiState) {
                is FirestorePollUiState.Init, is FirestorePollUiState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) { CircularProgressIndicator() }
                }
                is FirestorePollUiState.Error -> {
                    Text(
                        text = uiState.message,
                        color = MaterialTheme.colorScheme.error
                    )
                }
                is FirestorePollUiState.Success -> {
                    if (uiState.polls.isEmpty()) {
                        Text(
                            text = "No cloud polls yet. Add one above — it appears in realtime.",
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            contentPadding = PaddingValues(vertical = 8.dp)
                        ) {
                            items(uiState.polls, key = { it.id }) { poll ->
                                FirestorePollCard(
                                    poll = poll,
                                    onDelete = { onDeletePoll(poll.id) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FirestorePollCard(
    poll: FirestorePoll,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = poll.question,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.weight(1f)
            )
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Delete")
            }
        }
    }
}