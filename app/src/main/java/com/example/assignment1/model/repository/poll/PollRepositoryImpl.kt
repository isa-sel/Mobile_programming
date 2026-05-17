package com.example.assignment1.model.repository.poll

import com.example.assignment1.model.data.local.dao.PollDao
import com.example.assignment1.model.data.local.entity.PollEntity
import com.example.assignment1.model.data.local.entity.PollWithOptions
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class PollRepositoryImpl @Inject constructor(
    private val pollDao: PollDao
) : PollRepository {
    override suspend fun insertPoll(poll: PollEntity): Long =
        withContext(Dispatchers.IO) { pollDao.insertPoll(poll) }

    override suspend fun updatePoll(poll: PollEntity) =
        withContext(Dispatchers.IO) { pollDao.updatePoll(poll) }

    override suspend fun deletePoll(poll: PollEntity) =
        withContext(Dispatchers.IO) { pollDao.deletePoll(poll) }

    override fun getAllPolls(): Flow<List<PollEntity>> = pollDao.getAllPolls()

    override suspend fun getPollById(pollId: Int): PollEntity? =
        withContext(Dispatchers.IO) { pollDao.getPollById(pollId) }

    override fun getAllPollsWithOptions(): Flow<List<PollWithOptions>> =
        pollDao.getAllPollsWithOptions()

    override suspend fun getPollWithOptions(pollId: Int): PollWithOptions? =
        withContext(Dispatchers.IO) { pollDao.getPollWithOptions(pollId) }
}