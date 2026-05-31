package com.example.assignment1.model.datasource.network.mapper

import com.example.assignment1.model.RemotePost
import com.example.assignment1.model.datasource.network.dto.RemotePostDto

fun RemotePostDto.toRemotePost(): RemotePost {
    return RemotePost(
        id = id,
        userId = userId,
        title = title,
        body = body
    )
}