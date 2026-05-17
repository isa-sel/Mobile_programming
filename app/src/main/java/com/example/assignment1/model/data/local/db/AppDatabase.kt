package com.example.assignment1.model.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.assignment1.model.data.local.dao.*
import com.example.assignment1.model.data.local.entity.*

@Database(
    entities = [
        UserEntity::class,
        CategoryEntity::class,
        PollEntity::class,
        PollOptionEntity::class,
        VoteEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun categoryDao(): CategoryDao
    abstract fun pollDao(): PollDao
    abstract fun pollOptionDao(): PollOptionDao
    abstract fun voteDao(): VoteDao
}