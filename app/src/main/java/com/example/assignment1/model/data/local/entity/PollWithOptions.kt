package com.example.assignment1.model.data.local.entity

import androidx.room.Embedded
import androidx.room.Relation

data class PollWithOptions(
    @Embedded val poll: PollEntity,
    @Relation(
        parentColumn = "poll_id",
        entityColumn = "poll_id"
    )
    val options: List<PollOptionEntity>
)