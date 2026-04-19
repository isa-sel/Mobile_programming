package com.example.assignment1.presentation.ui.screens.details

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.assignment1.presentation.ui.components.VoteOptionCard
import com.example.assignment1.presentation.viewmodel.PollViewModel

@Composable
fun PollDetailsScreen(
    viewModel: PollViewModel,
    onBack: () -> Unit,
    onViewResults: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val poll = uiState.selectedPoll

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        if (poll == null) {
            Text(
                text = "Poll not found.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            Text(
                text = "Cast Your Vote",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = poll.question,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(8.dp))

            SuggestionChip(
                onClick = {},
                label = { Text(poll.category) }
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Total votes: ${poll.options.sumOf { it.votes }}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Choose an option:",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            // LazyColumn for vote options
            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                items(
                    items = poll.options,
                    key = { it.id }
                ) { option ->
                    VoteOptionCard(
                        option = option,
                        onVote = { viewModel.vote(poll.id, option.id) }
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                }
            }

            Button(
                onClick = onViewResults,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("View Results")
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedButton(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Back")
            }
        }
    }
}