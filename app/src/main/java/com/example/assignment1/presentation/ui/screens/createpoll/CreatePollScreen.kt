package com.example.assignment1.presentation.ui.screens.createpoll

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.assignment1.presentation.view_model.createpoll.CreatePollUiState
import com.example.assignment1.presentation.view_model.createpoll.CreatePollViewModel

@Composable
fun CreatePollScreen(
    onNavigateBack: () -> Unit,
    onPollCreated: () -> Unit,
    viewModel: CreatePollViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState) {
        if (uiState is CreatePollUiState.PollCreated) {
            onPollCreated()
        }
    }

    CreatePollScreenContent(
        uiState = uiState,
        onNavigateBack = onNavigateBack,
        onCreatePoll = { question, categoryId, options ->
            viewModel.createPoll(question, categoryId, options)
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CreatePollScreenContent(
    uiState: CreatePollUiState,
    onNavigateBack: () -> Unit,
    onCreatePoll: (String, Int, List<String>) -> Unit
) {
    var question by remember { mutableStateOf("") }
    var options by remember { mutableStateOf(listOf("", "")) }
    var selectedCategoryId by remember { mutableStateOf(-1) }
    var expanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Create Poll") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        when (uiState) {
            is CreatePollUiState.Init, is CreatePollUiState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentAlignment = Alignment.Center
                ) { CircularProgressIndicator() }
            }
            is CreatePollUiState.Error -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentAlignment = Alignment.Center
                ) { Text("Error: ${uiState.message}") }
            }
            is CreatePollUiState.PollCreated -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentAlignment = Alignment.Center
                ) { CircularProgressIndicator() }
            }
            is CreatePollUiState.Success -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        OutlinedTextField(
                            value = question,
                            onValueChange = { question = it },
                            label = { Text("Question") },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    item {
                        ExposedDropdownMenuBox(
                            expanded = expanded,
                            onExpandedChange = { expanded = !expanded }
                        ) {
                            val selectedCategory = uiState.categories.find {
                                it.categoryId == selectedCategoryId
                            }
                            OutlinedTextField(
                                value = selectedCategory?.name ?: "Select Category",
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Category") },
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                                },
                                modifier = Modifier.fillMaxWidth().menuAnchor()
                            )
                            ExposedDropdownMenu(
                                expanded = expanded,
                                onDismissRequest = { expanded = false }
                            ) {
                                uiState.categories.forEach { category ->
                                    DropdownMenuItem(
                                        text = { Text(category.name) },
                                        onClick = {
                                            selectedCategoryId = category.categoryId
                                            expanded = false
                                        }
                                    )
                                }
                            }
                        }
                    }
                    item {
                        Text("Options", style = MaterialTheme.typography.titleMedium)
                    }
                    itemsIndexed(options) { index, option ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = option,
                                onValueChange = { newValue ->
                                    options = options.toMutableList().also { it[index] = newValue }
                                },
                                label = { Text("Option ${index + 1}") },
                                modifier = Modifier.weight(1f)
                            )
                            if (options.size > 2) {
                                IconButton(onClick = {
                                    options = options.toMutableList().also { it.removeAt(index) }
                                }) {
                                    Icon(Icons.Default.Delete, contentDescription = "Remove")
                                }
                            }
                        }
                    }
                    item {
                        TextButton(
                            onClick = { options = options + "" },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Default.Add, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Add Option")
                        }
                    }
                    item {
                        Button(
                            onClick = {
                                onCreatePoll(
                                    question,
                                    selectedCategoryId,
                                    options.filter { it.isNotBlank() }
                                )
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Create Poll")
                        }
                    }
                }
            }
        }
    }
}