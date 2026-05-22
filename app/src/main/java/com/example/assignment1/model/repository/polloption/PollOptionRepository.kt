package com.example.assignment1.model.repository.polloption

import com.example.assignment1.model.data.local.entity.OptionWithVoteCount
import com.example.assignment1.model.data.local.entity.PollOptionEntity
import kotlinx.coroutines.flow.Flow

interface PollOptionRepository {
    suspend fun insertOption(option: PollOptionEntity): Long
    suspend fun insertOptions(options: List<PollOptionEntity>)
    suspend fun updateOption(option: PollOptionEntity)
    suspend fun deleteOption(option: PollOptionEntity)
    fun getOptionsForPoll(pollId: Int): Flow<List<PollOptionEntity>>
    fun getOptionsWithVoteCounts(pollId: Int): Flow<List<OptionWithVoteCount>>
}