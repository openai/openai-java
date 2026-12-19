package com.openai.http.okhttp

import com.openai.core.RequestOptions
import com.openai.core.Timeout
import com.openai.core.http.Headers
import com.openai.core.http.HttpClient
import com.openai.core.http.HttpMethod
import com.openai.core.http.HttpRequest
import com.openai.core.http.HttpRequestBody
import com.openai.core.http.HttpResponse
import com.openai.core.http.ProxyAuthenticator
import com.openai.core.http.uploadCancellationRegistrar
import com.openai.errors.OpenAIIoException
import java.io.FilterInputStream
import java.io.IOException
import java.io.InputStream
import java.io.OutputStream
import java.net.Proxy
import java.time.Duration
import java.util.concurrent.CancellationException
import java.util.concurrent.CompletableFuture
import java.util.concurrent.ExecutorService
import java.util.concurrent.TimeUnit
import java.util.concurrent.locks.ReentrantLock
import javax.net.ssl.HostnameVerifier
import javax.net.ssl.SSLSocketFactory
import javax.net.ssl.X509TrustManager
import kotlin.concurrent.withLock
import kotlin.jvm.optionals.getOrNull
import okhttp3.Call
import okhttp3.Callback
import okhttp3.ConnectionPool
import okhttp3.Dispatcher
import okhttp3.HttpUrl
import okhttp3.HttpUrl.Companion.toHttpUrl
import okhttp3.Interceptor
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.Request
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import okio.BufferedSink
import okio.buffer
import okio.sink

// Older runtimes lack these registrars. Guard only the lookups, never the handlers themselves.
private val trackAttempt: RequestOptions.(CompletableFuture<*>) -> Unit =
    try {
        RequestOptions.attemptCancellationRegistrar
    } catch (_: NoSuchMethodError) {
        { _ -> }
    }

private val onUploadCancellation: HttpRequestBody?.((Throwable) -> Unit) -> AutoCloseable? =
    try {
        uploadCancellationRegistrar
    } catch (_: NoSuchMethodError) {
        { _ -> null }
    }

