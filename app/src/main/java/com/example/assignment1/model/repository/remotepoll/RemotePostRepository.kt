package com.example.assignment1.model.repository.remotepoll

import com.example.assignment1.model.RemotePost

interface RemotePostRepository {
    suspend fun getPosts(): List<RemotePost>
    suspend fun getPostById(id: Int): RemotePost
    suspend fun createPost(userId: Int, title: String, body: String): RemotePost
    suspend fun updatePost(id: Int, title: String?, body: String?): RemotePost
    suspend fun deletePost(id: Int)
}