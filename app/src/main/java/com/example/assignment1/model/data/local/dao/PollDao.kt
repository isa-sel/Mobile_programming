package com.example.assignment1.model.data.local.dao

import androidx.room.*
import com.example.assignment1.model.data.local.entity.PollEntity
import com.example.assignment1.model.data.local.entity.PollWithOptions
import kotlinx.coroutines.flow.Flow

@Dao
interface PollDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPoll(poll: PollEntity): Long

    @Update
    suspend fun updatePoll(poll: PollEntity)

    @Delete
    suspend fun deletePoll(poll: PollEntity)

    @Query("SELECT * FROM polls ORDER BY created_at DESC")
    fun getAllPolls(): Flow<List<PollEntity>>

    @Query("SELECT * FROM polls WHERE poll_id = :pollId")
    suspend fun getPollById(pollId: Int): PollEntity?

    @Transaction
    @Query("SELECT * FROM polls ORDER BY created_at DESC")
    fun getAllPollsWithOptions(): Flow<List<PollWithOptions>>

    @Transaction
    @Query("SELECT * FROM polls WHERE poll_id = :pollId")
    suspend fun getPollWithOptions(pollId: Int): PollWithOptions?
}