package io.github.darkmun.todolist.domain.repository

import io.github.darkmun.todolist.domain.model.Task
import kotlinx.coroutines.flow.Flow

interface TasksRepository {
    fun observeTasks(): Flow<List<Task>>
    suspend fun addTask(task: Task)
    suspend fun deleteTask(taskId: String)
}
