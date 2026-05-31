package com.example.assignment1.model.repository.remotepoll

import com.example.assignment1.model.RemotePost
import com.example.assignment1.model.datasource.network.dto.CreatePostDto
import com.example.assignment1.model.datasource.network.dto.UpdatePostDto
import com.example.assignment1.model.datasource.network.mapper.toRemotePost
import com.example.assignment1.model.datasource.network.service.PostApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class RemotePostRepositoryImpl @Inject constructor(
    private val apiService: PostApiService
) : RemotePostRepository {

    override suspend fun getPosts() = withContext(Dispatchers.IO) {
        apiService.getPosts().map { it.toRemotePost() }
    }

    override suspend fun getPostById(id: Int) = withContext(Dispatchers.IO) {
        apiService.getPostById(id).toRemotePost()
    }

    override suspend fun createPost(userId: Int, title: String, body: String) =
        withContext(Dispatchers.IO) {
            apiService.createPost(CreatePostDto(userId, title, body)).toRemotePost()
        }

    override suspend fun updatePost(id: Int, title: String?, body: String?) =
        withContext(Dispatchers.IO) {
            apiService.updatePost(id, UpdatePostDto(title = title, body = body)).toRemotePost()
        }

    override suspend fun deletePost(id: Int) = withContext(Dispatchers.IO) {
        apiService.deletePost(id)
    }
}