package com.openai.client.okhttp

import com.github.tomakehurst.wiremock.client.WireMock.*
import com.github.tomakehurst.wiremock.junit5.WireMockRuntimeInfo
import com.github.tomakehurst.wiremock.junit5.WireMockTest
import com.openai.client.OpenAIClientAsyncImpl
import com.openai.core.ClientOptions
import com.openai.core.LogLevel
import com.openai.core.http.HttpMethod
import com.openai.core.http.HttpRequest
import com.openai.core.http.HttpRequestBody
import com.openai.core.http.RetryingHttpClient
import com.openai.core.http.multipartFormData
import com.openai.core.jsonMapper
import com.openai.errors.OpenAIIoException
import com.openai.models.files.FileCreateParams
import com.openai.models.files.FilePurpose
import com.openai.models.images.ImageEditParams
import com.openai.models.uploads.parts.PartCreateParams
import java.io.FilterInputStream
import java.io.IOException
import java.io.OutputStream
import java.util.concurrent.CompletableFuture
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger
import okhttp3.Call
import okhttp3.EventListener
import okhttp3.Interceptor
import okhttp3.MediaType
import okhttp3.Protocol
import okhttp3.Response
import okhttp3.ResponseBody
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import okhttp3.mockwebserver.SocketPolicy
import okio.Buffer
import okio.BufferedSource
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.catchThrowable
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DynamicTest.dynamicTest
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestFactory
import org.junit.jupiter.api.parallel.ResourceLock
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource

@WireMockTest
@ResourceLock("https://github.com/wiremock/wiremock/issues/169")
internal class OkHttpClientTest {

    private lateinit var baseUrl: String
    private lateinit var httpClient: OkHttpClient

    @BeforeEach
    fun beforeEach(wmRuntimeInfo: WireMockRuntimeInfo) {
        baseUrl = wmRuntimeInfo.httpBaseUrl
        httpClient = OkHttpClient.builder().build()
    }

    @TestFactory
    fun requestsAfterCloseReleaseBodies() =
        listOf(false, true).flatMap { borrowed ->
            listOf(false, true).map { async ->
                dynamicTest("borrowed=$borrowed async=$async") {
                    val closes = AtomicInteger()
                    val body =
                        object : HttpRequestBody {
                            override fun writeTo(outputStream: OutputStream) = Unit

                            override fun contentType() = "application/octet-stream"

                            override fun contentLength() = 0L

                            override fun repeatable() = false

                            override fun close() {
                                closes.incrementAndGet()
                            }
                        }
                    val native = okhttp3.OkHttpClient()
                    try {
                        val client =
                            if (borrowed) OkHttpClient.borrow(native, emptyList())
                            else OkHttpClient.builder().build()
                        client.close()
                        val request =
                            HttpRequest.builder()
                                .method(HttpMethod.POST)
                                .baseUrl("https://example.test")
                                .body(body)
                                .build()
                        val failure =
                            if (async) {
                                // Calling executeAsync itself must succeed and return a failed
                                // future.
                                val future = client.executeAsync(request)
                                assertThat(future.isCompletedExceptionally).isTrue()
                                catchThrowable { future.join() }.cause
                            } else catchThrowable { client.execute(request) }
                        assertThat(failure)
                            .isInstanceOf(IllegalStateException::class.java)
                            .hasMessage("Client is closed")
                        assertThat(closes.get()).isEqualTo(1)
                    } finally {
                        native.dispatcher.executorService.shutdown()
                        native.connectionPool.evictAll()
                    }
                }
            }
        }

