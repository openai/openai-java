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
import com.openai.errors.OpenAIException
import com.openai.errors.RateLimitException
import com.openai.helpers.CustomRequests
import com.openai.models.chat.completions.ChatCompletionCreateParams
import com.openai.models.files.FileCreateParams
import com.openai.models.files.FilePurpose
import com.openai.models.models.ModelRetrieveParams
import com.openai.models.responses.ResponseCreateParams
import java.io.InputStream
import java.io.InterruptedIOException
import java.net.SocketTimeoutException
import java.time.Clock
import java.time.Duration
import java.time.Instant
import java.time.ZoneOffset
import java.util.concurrent.CompletableFuture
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
    fun recoveryReportsBothDecisionsAndOneMeasuredSummary(async: Boolean) {
        respond = {
            when (it) {
                1 -> response(429, extra = arrayOf("Retry-After" to "90"))
                2 -> response(503, extra = arrayOf("Retry-After-Ms" to "0", "Retry-After" to "3"))
                else -> response(200)
            }
        }
        timer.complete(null)
        if (async) client.async().models().list().get(5, TimeUnit.SECONDS)
        else client.models().list()
        val result = summary()
        assertThat(summaries).isEmpty()
        assertThat(retries.map { it.nextAttempt() }).containsExactly(2L, 3L)
        assertThat(retries.map { it.callId }).containsOnly(result.callId)
        assertThat(retries.map { it.requestId().get() }).containsExactly("req_429", "req_503")
        assertThat(retries.map { it.delaySource })
            .containsExactly(DelaySource.RETRY_AFTER, DelaySource.RETRY_AFTER_MS)
        assertThat(retries.first().serverDelay().get()).isEqualTo(Duration.ofSeconds(90))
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
        respond = { if (it == 1) response(429, extra = headers.toTypedArray()) else response(200) }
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
        respond = { if (it == 1) response(429, extra = headers.toTypedArray()) else response(200) }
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

    private fun delayedClient(
        started: CountDownLatch,
        pending: CompletableFuture<HttpResponse>,
        observed: Boolean,
    ): OpenAIClientAsync {
        val delayed =
            object : HttpClient by transport {
                override fun executeAsync(
                    request: HttpRequest,
                    requestOptions: RequestOptions,
                ): CompletableFuture<HttpResponse> {
                    started.countDown()
                    return pending
                }
            }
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

    @Test
    fun unobservedCancellationPrecedesCallerCleanup() {
        respond = { if (it == 1) response(429) else response(200) }
        val async = client.withOptions { it.onRetry(null).onCallFinished(null) }.async()
        cancelWhileCallerReleasesTimer(async.models().list())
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
        respond = { response(429) }
        assertThrows<RateLimitException> { client.withOptions { it.maxRetries(0) }.models().list() }
        assertThat(summary().stopReason).isEqualTo(StopReason.MAX_RETRIES)
        assertThat(retries).isEmpty()
        assertThrows<RateLimitException> { client.models().list() }
        assertThat(summary().attemptsSent).isEqualTo(3)
        assertThat(retries).hasSize(2)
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
        respond = { response(200, "data: invalid JSON\n\n") }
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
        assertThat(requests).hasSize(1)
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

    @Test
    fun lateResponseAfterAsyncCancellationIsClosed() {
        val started = CountDownLatch(1)
        val pending = CompletableFuture<HttpResponse>()
        val call = delayedClient(started, pending, observed = true).models().list()
        assertThat(started.await(5, TimeUnit.SECONDS)).isTrue()
        assertThat(call.cancel(true)).isTrue()
        assertThat(summary().outcome).isEqualTo(Outcome.CANCELLED)
        pending.complete(response(429))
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

    @Test
    fun interruptedBlockingSleepIsCountedWithoutAnotherDispatch() {
        respond = { response(503, extra = arrayOf("Retry-After" to "8")) }
        val options =
            RequestOptions.builder().onRetry { Thread.currentThread().interrupt() }.build()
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
        CustomRequests.from(client).execute(request).use {
            val event = retries.single()
            assertThat(event.serverDelay()).contains(Duration.ofSeconds(10))
            assertThat(event.plannedDelay).isEqualTo(Duration.ofSeconds(8))
            assertThat(summary().attemptsSent).isEqualTo(2)
        }
        assertThat(summaries).isEmpty()
    }
}
