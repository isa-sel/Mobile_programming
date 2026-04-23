package com.example.assignment1.model

data class Poll(
    val id: Int,
    val question: String,
    val category: String = "General",
    val options: List<PollOption>
)