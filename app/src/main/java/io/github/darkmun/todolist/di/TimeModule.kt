package io.github.darkmun.todolist.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.datetime.TimeZone
import javax.inject.Singleton
import kotlin.time.Clock

@Module
@InstallIn(SingletonComponent::class)
object TimeModule {

    @Provides
    @Singleton
    fun provideClock(): Clock {
        return Clock.System
    }

    @Provides
    @Singleton
    fun provideTimeZone(): TimeZone {
        return TimeZone.currentSystemDefault()
    }
}