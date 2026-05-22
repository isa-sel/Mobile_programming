package com.example.assignment1.model.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "votes",
    foreignKeys = [
        ForeignKey(
            entity = PollOptionEntity::class,
            parentColumns = ["option_id"],
            childColumns = ["option_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = UserEntity::class,
            parentColumns = ["user_id"],
            childColumns = ["user_id"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class VoteEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "vote_id") val voteId: Int = 0,
    @ColumnInfo(name = "option_id", index = true) val optionId: Int,
    @ColumnInfo(name = "user_id", index = true) val userId: Int
)