class OkHttpClient
private constructor(
    @JvmSynthetic internal val okHttpClient: okhttp3.OkHttpClient,
    private val ownsResources: Boolean,
) : HttpClient, com.openai.core.http.WebSocketClient {

    internal constructor(okHttpClient: okhttp3.OkHttpClient) : this(okHttpClient, true)

    private val webSockets =
        java.util.concurrent.ConcurrentHashMap.newKeySet<
            com.openai.core.http.WebSocketClient.Connection
        >()
    private val closed = java.util.concurrent.atomic.AtomicBoolean()
    private val pendingWebSockets =
        java.util.concurrent.ConcurrentHashMap.newKeySet<
            CompletableFuture<com.openai.core.http.WebSocketClient.Connection>
        >()

    override fun connectWebSocket(
        request: HttpRequest,
        options: RequestOptions,
        maxMessageBytes: Int,
        listener: com.openai.core.http.WebSocketClient.Listener,
    ): CompletableFuture<com.openai.core.http.WebSocketClient.Connection> {
        check(!closed.get()) { "Client is closed" }
        val finished = java.util.concurrent.atomic.AtomicBoolean()
        val current =
            java.util.concurrent.atomic.AtomicReference<
                com.openai.core.http.WebSocketClient.Connection
            >()
        val result =
            BoundedWebSocket.connect(
                okHttpClient,
                request.toRequest(okHttpClient, options.timeout, options.disableTelemetry == true),
                options,
                maxMessageBytes,
                object : com.openai.core.http.WebSocketClient.Listener {
                    override fun onMessage(text: String) = listener.onMessage(text)

                    override fun onClosed(code: Int) {
                        finished.set(true)
                        current.get()?.let { webSockets.remove(it) }
                        listener.onClosed(code)
                    }

                    override fun onFailure(error: Throwable) {
                        finished.set(true)
                        current.get()?.let { webSockets.remove(it) }
                        listener.onFailure(error)
                    }
                },
            )
        pendingWebSockets.add(result)
        if (closed.get()) result.cancel(true)
        result.whenComplete { connection, error ->
            pendingWebSockets.remove(result)
            if (error == null) {
                current.set(connection)
                webSockets.add(connection)
                if (closed.get() || finished.get()) {
                    webSockets.remove(connection)
                    connection.close()
                }
            }
        }
        return result
    }

    override fun execute(request: HttpRequest, requestOptions: RequestOptions): HttpResponse {
        var response: HttpResponse? = null
        try {
            return request.body.use {
                try {
                    val call = newCall(request, requestOptions)
                    call.execute().toHttpResponse(call).also { response = it }
                } catch (e: IOException) {
                    throw OpenAIIoException("Request failed", e)
                }
            }
        } catch (failure: Throwable) {
            response.use { throw failure }
        }
    }

    override fun executeAsync(
        request: HttpRequest,
        requestOptions: RequestOptions,
    ): CompletableFuture<HttpResponse> {
        val future = CompletableFuture<HttpResponse>()

        future.whenComplete { _, failure ->
            try {
                request.body?.close()
            } catch (closeFailure: Throwable) {
                // Java 8 drops exceptions thrown by whenComplete on a cancelled future.
                if (failure !is CancellationException) throw closeFailure
                if (failure !== closeFailure) failure.addSuppressed(closeFailure)
            }
        }
        try {
            val call = newCall(request, requestOptions)
            val awaitingResponse = java.util.concurrent.atomic.AtomicBoolean(true)
            val cancellationRegistration =
                request.body.onUploadCancellation { failure ->
                    // Even a losing completeExceptionally can run response readers inline.
                    // Once onResponse owns completion, interrupt the read directly.
                    if (awaitingResponse.getAndSet(false)) {
                        future.completeExceptionally(failure)
                    } else {
                        call.cancel()
                    }
                }
            future.whenComplete { _, failure ->
                if (failure != null) cancellationRegistration?.close()
                if (failure is CancellationException) call.cancel()
            }
            // Uploads use the caller's cancellation exception to report cleanup failures.
            if (cancellationRegistration == null) requestOptions.trackAttempt(future)
            call.enqueue(
                object : Callback {
                    override fun onResponse(call: Call, response: Response) {
                        val httpResponse = response.toHttpResponse(call, cancellationRegistration)
                        if (!awaitingResponse.getAndSet(false) || !future.complete(httpResponse)) {
                            httpResponse.close()
                        }
                    }

                    override fun onFailure(call: Call, e: IOException) {
                        future.completeExceptionally(OpenAIIoException("Request failed", e))
                    }
                }
            )
        } catch (failure: Throwable) {
            future.completeExceptionally(failure)
        }

        return future
    }

    override fun close() {
        closed.set(true)
        pendingWebSockets.forEach { it.cancel(true) }
        pendingWebSockets.clear()
        webSockets.forEach { it.close() }
        webSockets.clear()
        if (ownsResources) {
            okHttpClient.dispatcher.executorService.shutdown()
            okHttpClient.connectionPool.evictAll()
            okHttpClient.cache?.close()
        }
    }

    private fun newCall(request: HttpRequest, requestOptions: RequestOptions): Call {
        check(!closed.get()) { "Client is closed" }
        val clientBuilder = okHttpClient.newBuilder()
        val proxyCredentials = ProxyCredentials()

        // OkHttp can replay a 503 with Retry-After: 0 even with connection retries disabled.
        // Only the SDK knows the retry budget and x-should-retry. Hide the delay from OkHttp's
        // follow-up logic, not from caller network or application interceptors.
        clientBuilder.networkInterceptors().add(0) { chain ->
            val response = chain.proceed(chain.request())
            if (response.code != 503 || response.header("Retry-After") == null) {
                response
            } else {
                val original = RetryAfterResponse(response.request, response.headers)
                val tagged =
                    response.request
                        .newBuilder()
                        .tag(RetryAfterResponse::class.java, original)
                        .build()
                response.newBuilder().request(tagged).removeHeader("Retry-After").build()
            }
        }

        // Caller application interceptors may rebuild requests without preserving private tags.
        // Install the binding after them, before OkHttp handles cached responses and follow-ups.
        clientBuilder.addInterceptor { chain ->
            proxyCredentials.proxy = null
            val tagged =
                chain
                    .request()
                    .newBuilder()
                    .tag(ProxyCredentials::class.java, proxyCredentials)
                    .build()
            chain.proceed(tagged).restoreRetryAfter()
        }

        requestOptions.timeout?.let {
            clientBuilder
                .connectTimeout(it.connect())
                .readTimeout(it.read())
                .writeTimeout(it.write())
                .callTimeout(it.request())
        }

        val client = clientBuilder.build()
        return client.newCall(
            request
                .toRequest(client, disableTelemetry = requestOptions.disableTelemetry == true)
                .newBuilder()
                .tag(ProxyCredentials::class.java, proxyCredentials)
                .build()
        )
    }

    companion object {
        @get:JvmSynthetic
        internal val apiKeyRedirectInterceptor =
            okhttp3.Interceptor { chain ->
                val request = chain.request()
                val originalUrl = chain.call().request().url
                val url = request.url
                val sameOrigin =
                    originalUrl.scheme == url.scheme &&
                        originalUrl.host == url.host &&
                        originalUrl.port == url.port
                val proxy = chain.connection()?.route()?.proxy
                val credentials =
                    request.tag(ProxyCredentials::class.java)
                        ?: chain.call().request().tag(ProxyCredentials::class.java)
                if (credentials?.proxy == null && request.header("Proxy-Authorization") != null) {
                    // A cached redirect can skip the initial network exchange. Never assign its
                    // unbound credentials to a different origin's proxy; require fresh
                    // authentication.
                    credentials?.proxy = if (sameOrigin) proxy ?: Proxy.NO_PROXY else Proxy.NO_PROXY
                }
                val credentialProxy = credentials?.proxy
                val stripProxyCredentials =
                    url.isHttps ||
                        proxy?.type() != Proxy.Type.HTTP ||
                        (credentialProxy != null && credentialProxy != proxy)
                // Run after caller network interceptors. Follow-ups may retain credentials from
                // an earlier proxy challenge even when ProxySelector chooses a different route.
                chain.proceed(
                    request
                        .newBuilder()
                        .apply {
                            if (!sameOrigin) {
                                removeHeader("Authorization")
                                removeHeader("api-key")
                            }
                            if (stripProxyCredentials) removeHeader("Proxy-Authorization")
                        }
                        .build()
                )
            }

        // newBuilder shares the caller's dispatcher, pool, and cache. Never close those resources
        // or change dispatcher limits. Append credential protection after caller network
        // interceptors.
        @JvmSynthetic
        internal fun borrow(client: okhttp3.OkHttpClient, interceptors: List<Interceptor>) =
            OkHttpClient(
                client
                    .newBuilder()
                    .retryOnConnectionFailure(false)
                    .authenticator(preservingProxyCredentials(client.authenticator))
                    .proxyAuthenticator(guardedProxyAuthenticator(client.proxyAuthenticator))
                    .addNetworkInterceptor(apiKeyRedirectInterceptor)
                    .apply { interceptors.forEach(::addInterceptor) }
                    .build(),
                ownsResources = false,
            )

        @JvmStatic fun builder() = Builder()
    }

    class Builder internal constructor() {

        private var timeout: Timeout = Timeout.default()
        private var followRedirects: Boolean = true
        private var proxy: Proxy? = null
        private var proxyAuthenticator: ProxyAuthenticator? = null
        private var maxIdleConnections: Int? = null
        private var keepAliveDuration: Duration? = null
        private var dispatcherExecutorService: ExecutorService? = null
        private var sslSocketFactory: SSLSocketFactory? = null
        private var trustManager: X509TrustManager? = null
        private var hostnameVerifier: HostnameVerifier? = null
        private val interceptors: MutableList<Interceptor> = mutableListOf()

        /**
         * Adds an OkHttp application interceptor. Interceptors run in registration order for each
         * HTTP attempt, including SDK retries. Instances may be called concurrently.
         */
        fun addInterceptor(interceptor: Interceptor) = apply { interceptors.add(interceptor) }

        fun timeout(timeout: Timeout) = apply { this.timeout = timeout }

        fun timeout(timeout: Duration) = timeout(Timeout.builder().request(timeout).build())

        @JvmSynthetic
        internal fun followRedirects(followRedirects: Boolean) = apply {
            this.followRedirects = followRedirects
        }

        fun proxy(proxy: Proxy?) = apply { this.proxy = proxy }

        fun proxyAuthenticator(proxyAuthenticator: ProxyAuthenticator?) = apply {
            this.proxyAuthenticator = proxyAuthenticator
        }

        /**
         * Sets the maximum number of idle connections kept by the underlying [ConnectionPool].
         *
         * If this is set, then [keepAliveDuration] must also be set.
         *
         * If unset, then OkHttp's default is used.
         */
        fun maxIdleConnections(maxIdleConnections: Int?) = apply {
            this.maxIdleConnections = maxIdleConnections
        }

        /**
         * Sets the keep-alive duration for idle connections in the underlying [ConnectionPool].
         *
         * If this is set, then [maxIdleConnections] must also be set.
         *
         * If unset, then OkHttp's default is used.
         */
        fun keepAliveDuration(keepAliveDuration: Duration?) = apply {
            this.keepAliveDuration = keepAliveDuration
        }

        fun dispatcherExecutorService(dispatcherExecutorService: ExecutorService?) = apply {
            this.dispatcherExecutorService = dispatcherExecutorService
        }

        fun sslSocketFactory(sslSocketFactory: SSLSocketFactory?) = apply {
            this.sslSocketFactory = sslSocketFactory
        }

        fun trustManager(trustManager: X509TrustManager?) = apply {
            this.trustManager = trustManager
        }

        fun hostnameVerifier(hostnameVerifier: HostnameVerifier?) = apply {
            this.hostnameVerifier = hostnameVerifier
        }

        fun build(): OkHttpClient =
            OkHttpClient(
                okhttp3.OkHttpClient.Builder()
                    // `RetryingHttpClient` handles retries if the user enabled them.
                    .retryOnConnectionFailure(false)
                    .followRedirects(followRedirects)
                    .followSslRedirects(followRedirects)
                    .addNetworkInterceptor(apiKeyRedirectInterceptor)
                    .connectTimeout(timeout.connect())
                    .readTimeout(timeout.read())
                    .writeTimeout(timeout.write())
                    .callTimeout(timeout.request())
                    .proxy(proxy)
                    .apply {
                        this@Builder.interceptors.forEach(::addInterceptor)
                        proxyAuthenticator?.let { auth ->
                            proxyAuthenticator(
                                guardedProxyAuthenticator(
                                    okhttp3.Authenticator { route, response ->
                                        auth
                                            .authenticate(
                                                route!!.proxy,
                                                response.request.toHttpRequest(),
                                                response.toHttpResponse(),
                                            )
                                            .getOrNull()
                                            ?.toRequest(client = null)
                                    }
                                )
                            )
                        }

                        dispatcherExecutorService?.let { dispatcher(Dispatcher(it)) }

                        val maxIdleConnections = maxIdleConnections
                        val keepAliveDuration = keepAliveDuration
                        if (maxIdleConnections != null && keepAliveDuration != null) {
                            connectionPool(
                                ConnectionPool(
                                    maxIdleConnections,
                                    keepAliveDuration.toNanos(),
                                    TimeUnit.NANOSECONDS,
                                )
                            )
                        } else {
                            check((maxIdleConnections != null) == (keepAliveDuration != null)) {
                                "Both or none of `maxIdleConnections` and `keepAliveDuration` must be set, but only one was set"
                            }
                        }

                        val sslSocketFactory = sslSocketFactory
                        val trustManager = trustManager
                        if (sslSocketFactory != null && trustManager != null) {
                            sslSocketFactory(sslSocketFactory, trustManager)
                        } else {
                            check((sslSocketFactory != null) == (trustManager != null)) {
                                "Both or none of `sslSocketFactory` and `trustManager` must be set, but only one was set"
                            }
                        }

                        hostnameVerifier?.let(::hostnameVerifier)
                    }
                    .build()
                    .apply {
                        // We usually make all our requests to the same host so it makes sense to
                        // raise the per-host limit to the overall limit.
                        dispatcher.maxRequestsPerHost = dispatcher.maxRequests
                    }
            )
    }
}

