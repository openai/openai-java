package com.openai.core

import com.openai.client.OpenAIClientAsync
import com.openai.client.OpenAIClientImpl
import com.openai.core.CallFinishedEvent.Outcome
import com.openai.core.CallFinishedEvent.StopReason
import com.openai.core.RetryEvent.DelaySource
import com.openai.core.http.Headers
import com.openai.core.http.HttpClient
import com.openai.core.http.HttpMethod
import com.openai.core.http.HttpRequest
import com.openai.core.http.HttpRequestAuthenticator
import com.openai.core.http.HttpResponse
import com.openai.core.http.PhantomReachableClosingHttpClient
import com.openai.core.http.RetryingHttpClient
import com.openai.errors.OpenAIException
import com.openai.errors.OpenAIIoException
import com.openai.errors.RateLimitException
import com.openai.errors.UnexpectedStatusCodeException
import com.openai.helpers.CustomRequests
import com.openai.models.chat.completions.ChatCompletionCreateParams
import com.openai.models.files.FileCreateParams
import com.openai.models.files.FilePurpose
import com.openai.models.models.ModelRetrieveParams
import com.openai.models.responses.ResponseCreateParams
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.EOFException
import java.io.FilterInputStream
import java.io.InputStream
import java.io.InterruptedIOException
import java.io.PrintStream
import java.net.SocketTimeoutException
import java.time.Clock
import java.time.Duration
import java.time.Instant
import java.time.ZoneId
import java.time.ZoneOffset
import java.util.concurrent.CompletableFuture
import java.util.concurrent.CompletionException
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.CountDownLatch
import java.util.concurrent.LinkedBlockingQueue
import java.util.concurrent.TimeUnit
import java.util.concurrent.TimeoutException
import java.util.concurrent.atomic.AtomicInteger
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.parallel.ResourceLock
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.params.provider.ValueSource

internal class RetryObserversTest {
    private val retries = CopyOnWriteArrayList<RetryEvent>()
    private val summaries = LinkedBlockingQueue<CallFinishedEvent>()
    private val requests = CopyOnWriteArrayList<HttpRequest>()
    private val closes = AtomicInteger()
    private val closed = CountDownLatch(1)
    private val waits = CopyOnWriteArrayList<Duration>()
    private val sleeping = CountDownLatch(1)
    private var timer = CompletableFuture<Void>()
    private var respond: (Int) -> HttpResponse = { response(200) }

    private val transport =
        object : HttpClient {
            override fun execute(
                request: HttpRequest,
                requestOptions: RequestOptions,
            ): HttpResponse {
                requests.add(request)
                return respond(requests.size)
            }

            override fun executeAsync(
                request: HttpRequest,
                requestOptions: RequestOptions,
            ): CompletableFuture<HttpResponse> =
                CompletableFuture.completedFuture(execute(request, requestOptions))

            override fun close() {}
        }

    private val sleeper =
        object : Sleeper {
            override fun sleep(duration: Duration) {
                waits.add(duration)
            }

            override fun sleepAsync(duration: Duration): CompletableFuture<Void> {
                waits.add(duration)
                sleeping.countDown()
                return timer
            }

            override fun close() {}
        }

    private val clientOptions =
        ClientOptions.builder()
            .apiKey("fake-local-key")
            .httpClient(transport)
            .sleeper(sleeper)
            .onRetry { retries.add(it) }
            .onCallFinished { summaries.add(it) }
            .build()

    private val client = OpenAIClientImpl(clientOptions)

    @AfterEach fun close() = client.close()

    private fun response(
        code: Int,
        body: String =
            if (code == 200) """{"object":"list","data":[]}"""
            else """{"error":{"message":"synthetic"}}""",
        id: String = "req_$code",
        vararg extra: Pair<String, String>,
    ) =
        object : HttpResponse {
            override fun statusCode() = code

            override fun headers() =
                Headers.builder()
                    .put("x-request-id", id)
                    .apply { extra.forEach { (key, value) -> put(key, value) } }
                    .build()

            override fun body(): InputStream = body.byteInputStream()

            override fun close() {
                closes.incrementAndGet()
                closed.countDown()
            }
        }

    private fun summary() = checkNotNull(summaries.poll(5, TimeUnit.SECONDS))

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun defaultAsyncTimerHonorsShortNumericHints(observe: Boolean) {
        val hint = if (observe) "Retry-After-Ms" to "1" else "Retry-After" to "0.001"
        var repliedAt = 0L
        respond = { attempt ->
            if (attempt == 1) {
                response(429, extra = arrayOf(hint)).also { repliedAt = System.nanoTime() }
            } else {
                // Refuse the final attempt if it arrives before the requested millisecond.
                response(if (System.nanoTime() - repliedAt >= 1_000_000) 200 else 429)
            }
        }
        val options =
            ClientOptions.builder().apiKey("fake-local-key").httpClient(transport).maxRetries(1)
        if (observe) options.onRetry { retries.add(it) }.onCallFinished { summaries.add(it) }
        val native = OpenAIClientImpl(options.build())
        try {
            native.async().models().list().get(5, TimeUnit.SECONDS)
            assertThat(requests).hasSize(2)
            if (observe) {
                val delay = Duration.ofMillis(1)
                assertThat(retries.single().plannedDelay).isEqualTo(delay)
                assertThat(summary().totalWait).isGreaterThanOrEqualTo(delay)
            }
        } finally {
            native.close()
        }
    }

    @ParameterizedTest
    @CsvSource(
        "false, 8, 8000",
        "true, 8.001, 8001",
        "false, 90, 90000",
        "true, 300, 300000",
        "false, 'Thu, 01 Jan 2026 00:05:00 GMT', 300000",
    )
    fun recoveryReportsBothDecisionsAndOneMeasuredSummary(
        async: Boolean,
        hint: String,
        millis: Long,
    ) {
        val now = Instant.parse("2026-01-01T00:00:00Z")
        val fixed = client.withOptions { it.clock(Clock.fixed(now, ZoneOffset.UTC)) }
        respond = {
            when (it) {
                1 -> response(429, limitBody("flex_unavailable"), "req_429", "Retry-After" to hint)
                2 -> response(503, extra = arrayOf("Retry-After-Ms" to "0", "Retry-After" to "3"))
                else -> response(200)
            }
        }
        timer.complete(null)
        if (async) fixed.async().models().list().get(5, TimeUnit.SECONDS) else fixed.models().list()
        val result = summary()
        assertThat(summaries).isEmpty()
        assertThat(retries.map { it.nextAttempt() }).containsExactly(2L, 3L)
        assertThat(retries.map { it.callId }).containsOnly(result.callId)
        assertThat(retries.map { it.requestId().get() }).containsExactly("req_429", "req_503")
        assertThat(retries.map { it.delaySource })
            .containsExactly(DelaySource.RETRY_AFTER, DelaySource.RETRY_AFTER_MS)
        assertThat(retries.first().serverDelay().get()).isEqualTo(Duration.ofMillis(millis))
        assertThat(retries.map { it.plannedDelay }).isEqualTo(waits)
        assertThat(waits).containsExactly(Duration.ofSeconds(8), Duration.ZERO)
        assertThat(result.outcome).isEqualTo(Outcome.SUCCESS)
        assertThat(result.attemptsSent).isEqualTo(3)
        assertThat(result.retriesSent()).isEqualTo(2)
        assertThat(result.totalWait).isLessThan(Duration.ofSeconds(8))
        assertThat(result.elapsed).isGreaterThanOrEqualTo(result.totalWait)
        assertThat(result.statusCode()).contains(200)
        assertThat(result.requestId()).contains("req_200")
        assertThat(closes.get()).isEqualTo(3)
        requests.forEach { request ->
            assertThat(request.headers.names().flatMap { request.headers.values(it) })
                .doesNotContain(result.callId)
        }
    }

    private fun limitBody(code: String): String {
        val type = if (code == "flex_unavailable") "resource_unavailable" else "limit"
        return """{"error":{"code":"$code","message":"Synthetic limit","type":"$type","param":"model"}}"""
    }

    private fun assertRateLimit(error: RateLimitException, code: String, id: String) {
        assertThat(error.statusCode()).isEqualTo(429)
        assertThat(error.code()).contains(code)
        assertThat(error.requestId()).contains(id)
        assertThat(error.body())
            .isEqualTo(
                JsonValue.from(
                    mapOf(
                        "code" to code,
                        "message" to "Synthetic limit",
                        "type" to "limit",
                        "param" to "model",
                    )
                )
            )
    }

