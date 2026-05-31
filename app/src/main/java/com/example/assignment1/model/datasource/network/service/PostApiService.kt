package com.example.assignment1.model.datasource.network.service

import com.example.assignment1.model.datasource.network.dto.CreatePostDto
import com.example.assignment1.model.datasource.network.dto.RemotePostDto
import com.example.assignment1.model.datasource.network.dto.UpdatePostDto
import retrofit2.http.*

interface PostApiService {

    @GET("posts")
    suspend fun getPosts(): List<RemotePostDto>

    @GET("posts/{id}")
    suspend fun getPostById(@Path("id") id: Int): RemotePostDto

    @POST("posts")
    suspend fun createPost(@Body post: CreatePostDto): RemotePostDto

    @PUT("posts/{id}")
    suspend fun updatePost(
        @Path("id") id: Int,
        @Body post: UpdatePostDto
    ): RemotePostDto

    @DELETE("posts/{id}")
    suspend fun deletePost(@Path("id") id: Int)
}