// Install before OkHttp's follow-up handling so preemptive headers retain their first proxy
// binding.
// BridgeInterceptor restores the request it received, so a tag added by a network hook is too late.
private class ProxyCredentials(var proxy: Proxy? = null)

// BridgeInterceptor replaces the outer request. The network response retains the tagged one,
// even when an application interceptor calls proceed again or a caller clones the call.
private class RetryAfterResponse(val request: Request, val headers: okhttp3.Headers)

private fun Response.restoreRetryAfter(): Response {
    if (code != 503) return this
    val network = networkResponse ?: return this
    val original = network.request.tag(RetryAfterResponse::class.java) ?: return this
    val restored = network.newBuilder().request(original.request).headers(original.headers).build()
    // Keep the wire order and duplicate fields, but don't undo transparent gzip decoding.
    val visible =
        if (network.header("Content-Encoding") != null && header("Content-Encoding") == null) {
            original.headers
                .newBuilder()
                .removeAll("Content-Encoding")
                .removeAll("Content-Length")
                .build()
        } else {
            original.headers
        }
    return newBuilder().networkResponse(restored).headers(visible).build()
}

private fun preservingProxyCredentials(
    authenticator: okhttp3.Authenticator
): okhttp3.Authenticator =
    if (authenticator === okhttp3.Authenticator.NONE) authenticator
    else
        okhttp3.Authenticator { route, response ->
            // Native origin authenticators may return a new request without private tags.
            authenticator
                .authenticate(route, response)
                ?.newBuilder()
                ?.tag(
                    ProxyCredentials::class.java,
                    response.request.tag(ProxyCredentials::class.java),
                )
                ?.build()
        }

