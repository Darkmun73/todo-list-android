package io.github.darkmun.todolist.data.tasks.model

import io.github.darkmun.todolist.domain.model.TaskStatus

data class TaskDto(
    val status: String = TaskStatus.NEW.name,
    val shortDescription: String = "",
    val fullDescription: String = "",
    val dateTimeMillis: Long = 0L
)