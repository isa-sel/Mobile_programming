package com.example.assignment1.model

data class PollOption(
    val id: Int,
    val text: String,
    val votes: Int = 0
)