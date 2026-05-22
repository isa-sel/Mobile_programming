package com.example.assignment1.model.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "poll_options",
    foreignKeys = [ForeignKey(
        entity = PollEntity::class,
        parentColumns = ["poll_id"],
        childColumns = ["poll_id"],
        onDelete = ForeignKey.CASCADE
    )]
)
data class PollOptionEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "option_id") val optionId: Int = 0,
    @ColumnInfo(name = "poll_id", index = true) val pollId: Int,
    @ColumnInfo(name = "text") val text: String
)