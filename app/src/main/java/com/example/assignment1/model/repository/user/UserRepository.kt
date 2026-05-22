package com.example.assignment1.model.repository.user

import com.example.assignment1.model.data.local.entity.UserEntity
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    suspend fun insertUser(user: UserEntity): Long
    suspend fun updateUser(user: UserEntity)
    suspend fun deleteUser(user: UserEntity)
    fun getAllUsers(): Flow<List<UserEntity>>
    suspend fun getUserById(userId: Int): UserEntity?
}