    @TestFactory
    fun syncBodyCloseFailurePreservesOperationAndReleasesResponse() =
        listOf(false, true).map { transportFails ->
            dynamicTest("transportFails=$transportFails") {
                val transportFailure = IOException("test transport failure")
                val closeFailure = IllegalStateException("test body close failure")
                val responseBody = TrackingResponseBody()
                var closeCalls = 0
                val body =
                    object : HttpRequestBody {
                        override fun writeTo(outputStream: OutputStream) {}

                        override fun contentType() = "application/octet-stream"

                        override fun contentLength() = 0L

                        override fun repeatable() = false

                        override fun close() {
                            closeCalls++
                            throw closeFailure
                        }
                    }
                val interceptor = Interceptor { chain ->
                    if (transportFails) throw transportFailure
                    Response.Builder()
                        .request(chain.request())
                        .protocol(Protocol.HTTP_1_1)
                        .code(200)
                        .message("OK")
                        .body(responseBody)
                        .build()
                }
                OkHttpClient(okhttp3.OkHttpClient.Builder().addInterceptor(interceptor).build())
                    .use { client ->
                        val failure = catchThrowable {
                            client.execute(
                                HttpRequest.builder()
                                    .method(HttpMethod.POST)
                                    .baseUrl("https://example.test")
                                    .body(body)
                                    .build()
                            )
                        }
                        if (transportFails) {
                            assertThat(failure).isInstanceOf(OpenAIIoException::class.java)
                            assertThat(failure.cause).isSameAs(transportFailure)
                            assertThat(failure.suppressed).containsExactly(closeFailure)
                        } else {
                            assertThat(failure).isSameAs(closeFailure)
                            assertThat(responseBody.closed.count).isZero()
                        }
                        assertThat(closeCalls).isEqualTo(1)
                    }
            }
        }

    @Test
    fun executeAsync_whenFutureCancelled_cancelsUnderlyingCall() {
        stubFor(post(urlPathEqualTo("/something")).willReturn(ok()))
        val responseFuture =
            httpClient.executeAsync(
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(baseUrl)
                    .addPathSegment("something")
                    .build()
            )
        val call = httpClient.okHttpClient.dispatcher.runningCalls().single()

        responseFuture.cancel(false)

        // Should have cancelled the underlying call
        assertThat(call.isCanceled()).isTrue()
    }

    @ParameterizedTest
    @CsvSource(
        "transport,false,false",
        "file,false,false",
        "file,true,false",
        "part,false,false",
        "part,true,false",
        "file,false,true",
    )
    fun cancellingMultipartUploadAbortsCallWaitingForResponse(
        upload: String,
        raw: Boolean,
        closeFails: Boolean,
    ) {
        val callFailed = CountDownLatch(1)
        val closes = AtomicInteger()
        val stream =
            object : FilterInputStream(byteArrayOf(1, 2, 3).inputStream()) {
                override fun close() {
                    closes.incrementAndGet()
                    super.close()
                    if (closeFails) throw IOException("test close failure")
                }
            }
        val listener =
            object : EventListener() {
                override fun callFailed(call: Call, ioe: IOException) {
                    callFailed.countDown()
                }
            }
        MockWebServer().use { server ->
            server.enqueue(MockResponse().setSocketPolicy(SocketPolicy.NO_RESPONSE))
            server.start()
            val transport =
                OkHttpClient(
                    okhttp3.OkHttpClient.Builder()
                        .eventListener(listener)
                        .callTimeout(30, TimeUnit.SECONDS)
                        .readTimeout(30, TimeUnit.SECONDS)
                        .build()
                )

            fun checkCancellation(result: CompletableFuture<*>) {
                try {
                    assertThat(server.takeRequest(5, TimeUnit.SECONDS)).isNotNull()
                    val call = transport.okHttpClient.dispatcher.runningCalls().single()
                    assertThat(result.isDone).isFalse()

                    assertThat(result.cancel(true)).isTrue()

                    assertThat(call.isCanceled()).isTrue()
                    assertThat(callFailed.await(5, TimeUnit.SECONDS)).isTrue()
                    assertThat(closes.get()).isEqualTo(1)
                    if (closeFails) {
                        val failure = result.handle { _, error -> error }.join()
                        assertThat(failure.suppressed.single()).hasMessage("test close failure")
                    }
                } finally {
                    transport.okHttpClient.dispatcher.cancelAll()
                }
            }

            val baseUrl = server.url("/").toString()
            if (upload == "transport") {
                val params = ImageEditParams.builder().prompt("test").image(stream).build()
                val request =
                    HttpRequest.builder()
                        .method(HttpMethod.POST)
                        .baseUrl(baseUrl)
                        .body(multipartFormData(jsonMapper(), params._body()))
                        .build()
                RetryingHttpClient.builder().httpClient(transport).maxRetries(0).build().use {
                    checkCancellation(it.executeAsync(request))
                }
                return@use
            }

            val client =
                OpenAIClientAsyncImpl(
                    ClientOptions.builder()
                        .apiKey("fake-key")
                        .logLevel(if (raw) LogLevel.DEBUG else LogLevel.OFF)
                        .baseUrl(baseUrl)
                        .httpClient(transport)
                        .build()
                )
            try {
                val result =
                    when (upload) {
                        "file" -> {
                            val files = client.files()
                            val params =
                                FileCreateParams.builder()
                                    .file(stream)
                                    .purpose(FilePurpose.USER_DATA)
                                    .build()
                            if (raw) files.withRawResponse().create(params)
                            else files.create(params)
                        }
                        "part" -> {
                            val parts = client.uploads().parts()
                            val params =
                                PartCreateParams.builder()
                                    .uploadId("upload_test")
                                    .data(stream)
                                    .build()
                            if (raw) parts.withRawResponse().create(params)
                            else parts.create(params)
                        }
                        else -> error("Unknown upload: $upload")
                    }
                checkCancellation(result)
            } finally {
                client.close()
            }
        }
    }

