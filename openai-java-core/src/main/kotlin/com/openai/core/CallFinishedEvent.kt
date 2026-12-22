package com.openai.core

import java.time.Duration
import java.util.Optional

/**
 * The result of one SDK call, including all attempts. Raw responses and streams finish at handoff.
 * Each page is a separate call. The local [callId] correlates this result with its [RetryEvent]s.
 */
class CallFinishedEvent
internal constructor(
    @get:JvmName("callId") val callId: String,
    @get:JvmName("outcome") val outcome: Outcome,
    @get:JvmName("stopReason") val stopReason: StopReason,
    /** Dispatches to the configured API HTTP client, excluding token exchanges and redirects. */
    @get:JvmName("attemptsSent") val attemptsSent: Int,
    /** Measured time in retry waits, including interrupted waits and excluding callback time. */
    @get:JvmName("totalWait") val totalWait: Duration,
    @get:JvmName("elapsed") val elapsed: Duration,
    private val statusCode: Int?,
    private val requestId: String?,
) {
    fun retriesSent(): Int = (attemptsSent - 1).coerceAtLeast(0)

    /** Status of the last HTTP response received, if any. */
    fun statusCode(): Optional<Int> = Optional.ofNullable(statusCode)

    fun requestId(): Optional<String> = Optional.ofNullable(requestId)

    enum class Outcome {
        SUCCESS,
        ERROR,
        CANCELLED,
    }

    enum class StopReason {
        SUCCESS,
        CANCELLED,
        NOT_RETRYABLE,
        MAX_RETRIES,
        NON_REPEATABLE_BODY,
        ERROR,
        RETRY_DELAY_EXCEEDED,
    }
}
