package io.github.darkmun.todolist.data.tasks.model

import io.github.darkmun.todolist.domain.model.Task
import io.github.darkmun.todolist.domain.model.TaskStatus
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Instant

data class TaskDto(
    val status: String = TaskStatus.NEW.name,
    val shortDescription: String = "",
    val fullDescription: String = "",
    val dateTimeMillis: Long = 0L
)

fun TaskDto.toDomain(): Task {
    val status = TaskStatus.entries
        .firstOrNull { it.name == status }
        ?: TaskStatus.NEW
    return Task(
        status = status,
        shortDescription = shortDescription,
        fullDescription = fullDescription,
        dateTime = Instant.fromEpochMilliseconds(dateTimeMillis)
            .toLocalDateTime(TimeZone.currentSystemDefault())
    )
}