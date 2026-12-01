package io.github.darkmun.todolist.di

import dagger.Module
import dagger.Binds
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.github.darkmun.todolist.data.auth.datasource.AuthDataSource
import io.github.darkmun.todolist.data.auth.datasource.FirebaseAuthDataSource
import io.github.darkmun.todolist.data.tasks.datasource.FirebaseTaskDataSource
import io.github.darkmun.todolist.data.tasks.datasource.TaskDataSource
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataSourceModule {
    @Binds
    @Singleton
    abstract fun bindAuthDataSource(implementation: FirebaseAuthDataSource): AuthDataSource

    @Binds
    @Singleton
    abstract fun bindTaskDataSource(implementation: FirebaseTaskDataSource): TaskDataSource
}
