package com.example.assignment1.model.repository.vote

import com.example.assignment1.model.data.local.dao.VoteDao
import com.example.assignment1.model.data.local.entity.VoteEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class VoteRepositoryImpl @Inject constructor(
    private val voteDao: VoteDao
) : VoteRepository {
    override suspend fun insertVote(vote: VoteEntity): Long =
        withContext(Dispatchers.IO) { voteDao.insertVote(vote) }

    override suspend fun deleteVote(vote: VoteEntity) =
        withContext(Dispatchers.IO) { voteDao.deleteVote(vote) }

    override fun getVoteCountForOption(optionId: Int): Flow<Int> =
        voteDao.getVoteCountForOption(optionId)

    override fun getTotalVoteCount(): Flow<Int> =
        voteDao.getTotalVoteCount()

    override suspend fun getUserVoteForOption(userId: Int, optionId: Int): VoteEntity? =
        withContext(Dispatchers.IO) { voteDao.getUserVoteForOption(userId, optionId) }

    override suspend fun getUserVoteForPoll(userId: Int, pollId: Int): VoteEntity? =
        withContext(Dispatchers.IO) { voteDao.getUserVoteForPoll(userId, pollId) }

    override fun getVoteCountForPoll(pollId: Int): Flow<Int> =
        voteDao.getVoteCountForPoll(pollId)
}