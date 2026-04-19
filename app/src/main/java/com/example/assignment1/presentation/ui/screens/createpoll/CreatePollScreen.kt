package com.example.assignment1.presentation.ui.screens.createpoll

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.assignment1.presentation.viewmodel.PollViewModel

@Composable
fun CreatePollScreen(
    viewModel: PollViewModel,
    onBack: () -> Unit,
    onPollCreated: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(
            text = "Create a Poll",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Question field
        OutlinedTextField(
            value = uiState.questionInput,
            onValueChange = { viewModel.onQuestionChange(it) },
            label = { Text("Poll question") },
            placeholder = { Text("e.g. What is your favourite season?") },
            isError = uiState.questionError != null,
            supportingText = {
                if (uiState.questionError != null) {
                    Text(
                        text = uiState.questionError!!,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Option 1 field
        OutlinedTextField(
            value = uiState.optionOneInput,
            onValueChange = { viewModel.onOptionOneChange(it) },
            label = { Text("Option 1") },
            placeholder = { Text("e.g. Spring") },
            isError = uiState.optionsError != null,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Option 2 field
        OutlinedTextField(
            value = uiState.optionTwoInput,
            onValueChange = { viewModel.onOptionTwoChange(it) },
            label = { Text("Option 2") },
            placeholder = { Text("e.g. Autumn") },
            isError = uiState.optionsError != null,
            supportingText = {
                if (uiState.optionsError != null) {
                    Text(
                        text = uiState.optionsError!!,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Save button — disabled until all three fields are filled
        Button(
            onClick = {
                viewModel.addPoll()
                onPollCreated()
            },
            enabled = uiState.isCreatePollValid,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Poll")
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