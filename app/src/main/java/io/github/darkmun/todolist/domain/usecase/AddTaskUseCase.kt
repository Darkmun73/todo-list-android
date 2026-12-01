package io.github.darkmun.todolist.domain.usecase

import io.github.darkmun.todolist.domain.model.DateTimeProvider
import io.github.darkmun.todolist.domain.model.Task
import io.github.darkmun.todolist.domain.model.TaskStatus
import io.github.darkmun.todolist.domain.repository.TasksRepository
import javax.inject.Inject

class AddTaskUseCase @Inject constructor(
    private val repository: TasksRepository,
    private val dateTimeProvider: DateTimeProvider
) {
    suspend operator fun invoke(shortDescription: String, fullDescription: String): Result<Unit> {
        val trimmedShort = shortDescription.trim()
        if (trimmedShort.isBlank()) {
            return Result.failure(IllegalArgumentException("Short description cannot be empty"))
        }
        val task = Task(
            status = TaskStatus.NEW,
            shortDescription = trimmedShort,
            fullDescription = fullDescription.trim(),
            dateTime = dateTimeProvider.now()
        )
        repository.addTask(task)
        return Result.success(Unit)
    }
}