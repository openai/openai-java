package com.openai.core

import com.openai.core.CallFinishedEvent.Outcome
import com.openai.core.CallFinishedEvent.StopReason
import com.openai.core.http.HttpResponse
import com.openai.errors.OpenAIServiceException
import java.time.Duration
import java.util.UUID
import java.util.concurrent.CancellationException
import java.util.concurrent.CompletableFuture
import java.util.concurrent.CompletionException
import java.util.function.Consumer

/** State belongs to one HTTP call. Its async completion can race the transport or the timer. */
internal class CallObservation(
    private val onRetry: Consumer<in RetryEvent>?,
    private val onCallFinished: Consumer<in CallFinishedEvent>?,
) {
    private val start = System.nanoTime()
    private val callId = UUID.randomUUID().toString()
    private var attempts = 0
    private var status: Int? = null
    private var requestId: String? = null
    private var waited = 0L
    private var waitingSince: Long? = null
    private var pending: CompletableFuture<Void>? = null
    private var done = false
    private var stopReason = StopReason.ERROR

    @Synchronized
    fun dispatch() {
        if (done) throw CancellationException()
        attempts++
    }

    fun response(response: HttpResponse) {
        // Reading diagnostic metadata from a custom transport must not change its result.
        val code = runCatching { response.statusCode() }.getOrNull()
        val id = runCatching { response.headers().values("x-request-id").firstOrNull() }.getOrNull()
        synchronized(this) {
            if (!done) {
                status = code
                requestId = id?.takeIf { REQUEST_ID.matches(it) }
                return
            }
        }
        // A cancelled future can leave the underlying transport running.
        response.close()
        throw CancellationException()
    }

    @Synchronized
    fun stopped(reason: StopReason) {
        stopReason = reason
    }

    fun beforeWait(
        attempt: Int,
        maxRetries: Int,
        reason: RetryEvent.Reason,
        serverDelay: Duration?,
        delay: Duration,
        source: RetryEvent.DelaySource,
        issuerRateLimited: Boolean,
    ) {
        if (onRetry != null) {
            val event =
                synchronized(this) {
                    if (done) throw CancellationException()
                    val hasResponse =
                        reason == RetryEvent.Reason.HTTP ||
                            reason == RetryEvent.Reason.AUTHENTICATION
                    RetryEvent(
                        callId,
                        attempt,
                        maxRetries.toLong() + 1,
                        if (issuerRateLimited) RetryEvent.Reason.AUTHENTICATION else reason,
                        if (issuerRateLimited) 429 else status.takeIf { hasResponse },
                        // The issuer ID is redacted. Keep the last API ID for completion only.
                        requestId.takeIf { hasResponse && !issuerRateLimited },
                        serverDelay,
                        delay,
                        source,
                    )
                }
            notify(onRetry, event)
        }
    }

    @Synchronized
    fun startWait() {
        if (done) throw CancellationException()
        waitingSince = System.nanoTime()
    }

    fun track(wait: CompletableFuture<Void>) {
        synchronized(this) {
            if (!done) {
                pending = wait
                return
            }
        }
        wait.cancel(false)
    }

    @Synchronized
    fun afterWait(now: Long = System.nanoTime()) {
        waitingSince?.let { waited += now - it }
        waitingSince = null
        pending = null
    }

    fun finish(failure: Throwable?) {
        val cause = unwrap(failure)
        val wait: CompletableFuture<Void>?
        val event =
            synchronized(this) {
                if (done) return
                done = true
                val now = System.nanoTime()
                wait = pending
                afterWait(now)
                val outcome =
                    when (cause) {
                        null -> Outcome.SUCCESS
                        is CancellationException,
                        is InterruptedException -> Outcome.CANCELLED
                        else -> Outcome.ERROR
                    }
                val reason =
                    when (outcome) {
                        Outcome.CANCELLED -> StopReason.CANCELLED
                        Outcome.SUCCESS -> StopReason.SUCCESS
                        Outcome.ERROR ->
                            if (stopReason == StopReason.ERROR && cause is OpenAIServiceException)
                                StopReason.NOT_RETRYABLE
                            else stopReason
                    }
                CallFinishedEvent(
                    callId,
                    outcome,
                    reason,
                    attempts,
                    Duration.ofNanos(waited),
                    Duration.ofNanos(now - start),
                    status,
                    requestId,
                )
            }
        wait?.cancel(false)
        if (onCallFinished != null) notify(onCallFinished, event)
    }

    private tailrec fun unwrap(failure: Throwable?): Throwable? =
        if (failure is CompletionException && failure.cause != null) unwrap(failure.cause)
        else failure

    private fun <T> notify(callback: Consumer<in T>, event: T) {
        try {
            callback.accept(event)
        } catch (_: Exception) {
            // An observer can throw InterruptedException without the caller being interrupted.
            // Leave the thread's interrupt flag untouched so the sleeper honors actual interrupts.
        } catch (_: AssertionError) {
            // Isolate observer assertions too, while allowing fatal JVM errors to propagate.
        }
    }

    private companion object {
        val REQUEST_ID = Regex("[a-zA-Z0-9_.:-]{1,256}")
    }
}
