package com.example.assignment1.model.data.local.entity

import androidx.room.ColumnInfo

data class OptionWithVoteCount(
    @ColumnInfo(name = "option_id") val optionId: Int,
    @ColumnInfo(name = "poll_id") val pollId: Int,
    @ColumnInfo(name = "text") val text: String,
    @ColumnInfo(name = "vote_count") val voteCount: Int
)