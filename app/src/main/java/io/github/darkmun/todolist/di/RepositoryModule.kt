package io.github.darkmun.todolist.di

import dagger.Module
import dagger.Binds
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.github.darkmun.todolist.data.tasks.repository.DefaultTaskRepository
import io.github.darkmun.todolist.domain.repository.TaskRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindTaskRepository(implementation: DefaultTaskRepository): TaskRepository
}