private fun guardedProxyAuthenticator(authenticator: okhttp3.Authenticator): okhttp3.Authenticator =
    // Preserve NONE's identity for WebSocket validation and clients with no proxy authentication.
    if (authenticator === okhttp3.Authenticator.NONE) authenticator
    else
        okhttp3.Authenticator { route, response ->
            // Proxy CONNECT challenges have no TLS handshake. A 407 inside an HTTPS tunnel comes
            // from the origin, including when the application request itself uses CONNECT.
            if (
                route?.proxy?.type() != Proxy.Type.HTTP ||
                    response.handshake != null ||
                    (response.request.url.isHttps && response.request.method != "CONNECT")
            )
                null
            else {
                val credentialProxy = response.request.tag(ProxyCredentials::class.java)?.proxy
                val challenge =
                    if (credentialProxy != null && credentialProxy != route.proxy) {
                        // Match the request sent on the wire so the new proxy can authenticate.
                        response
                            .newBuilder()
                            .request(
                                response.request
                                    .newBuilder()
                                    .removeHeader("Proxy-Authorization")
                                    .build()
                            )
                            .build()
                    } else response
                authenticator
                    .authenticate(route, challenge)
                    ?.newBuilder()
                    ?.tag(
                        ProxyCredentials::class.java,
                        (response.request.tag(ProxyCredentials::class.java) ?: ProxyCredentials())
                            .apply { proxy = route.proxy },
                    )
                    ?.build()
            }
        }

