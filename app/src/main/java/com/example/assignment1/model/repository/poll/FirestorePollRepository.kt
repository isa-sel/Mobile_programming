package com.example.assignment1.model.repository.poll

import com.example.assignment1.model.FirestorePoll
import kotlinx.coroutines.flow.Flow

interface FirestorePollRepository {
    fun getPolls(userId: String): Flow<List<FirestorePoll>>
    suspend fun addPoll(userId: String, question: String)
    suspend fun deletePoll(pollId: String)
}