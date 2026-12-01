package io.github.darkmun.todolist.data.tasks.datasource

import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.getValue
import io.github.darkmun.todolist.data.tasks.model.TaskDto
import io.github.darkmun.todolist.data.tasks.model.toDomain
import io.github.darkmun.todolist.data.tasks.model.toDto
import io.github.darkmun.todolist.domain.model.Task
import io.github.darkmun.todolist.domain.model.TaskStatus
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject

class FirebaseTaskDataSource @Inject constructor(
    private val database: FirebaseDatabase
): TaskDataSource {
    private val tasksRef = database.reference.child("tasks")

    override fun observeTasks(userId: String): Flow<List<Task>> {
        val userTasksRef = tasksRef.child(userId)

        return callbackFlow {
            val listener = object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val tasks = snapshot.children.mapNotNull { child ->
                        child.getValue<TaskDto>()?.toDomain(id = child.key)
                    }
                    trySend(tasks)
                }

                override fun onCancelled(error: DatabaseError) {
                    close(error.toException())
                }
            }

            userTasksRef.addValueEventListener(listener)

            awaitClose {
                userTasksRef.removeEventListener(listener)
            }
        }
    }

    override suspend fun pushTask(
        userId: String,
        task: Task
    ) {
        val userTasksRef = tasksRef.child(userId)
        userTasksRef.push().setValue(task.toDto())
    }

    override suspend fun deleteTask(userId: String, taskId: String) {
        val userTasksRef = tasksRef.child(userId)
        userTasksRef
            .child(taskId)
            .removeValue()
    }

    override suspend fun updateTaskStatus(
        userId: String,
        taskId: String,
        status: TaskStatus
    ) {
        val userTasksRef = tasksRef.child(userId)
        userTasksRef
            .child(taskId)
            .child("status")
            .setValue(status.name)
    }
}