@JvmSynthetic
internal fun okhttp3.OkHttpClient.sdkTimeout(): Timeout =
    Timeout.builder()
        .connect(Duration.ofMillis(connectTimeoutMillis.toLong()))
        .read(Duration.ofMillis(readTimeoutMillis.toLong()))
        .write(Duration.ofMillis(writeTimeoutMillis.toLong()))
        .request(Duration.ofMillis(callTimeoutMillis.toLong()))
        .build()

private fun HttpRequest.toRequest(
    client: okhttp3.OkHttpClient?,
    timeout: Timeout? = null,
    disableTelemetry: Boolean = false,
): Request {
    var body: RequestBody? = body?.toRequestBody()
    if (body == null && requiresBody(method)) {
        body = "".toRequestBody()
    }

    val builder = Request.Builder().url(toUrl()).method(method.name, body)
    headers.names().forEach { name -> headers.values(name).forEach { builder.addHeader(name, it) } }

    if (client != null && !disableTelemetry) {
        val readTimeout = timeout?.read() ?: Duration.ofMillis(client.readTimeoutMillis.toLong())
        val requestTimeout =
            timeout?.request() ?: Duration.ofMillis(client.callTimeoutMillis.toLong())
        if (!headers.names().contains("X-Stainless-Read-Timeout") && !readTimeout.isZero) {
            builder.addHeader("X-Stainless-Read-Timeout", readTimeout.seconds.toString())
        }
        if (!headers.names().contains("X-Stainless-Timeout") && !requestTimeout.isZero) {
            builder.addHeader("X-Stainless-Timeout", requestTimeout.seconds.toString())
        }
    }

    return builder.build()
}

