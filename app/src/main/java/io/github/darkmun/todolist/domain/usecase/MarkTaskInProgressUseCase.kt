package io.github.darkmun.todolist.domain.usecase

import io.github.darkmun.todolist.domain.model.TaskStatus
import io.github.darkmun.todolist.domain.repository.TaskRepository
import javax.inject.Inject

class MarkTaskInProgressUseCase @Inject constructor(
    private val repository: TaskRepository
){
    suspend operator fun invoke(taskId: String, currentStatus: TaskStatus): Result<Unit> {
        if (currentStatus != TaskStatus.NEW) {
            return Result.failure(IllegalStateException("Only NEW tasks can be moved to IN PROGRESS"))
        }

        repository.changeTaskStatus(taskId, TaskStatus.IN_PROGRESS)
        return Result.success(Unit)
    }
}