package io.github.darkmun.todolist.domain.model

import kotlinx.datetime.LocalDateTime

interface DateTimeProvider {
    fun now(): LocalDateTime
}