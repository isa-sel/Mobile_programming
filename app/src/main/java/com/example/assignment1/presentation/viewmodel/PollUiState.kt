package com.example.assignment1.presentation.viewmodel

import com.example.assignment1.model.Poll

data class PollUiState(
    val polls: List<Poll> = emptyList(),
    val searchQuery: String = "",
    val selectedCategory: String = "All",
    val questionInput: String = "",
    val optionOneInput: String = "",
    val optionTwoInput: String = "",
    val questionError: String? = null,
    val optionsError: String? = null,
    val selectedPollId: Int? = null
) {
    // Derived state 1: filtered polls based on search and category
    val filteredPolls: List<Poll>
        get() = polls.filter { poll ->
            val matchesSearch = searchQuery.isBlank() ||
                    poll.question.contains(searchQuery, ignoreCase = true)
            val matchesCategory = selectedCategory == "All" ||
                    poll.category == selectedCategory
            matchesSearch && matchesCategory
        }

    // Derived state 2: total votes across all polls
    val totalVotes: Int
        get() = polls.sumOf { poll -> poll.options.sumOf { it.votes } }

    // Derived state 3: most popular poll (highest total votes)
    val mostVotedPoll: Poll?
        get() = polls.maxByOrNull { poll -> poll.options.sumOf { it.votes } }

    // Derived state 4: selected poll resolved from id
    val selectedPoll: Poll?
        get() = polls.find { it.id == selectedPollId }

    // Derived state 5: whether the create form is valid
    val isCreatePollValid: Boolean
        get() = questionInput.trim().isNotEmpty() &&
                optionOneInput.trim().isNotEmpty() &&
                optionTwoInput.trim().isNotEmpty()
}