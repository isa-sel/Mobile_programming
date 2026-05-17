package com.example.assignment1.model.data.local.dao

import androidx.room.*
import com.example.assignment1.model.data.local.entity.VoteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface VoteDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertVote(vote: VoteEntity): Long

    @Delete
    suspend fun deleteVote(vote: VoteEntity)

    @Query("SELECT COUNT(*) FROM votes WHERE option_id = :optionId")
    fun getVoteCountForOption(optionId: Int): Flow<Int>

    @Query("SELECT COUNT(*) FROM votes")
    fun getTotalVoteCount(): Flow<Int>

    @Query("SELECT * FROM votes WHERE user_id = :userId AND option_id = :optionId LIMIT 1")
    suspend fun getUserVoteForOption(userId: Int, optionId: Int): VoteEntity?

    @Query("""
        SELECT v.* FROM votes v
        INNER JOIN poll_options po ON v.option_id = po.option_id
        WHERE po.poll_id = :pollId AND v.user_id = :userId
        LIMIT 1
    """)
    suspend fun getUserVoteForPoll(userId: Int, pollId: Int): VoteEntity?

    @Query("SELECT COUNT(*) FROM votes WHERE option_id IN (SELECT option_id FROM poll_options WHERE poll_id = :pollId)")
    fun getVoteCountForPoll(pollId: Int): Flow<Int>
}