    @ParameterizedTest
    @CsvSource(
        "false, false, 90, , NOT_RETRYABLE",
        "true, ' FALSE ', 600, 10000, NOT_RETRYABLE",
        "false, true, 90, 10000, RETRY_DELAY_EXCEEDED",
        "true, true, 90, 10000, RETRY_DELAY_EXCEEDED",
        "false, true, , 10, RETRY_DELAY_EXCEEDED",
        "true, true, -1, 10, RETRY_DELAY_EXCEEDED",
        "false, true, 8.001, 8001, RETRY_DELAY_EXCEEDED",
        "false, true, 'Thu, 01 Jan 2026 00:00:09 GMT', 9000, RETRY_DELAY_EXCEEDED",
        "true, true, 'Thu, 01 Jan 2026 00:00:09 GMT', 8950, RETRY_DELAY_EXCEEDED",
        "false, true, 300, 90000, RETRY_DELAY_EXCEEDED",
        "true, true, 999999999999999999999999, , RETRY_DELAY_EXCEEDED",
        "false, true, 'Fri, 01 Jan 9999 00:00:00 GMT', , RETRY_DELAY_EXCEEDED",
    )
    fun rejectedWaitPreservesTheRateLimit(
        async: Boolean,
        directive: String,
        delay: String?,
        budgetMillis: Long?,
        stop: StopReason,
    ) {
        val headers =
            listOfNotNull("X-Should-Retry" to directive, delay?.let { "Retry-After" to it })
        respond = {
            response(429, limitBody("insufficient_quota"), "req_limit", *headers.toTypedArray())
        }
        val now = Instant.parse("2026-01-01T00:00:00Z")
        val fixed = client.withOptions { it.clock(Clock.fixed(now, ZoneOffset.UTC)) }
        val options =
            if (budgetMillis == null) RequestOptions.none()
            else RequestOptions.builder().retryDeadline(now.plusMillis(budgetMillis)).build()
        timer.complete(null)
        val error =
            if (async) {
                assertThrows<CompletionException> { fixed.async().models().list(options).join() }
                    .cause as RateLimitException
            } else assertThrows<RateLimitException> { fixed.models().list(options) }
        assertRateLimit(error, "insufficient_quota", "req_limit")
        assertThat(requests).hasSize(1)
        assertThat(retries).isEmpty()
        assertThat(waits).isEmpty()
        val end = summary()
        assertThat(end.stopReason).isEqualTo(stop)
        assertThat(end.outcome).isEqualTo(Outcome.ERROR)
        assertThat(end.requestId()).contains("req_limit")
        assertThat(end.statusCode()).contains(429)
        assertThat(end.attemptsSent).isOne()
        assertThat(end.retriesSent()).isZero()
        assertThat(end.totalWait).isEqualTo(Duration.ZERO)
        assertThat(summaries).isEmpty()
        assertThat(closes.get()).isOne()
    }

    @ParameterizedTest
    @CsvSource(
        "false, rate_limit_exceeded, 250, 1, RETRY_AFTER_MS, 250",
        "true, rate_limit_exceeded, 1.25, 1, RETRY_AFTER_MS, 2",
        "false, rate_limit_exceeded, -1, 90, RETRY_AFTER, 90000",
        "true, rate_limit_exceeded, Infinity, 'Thu, 01 Jan 2026 00:01:30 GMT', RETRY_AFTER, 90000",
        "false, rate_limit_exceeded, '\u00a01\u00a0', 'Thu Jan  1 00:01:30 2026', RETRY_AFTER, 90000",
        "true, rate_limit_exceeded, , 'Thursday, 01-Jan-26 00:01:30 GMT', RETRY_AFTER, 90000",
        "false, flex_unavailable, 300000, 300, RETRY_AFTER_MS, 300000",
        "true, flex_unavailable, 300000, 300, RETRY_AFTER_MS, 300000",
        "true, rate_limit_exceeded, , 301, RETRY_AFTER, 301000",
        "false, insufficient_quota, , , BACKOFF, ",
        "true, unknown, NaN, -1, BACKOFF, ",
    )
    fun rateLimitsRecoverWithFullHintsOrJitter(
        async: Boolean,
        code: String,
        milliseconds: String?,
        seconds: String?,
        source: DelaySource,
        millis: Long?,
    ) {
        val headers =
            listOfNotNull(
                milliseconds?.let { "Retry-After-Ms" to it },
                seconds?.let { "Retry-After" to it },
                "x-ratelimit-reset-tokens" to "2m",
            )
        respond = {
            if (it == 1) response(429, limitBody(code), "req_first", *headers.toTypedArray())
            else response(200)
        }
        val now = Instant.parse("2026-01-01T00:00:00Z")
        val fixed = client.withOptions { it.clock(Clock.fixed(now, ZoneOffset.UTC)) }
        val options =
            RequestOptions.builder()
                .timeout(Duration.ofSeconds(1))
                .retryDeadline(now.plusSeconds(600))
                .build()
        timer.complete(null)
        if (async) fixed.async().models().list(options).get(5, TimeUnit.SECONDS)
        else fixed.models().list(options)
        val retry = retries.single()
        val end = summary()
        assertThat(retry.delaySource).isEqualTo(source)
        assertThat(retry.reason).isEqualTo(RetryEvent.Reason.HTTP)
        assertThat(retry.nextAttempt()).isEqualTo(2)
        assertThat(retry.maxAttempts).isEqualTo(3)
        assertThat(retry.requestId()).contains("req_first")
        assertThat(retry.callId).isEqualTo(end.callId)
        assertThat(waits).containsExactly(retry.plannedDelay)
        if (millis == null) {
            assertThat(retry.serverDelay()).isEmpty()
            assertThat(retry.plannedDelay).isBetween(Duration.ofMillis(375), Duration.ofMillis(500))
        } else {
            val hint =
                if (milliseconds == "1.25") Duration.ofNanos(1_250_000)
                else Duration.ofMillis(millis)
            assertThat(retry.serverDelay()).contains(hint)
            assertThat(retry.plannedDelay).isEqualTo(Duration.ofMillis(millis))
        }
        assertThat(end.requestId()).contains("req_200")
        assertThat(end.outcome).isEqualTo(Outcome.SUCCESS)
        assertThat(end.attemptsSent).isEqualTo(2)
        assertThat(end.retriesSent()).isOne()
        assertThat(closes.get()).isEqualTo(2)
        assertThat(summaries).isEmpty()
    }

    @ParameterizedTest
    @ValueSource(booleans = [true, false])
    fun lastResponseDeterminesExhaustionOrServerStop(exhausted: Boolean) {
        respond = {
            if (it == 1) response(429, extra = arrayOf("Retry-After" to "0"))
            else
                response(
                    429,
                    limitBody("last"),
                    "req_last",
                    "X-Should-Retry" to exhausted.toString(),
                )
        }
        val error =
            assertThrows<RateLimitException> {
                client.withOptions { it.maxRetries(if (exhausted) 1 else 2) }.models().list()
            }
        assertRateLimit(error, "last", "req_last")
        assertThat(retries.single().requestId()).contains("req_429")
        assertThat(waits).containsExactly(Duration.ZERO)
        val end = summary()
        assertThat(end.stopReason)
            .isEqualTo(if (exhausted) StopReason.MAX_RETRIES else StopReason.NOT_RETRYABLE)
        assertThat(end.attemptsSent).isEqualTo(2)
        assertThat(end.requestId()).contains("req_last")
        assertThat(summaries).isEmpty()
    }

    @ParameterizedTest
    @CsvSource(
        "false, EOF",
        "true, EOF",
        "false, socket",
        "true, socket",
        "false, timeout",
        "true, timeout",
    )
    fun aDroppedErrorBodyPreservesTheWaitAndOriginalDeadline(async: Boolean, failure: String) {
        val reads = AtomicInteger()
        respond = {
            if (it == 1) {
                object : HttpResponse by response(429, extra = arrayOf("Retry-After" to "1")) {
                    override fun body() =
                        object : InputStream() {
                            override fun read(): Int {
                                reads.incrementAndGet()
                                throw when (failure) {
                                    "socket" -> SocketTimeoutException()
                                    "timeout" -> InterruptedIOException("timeout")
                                    else -> EOFException()
                                }
                            }
                        }
                }
            } else {
                assertThat(closes.get()).isOne()
                response(429, limitBody("last"), "req_last", "Retry-After" to "90")
            }
        }
        timer.complete(null)
        val options = RequestOptions.builder().retryDeadline(Instant.now().plusSeconds(10)).build()
        val error =
            if (async) {
                assertThrows<CompletionException> { client.async().models().list(options).join() }
                    .cause as RateLimitException
            } else {
                assertThrows<RateLimitException> {
                    client.responses().createStreaming(responseParams(), options)
                }
            }
        assertRateLimit(error, "last", "req_last")
        assertThat(reads.get()).isOne()
        assertThat(waits).containsExactly(Duration.ofSeconds(1))
        assertThat(retries.single().requestId()).contains("req_429")
        val end = summary()
        assertThat(end.attemptsSent).isEqualTo(2)
        assertThat(end.stopReason).isEqualTo(StopReason.RETRY_DELAY_EXCEEDED)
        assertThat(summaries).isEmpty()
        assertThat(closes.get()).isEqualTo(2)
    }

    private class MutableClock(@Volatile var now: Instant, var stepMillis: Long = 0) : Clock() {
        override fun instant(): Instant {
            if (stepMillis != 0L) now = now.plusMillis(stepMillis)
            return now
        }

        override fun getZone() = ZoneOffset.UTC

        override fun withZone(zone: ZoneId) = Clock.fixed(now, zone)
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun aPauseBetweenClockReadsDoesNotVetoAnAbsoluteDate(async: Boolean) {
        val start = Instant.parse("2026-01-01T00:00:00Z")
        val retryAt = start.plusSeconds(9)
        // Every clock read in retry planning costs more than the 50 ms of slack.
        val clock = MutableClock(start, stepMillis = 60)
        val timer =
            object : Sleeper by sleeper {
                override fun sleep(duration: Duration) {
                    waits.add(duration)
                    clock.stepMillis = 0
                    clock.now = clock.now.plus(duration)
                }

                override fun sleepAsync(duration: Duration): CompletableFuture<Void> {
                    sleep(duration)
                    return CompletableFuture.completedFuture(null)
                }
            }
        respond = { attempt ->
            if (attempt == 1) {
                val denial =
                    response(429, extra = arrayOf("Retry-After" to "Thu, 01 Jan 2026 00:00:09 GMT"))
                object : HttpResponse by denial {
                    override fun body() = object : FilterInputStream(denial.body()) {}
                }
            } else response(200)
        }
        val options =
            RequestOptions.builder()
                .retryDeadline(retryAt.plusMillis(50), 1)
                .onRetry {
                    retries.add(it)
                    clock.now = clock.now.plusMillis(100)
                }
                .build()
        val timed = client.withOptions { it.clock(clock).sleeper(timer) }
        if (async) timed.async().models().list(options).join() else timed.models().list(options)

        assertThat(clock.now).isEqualTo(retryAt)
        assertThat(waits.single()).isLessThan(retries.single().plannedDelay)
        assertThat(requests).hasSize(2)
        val end = summary()
        assertThat(end.outcome).isEqualTo(Outcome.SUCCESS)
        assertThat(end.requestId()).contains("req_200")
    }

