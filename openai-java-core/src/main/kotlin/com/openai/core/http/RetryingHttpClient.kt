package com.openai.core.http

import com.openai.core.CallFinishedEvent.StopReason
import com.openai.core.DefaultSleeper
import com.openai.core.RequestOptions
import com.openai.core.RetryEvent.DelaySource
import com.openai.core.RetryEvent.Reason
import com.openai.core.Sleeper
import com.openai.core.checkRequired
import com.openai.core.sleepAsyncUntil
import com.openai.errors.OpenAIException
import com.openai.errors.OpenAIIoException
import com.openai.errors.OpenAIRetryableException
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.io.InputStream
import java.io.InterruptedIOException
import java.io.SequenceInputStream
import java.math.RoundingMode
import java.net.SocketTimeoutException
import java.time.Clock
import java.time.Duration
import java.time.Instant
import java.time.LocalDateTime
import java.time.OffsetDateTime
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeFormatterBuilder
import java.time.format.DateTimeParseException
import java.time.format.ResolverStyle
import java.time.temporal.ChronoField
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
    private val deferredDispatch: Boolean,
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
            // SDK calls already own cancellation and received bodies. A direct budgeted
            // retry also needs an owner while the planner reads the original 429.
            val direct =
                requestOptions.retryDeadline != null &&
                    requestOptions.retryCancellation == null &&
                    requestOptions.observation == null &&
                    isRetryable(request)
            val response =
                if (direct)
                    requestOptions.directRetryAsync { executeAsyncInternal(request, it, true) }
                else executeAsyncInternal(request, requestOptions, false)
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
                        if (direct || !isRetryable(request)) response.cancel(true)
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
        val pending = requestOptions.retryDeadline?.let { PendingRateLimit(requestOptions) }
        val attemptOptions = pending?.guardedOptions ?: requestOptions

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
                    if (!deferredDispatch) attemptOptions.checkDispatch()
                    val response = httpClient.execute(modifiedRequest, attemptOptions)
                    pending?.clear()
                    if (!shouldRetry(response, ++retries, requestOptions)) {
                        return response
                    }

                    response
                } catch (throwable: Throwable) {
                    pending?.onFailure(throwable)?.let {
                        return it
                    }
                    if (!shouldRetry(throwable, ++retries, requestOptions)) {
                        throw throwable
                    }
                    reason = retryReason(throwable)
                    null
                }

            val plan = planRetry(retries, response, reason, requestOptions, pending)
            val wait = plan.wait ?: return checkNotNull(plan.rateLimit)
            try {
                sleeper.sleep(wait)
            } finally {
                observation?.afterWait()
            }
            pending?.expired()?.let {
                return it
            }
        }
    }

    private fun executeAsyncInternal(
        request: HttpRequest,
        requestOptions: RequestOptions,
        direct: Boolean,
    ): CompletableFuture<HttpResponse> {
        val modifiedRequest = maybeAddIdempotencyHeader(request)

        // Don't send the current retry count in the headers if the caller set their own value.
        val shouldSendRetryCount =
            requestOptions.disableTelemetry != true &&
                !modifiedRequest.headers.names().contains("X-Stainless-Retry-Count")

        var retries = 0

        val pending = requestOptions.retryDeadline?.let { PendingRateLimit(requestOptions) }
        val attemptOptions = pending?.guardedOptions ?: requestOptions
        fun executeWithRetries(request: HttpRequest): CompletableFuture<HttpResponse> {
            val requestWithRetryCount =
                if (shouldSendRetryCount) setRetryCountHeader(request, retries) else request

            val responseFuture =
                try {
                    request.body.beforeMultipartTransport {
                        if (!deferredDispatch) attemptOptions.checkDispatch()
                        httpClient.executeAsync(requestWithRetryCount, attemptOptions)
                    }
                } catch (throwable: Throwable) {
                    CompletableFuture<HttpResponse>().also { it.completeExceptionally(throwable) }
                }
            val observation = requestOptions.observation
            if (!isRetryable(requestWithRetryCount)) {
                observation?.stopped(StopReason.NON_REPEATABLE_BODY)
                return responseFuture
            }

            val caller = if (pending != null && retries == 0) Thread.currentThread() else null
            return responseFuture
                .handleAsync(
                    fun(
                        received: HttpResponse?,
                        throwable: Throwable?,
                    ): CompletableFuture<HttpResponse> {
                        if (requestOptions.retryCancellation?.cancelled == true) {
                            received?.close()
                            throw CancellationException()
                        }
                        val response =
                            if (direct && received != null)
                                checkNotNull(requestOptions.retryCancellation)
                                    .trackRateLimit(received)
                            else received
                        if (response != null) {
                            pending?.clear()
                            if (!shouldRetry(response, ++retries, requestOptions)) {
                                return CompletableFuture.completedFuture(response)
                            }
                        } else {
                            val failure = unwrapCompletionException(throwable!!)
                            pending?.onFailure(failure)?.let {
                                return CompletableFuture.completedFuture(it)
                            }
                            if (!shouldRetry(failure, ++retries, requestOptions)) {
                                val failedFuture = CompletableFuture<HttpResponse>()
                                failedFuture.completeExceptionally(throwable)
                                return failedFuture
                            }
                        }

                        val reason =
                            if (response != null) Reason.HTTP
                            else retryReason(unwrapCompletionException(throwable!!))
                        val plan = planRetry(retries, response, reason, requestOptions, pending)
                        val delay =
                            plan.wait
                                ?: return CompletableFuture.completedFuture(
                                    checkNotNull(plan.rateLimit)
                                )
                        val wait =
                            try {
                                if (plan.honorHint)
                                    sleeper.sleepAsyncUntil(
                                        delay,
                                        System.nanoTime() + delay.toNanos(),
                                    )
                                else sleeper.sleepAsync(delay)
                            } catch (failure: Throwable) {
                                observation?.afterWait()
                                throw failure
                            }
                        observation?.track(wait)
                        requestOptions.retryCancellation?.track(wait)
                        val settled =
                            if (observation == null) wait
                            else wait.whenComplete { _, _ -> observation.afterWait() }
                        // The next response or its terminal handler may read a live body.
                        // Never run that continuation on the shared retry timer.
                        return settled.thenComposeAsync {
                            // A custom sleeper can decline cancellation or finish concurrently.
                            if (requestOptions.retryCancellation?.cancelled == true) {
                                throw CancellationException()
                            }
                            pending?.expired()?.let {
                                return@thenComposeAsync CompletableFuture.completedFuture(it)
                            }
                            executeWithRetries(requestWithRetryCount)
                        }
                    }
                ) {
                    // An immediately completed first attempt must not block the caller on capture.
                    if (caller === Thread.currentThread()) CompletableFuture.runAsync(it)
                    else it.run()
                }
                .thenCompose(Function.identity())
        }

        return executeWithRetries(modifiedRequest)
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
        val directives = response.headers().values("X-Should-Retry")
        val statusCode = response.statusCode()
        if (
            statusCode == 429 &&
                directives.any { it.trim(' ', '\t').equals("false", ignoreCase = true) }
        ) {
            return false
        }
        val shouldRetryHeader = directives.firstOrNull()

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
        val retryAt: Instant? = null,
        val sampledAt: Instant? = null,
    )

    private class IssuerDenial(override val error: OpenAIException, val delay: RetryDelay?) :
        OpenAIIoException.IssuerRateLimit

    // A null wait returns the original 429 to the error handler.
    private class RetryPlan(
        val wait: Duration?,
        val rateLimit: HttpResponse? = null,
        val honorHint: Boolean = false,
    )

    private class RetryDeadlineExceeded : RuntimeException()

    // Keep the 429 available across authentication failures without pinning the connection
    // or the original attempt's timeout. Only dispatch can clear the pending deadline.
    private inner class PendingRateLimit(private val options: RequestOptions) {
        private var held: HttpResponse? = null
        private var issuerFailure: Throwable? = null
        val issuerDenial
            get() = (issuerFailure as? OpenAIIoException)?.issuerRateLimit

        val guardedOptions =
            options.beforeRetryDispatch {
                // A successful token exchange permits the first API send. A pending
                // API retry still has to fit after authentication.
                if (held != null && expired() != null) throw RetryDeadlineExceeded()
                clear()
            }

        fun clear() {
            held = null
            issuerFailure = null
        }

        fun expired(delay: RetryDelay? = null): HttpResponse? {
            if (held == null && issuerFailure == null) return null
            if (!exceedsDeadline(options, delay)) return null
            return held ?: throw (issuerDenial?.error ?: checkNotNull(issuerFailure))
        }

        fun onFailure(failure: Throwable): HttpResponse? =
            when {
                failure is RetryDeadlineExceeded -> held
                shouldRetry(failure) -> {
                    val denial = (failure as? OpenAIIoException)?.issuerRateLimit
                    if (denial != null || issuerFailure != null) issuerFailure = failure
                    expired()
                }
                else -> null
            }

        // Retain the original bytes without allocating a second full-size copy.
        // If time runs out during a read, give the prefix and the rest of the live
        // body directly to the error handler.
        fun capture(response: HttpResponse, delay: RetryDelay): HttpResponse? {
            val headers = response.headers()
            val saved =
                object : ByteArrayOutputStream(DEFAULT_BUFFER_SIZE) {
                    fun stream() = ByteArrayInputStream(buf, 0, count)
                }
            var original: InputStream? = null
            fun terminal(input: InputStream): HttpResponse {
                val rest = SequenceInputStream(saved.stream(), input)
                return object : HttpResponse by response {
                        override fun body() = rest
                    }
                    .withBodyLoggingFrom(original)
            }
            val body =
                try {
                    original = response.body()
                    val input = original.forRetryCapture()
                    if (input.javaClass == ByteArrayInputStream::class.java) {
                        // This stream already owns its bytes and close() is a no-op.
                        input
                    } else if (options.maxSavedErrorBytes == 0) {
                        ByteArrayInputStream(ByteArray(0))
                    } else {
                        val buffer = ByteArray(DEFAULT_BUFFER_SIZE)
                        var oversized = false
                        while (true) {
                            if (options.retryCancellation?.cancelled == true)
                                throw CancellationException()
                            if (exceedsDeadline(options)) return terminal(input)
                            val count = input.read(buffer)
                            if (count < 0) break
                            if (count > options.maxSavedErrorBytes - saved.size()) {
                                if (exceedsDeadline(options, delay.remaining())) {
                                    val chunk = ByteArrayInputStream(buffer, 0, count)
                                    return terminal(SequenceInputStream(chunk, input))
                                }
                                // Limit only the optional copy. A partial body could
                                // produce a misleading error code if the retry expires.
                                oversized = true
                                break
                            }
                            saved.write(buffer, 0, count)
                        }
                        if (oversized) ByteArrayInputStream(ByteArray(0)) else saved.stream()
                    }
                } catch (failure: IOException) {
                    if (
                        (failure is InterruptedIOException && !failure.isTimeout()) ||
                            Thread.currentThread().isInterrupted
                    )
                        throw failure
                    // Keep the status and hint, but never parse an incomplete copy.
                    ByteArrayInputStream(ByteArray(0))
                }
            held =
                object : HttpResponse {
                        override fun statusCode() = 429

                        override fun headers() = headers

                        override fun body() = body

                        override fun close() = body.close()
                    }
                    .withBodyLoggingFrom(original)
            return null
        }
    }

    private fun exceedsDeadline(options: RequestOptions, delay: RetryDelay? = null): Boolean {
        val wait = delay?.planned ?: Duration.ZERO
        val deadline = options.retryDeadline
        // Compare the rounded date delay and the remaining budget at the same instant.
        val exceeds =
            wait >= MAX_SUPPORTED_WAIT ||
                (deadline != null &&
                    wait >= Duration.between(delay?.sampledAt ?: clock.instant(), deadline))
        if (exceeds) options.observation?.stopped(StopReason.RETRY_DELAY_EXCEEDED)
        return exceeds
    }

    private fun planRetry(
        retries: Int,
        response: HttpResponse?,
        reason: Reason,
        options: RequestOptions,
        pending: PendingRateLimit?,
    ): RetryPlan {
        var retained = false
        var honorHint = false
        val issuer = pending?.issuerDenial
        val initial =
            try {
                if (issuer is IssuerDenial) {
                    val delay = issuer.delay ?: backoff(retries)
                    honorHint = delay.server != null
                    delay
                } else if (response?.statusCode() == 429) {
                    val delay = rateLimitDelay(response.headers(), clock) ?: backoff(retries)
                    honorHint =
                        delay.server != null &&
                            (options.retryDeadline != null ||
                                (delay.retryAt == null &&
                                    delay.planned > Duration.ZERO &&
                                    delay.planned <= MAX_RETRY_DELAY))
                    if (exceedsDeadline(options, delay)) {
                        retained = true
                        return RetryPlan(null, response)
                    }
                    pending?.capture(response, delay)?.let {
                        retained = true
                        return RetryPlan(null, it)
                    }
                    delay
                } else getRetryDelay(retries, response)
            } finally {
                if (!retained) response?.close()
            }
        if (options.retryCancellation?.cancelled == true) throw CancellationException()
        // Releasing the response and invoking the observer can take time.
        // An HTTP date sets a fixed instant, unlike a relative delay.
        val delay = initial.remaining()
        // Without a retry deadline, preserve the existing capped wait and the full server hint.
        val limit = if (options.retryDeadline == null) MAX_RETRY_DELAY else MAX_SUPPORTED_WAIT
        pending?.expired(delay)?.let {
            return RetryPlan(null, it)
        }
        options.observation?.beforeWait(
            retries,
            maxRetries,
            reason,
            delay.server,
            delay.planned.coerceAtMost(limit),
            delay.source,
            issuerRateLimited = issuer != null,
        )
        val next = delay.remaining()
        if (options.retryCancellation?.cancelled == true) throw CancellationException()
        pending?.expired(next)?.let {
            return RetryPlan(null, it)
        }
        options.observation?.startWait()
        return RetryPlan(next.planned.coerceAtMost(limit), honorHint = honorHint)
    }

    private fun RetryDelay.remaining(): RetryDelay = retryAt?.let { fromDate(it, clock) } ?: this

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
        return backoff(retries)
    }

    private fun backoff(retries: Int): RetryDelay {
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
        private val MAX_SUPPORTED_WAIT = Duration.ofNanos(Long.MAX_VALUE)
        private val DECIMAL = Regex("""(?:[0-9]+(?:\.[0-9]+)?|\.[0-9]+)""")
        private const val MAX_RETRY_AFTER_FALLBACK_LENGTH = 1_024
        private val HTTP_DATE =
            DateTimeFormatter.ofPattern("EEE, dd MMM uuuu HH:mm:ss 'GMT'", Locale.US)
                .withResolverStyle(ResolverStyle.STRICT)
        private val ASCTIME_DATE =
            DateTimeFormatter.ofPattern("EEE MMM ppd HH:mm:ss uuuu", Locale.US)
                .withResolverStyle(ResolverStyle.STRICT)

        // An issuer response can be shared by callers with different deadlines.
        // Parse before redaction removes dates, decimals or duplicate headers.
        @get:JvmSynthetic
        internal val recordIssuerRateLimit: (OpenAIIoException, OpenAIException, Headers) -> Unit
            get() = { failure, error, headers ->
                failure.issuerRateLimit =
                    IssuerDenial(error, rateLimitDelay(headers, Clock.systemUTC()))
            }

        private fun fromDate(at: Instant, clock: Clock): RetryDelay {
            val now = clock.instant()
            val hint = Duration.between(now, at).coerceAtLeast(Duration.ZERO)
            return fromHint(hint, DelaySource.RETRY_AFTER, at, now)
        }

        private fun fromHint(
            hint: Duration,
            source: DelaySource,
            retryAt: Instant? = null,
            sampledAt: Instant? = null,
        ): RetryDelay {
            // The default sleeper uses whole milliseconds. Never truncate a positive hint.
            val planned =
                if (hint >= MAX_SUPPORTED_WAIT) MAX_SUPPORTED_WAIT
                else Duration.ofMillis(hint.toMillis() + if (hint.nano % 1_000_000 == 0) 0 else 1)
            return RetryDelay(planned, source, hint, retryAt, sampledAt)
        }

        private fun rateLimitDelay(headers: Headers, clock: Clock): RetryDelay? {
            fun numeric(raw: String, scale: Int, source: DelaySource): RetryDelay? {
                if (!DECIMAL.matches(raw)) return null
                // Avoid unbounded decimal parsing. An oversized number must not trigger backoff.
                if (raw.length > MAX_RETRY_AFTER_FALLBACK_LENGTH) {
                    return RetryDelay(MAX_SUPPORTED_WAIT, source)
                }
                val nanos =
                    try {
                        raw.toBigDecimal()
                            .movePointRight(scale)
                            .setScale(0, RoundingMode.CEILING)
                            .longValueExact()
                    } catch (_: ArithmeticException) {
                        return RetryDelay(MAX_SUPPORTED_WAIT, source)
                    }
                return fromHint(Duration.ofNanos(nanos), source)
            }

            headers.values("Retry-After-Ms").singleOrNull()?.trim(' ', '\t')?.let {
                numeric(it, 6, DelaySource.RETRY_AFTER_MS)?.let { delay ->
                    return delay
                }
            }
            val value = headers.values("Retry-After").singleOrNull()?.trim(' ', '\t') ?: return null
            numeric(value, 9, DelaySource.RETRY_AFTER)?.let {
                return it
            }
            // HTTP dates also allow the asctime and RFC 850 forms. Two-digit years
            // more than 50 years in the future refer to the previous century.
            val formatter =
                when (value.length) {
                    29 -> HTTP_DATE
                    24 -> ASCTIME_DATE
                    in 30..33 ->
                        DateTimeFormatterBuilder()
                            .appendPattern("EEEE, dd-MMM-")
                            .appendValueReduced(
                                ChronoField.YEAR,
                                2,
                                2,
                                clock.instant().atZone(ZoneOffset.UTC).year - 49,
                            )
                            .appendPattern(" HH:mm:ss 'GMT'")
                            .toFormatter(Locale.US)
                            .withResolverStyle(ResolverStyle.STRICT)
                    else -> return null
                }
            return try {
                fromDate(LocalDateTime.parse(value, formatter).toInstant(ZoneOffset.UTC), clock)
            } catch (_: DateTimeParseException) {
                null
            }
        }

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

        fun build(): HttpClient = build(deferredDispatch = httpClient is DeferredDispatchHttpClient)

        // ClientOptions checks dispatch after authentication. For a direct transport,
        // entering execute is the last point where we know the retry hasn't been sent.
        @JvmSynthetic
        internal fun build(deferredDispatch: Boolean): HttpClient =
            RetryingHttpClient(
                checkRequired("httpClient", httpClient),
                sleeper ?: DefaultSleeper(),
                clock,
                maxRetries,
                idempotencyHeader,
                deferredDispatch,
            )
    }
}
