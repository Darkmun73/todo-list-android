package io.github.darkmun.todolist.domain.usecase

import io.github.darkmun.todolist.domain.model.TaskStatus
import io.github.darkmun.todolist.domain.repository.TasksRepository
import javax.inject.Inject

class MarkTaskDoneUseCase @Inject constructor(
    private val repository: TasksRepository
){
    suspend operator fun invoke(taskId: String, currentStatus: TaskStatus): Result<Unit> {
        if (currentStatus != TaskStatus.IN_PROGRESS) {
            return Result.failure(IllegalStateException("Only IN PROGRESS tasks can be marked DONE"))
        }

        repository.changeTaskStatus(taskId, TaskStatus.DONE)
        return Result.success(Unit)
    }
}