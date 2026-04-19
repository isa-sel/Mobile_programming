package com.example.assignment1.model

object HardcodedData {

    val samplePolls = listOf(
        Poll(
            id = 1,
            question = "What is your favorite mobile platform?",
            category = "Technology",
            options = listOf(
                PollOption(id = 1, text = "Android", votes = 3),
                PollOption(id = 2, text = "iOS", votes = 2)
            )
        ),
        Poll(
            id = 2,
            question = "Which feature matters most in an app?",
            category = "Design",
            options = listOf(
                PollOption(id = 1, text = "Design", votes = 1),
                PollOption(id = 2, text = "Performance", votes = 4)
            )
        ),
        Poll(
            id = 3,
            question = "How often do you update your apps?",
            category = "Habits",
            options = listOf(
                PollOption(id = 1, text = "Daily", votes = 5),
                PollOption(id = 2, text = "Weekly", votes = 7)
            )
        ),
        Poll(
            id = 4,
            question = "Do you prefer light or dark mode?",
            category = "Design",
            options = listOf(
                PollOption(id = 1, text = "Light mode", votes = 2),
                PollOption(id = 2, text = "Dark mode", votes = 9)
            )
        )
    )

    val categories = listOf("All", "Technology", "Design", "Habits", "General")
}