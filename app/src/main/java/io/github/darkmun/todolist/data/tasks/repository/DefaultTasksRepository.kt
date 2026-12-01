package io.github.darkmun.todolist.data.tasks.repository

import io.github.darkmun.todolist.data.auth.datasource.AuthDataSource
import io.github.darkmun.todolist.data.tasks.datasource.TaskDataSource
import io.github.darkmun.todolist.domain.model.Task
import io.github.darkmun.todolist.domain.model.TaskStatus
import io.github.darkmun.todolist.domain.repository.TasksRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class DefaultTasksRepository @Inject constructor(
    private val taskDataSource: TaskDataSource,
    private val authDataSource: AuthDataSource
): TasksRepository {

    override fun observeTasks(): Flow<List<Task>> = flow {
        val userId = authDataSource.getOrCreateUserId()
        emitAll(taskDataSource.observeTasks(userId))
    }

    override suspend fun addTask(task: Task) {
        val userId = authDataSource.getOrCreateUserId()
        taskDataSource.pushTask(userId, task)
    }

    override suspend fun deleteTask(taskId: String) {
        val userId = authDataSource.getOrCreateUserId()
        taskDataSource.deleteTask(userId, taskId)
    }

    override suspend fun changeTaskStatus(
        taskId: String,
        taskStatus: TaskStatus
    ) {
        val userId = authDataSource.getOrCreateUserId()
        taskDataSource.updateTaskStatus(userId, taskId, taskStatus)
    }
}
