package com.example.assignment1.model.repository.mappers

import com.example.assignment1.model.Poll
import com.example.assignment1.model.PollOption
import com.example.assignment1.model.data.local.entity.OptionWithVoteCount
import com.example.assignment1.model.data.local.entity.PollWithOptions

fun PollWithOptions.toPoll(
    category: String,
    optionsWithCounts: List<OptionWithVoteCount>
): Poll {
    return Poll(
        id = poll.pollId,
        question = poll.question,
        category = category,
        options = optionsWithCounts.map { it.toPollOption() }
    )
}

fun OptionWithVoteCount.toPollOption(): PollOption {
    return PollOption(
        id = optionId,
        text = text,
        votes = voteCount
    )
}