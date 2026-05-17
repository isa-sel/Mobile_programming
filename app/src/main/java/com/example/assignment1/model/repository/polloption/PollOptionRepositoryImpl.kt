package com.example.assignment1.model.repository.polloption

import com.example.assignment1.model.data.local.dao.PollOptionDao
import com.example.assignment1.model.data.local.entity.OptionWithVoteCount
import com.example.assignment1.model.data.local.entity.PollOptionEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class PollOptionRepositoryImpl @Inject constructor(
    private val pollOptionDao: PollOptionDao
) : PollOptionRepository {
    override suspend fun insertOption(option: PollOptionEntity): Long =
        withContext(Dispatchers.IO) { pollOptionDao.insertOption(option) }

    override suspend fun insertOptions(options: List<PollOptionEntity>) =
        withContext(Dispatchers.IO) { pollOptionDao.insertOptions(options) }

    override suspend fun updateOption(option: PollOptionEntity) =
        withContext(Dispatchers.IO) { pollOptionDao.updateOption(option) }

    override suspend fun deleteOption(option: PollOptionEntity) =
        withContext(Dispatchers.IO) { pollOptionDao.deleteOption(option) }

    override fun getOptionsForPoll(pollId: Int): Flow<List<PollOptionEntity>> =
        pollOptionDao.getOptionsForPoll(pollId)

    override fun getOptionsWithVoteCounts(pollId: Int): Flow<List<OptionWithVoteCount>> =
        pollOptionDao.getOptionsWithVoteCounts(pollId)
}