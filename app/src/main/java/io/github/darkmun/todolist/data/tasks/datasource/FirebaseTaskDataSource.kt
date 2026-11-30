package io.github.darkmun.todolist.data.tasks.datasource

import com.google.firebase.Firebase
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.database
import com.google.firebase.database.getValue
import io.github.darkmun.todolist.data.tasks.model.TaskDto
import io.github.darkmun.todolist.data.tasks.model.toDomain
import io.github.darkmun.todolist.domain.model.Task
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class FirebaseTaskDataSource(
    database: FirebaseDatabase = Firebase.database
): TaskDataSource {
    private val tasksRef = database.reference.child("tasks")

    override fun observeTasks(userId: String): Flow<List<Task>> {
        val userTasksRef = tasksRef.child(userId)

        return callbackFlow {
            val listener = object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val tasks = snapshot.children.mapNotNull { child ->
                        child.getValue<TaskDto>()?.toDomain()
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
}