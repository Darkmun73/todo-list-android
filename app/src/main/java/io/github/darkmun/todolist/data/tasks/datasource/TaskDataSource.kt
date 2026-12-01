package io.github.darkmun.todolist.data.tasks.datasource

import io.github.darkmun.todolist.domain.model.Task
import kotlinx.coroutines.flow.Flow

interface TaskDataSource {
    fun observeTasks(userId: String): Flow<List<Task>>
    suspend fun pushTask(userId: String, task: Task)
    suspend fun deleteTask(userId: String, taskId: String)
}