/** `OkHttpClient` always requires a request body for some methods. */
private fun requiresBody(method: HttpMethod): Boolean =
    when (method) {
        HttpMethod.POST,
        HttpMethod.PUT,
        HttpMethod.PATCH -> true
        else -> false
    }

private fun HttpRequest.toUrl(): String {
    val builder = baseUrl.toHttpUrl().newBuilder()
    pathSegments.forEach(builder::addPathSegment)
    queryParams.keys().forEach { key ->
        queryParams.values(key).forEach { builder.addQueryParameter(key, it) }
    }

    return builder.toString()
}

private fun HttpRequestBody.toRequestBody(): RequestBody {
    val mediaType = contentType()?.toMediaType()
    val length = contentLength()

    return object : RequestBody() {
        override fun contentType(): MediaType? = mediaType

        override fun contentLength(): Long = length

        override fun isOneShot(): Boolean = !repeatable()

        override fun writeTo(sink: BufferedSink) = writeTo(sink.outputStream())
    }
}

private fun Request.toHttpRequest(): HttpRequest {
    val builder = HttpRequest.builder().method(HttpMethod.valueOf(method)).baseUrl(url.toBaseUrl())
    url.pathSegments.forEach(builder::addPathSegment)
    url.queryParameterNames.forEach { name ->
        url.queryParameterValues(name).filterNotNull().forEach { builder.putQueryParam(name, it) }
    }
    headers.forEach { (name, value) -> builder.putHeader(name, value) }
    body?.let { builder.body(it.toHttpRequestBody()) }
    return builder.build()
}

private fun HttpUrl.toBaseUrl(): String = buildString {
    append(scheme).append("://").append(host)
    if (port != HttpUrl.defaultPort(scheme)) {
        append(":").append(port)
    }
}

private fun RequestBody.toHttpRequestBody(): HttpRequestBody {
    val mediaType = contentType()?.toString()
    val length = contentLength()
    val isOneShot = isOneShot()
    val source = this
    return object : HttpRequestBody {
        override fun contentType(): String? = mediaType

        override fun contentLength(): Long = length

        override fun repeatable(): Boolean = !isOneShot

        override fun writeTo(outputStream: OutputStream) {
            val sink = outputStream.sink().buffer()
            source.writeTo(sink)
            sink.flush()
        }

        override fun close() {}
    }
}

private fun Response.toHttpResponse(
    call: Call? = null,
    cancellationRegistration: AutoCloseable? = null,
): HttpResponse {
    val headers = headers.toHeaders()
    // Proxy CONNECT authentication responses can be bodyless; headers must remain accessible.
    val input by lazy {
        object : FilterInputStream(body!!.byteStream()) {
            private val lock = ReentrantLock()

            override fun read(): Int = lock.withLock { super.read() }

            override fun read(b: ByteArray, off: Int, len: Int): Int =
                lock.withLock { super.read(b, off, len) }

            override fun skip(n: Long): Long = lock.withLock { super.skip(n) }

            override fun available(): Int = lock.withLock { super.available() }

            override fun close() {
                if (!lock.tryLock()) {
                    // Cancel before waiting for the read lock to unblock a socket read. Otherwise
                    // preserve normal body draining and connection reuse, including after [DONE].
                    call?.cancel()
                    lock.lock()
                }
                try {
                    body!!.close()
                } finally {
                    lock.unlock()
                    cancellationRegistration?.close()
                }
            }
        }
    }

    return object : HttpResponse {
        override fun statusCode(): Int = code

        override fun headers(): Headers = headers

        override fun body(): InputStream = input

        override fun close() = input.close()
    }
}

private fun okhttp3.Headers.toHeaders(): Headers {
    val headersBuilder = Headers.builder()
    forEach { (name, value) -> headersBuilder.put(name, value) }
    return headersBuilder.build()
}
