package io.github.darkmun.todolist.data

import io.github.darkmun.todolist.domain.model.DateTimeProvider
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import javax.inject.Inject
import kotlin.time.Clock

class SystemDateTimeProvider @Inject constructor(
    private val clock: Clock,
    private val timeZone: TimeZone
) : DateTimeProvider {
    override fun now(): LocalDateTime = clock.now().toLocalDateTime(timeZone)
}