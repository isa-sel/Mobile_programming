package com.example.assignment1.presentation.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.assignment1.presentation.ui.components.PollCard
import com.example.assignment1.presentation.ui.components.StatCard
import com.example.assignment1.presentation.viewmodel.PollViewModel

@Composable
fun HomeScreen(
    viewModel: PollViewModel,
    onGoToPolls: () -> Unit,
    onGoToCreatePoll: () -> Unit,
    onGoToResults: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Polling App",
            style = MaterialTheme.typography.displaySmall,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Create polls and vote on topics",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        // LazyRow 1 — stats strip
        Text(
            text = "Overview",
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
        )

        val stats = listOf(
            "Total Polls" to "${uiState.polls.size}",
            "Total Votes" to "${uiState.totalVotes}",
            "Most Voted" to (uiState.mostVotedPoll?.question?.take(12)?.plus("…") ?: "None")
        )

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(horizontal = 4.dp)
        ) {
            items(stats) { (label, value) ->
                StatCard(label = label, value = value)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // LazyRow 2 — recent polls preview
        if (uiState.polls.isNotEmpty()) {
            Text(
                text = "Recent Polls",
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            )

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 4.dp)
            ) {
                items(uiState.polls.takeLast(3)) { poll ->
                    PollCard(
                        poll = poll,
                        onClick = onGoToPolls,
                        modifier = Modifier.fillParentMaxWidth(0.75f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onGoToPolls,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("View All Polls")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onGoToCreatePoll,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Create Poll")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onGoToResults,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("View Results")
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}