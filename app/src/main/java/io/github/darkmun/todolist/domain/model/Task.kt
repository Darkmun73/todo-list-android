package io.github.darkmun.todolist.domain.model

import kotlinx.datetime.LocalDateTime

data class Task(
    val status: TaskStatus,
    val shortDescription: String,
    val fullDescription: String,
    val dateTime: LocalDateTime
)