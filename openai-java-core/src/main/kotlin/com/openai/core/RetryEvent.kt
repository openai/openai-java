package com.openai.core

import java.time.Duration
import java.util.Optional

/**
 * One decision to wait before retrying. The next attempt can still be cancelled. Times are
 * durations, and [callId] is local to this SDK call. No headers or request bodies are retained.
 */
class RetryEvent
internal constructor(
    @get:JvmName("callId") val callId: String,
    /** One-based index in the retry budget. Authentication may fail before an API send. */
    @get:JvmName("attempt") val attempt: Int,
    @get:JvmName("maxAttempts") val maxAttempts: Long,
    @get:JvmName("reason") val reason: Reason,
    private val statusCode: Int?,
    private val requestId: String?,
    private val serverDelay: Duration?,
    @get:JvmName("plannedDelay") val plannedDelay: Duration,
    @get:JvmName("delaySource") val delaySource: DelaySource,
) {
    fun nextAttempt(): Long = attempt.toLong() + 1

    fun statusCode(): Optional<Int> = Optional.ofNullable(statusCode)

    fun requestId(): Optional<String> = Optional.ofNullable(requestId)

    /** The parsed server hint before applying the SDK ceiling, if available. */
    fun serverDelay(): Optional<Duration> = Optional.ofNullable(serverDelay)

    enum class Reason {
        HTTP,
        TIMEOUT,
        CONNECTION,
        AUTHENTICATION,
        RETRYABLE_ERROR,
    }

    enum class DelaySource {
        RETRY_AFTER_MS,
        RETRY_AFTER,
        BACKOFF,
    }
}
