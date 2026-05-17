package com.example.assignment1.model.data.local.dao

import androidx.room.*
import com.example.assignment1.model.data.local.entity.OptionWithVoteCount
import com.example.assignment1.model.data.local.entity.PollOptionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PollOptionDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOption(option: PollOptionEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOptions(options: List<PollOptionEntity>)

    @Update
    suspend fun updateOption(option: PollOptionEntity)

    @Delete
    suspend fun deleteOption(option: PollOptionEntity)

    @Query("SELECT * FROM poll_options WHERE poll_id = :pollId")
    fun getOptionsForPoll(pollId: Int): Flow<List<PollOptionEntity>>

    @Query("""
        SELECT po.option_id, po.poll_id, po.text, COUNT(v.vote_id) AS vote_count
        FROM poll_options po
        LEFT JOIN votes v ON po.option_id = v.option_id
        WHERE po.poll_id = :pollId
        GROUP BY po.option_id
    """)
    fun getOptionsWithVoteCounts(pollId: Int): Flow<List<OptionWithVoteCount>>
}