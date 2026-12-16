package com.openai.core.http

import com.openai.core.CallFinishedEvent.StopReason
import com.openai.core.DefaultSleeper
import com.openai.core.RequestOptions
import com.openai.core.RetryEvent.DelaySource
import com.openai.core.RetryEvent.Reason
import com.openai.core.Sleeper
import com.openai.core.checkRequired
import com.openai.errors.OpenAIIoException
import com.openai.errors.OpenAIRetryableException
import java.io.IOException
import java.io.InterruptedIOException
import java.net.SocketTimeoutException
import java.time.Clock
import java.time.Duration
import java.time.LocalDateTime
import java.time.OffsetDateTime
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.time.format.ResolverStyle
import java.util.Locale
import java.util.UUID
import java.util.concurrent.CancellationException
import java.util.concurrent.CompletableFuture
import java.util.concurrent.CompletionException
import java.util.concurrent.ThreadLocalRandom
import java.util.concurrent.TimeUnit
import java.util.concurrent.TimeoutException
import java.util.function.Function
import kotlin.math.min
import kotlin.math.pow

class RetryingHttpClient
private constructor(
    private val httpClient: HttpClient,
    private val sleeper: Sleeper,
    private val clock: Clock,
    private val maxRetries: Int,
    private val idempotencyHeader: String?,
) : HttpClient {

    override fun execute(request: HttpRequest, requestOptions: RequestOptions): HttpResponse =
        try {
            executeInternal(request, requestOptions)
        } catch (failure: Throwable) {
            request.body.closeMultipartOnFailure(failure)
            throw failure
        }

    override fun executeAsync(
        request: HttpRequest,
        requestOptions: RequestOptions,
    ): CompletableFuture<HttpResponse> =
        try {
            val response = executeAsyncInternal(request, requestOptions)
            if (!request.body.isMultipartUpload()) {
                response
            } else {
                val result = CompletableFuture<HttpResponse>()
                response.whenComplete { received, failure ->
                    if (failure != null) {
                        request.body.closeMultipartOnFailure(failure)
                        result.completeExceptionally(failure)
                    } else if (!result.complete(received)) {
                        received.close()
                    }
                }
                result.whenComplete { _, failure ->
                    if (result.isCancelled) {
                        request.body.cancelMultipart(failure)
                        // Nonrepeatable requests previously returned the transport future directly.
                        if (!isRetryable(request)) response.cancel(true)
                    }
                }
                result
            }
        } catch (failure: Throwable) {
            request.body.closeMultipartOnFailure(failure)
            throw failure
        }

    private fun executeInternal(
        request: HttpRequest,
        requestOptions: RequestOptions,
    ): HttpResponse {
        var modifiedRequest = maybeAddIdempotencyHeader(request)

        // Don't send the current retry count in the headers if the caller set their own value.
        val shouldSendRetryCount =
            requestOptions.disableTelemetry != true &&
                !modifiedRequest.headers.names().contains("X-Stainless-Retry-Count")

        var retries = 0

        while (true) {
            if (shouldSendRetryCount) {
                modifiedRequest = setRetryCountHeader(modifiedRequest, retries)
            }

            val observation = requestOptions.observation
            if (!isRetryable(modifiedRequest)) {
                observation?.stopped(StopReason.NON_REPEATABLE_BODY)
                return httpClient.execute(modifiedRequest, requestOptions)
            }

            var reason = Reason.HTTP
            val response =
                try {
                    val response = httpClient.execute(modifiedRequest, requestOptions)
                    if (!shouldRetry(response, ++retries, requestOptions)) {
                        return response
                    }

                    response
                } catch (throwable: Throwable) {
                    if (!shouldRetry(throwable, ++retries, requestOptions)) {
                        throw throwable
                    }
                    reason = retryReason(throwable)
                    null
                }

            val wait = planRetry(retries, response, reason, requestOptions)
            try {
                sleeper.sleep(wait)
            } finally {
                observation?.afterWait()
            }
        }
    }

    private fun executeAsyncInternal(
        request: HttpRequest,
        requestOptions: RequestOptions,
    ): CompletableFuture<HttpResponse> {
        val modifiedRequest = maybeAddIdempotencyHeader(request)

        // Don't send the current retry count in the headers if the caller set their own value.
        val shouldSendRetryCount =
            requestOptions.disableTelemetry != true &&
                !modifiedRequest.headers.names().contains("X-Stainless-Retry-Count")

        var retries = 0

        fun executeWithRetries(
            request: HttpRequest,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> {
            val requestWithRetryCount =
                if (shouldSendRetryCount) setRetryCountHeader(request, retries) else request

            val responseFuture =
                try {
                    request.body.beforeMultipartTransport {
                        httpClient.executeAsync(requestWithRetryCount, requestOptions)
                    }
                } catch (throwable: Throwable) {
                    CompletableFuture<HttpResponse>().also { it.completeExceptionally(throwable) }
                }
            val observation = requestOptions.observation
            if (!isRetryable(requestWithRetryCount)) {
                observation?.stopped(StopReason.NON_REPEATABLE_BODY)
                return responseFuture
            }

            return responseFuture
                .handleAsync(
                    fun(
                        response: HttpResponse?,
                        throwable: Throwable?,
                    ): CompletableFuture<HttpResponse> {
                        if (requestOptions.retryCancellation?.cancelled == true) {
                            response?.close()
                            throw CancellationException()
                        }
                        if (response != null) {
                            if (!shouldRetry(response, ++retries, requestOptions)) {
                                return CompletableFuture.completedFuture(response)
                            }
                        } else {
                            if (
                                !shouldRetry(
                                    unwrapCompletionException(throwable!!),
                                    ++retries,
                                    requestOptions,
                                )
                            ) {
                                val failedFuture = CompletableFuture<HttpResponse>()
                                failedFuture.completeExceptionally(throwable)
                                return failedFuture
                            }
                        }

                        val reason =
                            if (response != null) Reason.HTTP
                            else retryReason(unwrapCompletionException(throwable!!))
                        val delay = planRetry(retries, response, reason, requestOptions)
                        val wait =
                            try {
                                sleeper.sleepAsync(delay)
                            } catch (failure: Throwable) {
                                observation?.afterWait()
                                throw failure
                            }
                        observation?.track(wait)
                        requestOptions.retryCancellation?.track(wait)
                        val settled =
                            if (observation == null) wait
                            else wait.whenComplete { _, _ -> observation.afterWait() }
                        return settled.thenCompose {
                            // A custom sleeper can decline cancellation or finish concurrently.
                            if (requestOptions.retryCancellation?.cancelled == true) {
                                throw CancellationException()
                            }
                            executeWithRetries(requestWithRetryCount, requestOptions)
                        }
                    }
                ) {
                    // Run in the same thread.
                    it.run()
                }
                .thenCompose(Function.identity())
        }

        return executeWithRetries(modifiedRequest, requestOptions)
    }

    override fun close() {
        try {
            httpClient.close()
        } catch (httpClientFailure: Throwable) {
            try {
                sleeper.close()
            } catch (sleeperFailure: Throwable) {
                if (sleeperFailure !== httpClientFailure) {
                    httpClientFailure.addSuppressed(sleeperFailure)
                }
            }
            throw httpClientFailure
        }
        sleeper.close()
    }

    private fun isRetryable(request: HttpRequest): Boolean =
        // Some requests, such as when a request body is being streamed, cannot be retried because
        // the body data aren't available on subsequent attempts.
        request.body?.repeatable() ?: true

    private fun setRetryCountHeader(request: HttpRequest, retries: Int): HttpRequest =
        request.toBuilder().replaceHeaders("X-Stainless-Retry-Count", retries.toString()).build()

    private fun idempotencyKey(): String = "stainless-java-retry-${UUID.randomUUID()}"

    private fun maybeAddIdempotencyHeader(request: HttpRequest): HttpRequest {
        if (idempotencyHeader == null || request.headers.names().contains(idempotencyHeader)) {
            return request
        }

        return request
            .toBuilder()
            // Set a header to uniquely identify the request when retried.
            .putHeader(idempotencyHeader, idempotencyKey())
            .build()
    }

    private fun shouldRetry(
        response: HttpResponse,
        attempt: Int,
        options: RequestOptions,
    ): Boolean {
        // At exhaustion the retry loop historically did not consult response headers.
        // Keep that fast path and never let diagnostic reads affect the result.
        if (attempt > maxRetries) {
            options.observation?.let { observer ->
                if (runCatching { shouldRetry(response) }.getOrDefault(false)) {
                    observer.stopped(StopReason.MAX_RETRIES)
                }
            }
            return false
        }
        return shouldRetry(response)
    }

    private fun shouldRetry(error: Throwable, attempt: Int, options: RequestOptions): Boolean {
        if (!shouldRetry(error)) {
            options.observation?.stopped(StopReason.NOT_RETRYABLE)
            return false
        }
        if (attempt <= maxRetries) return true
        options.observation?.stopped(StopReason.MAX_RETRIES)
        return false
    }

    private fun retryReason(error: Throwable): Reason =
        when {
            error.isTimeout() || error.cause?.isTimeout() == true -> Reason.TIMEOUT
            error is OpenAIRetryableException && error.headers().isPresent -> Reason.AUTHENTICATION
            error is OpenAIRetryableException -> Reason.RETRYABLE_ERROR
            else -> Reason.CONNECTION
        }

    // OkHttp reports a whole-call timeout as InterruptedIOException("timeout"). Other
    // interruptions can have unrelated causes and must not be counted as timeouts.
    private fun Throwable.isTimeout(): Boolean =
        this is TimeoutException ||
            this is SocketTimeoutException ||
            (this is InterruptedIOException && message == "timeout")

    private fun shouldRetry(response: HttpResponse): Boolean {
        // Note: this is not a standard header
        val shouldRetryHeader = response.headers().values("X-Should-Retry").getOrNull(0)
        val statusCode = response.statusCode()

        return when {
            // If the server explicitly says whether to retry, obey
            shouldRetryHeader == "true" -> true
            shouldRetryHeader == "false" -> false

            // Retry on request timeouts
            statusCode == 408 -> true
            // Retry on lock timeouts
            statusCode == 409 -> true
            // Retry on rate limits
            statusCode == 429 -> true
            // Retry internal errors
            statusCode >= 500 -> true
            else -> false
        }
    }

    private fun shouldRetry(throwable: Throwable): Boolean =
        // Only retry known retryable exceptions, other exceptions are not intended to be retried.
        throwable is IOException ||
            throwable is OpenAIIoException ||
            throwable is OpenAIRetryableException

    private tailrec fun unwrapCompletionException(throwable: Throwable): Throwable =
        if (throwable is CompletionException && throwable.cause != null)
            unwrapCompletionException(throwable.cause!!)
        else throwable

    private class RetryDelay(
        val planned: Duration,
        val source: DelaySource,
        val server: Duration? = null,
    )

    private fun planRetry(
        retries: Int,
        response: HttpResponse?,
        reason: Reason,
        options: RequestOptions,
    ): Duration {
        val delay =
            try {
                getRetryDelay(retries, response)
            } finally {
                response?.close()
            }
        options.observation?.beforeWait(
            retries,
            maxRetries,
            reason,
            delay.server,
            delay.planned,
            delay.source,
        )
        return delay.planned
    }

    private fun getRetryDelay(retries: Int, response: HttpResponse?): RetryDelay {
        val headers = response?.headers()
        fun numeric(raw: String, unit: TimeUnit, source: DelaySource): RetryDelay? {
            val value = raw.toFloatOrNull() ?: return null
            // Retain the retry policy's original float arithmetic and eight-second cap.
            val nanos = (value * unit.toNanos(1)).toLong()
            val hint =
                raw.toDoubleOrNull()
                    ?.times(unit.toNanos(1))
                    ?.takeIf { it >= 0 && it < Long.MAX_VALUE }
                    ?.let { Duration.ofNanos(it.toLong()) }
            return RetryDelay(
                Duration.ofNanos(nanos.coerceIn(0, MAX_RETRY_DELAY.toNanos())),
                source,
                hint,
            )
        }
        val milliseconds = headers?.values("Retry-After-Ms").orEmpty()
        val msDelay =
            milliseconds.firstOrNull()?.let {
                numeric(it, TimeUnit.MILLISECONDS, DelaySource.RETRY_AFTER_MS)
            }
        // Negative values and NaN produce a zero wait with no server hint. Keep that
        // fallback for repeated headers or an invalid Retry-After.
        if (msDelay != null && (msDelay.server != null || !msDelay.planned.isZero)) return msDelay
        val retryAfter = headers?.values("Retry-After").orEmpty()
        if (msDelay != null && (milliseconds.size != 1 || retryAfter.size != 1)) return msDelay
        retryAfter.firstOrNull()?.let { value ->
            // Bound the extra decimal parse without changing how we handle a primary Retry-After.
            if (msDelay != null && value.length > MAX_RETRY_AFTER_FALLBACK_LENGTH) return msDelay
            numeric(value, TimeUnit.SECONDS, DelaySource.RETRY_AFTER)?.let {
                // The JVM also accepts hex, type suffixes and non-finite values.
                if (
                    msDelay != null &&
                        (value.trim(' ', '\t').toBigDecimalOrNull()?.signum() ?: -1) < 0
                )
                    return msDelay
                return it
            }
            try {
                val now = OffsetDateTime.now(clock)
                val retryAt =
                    if (msDelay == null)
                        OffsetDateTime.parse(value, DateTimeFormatter.RFC_1123_DATE_TIME)
                    else {
                        // Only accept the fixed-width HTTP date for a newly eligible header.
                        if (value.length != 29) return msDelay
                        LocalDateTime.parse(value, HTTP_DATE).atOffset(ZoneOffset.UTC)
                    }
                val hint = Duration.between(now, retryAt).coerceAtLeast(Duration.ZERO)
                return RetryDelay(hint.coerceAtMost(MAX_RETRY_DELAY), DelaySource.RETRY_AFTER, hint)
            } catch (_: DateTimeParseException) {
                // Keep the original fallback.
            }
        }
        if (msDelay != null) return msDelay

        // Apply exponential backoff, but not more than the max.
        val backoffSeconds = min(0.5 * 2.0.pow(retries - 1), MAX_RETRY_DELAY.seconds.toDouble())

        // Apply some jitter
        val jitter = 1.0 - 0.25 * ThreadLocalRandom.current().nextDouble()

        return RetryDelay(
            Duration.ofNanos((TimeUnit.SECONDS.toNanos(1) * backoffSeconds * jitter).toLong()),
            DelaySource.BACKOFF,
        )
    }

    companion object {

        private val MAX_RETRY_DELAY = Duration.ofSeconds(8)
        private const val MAX_RETRY_AFTER_FALLBACK_LENGTH = 1_024
        private val HTTP_DATE =
            DateTimeFormatter.ofPattern("EEE, dd MMM uuuu HH:mm:ss 'GMT'", Locale.US)
                .withResolverStyle(ResolverStyle.STRICT)

        @JvmStatic fun builder() = Builder()
    }

    class Builder internal constructor() {

        private var httpClient: HttpClient? = null
        private var sleeper: Sleeper? = null
        private var clock: Clock = Clock.systemUTC()
        private var maxRetries: Int = 2
        private var idempotencyHeader: String? = null

        fun httpClient(httpClient: HttpClient) = apply { this.httpClient = httpClient }

        fun sleeper(sleeper: Sleeper) = apply { this.sleeper = sleeper }

        fun clock(clock: Clock) = apply { this.clock = clock }

        fun maxRetries(maxRetries: Int) = apply { this.maxRetries = maxRetries }

        fun idempotencyHeader(header: String) = apply { this.idempotencyHeader = header }

        fun build(): HttpClient =
            RetryingHttpClient(
                checkRequired("httpClient", httpClient),
                sleeper ?: DefaultSleeper(),
                clock,
                maxRetries,
                idempotencyHeader,
            )
    }
}
