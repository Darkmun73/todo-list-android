package io.github.darkmun.todolist.data.tasks.model

import io.github.darkmun.todolist.domain.model.Task
import io.github.darkmun.todolist.domain.model.TaskStatus
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toInstant
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Instant

fun TaskDto.toDomain(id: String?): Task {
    val status = TaskStatus.entries
        .firstOrNull { it.name == status }
        ?: TaskStatus.NEW
    return Task(
        id = id,
        status = status,
        shortDescription = shortDescription,
        fullDescription = fullDescription,
        dateTime = Instant
            .fromEpochMilliseconds(dateTimeMillis)
            .toLocalDateTime(TimeZone.currentSystemDefault())
    )
}

fun Task.toDto(): TaskDto {
    return TaskDto(
        status = status.name,
        shortDescription = shortDescription,
        fullDescription = fullDescription,
        dateTimeMillis = dateTime
            .toInstant(TimeZone.currentSystemDefault())
            .toEpochMilliseconds()
    )
}