    @ParameterizedTest
    @ValueSource(longs = [0L, 2L])
    fun absoluteDatesIncludeResponseReadAndCallbackTime(callbackSeconds: Long) {
        val start = Instant.parse("2026-01-01T00:00:00Z")
        val clock = MutableClock(start)
        respond = {
            if (it == 1) {
                val first =
                    response(429, extra = arrayOf("Retry-After" to "Thu, 01 Jan 2026 00:00:09 GMT"))
                object : HttpResponse by first {
                    override fun body(): InputStream {
                        clock.now = start.plusSeconds(2)
                        return first.body()
                    }
                }
            } else response(200)
        }
        val options =
            RequestOptions.builder()
                .retryDeadline(start.plusSeconds(10))
                .onRetry {
                    retries.add(it)
                    clock.now = clock.now.plusSeconds(callbackSeconds)
                }
                .build()
        client.withOptions { it.clock(clock) }.models().list(options)
        assertThat(waits).containsExactly(Duration.ofSeconds(7 - callbackSeconds))
        assertThat(retries.single().plannedDelay).isEqualTo(Duration.ofSeconds(7))
        assertThat(summary().outcome).isEqualTo(Outcome.SUCCESS)
    }

    @ParameterizedTest
    @ValueSource(strings = ["callback", "timer", "syncAuth", "asyncAuth"])
    fun aLateCallbackTimerOrAuthenticatorCannotStartAnotherRequest(during: String) {
        val start = Instant.parse("2026-01-01T00:00:00Z")
        val clock = MutableClock(start)
        val options =
            RequestOptions.builder()
                .retryDeadline(start.plusSeconds(10))
                .onRetry {
                    retries.add(it)
                    if (during == "callback") clock.now = start.plusSeconds(5)
                }
                .build()
        val authenticator =
            object : HttpRequestAuthenticator {
                override fun authenticate(request: HttpRequest): HttpRequest {
                    if (requests.isNotEmpty()) clock.now = start.plusSeconds(11)
                    return request
                }
            }
        respond = { response(429, limitBody("original"), "req_original", "Retry-After" to "6") }
        val fixed =
            client.withOptions {
                it.clock(clock).apiKey(null).httpRequestAuthenticator(authenticator)
            }
        val error =
            if (during == "callback" || during == "syncAuth") {
                assertThrows<RateLimitException> { fixed.models().list(options) }
            } else {
                val future = fixed.async().models().list(options)
                assertThat(sleeping.await(5, TimeUnit.SECONDS)).isTrue()
                assertThat(closes.get()).isOne()
                clock.now = start.plusSeconds(if (during == "timer") 10 else 6)
                timer.complete(null)
                assertThrows<CompletionException> { future.join() }.cause as RateLimitException
            }
        assertRateLimit(error, "original", "req_original")
        val end = summary()
        assertThat(end.stopReason).isEqualTo(StopReason.RETRY_DELAY_EXCEEDED)
        assertThat(end.attemptsSent).isOne()
        assertThat(end.requestId()).contains("req_original")
        assertThat(end.statusCode()).contains(429)
        if (during == "callback") {
            assertThat(waits).isEmpty()
            assertThat(end.totalWait).isEqualTo(Duration.ZERO)
        }
        assertThat(retries).hasSize(1)
        assertThat(summaries).isEmpty()
        assertThat(closes.get()).isOne()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun releasingTheResponseCanUseUpTheRetryBudget(async: Boolean) {
        val start = Instant.parse("2026-01-01T00:00:00Z")
        val clock = MutableClock(start)
        respond = {
            val first = response(429, limitBody("original"), "req_original", "Retry-After" to "6")
            object : HttpResponse by first {
                override fun body(): InputStream {
                    check(closes.get() == 0) { "The attempt has expired" }
                    return first.body()
                }

                override fun close() {
                    clock.now = start.plusSeconds(10)
                    first.close()
                }
            }
        }
        timer.complete(null)
        val fixed = client.withOptions { it.clock(clock) }
        val options = RequestOptions.builder().retryDeadline(start.plusSeconds(10)).build()
        val error =
            if (async)
                assertThrows<CompletionException> { fixed.async().models().list(options).join() }
                    .cause as RateLimitException
            else assertThrows<RateLimitException> { fixed.models().list(options) }
        assertRateLimit(error, "original", "req_original")
        assertThat(waits).isEmpty()
        assertThat(retries).isEmpty()
        assertThat(closes.get()).isOne()
        assertThat(requests).hasSize(1)
        assertThat(summary().stopReason).isEqualTo(StopReason.RETRY_DELAY_EXCEEDED)
    }

    @ResourceLock("stderr")
    @ParameterizedTest
    @CsvSource(
        "false, buffered",
        "true, buffered",
        "false, streamed",
        "true, streamed",
        "false, reading",
        "true, reading",
        "false, overflow",
        "true, overflow",
        "false, info",
        "true, info",
        "false, recover",
        "true, recover",
    )
    fun debugLoggingPrintsThe429BodyOnlyIfItIsTerminal(async: Boolean, mode: String) {
        val start = Instant.parse("2026-01-01T00:00:00Z")
        val clock = MutableClock(start)
        val level = if (mode == "info") LogLevel.INFO else LogLevel.DEBUG
        val models = client.withOptions { it.clock(clock).logLevel(level) }
        val privateCode = "synthetic_private_code"
        val buffered = mode == "buffered"
        val reading = mode == "reading" || mode == "overflow"
        val log = ByteArrayOutputStream()
        var loggedBeforeRetry = false
        var filtered = false
        val first = response(429, limitBody(privateCode), "req_debug", "Retry-After" to "1")
        val wrapped =
            object : HttpResponse by first {
                override fun body() =
                    object : FilterInputStream(first.body()) {
                        override fun read(bytes: ByteArray, offset: Int, length: Int): Int {
                            filtered = true
                            if (reading) {
                                clock.now = start.plusSeconds(11)
                                return super.read(bytes, offset, minOf(length, 8))
                            }
                            return super.read(bytes, offset, length)
                        }
                    }
            }
        respond = { if (it > 1) response(200) else if (buffered) first else wrapped }
        val options =
            RequestOptions.builder()
                .retryDeadline(
                    start.plusSeconds(10),
                    if (buffered) 0 else if (mode == "overflow") 2 else 1024,
                )
                .onRetry {
                    loggedBeforeRetry = log.toString().contains(privateCode)
                    retries.add(it)
                    if (mode != "recover") clock.now = start.plusSeconds(11)
                }
                .build()
        timer.complete(null)
        val stderr = System.err
        try {
            System.setErr(PrintStream(log))
            if (mode == "recover") {
                if (async) models.async().models().list(options).join()
                else models.models().list(options)
                assertThat(summary().outcome).isEqualTo(Outcome.SUCCESS)
                assertThat(requests).hasSize(2)
            } else {
                val error =
                    if (async)
                        assertThrows<CompletionException> {
                                models.async().models().list(options).join()
                            }
                            .cause as RateLimitException
                    else assertThrows<RateLimitException> { models.models().list(options) }
                assertRateLimit(error, privateCode, "req_debug")
                assertThat(summary().stopReason).isEqualTo(StopReason.RETRY_DELAY_EXCEEDED)
                assertThat(requests).hasSize(1)
            }
        } finally {
            System.setErr(stderr)
        }
        assertThat(filtered).isEqualTo(!buffered)
        assertThat(closes.get()).isEqualTo(requests.size)
        assertThat(retries).hasSize(if (reading) 0 else 1)
        assertThat(loggedBeforeRetry).isFalse()
        val output = log.toString()
        assertThat(output).contains("<-- 429")
        if (mode == "recover" || level == LogLevel.INFO)
            assertThat(output).doesNotContain(privateCode)
        else assertThat(output).containsOnlyOnce(limitBody(privateCode))
        if (level == LogLevel.DEBUG) assertThat(output).containsOnlyOnce("<-- END HTTP")
    }

    @ResourceLock("stderr")
    @Test
    fun cancellingDuringTheRetryCallbackDoesNotConsumeASavedError() {
        val start = Instant.parse("2026-01-01T00:00:00Z")
        val clock = MutableClock(start)
        val async = client.withOptions { it.clock(clock).logLevel(LogLevel.DEBUG) }.async()
        val privateCode = "synthetic_private_code"
        respond = { response(429, limitBody(privateCode), "req_debug", "Retry-After" to "1") }
        val entered = CountDownLatch(1)
        val release = CountDownLatch(1)
        val handled = CountDownLatch(1)
        val options =
            RequestOptions.builder()
                .retryDeadline(start.plusSeconds(10))
                .onRetry {
                    entered.countDown()
                    release.await(5, TimeUnit.SECONDS)
                }
                .build()
        val log = ByteArrayOutputStream()
        val stderr = System.err
        try {
            System.setErr(PrintStream(log))
            // Wait for the parser as well as the public future, which can finish earlier.
            val call =
                options.observeCallAsync(clientOptions) { opts ->
                    async.models().list(opts).also {
                        it.whenComplete { _, _ -> handled.countDown() }
                    }
                }
            assertThat(entered.await(5, TimeUnit.SECONDS)).isTrue()
            assertThat(call.cancel(false)).isTrue()
            val end = summary()
            assertThat(end.outcome).isEqualTo(Outcome.CANCELLED)
            assertThat(end.requestId()).contains("req_debug")
            clock.now = start.plusSeconds(11)
            release.countDown()
            assertThat(handled.await(5, TimeUnit.SECONDS)).isTrue()
            assertThat(log.toString()).contains("<-- 429").doesNotContain(privateCode)
            assertThat(waits).isEmpty()
            assertThat(requests).hasSize(1)
            assertThat(closes.get()).isOne()
            assertThat(summaries).isEmpty()
        } finally {
            release.countDown()
            System.setErr(stderr)
        }
    }

    @ParameterizedTest
    @CsvSource(
        "retry, unknown",
        "retry, zero",
        "late, exact",
        "late, low",
        "late, broken",
        "retry, broken",
        "stop, unknown",
        "read, unknown",
    )
    fun theOptional429CopyIsBoundedWithoutLimitingTerminalReadsOrRetries(
        mode: String,
        length: String,
    ) {
        val start = Instant.parse("2026-01-01T00:00:00Z")
        val clock = MutableClock(start)
        // A truncated prefix would still parse as a complete error.
        val padding = " ".repeat(5 * 1024 * 1024)
        val body =
            if (mode == "read") padding + limitBody("original") else limitBody("original") + padding
        val bytes = body.toByteArray()
        val stream =
            object : ByteArrayInputStream(bytes) {
                override fun read(buffer: ByteArray, off: Int, len: Int): Int {
                    if (length == "broken" && pos > 0) throw EOFException()
                    val n = super.read(buffer, off, len)
                    if (mode == "read" && pos > 4 * 1024 * 1024) clock.now = start.plusSeconds(9)
                    return n
                }
            }
        val headers =
            when (length) {
                "exact" -> arrayOf("Content-Length" to bytes.size.toString())
                "low" -> arrayOf("Content-Length" to "8")
                else -> emptyArray()
            }
        respond = {
            if (it == 1) {
                val first = response(429, "", "req_original", "Retry-After" to "1", *headers)
                object : HttpResponse by first {
                    override fun body() = stream
                }
            } else response(200)
        }
        val deadline = start.plusSeconds(if (mode == "stop") 1 else 10)
        val builder = RequestOptions.builder().retryDeadline(deadline, 6 * 1024 * 1024)
        val options =
            (if (length == "zero") builder.retryDeadline(deadline, 0)
                else builder.retryDeadline(deadline))
                .onRetry {
                    retries.add(it)
                    if (mode == "late") clock.now = start.plusSeconds(10)
                }
                .build()
        val models = client.withOptions { it.clock(clock) }.models()
        if (mode == "retry") {
            models.list(options)
            assertThat(requests).hasSize(2)
            assertThat(waits).containsExactly(Duration.ofSeconds(1))
            assertThat(summary().outcome).isEqualTo(Outcome.SUCCESS)
        } else {
            val error = assertThrows<RateLimitException> { models.list(options) }
            if (mode != "late") assertRateLimit(error, "original", "req_original")
            else {
                assertThat(error.statusCode()).isEqualTo(429)
                assertThat(error.requestId()).contains("req_original")
                assertThat(error.code()).isEmpty()
            }
            assertThat(requests).hasSize(1)
            assertThat(waits).isEmpty()
            assertThat(summary().stopReason).isEqualTo(StopReason.RETRY_DELAY_EXCEEDED)
        }
        val planned = mode == "late" || mode == "retry"
        assertThat(retries).hasSize(if (planned) 1 else 0)
        if (planned) assertThat(stream.available()).isPositive()
        if (length == "zero") assertThat(stream.available()).isEqualTo(bytes.size)
    }

    @ParameterizedTest
    @CsvSource("false, callback", "true, callback", "false, auth", "true, auth")
    fun anExplicitAllowanceKeepsTheWhole429IfTheRetryExpires(async: Boolean, during: String) {
        val start = Instant.parse("2026-01-01T00:00:00Z")
        val clock = MutableClock(start)
        val message = "x".repeat(5 * 1024 * 1024)
        val body = """{"error":{"message":"$message","code":"after_message"}}"""
        respond = {
            val first = response(429, "", "req_large", "Retry-After" to "1")
            object : HttpResponse by first {
                override fun body() = object : ByteArrayInputStream(body.toByteArray()) {}
            }
        }
        val authenticator =
            object : HttpRequestAuthenticator {
                override fun authenticate(request: HttpRequest): HttpRequest {
                    if (requests.isNotEmpty()) clock.now = start.plusSeconds(11)
                    return request
                }
            }
        val fixed =
            client.withOptions {
                it.clock(clock).apiKey(null).httpRequestAuthenticator(authenticator)
            }
        val defaults =
            RequestOptions.builder().retryDeadline(start.plusSeconds(10), 6 * 1024 * 1024).build()
        val options =
            RequestOptions.builder()
                .onRetry {
                    retries.add(it)
                    if (during == "callback") clock.now = start.plusSeconds(11)
                }
                .build()
                .applyDefaults(defaults)
        timer.complete(null)
        val error =
            if (async)
                assertThrows<CompletionException> { fixed.async().models().list(options).join() }
                    .cause as RateLimitException
            else assertThrows<RateLimitException> { fixed.models().list(options) }
        assertThat(error.statusCode()).isEqualTo(429)
        assertThat(error.requestId()).contains("req_large")
        assertThat(error.code()).contains("after_message")
        val expected = JsonValue.from(mapOf("message" to message, "code" to "after_message"))
        assertThat(error.body() == expected).isTrue()
        assertThat(requests).hasSize(1)
        assertThat(retries).hasSize(1)
        assertThat(waits).hasSize(if (during == "auth") 1 else 0)
        assertThat(closes.get()).isOne()
        assertThat(summary().stopReason).isEqualTo(StopReason.RETRY_DELAY_EXCEEDED)
    }

    @Test
    fun aNegativeSavedBodyAllowanceIsInvalid() {
        assertThrows<IllegalArgumentException> {
            RequestOptions.builder().retryDeadline(Instant.now(), -1)
        }
    }

    @ParameterizedTest
    @CsvSource(
        "false, false, false",
        "true, false, false",
        "false, true, false",
        "true, true, false",
        "false, true, true",
    )
    fun aLargeStreamed429CanRecoverOrKeepItsEntireError(
        knownLength: Boolean,
        late: Boolean,
        async: Boolean,
    ) {
        val start = Instant.parse("2026-01-01T00:00:00Z")
        val clock = MutableClock(start)
        val duringRead = late && !knownLength
        val code = "x".repeat(70_000)
        val body = limitBody(code)
        val headers =
            if (knownLength) arrayOf("Content-Length" to body.length.toString()) else emptyArray()
        respond = {
            if (it == 1) {
                val first = response(429, body, "req_large", "Retry-After" to "1", *headers)
                object : HttpResponse by first {
                    override fun body() =
                        object : java.io.FilterInputStream(first.body()) {
                            override fun read(buffer: ByteArray, off: Int, len: Int): Int {
                                if (closes.get() != 0) throw EOFException("response closed")
                                if (duringRead) clock.now = start.plusSeconds(11)
                                return super.read(buffer, off, len)
                            }
                        }
                }
            } else response(200)
        }
        val fixed = client.withOptions { it.clock(clock) }
        val options =
            RequestOptions.builder()
                .retryDeadline(start.plusSeconds(10))
                .onRetry {
                    retries.add(it)
                    if (late) clock.now = start.plusSeconds(11)
                }
                .build()
        if (late) {
            timer.complete(null)
            val error =
                if (async) {
                    assertThrows<CompletionException> {
                            fixed.async().models().list(options).join()
                        }
                        .cause as RateLimitException
                } else assertThrows<RateLimitException> { fixed.models().list(options) }
            assertRateLimit(error, code, "req_large")
            assertThat(requests).hasSize(1)
            assertThat(waits).isEmpty()
            assertThat(closes.get()).isOne()
            assertThat(summary().stopReason).isEqualTo(StopReason.RETRY_DELAY_EXCEEDED)
        } else {
            fixed.models().list(options)
            assertThat(requests).hasSize(2)
            assertThat(waits).containsExactly(Duration.ofSeconds(1))
            assertThat(summary().outcome).isEqualTo(Outcome.SUCCESS)
        }
        assertThat(retries).hasSize(if (duringRead) 0 else 1)
        assertThat(summaries).isEmpty()
    }

    @ParameterizedTest
    @ValueSource(strings = ["admitted", "declined", "default", "upload", "direct", "throwing"])
    fun aStalled429ReadIsCancellableAndDoesNotBlockTheRetryTimer(kind: String) {
        val upload = kind == "upload"
        val direct = kind == "direct"
        val hint =
            when (kind) {
                "declined" -> "90000"
                "default" -> "301000"
                else -> "1"
            }
        val start = Instant.parse("2026-01-01T00:00:00Z")
        val clock = MutableClock(start)
        val reading = CountDownLatch(1)
        val released = CountDownLatch(1)
        respond = {
            if (it == 1 && !upload && !direct)
                response(503, extra = arrayOf("Retry-After-Ms" to "1"))
            else {
                val second =
                    response(
                        429,
                        extra = arrayOf("Retry-After-Ms" to hint, "Content-Length" to "30"),
                    )
                object : HttpResponse by second {
                    override fun body() =
                        object : InputStream() {
                            override fun read(): Int {
                                reading.countDown()
                                check(released.await(5, TimeUnit.SECONDS))
                                return -1
                            }
                        }

                    override fun close() {
                        second.close()
                        released.countDown()
                        if (kind == "throwing") error("synthetic close failure")
                    }
                }
            }
        }
        val options =
            RequestOptions.builder()
                .apply { if (kind != "default") retryDeadline(start.plusSeconds(10)) }
                .onRetry { retries.add(it) }
                .build()
        // Return the caller's future before delivering the first headers.
        // Every subsequent response still arrives immediately on the retry thread.
        val ready = CompletableFuture<Unit>()
        val delayed =
            object : HttpClient by transport {
                override fun executeAsync(request: HttpRequest, requestOptions: RequestOptions) =
                    ready.thenApply { execute(request, requestOptions) }
            }
        DefaultSleeper().use { timer ->
            val sdk =
                client
                    .withOptions {
                        it.httpClient(delayed).clock(clock).sleeper(timer)
                        if (kind == "default") it.maxRetries(1)
                    }
                    .async()
            val call =
                if (direct) {
                    directCall(options, clock = clock, sleeper = timer)
                } else if (upload) {
                    val params =
                        FileCreateParams.builder()
                            .file(byteArrayOf(1, 2, 3).inputStream().buffered())
                            .purpose(FilePurpose.USER_DATA)
                            .build()
                    sdk.files().create(params, options)
                } else sdk.models().list(options)
            CompletableFuture.runAsync { ready.complete(Unit) }
            assertThat(reading.await(5, TimeUnit.SECONDS)).isTrue()
            try {
                timer.sleepAsync(Duration.ofMillis(1)).get(1, TimeUnit.SECONDS)
                assertThat(call.cancel(false)).isTrue()
                assertThat(call.isCancelled).isTrue()
                assertThat(released.await(1, TimeUnit.SECONDS)).isTrue()
            } finally {
                released.countDown()
            }
            assertThat(requests).hasSize(if (upload || direct) 1 else 2)
            assertThat(closes.get()).isEqualTo(requests.size)
            if (upload || direct) assertThat(retries).isEmpty()
            else assertThat(retries.map { it.statusCode().get() }).containsExactly(503)
            if (!direct) assertThat(summary().outcome).isEqualTo(Outcome.CANCELLED)
            assertThat(summaries).isEmpty()
        }
    }

    @ParameterizedTest
    @CsvSource(
        "false, 5000",
        "true, 5000",
        "false, 9900",
        "true, 9900",
        "false, 11000",
        "true, 11000",
    )
    fun failedAuthenticationBeforeDispatchKeepsTheOriginal429(async: Boolean, authMillis: Long) {
        val start = Instant.parse("2026-01-01T00:00:00Z")
        val clock = MutableClock(start)
        val calls = AtomicInteger()
        val authenticator =
            object : HttpRequestAuthenticator {
                override fun authenticate(request: HttpRequest): HttpRequest {
                    when (calls.incrementAndGet()) {
                        2 -> {
                            clock.now = start.plusMillis(authMillis)
                            throw OpenAIIoException("authentication timed out", TimeoutException())
                        }
                        3 -> clock.now = start.plusSeconds(11)
                    }
                    return request
                }
            }
        respond = { response(429, limitBody("original"), "req_original", "Retry-After" to "1") }
        timer.complete(null)
        val fixed =
            client.withOptions {
                it.clock(clock).apiKey(null).httpRequestAuthenticator(authenticator)
            }
        val options = RequestOptions.builder().retryDeadline(start.plusSeconds(10)).build()
        val error =
            if (async) {
                assertThrows<CompletionException> { fixed.async().models().list(options).join() }
                    .cause as RateLimitException
            } else assertThrows<RateLimitException> { fixed.models().list(options) }
        assertRateLimit(error, "original", "req_original")
        assertThat(requests).hasSize(1)
        assertThat(waits).hasSize(if (authMillis == 5000L) 2 else 1)
        assertThat(retries).hasSize(waits.size)
        assertThat(closes.get()).isOne()
        val end = summary()
        assertThat(end.requestId()).contains("req_original")
        assertThat(end.stopReason).isEqualTo(StopReason.RETRY_DELAY_EXCEEDED)
        assertThat(end.attemptsSent).isOne()
        assertThat(summaries).isEmpty()
    }

    @ParameterizedTest
    @CsvSource("false,", "false, 429", "false, 503", "true,", "true, 429", "true, 503")
    fun anInterruptedIssuer429UsesEachCallersDeadline(async: Boolean, priorStatus: Int?) {
        val start = Instant.parse("2026-01-01T00:00:00Z")
        val renewal = priorStatus != null
        val priorDelay = if (priorStatus == 503) 8L else 1L
        val shared = OpenAIIoException("issuer disconnected")
        val denial =
            UnexpectedStatusCodeException.builder()
                .statusCode(429)
                .headers(Headers.builder().put("x-request-id", "<redacted>").build())
                .build()
        RetryingHttpClient.recordIssuerRateLimit(
            shared,
            denial,
            Headers.builder().put("Retry-After", "90.0").put("x-request-id", "issuer_b").build(),
        )
        timer.complete(null)
        for (seconds in listOf(10L, 120L)) {
            requests.clear()
            retries.clear()
            waits.clear()
            val auth =
                object : HttpRequestAuthenticator {
                    private var calls = 0

                    override fun authenticate(request: HttpRequest): HttpRequest {
                        if (++calls == (if (renewal) 2 else 1)) throw shared
                        return request
                    }
                }
            val sdk =
                client.withOptions {
                    it.clock(Clock.fixed(start, ZoneOffset.UTC))
                        .apiKey(null)
                        .httpRequestAuthenticator(auth)
                }
            respond = { n ->
                if (priorStatus != null && n == 1)
                    response(
                        priorStatus,
                        limitBody("prior"),
                        "req_prior",
                        "Retry-After" to priorDelay.toString(),
                    )
                else response(200)
            }
            val options = RequestOptions.builder().retryDeadline(start.plusSeconds(seconds)).build()
            val result = runCatching {
                if (async) sdk.async().models().list(options).join() else sdk.models().list(options)
            }
            val end = summary()
            val apiWait = if (renewal) listOf(Duration.ofSeconds(priorDelay)) else emptyList()
            if (priorStatus != null) {
                assertThat(retries.first().statusCode()).contains(priorStatus)
                assertThat(retries.first().requestId()).contains("req_prior")
            }
            if (seconds == 10L) {
                val error =
                    result.exceptionOrNull()!!.let {
                        if (it is CompletionException) it.cause else it
                    }
                if (priorStatus == 429)
                    assertRateLimit(error as RateLimitException, "prior", "req_prior")
                else assertThat(error).isSameAs(denial)
                if (priorStatus == null) {
                    assertThat(end.statusCode()).isEmpty()
                    assertThat(end.requestId()).isEmpty()
                } else {
                    assertThat(end.statusCode()).contains(priorStatus)
                    assertThat(end.requestId()).contains("req_prior")
                }
                assertThat(end.stopReason).isEqualTo(StopReason.RETRY_DELAY_EXCEEDED)
                assertThat(waits).isEqualTo(apiWait)
                assertThat(requests).hasSize(if (renewal) 1 else 0)
            } else {
                result.getOrThrow()
                assertThat(end.outcome).isEqualTo(Outcome.SUCCESS)
                assertThat(end.statusCode()).contains(200)
                assertThat(end.requestId()).contains("req_200")
                assertThat(waits).isEqualTo(apiWait + Duration.ofSeconds(90))
                assertThat(retries.last().reason).isEqualTo(RetryEvent.Reason.AUTHENTICATION)
                assertThat(retries.last().statusCode()).contains(429)
                assertThat(retries.last().requestId()).isEmpty()
                assertThat(requests).hasSize(if (renewal) 2 else 1)
            }
            assertThat(end.attemptsSent).isEqualTo(requests.size)
            assertThat(retries).hasSize(waits.size)
        }
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun cancellationDuringWaitOrAuthenticationFindsNoOpenResponse(inAuth: Boolean) {
        val entered = CompletableFuture<HttpRequest>()
        val authorized = CompletableFuture<HttpRequest>()
        val authenticator =
            object : HttpRequestAuthenticator {
                override fun authenticate(request: HttpRequest) = request

                override fun authenticateAsync(
                    request: HttpRequest
                ): CompletableFuture<HttpRequest> {
                    if (requests.isEmpty()) return CompletableFuture.completedFuture(request)
                    entered.complete(request)
                    return authorized
                }
            }
        respond = { response(429, extra = arrayOf("Retry-After" to "1")) }
        val async =
            client.withOptions { it.apiKey(null).httpRequestAuthenticator(authenticator) }.async()
        val call =
            async
                .models()
                .list(RequestOptions.builder().retryDeadline(Instant.now().plusSeconds(30)).build())
        assertThat(sleeping.await(5, TimeUnit.SECONDS)).isTrue()
        if (inAuth) {
            timer.complete(null)
            entered.get(5, TimeUnit.SECONDS)
        }
        assertThat(closes.get()).isOne()
        assertThat(call.cancel(false)).isTrue()
        if (inAuth) authorized.complete(entered.join())
        assertThat(closes.get()).isOne()
        assertThat(requests).hasSize(1)
        assertThat(summary().outcome).isEqualTo(Outcome.CANCELLED)
        assertThat(summaries).isEmpty()
    }

    @ParameterizedTest
    @CsvSource(
        "false, -1, 121, 121000",
        "true, -1, 'Thu, 01 Jan 2026 00:00:01 GMT', 1000",
        "false, NaN, 0, 0",
        "true, -Infinity, 1.25, 1250",
        "false, -1, 'Wed, 31 Dec 2025 23:59:59 GMT', 0",
        "true, invalid, 'Thu, 01 Jan 2026 00:01 GMT', 60000",
    )
    fun invalidMillisecondsDoNotMaskRetryAfter(
        async: Boolean,
        milliseconds: String,
        retryAfter: String,
        expectedMillis: Long,
    ) {
        respond = {
            if (it == 1)
                response(
                    404,
                    extra =
                        arrayOf(
                            "X-Should-Retry" to "true",
                            "Retry-After-Ms" to milliseconds,
                            "Retry-After" to retryAfter,
                        ),
                )
            else response(200)
        }
        val clock = Clock.fixed(Instant.parse("2026-01-01T00:00:00Z"), ZoneOffset.UTC)
        val fixed = client.withOptions { it.clock(clock) }
        timer.complete(null)
        if (async) fixed.async().models().list().get(5, TimeUnit.SECONDS) else fixed.models().list()

        val retry = retries.single()
        val hint = Duration.ofMillis(expectedMillis)
        assertThat(retry.delaySource).isEqualTo(DelaySource.RETRY_AFTER)
        assertThat(retry.serverDelay()).contains(hint)
        assertThat(retry.plannedDelay).isEqualTo(hint.coerceAtMost(Duration.ofSeconds(8)))
        assertThat(waits).containsExactly(retry.plannedDelay)
        assertThat(summary().attemptsSent).isEqualTo(2)
    }

    @ParameterizedTest
    @CsvSource(
        "false, -1, 1024, RETRY_AFTER, 8",
        "true, -1, 1024, RETRY_AFTER, 8",
        "false, -1, 1025, RETRY_AFTER_MS, 0",
        "true, -1, 1025, RETRY_AFTER_MS, 0",
        "false, , 1025, RETRY_AFTER, 8",
        "true, , 1025, RETRY_AFTER, 8",
    )
    fun onlySecondaryRetryAfterHasAParsingLimit(
        async: Boolean,
        milliseconds: String?,
        digits: Int,
        expectedSource: DelaySource,
        expectedSeconds: Long,
    ) {
        val headers =
            listOfNotNull(
                milliseconds?.let { "Retry-After-Ms" to it },
                "Retry-After" to "9".repeat(digits),
            )
        respond = { if (it == 1) response(503, extra = headers.toTypedArray()) else response(200) }
        timer.complete(null)
        if (async) client.async().models().list().get(5, TimeUnit.SECONDS)
        else client.models().list()

        val retry = retries.single()
        assertThat(retry.delaySource).isEqualTo(expectedSource)
        assertThat(retry.serverDelay()).isEmpty()
        assertThat(retry.plannedDelay).isEqualTo(Duration.ofSeconds(expectedSeconds))
        assertThat(waits).containsExactly(retry.plannedDelay)
        assertThat(requests).hasSize(2)
        assertThat(summary().attemptsSent).isEqualTo(2)
    }

    @ParameterizedTest
    @CsvSource(
        "invalid,",
        "1f,",
        "0x1p2,",
        "Infinity,",
        "-1,",
        "-1e-500,",
        "NaN,",
        "'Sat, 31 Feb 2026 00:00:01 GMT',",
        "'Fri, 01 Jan 2026 00:00:05 GMT',",
        "'Thu, 01 Jan 2026 24:00:00 GMT',",
        "'Thu, 01 Jan 2026 00:01 GMT',",
        "'01 Jan 2026 00:00:05 GMT',",
        "'Thu, 01 Jan 2026 01:00:05 +0100',",
        "'Thu, 1 Jan 2026 00:00:05 GMT',",
        "'thu, 01 jan 2026 00:00:05 gmt',",
        "'Sat, 01 Jan +10000 00:00:05 GMT',",
        "'1, 2',",
        "1, Retry-After",
        "1, Retry-After-Ms",
    )
    fun invalidOrRepeatedHeadersPreserveTheZeroWait(retryAfter: String, duplicate: String?) {
        val headers =
            listOfNotNull(
                "Retry-After-Ms" to "-1",
                "Retry-After" to retryAfter,
                duplicate?.let { it to "2" },
            )
        respond = { if (it == 1) response(503, extra = headers.toTypedArray()) else response(200) }
        client.models().list()

        val retry = retries.single()
        assertThat(retry.delaySource).isEqualTo(DelaySource.RETRY_AFTER_MS)
        assertThat(retry.serverDelay()).isEmpty()
        assertThat(waits).containsExactly(Duration.ZERO)
    }

    @Test
    fun completionIsObservedBeforeCallerContinuations() {
        respond = { if (it == 1) response(429) else response(200) }
        val future = client.async().models().list()
        assertThat(sleeping.await(5, TimeUnit.SECONDS)).isTrue()
        val observedByCaller = future.thenApply { summaries.peek() }
        timer.complete(null)
        assertThat(observedByCaller.get(5, TimeUnit.SECONDS)).isSameAs(summary())
        assertThat(summaries).isEmpty()
    }

    class Answer {
        @JvmField var answer: String = ""
    }

    private fun structuredCall(async: OpenAIClientAsync, chat: Boolean): CompletableFuture<*> =
        if (chat) {
            val params =
                ChatCompletionCreateParams.builder()
                    .model("fake-model")
                    .addUserMessage("synthetic")
                    .responseFormat(Answer::class.java)
                    .build()
            async.chat().completions().create(params)
        } else {
            val params =
                ResponseCreateParams.builder()
                    .model("fake-model")
                    .input("synthetic")
                    .text(Answer::class.java)
                    .build()
            async.responses().create(params)
        }

    private fun directCall(
        options: RequestOptions =
            RequestOptions.builder().retryDeadline(Instant.now().plusSeconds(30)).build(),
        http: HttpClient = transport,
        clock: Clock = Clock.systemUTC(),
        sleeper: Sleeper = this.sleeper,
    ): CompletableFuture<HttpResponse> {
        val direct =
            RetryingHttpClient.builder().httpClient(http).clock(clock).sleeper(sleeper).build()
        val request =
            HttpRequest.builder().method(HttpMethod.GET).baseUrl("https://example.test").build()
        return direct.executeAsync(request, options)
    }

    private fun delayedTransport(
        started: CountDownLatch,
        pending: CompletableFuture<HttpResponse>,
    ) =
        object : HttpClient by transport {
            override fun executeAsync(
                request: HttpRequest,
                requestOptions: RequestOptions,
            ): CompletableFuture<HttpResponse> {
                started.countDown()
                return pending
            }
        }

    private fun delayedClient(
        started: CountDownLatch,
        pending: CompletableFuture<HttpResponse>,
        observed: Boolean,
    ): OpenAIClientAsync {
        val delayed = delayedTransport(started, pending)
        return client
            .withOptions {
                it.httpClient(delayed)
                if (!observed) it.onRetry(null).onCallFinished(null)
            }
            .async()
    }

    @ParameterizedTest
    @CsvSource("false, false", "true, false", "false, true", "true, true")
    fun structuredCancellationClosesLateResponseOnce(chat: Boolean, observed: Boolean) {
        val started = CountDownLatch(1)
        val pending = CompletableFuture<HttpResponse>()
        val async = delayedClient(started, pending, observed)
        val future = structuredCall(async, chat)
        assertThat(started.await(5, TimeUnit.SECONDS)).isTrue()
        assertThat(future.cancel(true)).isTrue()
        assertThat(pending.complete(response(200, "{}"))).isTrue()
        assertThat(closed.await(5, TimeUnit.SECONDS)).isTrue()
        assertThat(closes.get()).isOne()
        assertThat(future.isCancelled).isTrue()
        if (observed) assertThat(summary().outcome).isEqualTo(Outcome.CANCELLED)
        assertThat(summaries).isEmpty()
        assertThat(retries).isEmpty()
    }

    @ParameterizedTest
    @CsvSource(
        "false, false, false",
        "true, false, false",
        "false, true, false",
        "true, true, false",
        "false, false, true",
        "true, false, true",
    )
    fun structuredCancellationStopsRetries(
        chat: Boolean,
        observed: Boolean,
        refuseCancel: Boolean,
    ) {
        if (refuseCancel) {
            timer =
                object : CompletableFuture<Void>() {
                    override fun cancel(mayInterruptIfRunning: Boolean) = false
                }
        }
        respond = { if (it == 1) response(429) else response(200) }
        val async =
            if (observed) client.async()
            else client.withOptions { it.onRetry(null).onCallFinished(null) }.async()
        val future = structuredCall(async, chat)
        assertThat(sleeping.await(5, TimeUnit.SECONDS)).isTrue()
        assertThat(future.cancel(true)).isTrue()
        val released = timer.complete(null)
        if (refuseCancel) assertThat(released).isTrue()
        assertThat(requests).hasSize(1)
        if (observed) {
            val call = summary()
            assertThat(call.outcome).isEqualTo(Outcome.CANCELLED)
            assertThat(call.attemptsSent).isOne()
        }
        assertThat(summaries).isEmpty()
    }

    @ParameterizedTest
    @CsvSource("false, false", "true, false", "false, true", "true, true")
    fun structuredFallbackPreventsLaterCancellation(chat: Boolean, observed: Boolean) {
        respond = { response(429) }
        val async =
            if (observed) client.async()
            else client.withOptions { it.onRetry(null).onCallFinished(null) }.async()
        checkFallback(structuredCall(async, chat))
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun typedFallbackPreventsLaterCancellation(observed: Boolean) {
        respond = { response(429) }
        val async =
            if (observed) client.async()
            else client.withOptions { it.onRetry(null).onCallFinished(null) }.async()
        checkFallback(async.models().list())
    }

    private fun checkFallback(future: CompletableFuture<*>) {
        assertThat(sleeping.await(5, TimeUnit.SECONDS)).isTrue()
        // Complete the public future like completeOnTimeout, without a wall-clock race.
        assertThat(future.complete(null)).isTrue()
        assertThat(future.cancel(false)).isFalse()
        assertThat(future.isCancelled).isFalse()
        assertThat(future.join()).isNull()
        assertThat(timer.isDone).isFalse()
        assertThat(summaries).isEmpty()
        timer.cancel(false)
    }

    @Test
    fun cancellationWhileFinishingClosesUndeliveredResponse() {
        val source = CompletableFuture<HttpResponse>()
        lateinit var result: CompletableFuture<HttpResponse>
        // The source has finished, but the public result is still pending during this callback.
        val options = clientOptions.toBuilder().onCallFinished { result.cancel(false) }.build()
        result = RequestOptions.none().observeCallAsync(options) { source }
        assertThat(source.complete(response(200))).isTrue()
        assertThat(result.isCancelled).isTrue()
        assertThat(result.cancel(false)).isTrue()
        assertThat(closes.get()).isOne()
    }

    @ParameterizedTest
    @CsvSource("false, false", "true, false", "false, true", "true, true")
    fun rawUploadResponseHasOneOwner(observed: Boolean, timedOut: Boolean) {
        val started = CountDownLatch(1)
        val pending = CompletableFuture<HttpResponse>()
        val async = delayedClient(started, pending, observed)
        val params =
            FileCreateParams.builder()
                .file(byteArrayOf(1, 2, 3).inputStream())
                .purpose(FilePurpose.USER_DATA)
                .build()
        val future = async.files().withRawResponse().create(params)
        assertThat(started.await(5, TimeUnit.SECONDS)).isTrue()
        val timeout = TimeoutException()
        if (timedOut) assertThat(future.completeExceptionally(timeout)).isTrue()
        assertThat(pending.complete(response(200, "{}"))).isTrue()
        if (timedOut) {
            assertThat(future.handle { _, failure -> failure }.join()).isSameAs(timeout)
        } else {
            future.get(5, TimeUnit.SECONDS).use { raw ->
                assertThat(raw.statusCode()).isEqualTo(200)
                assertThat(closes.get()).isZero()
            }
        }
        assertThat(closed.await(5, TimeUnit.SECONDS)).isTrue()
        assertThat(closes.get()).isOne()
    }

    @Test
    fun cancellationInterruptsBackoffWithoutAnotherSend() {
        respond = { response(429, extra = arrayOf("Retry-After" to "8")) }
        val future = client.async().models().list()
        assertThat(sleeping.await(5, TimeUnit.SECONDS)).isTrue()
        assertThat(future.cancel(true)).isTrue()
        val result = summary()
        assertThat(result.outcome).isEqualTo(Outcome.CANCELLED)
        assertThat(result.attemptsSent).isOne()
        assertThat(result.retriesSent()).isZero()
        assertThat(result.totalWait).isLessThan(Duration.ofSeconds(8))
        // Settlement must not dispatch even if the timer wins the cancellation race.
        timer.complete(null)
        assertThat(requests).hasSize(1)
        assertThat(retries).hasSize(1)
        assertThat(summaries).isEmpty()
    }

    @ParameterizedTest
    @CsvSource("false, false", "true, false", "false, true", "true, true")
    fun structuredCancellationPrecedesCallerCleanup(chat: Boolean, observed: Boolean) {
        respond = { if (it == 1) response(429) else response(200, "{}") }
        val async =
            if (observed) client.async()
            else client.withOptions { it.onRetry(null).onCallFinished(null) }.async()
        cancelWhileCallerReleasesTimer(structuredCall(async, chat))
        if (observed) assertThat(summary().outcome).isEqualTo(Outcome.CANCELLED)
        assertThat(summaries).isEmpty()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun unobservedCancellationPrecedesCallerCleanup(direct: Boolean) {
        respond = { if (it == 1) response(429) else response(200) }
        val async = client.withOptions { it.onRetry(null).onCallFinished(null) }.async()
        cancelWhileCallerReleasesTimer(if (direct) directCall() else async.models().list())
        assertThat(summaries).isEmpty()
    }

    private fun cancelWhileCallerReleasesTimer(future: CompletableFuture<*>) {
        assertThat(sleeping.await(5, TimeUnit.SECONDS)).isTrue()
        val cleanup = CountDownLatch(1)
        future.whenComplete { _, _ ->
            timer.complete(null)
            cleanup.countDown()
        }
        assertThat(future.cancel(true)).isTrue()
        assertThat(cleanup.await(5, TimeUnit.SECONDS)).isTrue()
        assertThat(future.isCancelled).isTrue()
        assertThat(requests).hasSize(1)
    }

    private fun responseParams() =
        ResponseCreateParams.builder().model("fake-model").input("synthetic").build()

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun closeDuringAsyncStreamBackoffStopsRetries(observed: Boolean) {
        respond = { if (it == 1) response(429) else response(200, "data: [DONE]\n\n") }
        val async =
            if (observed) client.async()
            else client.withOptions { it.onRetry(null).onCallFinished(null) }.async()
        val stream = async.responses().createStreaming(responseParams())
        assertThat(sleeping.await(5, TimeUnit.SECONDS)).isTrue()
        stream.close()
        stream.onCompleteFuture().get(5, TimeUnit.SECONDS)
        timer.complete(null)
        assertThat(requests).hasSize(1)
        if (observed) {
            val result = summary()
            assertThat(result.outcome).isEqualTo(Outcome.CANCELLED)
            assertThat(result.attemptsSent).isOne()
        }
        assertThat(summaries).isEmpty()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun closeBeforeAsyncStreamHandoffClosesLateResponseOnce(observed: Boolean) {
        val started = CountDownLatch(1)
        val pending = CompletableFuture<HttpResponse>()
        val async = delayedClient(started, pending, observed)
        val stream = async.responses().createStreaming(responseParams())
        assertThat(started.await(5, TimeUnit.SECONDS)).isTrue()
        stream.close()
        stream.close()
        stream.onCompleteFuture().get(5, TimeUnit.SECONDS)
        assertThat(pending.complete(response(200, "data: [DONE]\n\n"))).isTrue()
        assertThat(closed.await(5, TimeUnit.SECONDS)).isTrue()
        assertThat(closes.get()).isOne()
        if (observed) assertThat(summary().outcome).isEqualTo(Outcome.CANCELLED)
        assertThat(summaries).isEmpty()
    }

    @Test
    fun closeAfterAsyncStreamHandoffPreservesSuccess() {
        respond = { response(200, "data: [DONE]\n\n") }
        val stream = client.async().responses().createStreaming(responseParams())
        assertThat(summary().outcome).isEqualTo(Outcome.SUCCESS)
        stream.close()
        assertThat(closed.await(5, TimeUnit.SECONDS)).isTrue()
        assertThat(closes.get()).isOne()
        assertThat(summaries).isEmpty()
    }

    @Test
    fun parseFailureAfter200DiffersFromRawHandoff() {
        respond = { response(200, "invalid JSON") }
        assertThrows<OpenAIException> { client.models().list() }
        assertThat(summary().outcome).isEqualTo(Outcome.ERROR)
        client.models().withRawResponse().list().use { raw ->
            assertThat(summary().outcome).isEqualTo(Outcome.SUCCESS)
            assertThrows<OpenAIException> { raw.parse() }
        }
        assertThat(summaries).isEmpty()
    }

    @Test
    fun validationFailureBeforeDispatch() {
        assertThrows<IllegalStateException> { client.models().retrieve(ModelRetrieveParams.none()) }
        val result = summary()
        assertThat(result.outcome).isEqualTo(Outcome.ERROR)
        assertThat(result.attemptsSent).isZero()
        assertThat(result.totalWait).isEqualTo(Duration.ZERO)
    }

    @Test
    fun terminalHttpResponseAndExhaustionAreDistinct() {
        respond = { response(429, extra = arrayOf("X-Should-Retry" to "false")) }
        assertThrows<RateLimitException> { client.models().list() }
        assertThat(summary().stopReason).isEqualTo(StopReason.NOT_RETRYABLE)
        respond = { response(429, extra = arrayOf("X-Should-Retry" to "true")) }
        assertThrows<RateLimitException> { client.withOptions { it.maxRetries(0) }.models().list() }
        assertThat(summary().stopReason).isEqualTo(StopReason.MAX_RETRIES)
        assertThat(retries).isEmpty()
        assertThrows<RateLimitException> { client.models().list() }
        assertThat(summary().attemptsSent).isEqualTo(3)
        assertThat(retries).hasSize(2)
    }

    @Test
    fun aServerOverrideCannotReplayAStreamingUpload() {
        respond = {
            response(429, extra = arrayOf("X-Should-Retry" to "true", "Retry-After" to "90"))
        }
        val params =
            FileCreateParams.builder()
                .file(byteArrayOf(1, 2, 3).inputStream().buffered())
                .purpose(FilePurpose.USER_DATA)
                .build()
        assertThrows<RateLimitException> { client.files().create(params) }
        assertThat(requests).hasSize(1)
        assertThat(retries).isEmpty()
        assertThat(waits).isEmpty()
        assertThat(summary().stopReason).isEqualTo(StopReason.NON_REPEATABLE_BODY)
    }

    @Test
    fun callbackOverridesAreIndependentAndIsolated() {
        respond = { if (it % 2 == 1) throw SocketTimeoutException() else response(200) }
        val options = RequestOptions.builder().onCallFinished(null).build()
        client.models().list(options)
        assertThat(summaries).isEmpty()
        assertThat(retries.single().reason).isEqualTo(RetryEvent.Reason.TIMEOUT)
        assertThat(retries.single().statusCode()).isEmpty()
        assertThat(retries.single().requestId()).isEmpty()
        client.models().list(RequestOptions.builder().onRetry(null).build())
        assertThat(retries).hasSize(1)
        assertThat(summary().retriesSent()).isOne()
        val throwing =
            RequestOptions.builder()
                .onRetry { error("observer") }
                .onCallFinished { error("observer") }
                .build()
        client.models().list(throwing)
        respond = { response(429) }
        assertThrows<RateLimitException> { client.models().list(throwing) }
    }

    @Test
    fun interruptedIoWithoutTimeoutIsStillAConnectionRetry() {
        respond = { if (it == 1) throw InterruptedIOException("interrupted") else response(200) }
        client.models().list()
        assertThat(retries.single().reason).isEqualTo(RetryEvent.Reason.CONNECTION)
    }

    @Test
    fun observerInterruptedExceptionDoesNotInterruptBlockingRetry() {
        respond = {
            if (it == 1) response(429, extra = arrayOf("Retry-After-Ms" to "1")) else response(200)
        }
        val options =
            RequestOptions.builder()
                .onRetry {
                    retries.add(it)
                    throw InterruptedException("observer")
                }
                .build()

        DefaultSleeper().use { sleeper ->
            client.withOptions { it.sleeper(sleeper) }.models().list(options)
        }

        assertThat(retries).hasSize(1)
        assertThat(requests).hasSize(2)
        assertThat(summary().outcome).isEqualTo(Outcome.SUCCESS)
    }

    @Test
    fun concurrentReuseOfRequestOptionsKeepsCallsSeparate() {
        val options = RequestOptions.builder().onRetry(null).build()
        val results = List(12) { client.async().models().list(options) }
        CompletableFuture.allOf(*results.toTypedArray()).get(10, TimeUnit.SECONDS)
        val calls = results.map { summary() }
        assertThat(calls.map { it.callId }.distinct()).hasSize(results.size)
        assertThat(calls.map { it.attemptsSent }).containsOnly(1)
        assertThat(summaries).isEmpty()
    }

    @Test
    fun streamCompletesAtHandoffEvenIfALaterReadFails() {
        respond = {
            if (it == 1) response(429, extra = arrayOf("Retry-After-Ms" to "250"))
            else response(200, "data: invalid JSON\n\n")
        }
        val params =
            ChatCompletionCreateParams.builder()
                .model("fake-model")
                .addUserMessage("synthetic")
                .build()
        client.chat().completions().createStreaming(params).use { stream ->
            assertThat(summary().outcome).isEqualTo(Outcome.SUCCESS)
            assertThrows<RuntimeException> { stream.stream().count() }
        }
        assertThat(summaries).isEmpty()
        assertThat(requests).hasSize(2)
        assertThat(waits).containsExactly(Duration.ofMillis(250))
    }

    @ParameterizedTest
    @CsvSource(
        "false, false, 0",
        "true, false, 0",
        "false, true, 0",
        "true, true, 0",
        "false, false, 2",
        "true, false, 2",
        "false, true, 2",
        "true, true, 2",
    )
    fun cancelledCallClosesLateSuccessOnce(raw: Boolean, observed: Boolean, maxRetries: Int) {
        val started = CountDownLatch(1)
        val pending = CompletableFuture<HttpResponse>()
        val models =
            delayedClient(started, pending, observed)
                .withOptions { it.maxRetries(maxRetries) }
                .models()
        val call = if (raw) models.withRawResponse().list() else models.list()
        assertThat(started.await(5, TimeUnit.SECONDS)).isTrue()
        assertThat(call.cancel(true)).isTrue()
        assertThat(pending.complete(response(200))).isTrue()
        assertThat(closed.await(5, TimeUnit.SECONDS)).isTrue()
        assertThat(closes.get()).isOne()
        if (observed) assertThat(summary().outcome).isEqualTo(Outcome.CANCELLED)
        assertThat(summaries).isEmpty()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun cancellationDuringAuthenticationPreventsDispatch(observed: Boolean) {
        val started = CompletableFuture<HttpRequest>()
        val authenticated = CompletableFuture<HttpRequest>()
        val authenticator =
            object : HttpRequestAuthenticator {
                override fun authenticate(request: HttpRequest): HttpRequest = error("sync")

                override fun authenticateAsync(
                    request: HttpRequest
                ): CompletableFuture<HttpRequest> {
                    started.complete(request)
                    return authenticated
                }
            }
        val async =
            client
                .withOptions {
                    it.apiKey(null).httpRequestAuthenticator(authenticator)
                    if (!observed) it.onRetry(null).onCallFinished(null)
                }
                .async()
        val call = async.models().list()
        val request = started.get(5, TimeUnit.SECONDS)
        assertThat(call.cancel(false)).isTrue()
        authenticated.complete(request)
        assertThat(requests).isEmpty()
        if (observed) assertThat(summary().outcome).isEqualTo(Outcome.CANCELLED)
        assertThat(summaries).isEmpty()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun lateResponseAfterAsyncCancellationIsClosed(direct: Boolean) {
        val started = CountDownLatch(1)
        val pending = CompletableFuture<HttpResponse>()
        val call =
            if (direct) directCall(http = delayedTransport(started, pending))
            else delayedClient(started, pending, observed = true).models().list()
        assertThat(started.await(5, TimeUnit.SECONDS)).isTrue()
        assertThat(call.cancel(true)).isTrue()
        if (!direct) assertThat(summary().outcome).isEqualTo(Outcome.CANCELLED)
        assertThat(pending.complete(response(429))).isTrue()
        assertThat(waits).isEmpty()
        assertThat(closed.await(5, TimeUnit.SECONDS)).isTrue()
        assertThat(closes.get()).isOne()
        assertThat(retries).isEmpty()
        assertThat(summaries).isEmpty()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun observedTransportForwardsCancellationAndClosesUndeliverableResponses(refuse: Boolean) {
        val cancelled = AtomicInteger()
        val pending =
            object : CompletableFuture<HttpResponse>() {
                override fun cancel(mayInterruptIfRunning: Boolean): Boolean {
                    cancelled.incrementAndGet()
                    return !refuse && super.cancel(mayInterruptIfRunning)
                }
            }
        val delayed =
            object : HttpClient by transport {
                override fun executeAsync(request: HttpRequest, requestOptions: RequestOptions) =
                    pending
            }
        val request =
            HttpRequest.builder().method(HttpMethod.GET).baseUrl("https://example.test").build()
        PhantomReachableClosingHttpClient.wrap(delayed).use { http ->
            val future =
                RequestOptions.none().observeCallAsync(clientOptions) {
                    http.executeAsync(request, it)
                }
            assertThat(future.cancel(true)).isTrue()
            assertThat(cancelled.get()).isOne()
            assertThat(summary().outcome).isEqualTo(Outcome.CANCELLED)
            if (refuse) {
                assertThat(pending.complete(response(200))).isTrue()
                assertThat(closes.get()).isOne()
            } else {
                assertThat(pending.isCancelled).isTrue()
            }
            assertThat(summaries).isEmpty()
        }
    }

    @Test
    fun failedAuthenticationDoesNotCountAsASend() {
        val authenticator =
            object : HttpRequestAuthenticator {
                override fun authenticate(request: HttpRequest): HttpRequest =
                    throw IllegalStateException("synthetic authentication error")
            }
        val options =
            ClientOptions.builder()
                .httpClient(transport)
                .httpRequestAuthenticator(authenticator)
                .onCallFinished { summaries.add(it) }
                .build()
        val authenticated = OpenAIClientImpl(options)
        try {
            assertThrows<IllegalStateException> { authenticated.models().list() }
            val event = summary()
            assertThat(event.attemptsSent).isZero()
            assertThat(event.statusCode()).isEmpty()
            assertThat(event.outcome).isEqualTo(Outcome.ERROR)
            assertThat(requests).isEmpty()
        } finally {
            authenticated.close()
        }
    }

    @Test
    fun malformedHintAndUnsafeRequestIdAreNotReported() {
        respond = {
            if (it == 1)
                response(503, id = "not a request id", extra = arrayOf("Retry-After" to "invalid"))
            else response(200)
        }
        client.models().list()
        val event = retries.single()
        assertThat(event.serverDelay()).isEmpty()
        assertThat(event.delaySource).isEqualTo(DelaySource.BACKOFF)
        assertThat(event.requestId()).isEmpty()
        assertThat(summary().requestId()).contains("req_200")
    }

    @ParameterizedTest
    @ValueSource(ints = [429, 503])
    fun interruptedBlockingSleepIsCountedWithoutAnotherDispatch(status: Int) {
        respond = { response(status, extra = arrayOf("Retry-After" to "8")) }
        val options =
            RequestOptions.builder()
                .retryDeadline(Instant.now().plusSeconds(30))
                .onRetry { Thread.currentThread().interrupt() }
                .build()
        try {
            DefaultSleeper().use { sleeper ->
                assertThrows<InterruptedException> {
                    client.withOptions { it.sleeper(sleeper) }.models().list(options)
                }
            }
        } finally {
            Thread.interrupted()
        }
        val call = summary()
        assertThat(call.outcome).isEqualTo(Outcome.CANCELLED)
        assertThat(call.attemptsSent).isOne()
        assertThat(call.totalWait).isLessThan(Duration.ofSeconds(8))
        assertThat(requests).hasSize(1)
        assertThat(closes.get()).isOne()
    }

    @Suppress("DEPRECATION")
    @Test
    fun legacyRealtimeHttpCallsAlsoObserveRetriesAndHandoff() {
        respond = { if (it % 2 == 1) response(429) else response(200, "{}") }
        timer.complete(null)
        client.beta().realtime().sessions().create()
        client.beta().realtime().transcriptionSessions().withRawResponse().create().close()
        client.async().beta().realtime().transcriptionSessions().create().join()
        client.async().beta().realtime().sessions().withRawResponse().create().join().close()
        val results = List(4) { summary() }
        assertThat(results.map { it.outcome }).containsOnly(Outcome.SUCCESS)
        assertThat(results.map { it.attemptsSent }).containsOnly(2)
        assertThat(retries.map { it.callId })
            .containsExactlyInAnyOrderElementsOf(results.map { it.callId })
        assertThat(summaries).isEmpty()
    }

    @Test
    fun customRequestsFinishBeforeReadingTheBody() {
        val request = CustomRequests.Request.builder().method(HttpMethod.GET).path("models").build()
        respond = {
            if (it == 1) response(429, extra = arrayOf("retry-after-ms" to "10000"))
            else response(200)
        }
        val options = RequestOptions.builder().retryDeadline(Instant.now().plusSeconds(30)).build()
        CustomRequests.from(client).execute(request, options).use {
            val event = retries.single()
            assertThat(event.serverDelay()).contains(Duration.ofSeconds(10))
            assertThat(event.plannedDelay).isEqualTo(Duration.ofSeconds(10))
            assertThat(summary().attemptsSent).isEqualTo(2)
        }
        assertThat(summaries).isEmpty()
    }
}
