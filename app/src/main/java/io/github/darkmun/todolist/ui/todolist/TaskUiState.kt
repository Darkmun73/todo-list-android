package io.github.darkmun.todolist.ui.todolist

import io.github.darkmun.todolist.domain.model.TaskStatus

data class TaskUiState(
    val status: TaskStatus,
    val shortDescription: String,
    val dateTime: String
)
/** Used in previews for composables */
val taskUiStateExample = TaskUiState(
    status = TaskStatus.NEW,
    shortDescription = "Пример краткого описания",
    dateTime = "26.11.2026, 15:33"
)