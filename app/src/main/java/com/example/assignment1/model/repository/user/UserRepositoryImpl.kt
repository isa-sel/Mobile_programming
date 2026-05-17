package com.example.assignment1.model.repository.user

import com.example.assignment1.model.data.local.dao.UserDao
import com.example.assignment1.model.data.local.entity.UserEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import kotlinx.coroutines.Dispatchers
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val userDao: UserDao
) : UserRepository {
    override suspend fun insertUser(user: UserEntity): Long =
        withContext(Dispatchers.IO) { userDao.insertUser(user) }

    override suspend fun updateUser(user: UserEntity) =
        withContext(Dispatchers.IO) { userDao.updateUser(user) }

    override suspend fun deleteUser(user: UserEntity) =
        withContext(Dispatchers.IO) { userDao.deleteUser(user) }

    override fun getAllUsers(): Flow<List<UserEntity>> = userDao.getAllUsers()

    override suspend fun getUserById(userId: Int): UserEntity? =
        withContext(Dispatchers.IO) { userDao.getUserById(userId) }
}