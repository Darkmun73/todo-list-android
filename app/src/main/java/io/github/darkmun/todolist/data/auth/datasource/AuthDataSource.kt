package io.github.darkmun.todolist.data.auth.datasource

interface AuthDataSource {
    suspend fun getOrCreateUserId(): String
}