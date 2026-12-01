package io.github.darkmun.todolist.ui.todolist

import io.github.darkmun.todolist.domain.model.Task
import io.github.darkmun.todolist.domain.model.TaskStatus

data class TaskUiState(
    val id: String,
    val status: TaskStatus,
    val shortDescription: String,
    val fullDescription: String,
    val dateTime: String
)

fun Task.toUiState(): TaskUiState? {
    val taskId = id ?: return null
    val dateTime = buildString {
        append(this@toUiState.dateTime.date.toString())
        append(", ")
        append(this@toUiState.dateTime.time.toString())
    }
    return TaskUiState(
        taskId,
        this.status,
        this.shortDescription,
        this.fullDescription,
        dateTime
    )
}

/** Used in previews for composables */
val taskUiStateExample = TaskUiState(
    id = "example",
    status = TaskStatus.NEW,
    shortDescription = "Пример краткого описания",
    fullDescription = "Пример полного описания этой задачи.\nМожно сделать вот это, и вот то",
    dateTime = "26.11.2026, 15:33"
)
