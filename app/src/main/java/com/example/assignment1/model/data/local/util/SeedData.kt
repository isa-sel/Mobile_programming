package com.example.assignment1.model.data.local.util

import com.example.assignment1.model.data.local.entity.*

object SeedData {
    val categories = listOf(
        CategoryEntity(categoryId = 1, name = "Technology"),
        CategoryEntity(categoryId = 2, name = "Design"),
        CategoryEntity(categoryId = 3, name = "Habits"),
        CategoryEntity(categoryId = 4, name = "General")
    )

    val defaultUser = UserEntity(userId = 1, username = "DefaultUser")

    val samplePolls = listOf(
        PollEntity(pollId = 1, question = "What is your favorite mobile platform?", categoryId = 1),
        PollEntity(pollId = 2, question = "Which feature matters most in an app?", categoryId = 2),
        PollEntity(pollId = 3, question = "How often do you update your apps?", categoryId = 3),
        PollEntity(pollId = 4, question = "Do you prefer light or dark mode?", categoryId = 2)
    )

    val sampleOptions = listOf(
        PollOptionEntity(optionId = 1, pollId = 1, text = "Android"),
        PollOptionEntity(optionId = 2, pollId = 1, text = "iOS"),
        PollOptionEntity(optionId = 3, pollId = 2, text = "Design"),
        PollOptionEntity(optionId = 4, pollId = 2, text = "Performance"),
        PollOptionEntity(optionId = 5, pollId = 3, text = "Daily"),
        PollOptionEntity(optionId = 6, pollId = 3, text = "Weekly"),
        PollOptionEntity(optionId = 7, pollId = 4, text = "Light mode"),
        PollOptionEntity(optionId = 8, pollId = 4, text = "Dark mode")
    )
}