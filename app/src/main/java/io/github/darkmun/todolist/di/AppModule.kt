package io.github.darkmun.todolist.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.github.darkmun.todolist.data.SystemDateTimeProvider
import io.github.darkmun.todolist.domain.model.DateTimeProvider
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun bindDateTimeProvider(implementation: SystemDateTimeProvider): DateTimeProvider
}