    @ParameterizedTest
    @CsvSource("false,200", "true,400")
    fun cancellingMultipartUploadAbortsCallDuringResponseParsing(raw: Boolean, status: Int) {
        val reading = CompletableFuture<Call>()
        val releaseRead = CountDownLatch(1)
        val listener =
            object : EventListener() {
                override fun responseBodyStart(call: Call) {
                    reading.complete(call)
                    check(releaseRead.await(5, TimeUnit.SECONDS))
                }
            }
        MockWebServer().use { server ->
            val transport =
                OkHttpClient(okhttp3.OkHttpClient.Builder().eventListener(listener).build())
            val client =
                OpenAIClientAsyncImpl(
                    ClientOptions.builder()
                        .apiKey("fake-key")
                        .logLevel(LogLevel.OFF)
                        .baseUrl(server.url("/").toString())
                        .httpClient(transport)
                        .build()
                )
            try {
                val files = client.files()
                val params =
                    FileCreateParams.builder()
                        .file(byteArrayOf(1).inputStream())
                        .purpose(FilePurpose.USER_DATA)
                        .build()
                val result =
                    if (raw) files.withRawResponse().create(params) else files.create(params)
                // Wait until the public future exists before allowing response parsing to start.
                server.enqueue(
                    MockResponse()
                        .setResponseCode(status)
                        .setHeader("Content-Type", "application/json")
                        .setBody(
                            if (raw) """{"error":{"message":"test"}}"""
                            else """{"id":"file_test"}"""
                        )
                )
                val call = reading.get(5, TimeUnit.SECONDS)
                assertThat(result.cancel(true)).isTrue()
                assertThat(call.isCanceled()).isTrue()
            } finally {
                releaseRead.countDown()
                client.close()
            }
        }
    }

    @Test
    fun executeAsync_whenResponseLosesCancellationRace_closesDroppedResponse() {
        val handoffStarted = CountDownLatch(1)
        val releaseHandoff = CountDownLatch(1)
        val responseBody = TrackingResponseBody()
        val interceptor = Interceptor { chain ->
            Response.Builder()
                .request(chain.request())
                .protocol(Protocol.HTTP_1_1)
                .code(200)
                .message("OK")
                .body(responseBody)
                .build()
        }
        val handoffListener =
            object : EventListener() {
                override fun callEnd(call: Call) {
                    handoffStarted.countDown()
                    check(releaseHandoff.await(5, TimeUnit.SECONDS))
                }
            }
        val client =
            OkHttpClient(
                okhttp3.OkHttpClient.Builder()
                    .addInterceptor(interceptor)
                    .eventListener(handoffListener)
                    .build()
            )

        client.use {
            val responseFuture =
                client.executeAsync(
                    HttpRequest.builder()
                        .method(HttpMethod.POST)
                        .baseUrl("https://example.test")
                        .build()
                )
            assertThat(handoffStarted.await(5, TimeUnit.SECONDS)).isTrue()
            assertThat(responseFuture.cancel(true)).isTrue()

            releaseHandoff.countDown()

            assertThat(responseBody.closed.await(5, TimeUnit.SECONDS)).isTrue()
            assertThat(responseFuture.isCancelled).isTrue()
        }
    }
}

private class TrackingResponseBody : ResponseBody() {
    val closed = CountDownLatch(1)
    private val source = Buffer()

    override fun contentType(): MediaType? = null

    override fun contentLength(): Long = 0

    override fun source(): BufferedSource = source

    override fun close() {
        super.close()
        closed.countDown()
    }
}
