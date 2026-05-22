package com.example.assignment1.model.repository.vote

import com.example.assignment1.model.data.local.entity.VoteEntity
import kotlinx.coroutines.flow.Flow

interface VoteRepository {
    suspend fun insertVote(vote: VoteEntity): Long
    suspend fun deleteVote(vote: VoteEntity)
    fun getVoteCountForOption(optionId: Int): Flow<Int>
    fun getTotalVoteCount(): Flow<Int>
    suspend fun getUserVoteForOption(userId: Int, optionId: Int): VoteEntity?
    suspend fun getUserVoteForPoll(userId: Int, pollId: Int): VoteEntity?
    fun getVoteCountForPoll(pollId: Int): Flow<Int>
}