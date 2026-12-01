package io.github.darkmun.todolist.domain.usecase

import io.github.darkmun.todolist.domain.repository.TasksRepository
import javax.inject.Inject

class DeleteTaskUseCase @Inject constructor(
    private val repository: TasksRepository
) {
    suspend operator fun invoke(taskId: String): Result<Unit> {
        if (taskId.isBlank()) {
            return Result.failure(IllegalArgumentException("Task id cannot be empty"))
        }
        repository.deleteTask(taskId)
        return Result.success(Unit)
    }
}
