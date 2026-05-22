package com.example.assignment1.model.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "polls",
    foreignKeys = [ForeignKey(
        entity = CategoryEntity::class,
        parentColumns = ["category_id"],
        childColumns = ["category_id"],
        onDelete = ForeignKey.CASCADE
    )]
)
data class PollEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "poll_id") val pollId: Int = 0,
    @ColumnInfo(name = "question") val question: String,
    @ColumnInfo(name = "category_id", index = true) val categoryId: Int,
    @ColumnInfo(name = "created_at") val createdAt: Long = System.currentTimeMillis()
)