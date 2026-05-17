package com.example.assignment1.model.repository.poll

import com.example.assignment1.model.data.local.entity.PollEntity
import com.example.assignment1.model.data.local.entity.PollWithOptions
import kotlinx.coroutines.flow.Flow

interface PollRepository {
    suspend fun insertPoll(poll: PollEntity): Long
    suspend fun updatePoll(poll: PollEntity)
    suspend fun deletePoll(poll: PollEntity)
    fun getAllPolls(): Flow<List<PollEntity>>
    suspend fun getPollById(pollId: Int): PollEntity?
    fun getAllPollsWithOptions(): Flow<List<PollWithOptions>>
    suspend fun getPollWithOptions(pollId: Int): PollWithOptions?
}