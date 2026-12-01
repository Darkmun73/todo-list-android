package io.github.darkmun.todolist.di

import dagger.Module
import dagger.Binds
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.github.darkmun.todolist.data.tasks.repository.DefaultTasksRepository
import io.github.darkmun.todolist.domain.repository.TasksRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindTasksRepository(implementation: DefaultTasksRepository): TasksRepository
}
