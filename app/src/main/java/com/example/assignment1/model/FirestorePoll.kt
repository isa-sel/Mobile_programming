package com.example.assignment1.model

data class FirestorePoll(
    val id: String = "",
    val userId: String = "",
    val question: String = "",
    val createdAt: Long = 0L
)