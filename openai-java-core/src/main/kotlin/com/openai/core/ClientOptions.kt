package com.openai.core

import com.fasterxml.jackson.databind.json.JsonMapper
import com.openai.auth.WorkloadIdentity
import com.openai.auth.WorkloadIdentityAuth
import com.openai.azure.AzureOpenAIServiceVersion
import com.openai.azure.AzureUrlCategory
import com.openai.azure.AzureUrlPathMode
import com.openai.azure.credential.AzureApiKeyCredential
import com.openai.core.http.AsyncStreamResponse
import com.openai.core.http.AuthenticatingHttpClient
import com.openai.core.http.Headers
import com.openai.core.http.HttpClient
import com.openai.core.http.HttpRequestAuthenticator
import com.openai.core.http.LoggingHttpClient
import com.openai.core.http.PhantomReachableClosingHttpClient
import com.openai.core.http.PhantomReachableClosingHttpRequestAuthenticator
import com.openai.core.http.QueryParams
import com.openai.core.http.RetryingHttpClient
import com.openai.core.http.TimedAuthentication
import com.openai.core.http.WorkloadIdentityHttpClient
import com.openai.credential.BearerTokenCredential
import com.openai.credential.Credential
import com.openai.credential.WorkloadIdentityCredential
import java.time.Clock
import java.time.Duration
import java.util.Locale
import java.util.Optional
import java.util.concurrent.Executor
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors
import java.util.concurrent.ThreadFactory
import java.util.concurrent.atomic.AtomicLong
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/** A class representing the SDK client configuration. */
class ClientOptions
private constructor(
    private val originalHttpClient: HttpClient,
    /**
     * The HTTP client to use in the SDK.
     *
     * Use the one published in `openai-java-client-okhttp` or implement your own.
     *
     * This class takes ownership of the client and closes it when closed.
     */
    @get:JvmName("httpClient") val httpClient: HttpClient,
    private val httpRequestAuthenticator: HttpRequestAuthenticator?,
    /**
     * Whether to throw an exception if any of the Jackson versions detected at runtime are
     * incompatible with the SDK's minimum supported Jackson version (2.13.4).
     *
     * Defaults to true. Use extreme caution when disabling this option. There is no guarantee that
     * the SDK will work correctly when using an incompatible Jackson version.
     */
    @get:JvmName("checkJacksonVersionCompatibility") val checkJacksonVersionCompatibility: Boolean,
    /**
     * The Jackson JSON mapper to use for serializing and deserializing JSON.
     *
     * Defaults to [com.openai.core.jsonMapper]. The default is usually sufficient and rarely needs
     * to be overridden.
     */
    @get:JvmName("jsonMapper") val jsonMapper: JsonMapper,
    /**
     * The executor to use for running [AsyncStreamResponse.Handler] callbacks.
     *
     * Defaults to a dedicated cached thread pool.
     *
     * This class takes ownership of the executor and shuts it down, if possible, when closed.
     */
    @get:JvmName("streamHandlerExecutor") val streamHandlerExecutor: Executor,
    /**
     * The interface to use for delaying execution, like during retries.
     *
     * This is primarily useful for using fake delays in tests.
     *
     * Defaults to real execution delays.
     *
     * This class takes ownership of the sleeper and closes it when closed.
     */
    @get:JvmName("sleeper") val sleeper: Sleeper,
    /**
     * The clock to use for operations that require timing, like retries.
     *
     * This is primarily useful for using a fake clock in tests.
     *
     * Defaults to [Clock.systemUTC].
     */
    @get:JvmName("clock") val clock: Clock,
    private val baseUrl: String?,
    private val dataResidencySelected: Boolean,
    /** Headers to send with the request. */
    @get:JvmName("headers") val headers: Headers,
    private val removedSecurityHeaders: Set<String>,
    private val customHeaders: Headers,
    private val defaultUserAgent: String?,
    /** Whether SDK-generated telemetry headers are disabled. */
    @get:JvmName("disableTelemetry") val disableTelemetry: Boolean,
    /** Query params to send with the request. */
    @get:JvmName("queryParams") val queryParams: QueryParams,
    /**
     * Whether to call `validate` on every response before returning it.
     *
     * Setting this to `true` is _not_ forwards compatible with new types from the API for existing
     * fields.
     *
     * Defaults to false, which means the shape of the response will not be validated upfront.
     * Instead, validation will only occur for the parts of the response that are accessed.
     */
    @get:JvmName("responseValidation") val responseValidation: Boolean,
    /**
     * Sets the maximum time allowed for various parts of an HTTP call's lifecycle, excluding
     * retries.
     *
     * Defaults to [Timeout.default].
     */
    @get:JvmName("timeout") val timeout: Timeout,
    /**
     * The maximum number of times to retry failed requests, with a short exponential backoff
     * between requests.
     *
     * Only the following error types are retried:
     * - Connection errors (for example, due to a network connectivity problem)
     * - 408 Request Timeout
     * - 409 Conflict
     * - 429 Rate Limit
     * - 5xx Internal
     *
     * The API may also explicitly instruct the SDK to retry or not retry a request.
     *
     * Defaults to 2.
     */
    @get:JvmName("maxRetries") val maxRetries: Int,
    @get:JvmSynthetic internal val onRetry: Consumer<in RetryEvent>?,
    @get:JvmSynthetic internal val onCallFinished: Consumer<in CallFinishedEvent>?,
    /**
     * The level at which to log request and response information.
     *
     * [fromEnv] will set the level from environment variables. See [LogLevel.fromEnv].
     *
     * Defaults to [LogLevel.fromEnv].
     */
    @get:JvmName("logLevel") val logLevel: LogLevel,
    private val apiKey: String?,
    private val adminApiKey: String?,
    @get:JvmName("credential") val credential: Credential,
    @get:JvmName("azureServiceVersion") val azureServiceVersion: AzureOpenAIServiceVersion?,
    @get:JvmName("azureUrlPathMode") val azureUrlPathMode: AzureUrlPathMode,
    private val organization: String?,
    private val project: String?,
    private val webhookSecret: String?,
    private val webSocketLifecycle: WebSocketLifecycle,
) {

    init {
        if (checkJacksonVersionCompatibility) {
            checkJacksonVersionCompatibility()
        }
    }

    // Derived client options share the transport owner, including openings and recovering sessions.
    private class WebSocketLifecycle {
        val pending =
            java.util.concurrent.ConcurrentHashMap.newKeySet<
                java.util.concurrent.CompletableFuture<*>
            >()
        val closed = java.util.concurrent.atomic.AtomicBoolean()
    }

    /**
     * The base URL to use for every request.
     *
     * Defaults to the production environment: `https://api.openai.com/v1`.
     */
    fun baseUrl(): String = baseUrl ?: PRODUCTION_URL

    fun apiKey(): Optional<String> = Optional.ofNullable(apiKey)

    fun adminApiKey(): Optional<String> = Optional.ofNullable(adminApiKey)

    fun organization(): Optional<String> = Optional.ofNullable(organization)

    fun project(): Optional<String> = Optional.ofNullable(project)

    fun webhookSecret(): Optional<String> = Optional.ofNullable(webhookSecret)

    @JvmSynthetic
    internal fun requireWebSocketTransport(): com.openai.core.http.WebSocketClient =
        originalHttpClient as? com.openai.core.http.WebSocketClient
            ?: throw UnsupportedOperationException(
                "The configured HTTP client does not support WebSockets"
            )

    @JvmSynthetic internal fun isWebSocketClosed(): Boolean = webSocketLifecycle.closed.get()

    @JvmSynthetic
    internal fun trackWebSocketLifetime(lifetime: java.util.concurrent.CompletableFuture<*>) {
        webSocketLifecycle.pending.add(lifetime)
        lifetime.whenComplete { _, _ -> webSocketLifecycle.pending.remove(lifetime) }
        if (webSocketLifecycle.closed.get()) lifetime.cancel(true)
    }

    @JvmSynthetic
    internal fun connectWebSocket(
        request: com.openai.core.http.HttpRequest,
        options: RequestOptions,
        maxMessageBytes: Int,
        listener: com.openai.core.http.WebSocketClient.Listener,
    ): java.util.concurrent.CompletableFuture<com.openai.core.http.WebSocketClient.Connection> {
        val transport = requireWebSocketTransport()
        check(!webSocketLifecycle.closed.get()) { "Client is closed" }
        val result =
            java.util.concurrent.CompletableFuture<
                com.openai.core.http.WebSocketClient.Connection
            >()
        trackWebSocketLifetime(result)
        if (result.isCancelled) return result
        val effectiveOptions = options.applyDefaults(RequestOptions.from(this))
        val timed = TimedAuthentication.start(httpRequestAuthenticator, effectiveOptions)
        val workloadAuth =
            if (
                httpRequestAuthenticator == null &&
                    credential is WorkloadIdentityCredential &&
                    !isSecurityHeaderRemoved("Authorization") &&
                    request.headers.values("Authorization").isEmpty()
            ) {
                credential.getAuth()
            } else null
        val authenticated =
            try {
                when {
                    timed != null -> timed.authenticateAsync(request)
                    httpRequestAuthenticator != null ->
                        httpRequestAuthenticator.authenticateAsync(request)
                    workloadAuth != null ->
                        workloadAuth.getTokenAsync().thenApply {
                            request
                                .toBuilder()
                                .replaceHeaders("Authorization", "Bearer $it")
                                .build()
                        }
                    else -> java.util.concurrent.CompletableFuture.completedFuture(request)
                }
            } catch (error: Exception) {
                result.completeExceptionally(error)
                return result
            }
        val opening =
            java.util.concurrent.atomic.AtomicReference<
                java.util.concurrent.CompletableFuture<
                    com.openai.core.http.WebSocketClient.Connection
                >
            >()
        result.whenComplete { _, _ ->
            if (result.isCancelled) {
                authenticated.cancel(true)
                opening.get()?.cancel(true)
            }
        }
        authenticated.whenComplete { prepared, failure ->
            if (failure != null) result.completeExceptionally(failure)
            else if (!result.isDone) {
                try {
                    val pending =
                        transport.connectWebSocket(
                            prepared,
                            timed?.remainingOptions() ?: effectiveOptions,
                            maxMessageBytes,
                            listener,
                        )
                    opening.set(pending)
                    if (result.isCancelled) pending.cancel(true)
                    pending.whenComplete { connection, error ->
                        if (error != null) {
                            if (
                                workloadAuth != null &&
                                    error is com.openai.core.http.WebSocketHandshakeException &&
                                    error.statusCode == 401
                            ) {
                                workloadAuth.invalidateToken(
                                    prepared.headers.values("Authorization").singleOrNull()
                                )
                            }
                            result.completeExceptionally(error)
                        } else if (!result.complete(connection)) connection.close()
                    }
                } catch (error: Exception) {
                    result.completeExceptionally(error)
                }
            }
        }
        return result
    }

    fun toBuilder() = Builder().from(this)

    companion object {

        const val PRODUCTION_URL = "https://api.openai.com/v1"

        /**
         * Returns a mutable builder for constructing an instance of [ClientOptions].
         *
         * The following fields are required:
         * ```java
         * .httpClient()
         *
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns options configured using system properties and environment variables.
         *
         * @see Builder.fromEnv
         */
        @JvmStatic fun fromEnv(): ClientOptions = builder().fromEnv().build()
    }

    /** A builder for [ClientOptions]. */
    class Builder internal constructor() {

        private var httpClient: HttpClient? = null
        private var webSocketLifecycle = WebSocketLifecycle()
        private var httpRequestAuthenticator: HttpRequestAuthenticator? = null
        private var checkJacksonVersionCompatibility: Boolean = true
        private var jsonMapper: JsonMapper = jsonMapper()
        private var streamHandlerExecutor: Executor? = null
        private var sleeper: Sleeper? = null
        private var clock: Clock = Clock.systemUTC()
        private var baseUrl: String? = null
        // Retain only whether the resolved URL came from residency, not a competing URL value.
        private var dataResidencySelected: Boolean = false
        private var explicitBaseUrl: Boolean = false
        private var explicitDataResidency: Boolean = false
        private var inheritedAzureEndpoint: Boolean = false
        private var headers: Headers.Builder = Headers.builder()
        private var defaultUserAgent: String? = null
        private var disableTelemetry: Boolean? = null
        private var removedSecurityHeaders: MutableSet<String> = mutableSetOf()
        private var queryParams: QueryParams.Builder = QueryParams.builder()
        private var responseValidation: Boolean = false
        private var timeout: Timeout = Timeout.default()
        private var maxRetries: Int = 2
        private var onRetry: Consumer<in RetryEvent>? = null
        private var onCallFinished: Consumer<in CallFinishedEvent>? = null
        private var logLevel: LogLevel = LogLevel.fromEnv()
        private var apiKey: String? = null
        private var credential: Credential? = null
        private var azureServiceVersion: AzureOpenAIServiceVersion? = null
        private var azureUrlPathMode: AzureUrlPathMode = AzureUrlPathMode.AUTO
        private var adminApiKey: String? = null
        private var organization: String? = null
        private var project: String? = null
        private var webhookSecret: String? = null
        private var workloadIdentity: WorkloadIdentity? = null

        @JvmSynthetic
        internal fun from(clientOptions: ClientOptions) = apply {
            httpClient = clientOptions.originalHttpClient
            webSocketLifecycle = clientOptions.webSocketLifecycle
            httpRequestAuthenticator = clientOptions.httpRequestAuthenticator
            checkJacksonVersionCompatibility = clientOptions.checkJacksonVersionCompatibility
            jsonMapper = clientOptions.jsonMapper
            streamHandlerExecutor = clientOptions.streamHandlerExecutor
            sleeper = clientOptions.sleeper
            clock = clientOptions.clock
            baseUrl = clientOptions.baseUrl
            dataResidencySelected = clientOptions.dataResidencySelected
            inheritedAzureEndpoint =
                clientOptions.baseUrl?.let {
                    AzureUrlCategory.categorizeBaseUrl(it, AzureUrlPathMode.AUTO).isAzure()
                } ?: false
            headers = clientOptions.customHeaders.toBuilder()
            defaultUserAgent = clientOptions.defaultUserAgent
            disableTelemetry = clientOptions.disableTelemetry
            removedSecurityHeaders = clientOptions.removedSecurityHeaders.toMutableSet()
            queryParams = clientOptions.queryParams.toBuilder()
            responseValidation = clientOptions.responseValidation
            timeout = clientOptions.timeout
            maxRetries = clientOptions.maxRetries
            onRetry = clientOptions.onRetry
            onCallFinished = clientOptions.onCallFinished
            logLevel = clientOptions.logLevel
            apiKey = clientOptions.apiKey
            adminApiKey = clientOptions.adminApiKey
            credential =
                clientOptions.credential.takeUnless {
                    it === AdminApiKeyOnlyCredential || it === HttpRequestAuthenticatorCredential
                }
            azureServiceVersion = clientOptions.azureServiceVersion
            azureUrlPathMode = clientOptions.azureUrlPathMode
            organization = clientOptions.organization
            project = clientOptions.project
            webhookSecret = clientOptions.webhookSecret
        }

        /**
         * The HTTP client to use in the SDK.
         *
         * Use the one published in `openai-java-client-okhttp` or implement your own.
         *
         * This class takes ownership of the client and closes it when closed.
         */
        fun httpClient(httpClient: HttpClient) = apply {
            this.httpClient = PhantomReachableClosingHttpClient.wrap(httpClient)
            webSocketLifecycle = WebSocketLifecycle()
        }

        /**
         * Configures authentication that must inspect the complete HTTP request.
         *
         * This is reserved for OpenAI-owned provider integrations. The authenticator runs once per
         * request attempt after request construction and immediately before transport logging.
         */
        @JvmSynthetic
        fun httpRequestAuthenticator(httpRequestAuthenticator: HttpRequestAuthenticator?) = apply {
            this.httpRequestAuthenticator =
                if (httpRequestAuthenticator == null) null
                else PhantomReachableClosingHttpRequestAuthenticator.wrap(httpRequestAuthenticator)
        }

        /**
         * Whether to throw an exception if any of the Jackson versions detected at runtime are
         * incompatible with the SDK's minimum supported Jackson version (2.13.4).
         *
         * Defaults to true. Use extreme caution when disabling this option. There is no guarantee
         * that the SDK will work correctly when using an incompatible Jackson version.
         */
        fun checkJacksonVersionCompatibility(checkJacksonVersionCompatibility: Boolean) = apply {
            this.checkJacksonVersionCompatibility = checkJacksonVersionCompatibility
        }

        /**
         * The Jackson JSON mapper to use for serializing and deserializing JSON.
         *
         * Defaults to [com.openai.core.jsonMapper]. The default is usually sufficient and rarely
         * needs to be overridden.
         */
        fun jsonMapper(jsonMapper: JsonMapper) = apply { this.jsonMapper = jsonMapper }

        /**
         * The executor to use for running [AsyncStreamResponse.Handler] callbacks.
         *
         * Defaults to a dedicated cached thread pool.
         *
         * This class takes ownership of the executor and shuts it down, if possible, when closed.
         */
        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor =
                if (streamHandlerExecutor is ExecutorService)
                    PhantomReachableExecutorService(streamHandlerExecutor)
                else streamHandlerExecutor
        }

        /**
         * The interface to use for delaying execution, like during retries.
         *
         * This is primarily useful for using fake delays in tests.
         *
         * Defaults to real execution delays.
         *
         * This class takes ownership of the sleeper and closes it when closed.
         */
        fun sleeper(sleeper: Sleeper) = apply { this.sleeper = PhantomReachableSleeper(sleeper) }

        /**
         * The clock to use for operations that require timing, like retries.
         *
         * This is primarily useful for using a fake clock in tests.
         *
         * Defaults to [Clock.systemUTC].
         */
        fun clock(clock: Clock) = apply { this.clock = clock }

        /**
         * The base URL to use for every request.
         *
         * Defaults to the production environment: `https://api.openai.com/v1`.
         */
        fun baseUrl(baseUrl: String?) = apply {
            require(!explicitDataResidency) { "baseUrl and dataResidency are mutually exclusive" }
            this.baseUrl = baseUrl
            dataResidencySelected = false
            explicitBaseUrl = true
        }

        /** Alias for calling [Builder.baseUrl] with `baseUrl.orElse(null)`. */
        fun baseUrl(baseUrl: Optional<String>) = baseUrl(baseUrl.getOrNull())

        /**
         * Selects an OpenAI API endpoint by region.
         *
         * Cannot be combined with [baseUrl] on the same builder or with third-party provider
         * configuration. An inherited or environment-derived URL may be replaced. A null value
         * leaves the endpoint unchanged.
         *
         * Regional storage and processing depend on project configuration and support for the
         * selected region, model, and API feature. See the
         * [data residency guide](https://developers.openai.com/api/docs/guides/your-data#data-residency).
         */
        fun dataResidency(dataResidency: DataResidency?) = apply {
            if (dataResidency != null) {
                require(!explicitBaseUrl) { "baseUrl and dataResidency are mutually exclusive" }
                baseUrl = dataResidency.baseUrl
                dataResidencySelected = true
                explicitDataResidency = true
            }
        }

        /** Alias for calling [dataResidency] with `dataResidency.orElse(null)`. */
        fun dataResidency(dataResidency: Optional<DataResidency>) =
            dataResidency(dataResidency.getOrNull())

        /**
         * Disables SDK-generated `X-Stainless-*` and `User-Agent` headers. Explicit caller headers
         * are preserved. This overrides the `openai.disableTelemetry` system property, which is
         * read when building a new client and defaults to `false`. Clones retain the resolved
         * value.
         */
        fun disableTelemetry(disableTelemetry: Boolean) = apply {
            this.disableTelemetry = disableTelemetry
        }

        @JvmSynthetic
        internal fun defaultUserAgent(userAgent: String) = apply { defaultUserAgent = userAgent }

        /**
         * Whether to call `validate` on every response before returning it.
         *
         * Setting this to `true` is _not_ forwards compatible with new types from the API for
         * existing fields.
         *
         * Defaults to false, which means the shape of the response will not be validated upfront.
         * Instead, validation will only occur for the parts of the response that are accessed.
         */
        fun responseValidation(responseValidation: Boolean) = apply {
            this.responseValidation = responseValidation
        }

        /**
         * Sets the maximum time allowed for various parts of an HTTP call's lifecycle, excluding
         * retries.
         *
         * Defaults to [Timeout.default].
         */
        fun timeout(timeout: Timeout) = apply { this.timeout = timeout }

        /**
         * Sets the maximum time allowed for a complete HTTP call, not including retries.
         *
         * See [Timeout.request] for more details.
         *
         * For fine-grained control, pass a [Timeout] object.
         */
        fun timeout(timeout: Duration) = timeout(Timeout.builder().request(timeout).build())

        /**
         * The maximum number of times to retry failed requests, with a short exponential backoff
         * between requests.
         *
         * Only the following error types are retried:
         * - Connection errors (for example, due to a network connectivity problem)
         * - 408 Request Timeout
         * - 409 Conflict
         * - 429 Rate Limit
         * - 5xx Internal
         *
         * The API may also explicitly instruct the SDK to retry or not retry a request.
         *
         * Defaults to 2.
         */
        fun maxRetries(maxRetries: Int) = apply { this.maxRetries = maxRetries }

        /** Called before each SDK retry wait. Pass null to disable. */
        fun onRetry(callback: Consumer<in RetryEvent>?) = apply { this.onRetry = callback }

        /**
         * Called once after parsing, failure, cancellation or response handoff. Pass null to
         * disable.
         */
        fun onCallFinished(callback: Consumer<in CallFinishedEvent>?) = apply {
            this.onCallFinished = callback
        }

        /**
         * The level at which to log request and response information.
         *
         * [fromEnv] will set the level from environment variables. See [LogLevel.fromEnv].
         *
         * Defaults to [LogLevel.fromEnv].
         */
        fun logLevel(logLevel: LogLevel) = apply { this.logLevel = logLevel }

        fun apiKey(apiKey: String?) = apply {
            this.apiKey = apiKey
            this.credential = apiKey?.let { BearerTokenCredential.create(it) }
        }

        /** Alias for calling [Builder.apiKey] with `apiKey.orElse(null)`. */
        fun apiKey(apiKey: Optional<String>) = apiKey(apiKey.getOrNull())

        fun adminApiKey(adminApiKey: String?) = apply { this.adminApiKey = adminApiKey }

        /** Alias for calling [Builder.adminApiKey] with `adminApiKey.orElse(null)`. */
        fun adminApiKey(adminApiKey: Optional<String>) = adminApiKey(adminApiKey.getOrNull())

        fun credential(credential: Credential) = apply {
            this.apiKey = null
            this.credential = credential
        }

        fun azureServiceVersion(azureServiceVersion: AzureOpenAIServiceVersion) = apply {
            this.azureServiceVersion = azureServiceVersion
        }

        fun azureUrlPathMode(azureUrlPathMode: AzureUrlPathMode) = apply {
            this.azureUrlPathMode = azureUrlPathMode
        }

        fun organization(organization: String?) = apply { this.organization = organization }

        /** Alias for calling [Builder.organization] with `organization.orElse(null)`. */
        fun organization(organization: Optional<String>) = organization(organization.getOrNull())

        fun project(project: String?) = apply { this.project = project }

        /** Alias for calling [Builder.project] with `project.orElse(null)`. */
        fun project(project: Optional<String>) = project(project.getOrNull())

        fun webhookSecret(webhookSecret: String?) = apply { this.webhookSecret = webhookSecret }

        /** Alias for calling [Builder.webhookSecret] with `webhookSecret.orElse(null)`. */
        fun webhookSecret(webhookSecret: Optional<String>) =
            webhookSecret(webhookSecret.getOrNull())

        fun workloadIdentity(workloadIdentity: WorkloadIdentity?) = apply {
            this.workloadIdentity = workloadIdentity
        }

        /** Alias for calling [Builder.workloadIdentity] with `workloadIdentity.orElse(null)`. */
        fun workloadIdentity(workloadIdentity: Optional<WorkloadIdentity>) =
            workloadIdentity(workloadIdentity.getOrNull())

        fun headers(headers: Headers) = apply {
            this.headers.clear()
            defaultUserAgent = null
            putAllHeaders(headers)
        }

        fun headers(headers: Map<String, Iterable<String>>) = apply {
            this.headers.clear()
            defaultUserAgent = null
            putAllHeaders(headers)
        }

        fun putHeader(name: String, value: String) = apply { headers.put(name, value) }

        fun putHeaders(name: String, values: Iterable<String>) = apply { headers.put(name, values) }

        fun putAllHeaders(headers: Headers) = apply { this.headers.putAll(headers) }

        fun putAllHeaders(headers: Map<String, Iterable<String>>) = apply {
            this.headers.putAll(headers)
        }

        fun replaceHeaders(name: String, value: String) = replaceHeaders(name, listOf(value))

        fun replaceHeaders(name: String, values: Iterable<String>) = apply {
            val replacement = values.toList()
            if (replacement.isEmpty()) {
                removeHeaders(name)
            } else {
                headers.replace(name, replacement)
                if (name.equals("User-Agent", ignoreCase = true)) defaultUserAgent = null
            }
        }

        fun replaceAllHeaders(headers: Headers) = apply {
            headers.names().forEach { replaceHeaders(it, headers.values(it)) }
        }

        fun replaceAllHeaders(headers: Map<String, Iterable<String>>) = apply {
            headers.forEach(::replaceHeaders)
        }

        fun removeHeaders(name: String) = apply {
            headers.remove(name)
            if (name.equals("User-Agent", ignoreCase = true)) defaultUserAgent = null
            // Security headers are applied per route, after this builder has finished.
            removedSecurityHeaders.add(name.lowercase(Locale.ROOT))
        }

        fun removeAllHeaders(names: Set<String>) = apply { names.forEach(::removeHeaders) }

        fun queryParams(queryParams: QueryParams) = apply {
            this.queryParams.clear()
            putAllQueryParams(queryParams)
        }

        fun queryParams(queryParams: Map<String, Iterable<String>>) = apply {
            this.queryParams.clear()
            putAllQueryParams(queryParams)
        }

        fun putQueryParam(key: String, value: String) = apply { queryParams.put(key, value) }

        fun putQueryParams(key: String, values: Iterable<String>) = apply {
            queryParams.put(key, values)
        }

        fun putAllQueryParams(queryParams: QueryParams) = apply {
            this.queryParams.putAll(queryParams)
        }

        fun putAllQueryParams(queryParams: Map<String, Iterable<String>>) = apply {
            this.queryParams.putAll(queryParams)
        }

        fun replaceQueryParams(key: String, value: String) = apply {
            queryParams.replace(key, value)
        }

        fun replaceQueryParams(key: String, values: Iterable<String>) = apply {
            queryParams.replace(key, values)
        }

        fun replaceAllQueryParams(queryParams: QueryParams) = apply {
            this.queryParams.replaceAll(queryParams)
        }

        fun replaceAllQueryParams(queryParams: Map<String, Iterable<String>>) = apply {
            this.queryParams.replaceAll(queryParams)
        }

        fun removeQueryParams(key: String) = apply { queryParams.remove(key) }

        fun removeAllQueryParams(keys: Set<String>) = apply { queryParams.removeAll(keys) }

        fun timeout(): Timeout = timeout

        private fun effectiveCredential(
            httpClient: HttpClient,
            jsonMapper: JsonMapper,
        ): Credential {
            if (httpRequestAuthenticator != null) {
                if (
                    credential != null || workloadIdentity != null || !adminApiKey.isNullOrEmpty()
                ) {
                    throw IllegalStateException(
                        "Provider authentication cannot be combined with credential (apiKey), workloadIdentity, or adminApiKey"
                    )
                }
                return HttpRequestAuthenticatorCredential
            }
            if (
                credential != null &&
                    credential !== AdminApiKeyOnlyCredential &&
                    credential !is WorkloadIdentityCredential &&
                    workloadIdentity != null
            ) {
                throw IllegalStateException(
                    "Cannot specify both credential (apiKey) and workloadIdentity. Please specify only one."
                )
            }
            return when {
                workloadIdentity != null ->
                    WorkloadIdentityCredential(
                        WorkloadIdentityAuth(
                            config = workloadIdentity!!,
                            httpClient = httpClient,
                            jsonMapper = jsonMapper,
                        )
                    )
                credential != null && credential !== AdminApiKeyOnlyCredential -> credential!!
                !adminApiKey.isNullOrEmpty() -> AdminApiKeyOnlyCredential
                else ->
                    throw IllegalStateException(
                        "At least one credential source must be specified: credential (apiKey), workloadIdentity, or adminApiKey"
                    )
            }
        }

        /**
         * Updates configuration using system properties and environment variables.
         *
         * See this table for the available options:
         *
         * |Setter         |System property       |Environment variable   |Required|Default value                |
         * |---------------|----------------------|-----------------------|--------|-----------------------------|
         * |`apiKey`       |`openai.apiKey`       |`OPENAI_API_KEY`       |false   |-                            |
         * |`adminApiKey`  |`openai.adminKey`     |`OPENAI_ADMIN_KEY`     |false   |-                            |
         * |`organization` |`openai.orgId`        |`OPENAI_ORG_ID`        |false   |-                            |
         * |`project`      |`openai.projectId`    |`OPENAI_PROJECT_ID`    |false   |-                            |
         * |`webhookSecret`|`openai.webhookSecret`|`OPENAI_WEBHOOK_SECRET`|false   |-                            |
         * |`baseUrl`      |`openai.baseUrl`      |`OPENAI_BASE_URL`      |true    |`"https://api.openai.com/v1"`|
         *
         * System properties take precedence over environment variables.
         */
        fun fromEnv() = apply {
            logLevel(LogLevel.fromEnv())
            (System.getProperty("openai.baseUrl") ?: System.getenv("OPENAI_BASE_URL"))?.let {
                if (!dataResidencySelected) {
                    inheritedAzureEndpoint =
                        AzureUrlCategory.categorizeBaseUrl(it, AzureUrlPathMode.AUTO).isAzure()
                    baseUrl = it
                }
            }

            val openAIKey = System.getProperty("openai.apiKey") ?: System.getenv("OPENAI_API_KEY")
            val openAIOrgId = System.getProperty("openai.orgId") ?: System.getenv("OPENAI_ORG_ID")
            val openAIProjectId =
                System.getProperty("openai.projectId") ?: System.getenv("OPENAI_PROJECT_ID")
            val azureOpenAIKey = System.getenv("AZURE_OPENAI_KEY")
            val openAIWebhookSecret =
                System.getProperty("openai.webhookSecret") ?: System.getenv("OPENAI_WEBHOOK_SECRET")
            if (!openAIWebhookSecret.isNullOrEmpty()) {
                webhookSecret(openAIWebhookSecret)
            }
            (System.getProperty("openai.adminKey") ?: System.getenv("OPENAI_ADMIN_KEY"))?.let {
                adminApiKey(it)
            }

            when {
                !openAIKey.isNullOrEmpty() && !azureOpenAIKey.isNullOrEmpty() -> {
                    throw IllegalArgumentException(
                        "Both OpenAI and Azure OpenAI API keys, `OPENAI_API_KEY` and `AZURE_OPENAI_KEY`, are set. Please specify only one"
                    )
                }
                !openAIKey.isNullOrEmpty() -> {
                    apiKey(openAIKey)
                    organization(openAIOrgId)
                    project(openAIProjectId)
                }
                !azureOpenAIKey.isNullOrEmpty() -> {
                    credential(AzureApiKeyCredential.create(azureOpenAIKey))
                }
            }

            System.getenv("OPENAI_CUSTOM_HEADERS")?.let { customHeadersEnv ->
                for (line in customHeadersEnv.split("\n")) {
                    val colon = line.indexOf(':')
                    if (colon >= 0) {
                        putHeader(line.substring(0, colon).trim(), line.substring(colon + 1).trim())
                    }
                }
            }
        }

        /**
         * Returns an immutable instance of [ClientOptions].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .httpClient()
         *
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ClientOptions {
            require(
                !dataResidencySelected ||
                    (!inheritedAzureEndpoint &&
                        httpRequestAuthenticator == null &&
                        credential !is AzureApiKeyCredential &&
                        azureServiceVersion == null &&
                        azureUrlPathMode == AzureUrlPathMode.AUTO)
            ) {
                "dataResidency cannot be combined with third-party provider configuration"
            }
            val httpClient = checkRequired("httpClient", httpClient)
            val streamHandlerExecutor =
                streamHandlerExecutor
                    ?: PhantomReachableExecutorService(
                        Executors.newCachedThreadPool(
                            object : ThreadFactory {

                                private val threadFactory: ThreadFactory =
                                    Executors.defaultThreadFactory()
                                private val count = AtomicLong(0)

                                override fun newThread(runnable: Runnable): Thread =
                                    threadFactory.newThread(runnable).also {
                                        it.name =
                                            "openai-stream-handler-thread-${count.getAndIncrement()}"
                                    }
                            }
                        )
                    )
            val sleeper = sleeper ?: PhantomReachableSleeper(DefaultSleeper())

            val headers = Headers.builder()
            val queryParams = QueryParams.builder()
            val disableTelemetry =
                disableTelemetry ?: java.lang.Boolean.getBoolean("openai.disableTelemetry")
            if (!disableTelemetry) {
                headers.put("X-Stainless-Lang", "java")
                headers.put("X-Stainless-Arch", getOsArch())
                headers.put("X-Stainless-OS", getOsName())
                headers.put("X-Stainless-OS-Version", getOsVersion())
                headers.put("X-Stainless-Package-Version", getPackageVersion())
                headers.put("X-Stainless-Runtime", "JRE")
                headers.put("X-Stainless-Runtime-Version", getJavaVersion())
                headers.put("X-Stainless-Kotlin-Version", KotlinVersion.CURRENT.toString())
                defaultUserAgent?.let { headers.put("User-Agent", it) }
            }
            // Honor explicit removals before applying caller-supplied values.
            headers.removeAll(removedSecurityHeaders)
            // We replace after all the default headers to allow end-users to overwrite them.
            headers.replaceAll(this.headers.build())

            baseUrl?.let {
                when (AzureUrlCategory.categorizeBaseUrl(it, azureUrlPathMode)) {
                    // Legacy Azure routes will still require an api-version value.
                    AzureUrlCategory.AZURE_LEGACY ->
                        replaceQueryParams(
                            "api-version",
                            (azureServiceVersion ?: AzureOpenAIServiceVersion.latestStableVersion())
                                .value,
                        )
                    // We only add the value if it's defined by the user for unified Azure routes.
                    AzureUrlCategory.AZURE_UNIFIED ->
                        azureServiceVersion?.let { version ->
                            replaceQueryParams("api-version", version.value)
                        }
                    AzureUrlCategory.NON_AZURE -> {}
                }
            }

            queryParams.replaceAll(this.queryParams.build())
            organization?.let { headers.replace("OpenAI-Organization", it) }
            project?.let { headers.replace("OpenAI-Project", it) }

            val credential = effectiveCredential(httpClient, jsonMapper)

            val effectiveWorkloadIdentityAuth =
                (credential as? WorkloadIdentityCredential)?.getAuth()

            val loggingDelegate =
                if (httpRequestAuthenticator != null) httpClient
                else
                    WorkloadIdentityHttpClient(
                        delegate = httpClient,
                        workloadIdentityAuth = effectiveWorkloadIdentityAuth,
                        authorizationRemoved = "authorization" in removedSecurityHeaders,
                    )

            val loggingHttpClient =
                LoggingHttpClient.builder()
                    .httpClient(loggingDelegate)
                    .clock(clock)
                    .level(logLevel)
                    .build()

            val perAttemptHttpClient =
                httpRequestAuthenticator?.let { authenticator ->
                    AuthenticatingHttpClient(
                        delegate = loggingHttpClient,
                        authenticator = authenticator,
                    )
                } ?: loggingHttpClient

            val wrappedHttpClient =
                RetryingHttpClient.builder()
                    .httpClient(perAttemptHttpClient)
                    .sleeper(sleeper)
                    .clock(clock)
                    .maxRetries(maxRetries)
                    .build(deferredDispatch = true)

            return ClientOptions(
                httpClient,
                wrappedHttpClient,
                httpRequestAuthenticator,
                checkJacksonVersionCompatibility,
                jsonMapper,
                streamHandlerExecutor,
                sleeper,
                clock,
                baseUrl,
                dataResidencySelected,
                headers.build(),
                removedSecurityHeaders.toSet(),
                this.headers.build(),
                defaultUserAgent,
                disableTelemetry,
                queryParams.build(),
                responseValidation,
                timeout,
                maxRetries,
                onRetry,
                onCallFinished,
                logLevel,
                apiKey,
                adminApiKey,
                credential,
                azureServiceVersion,
                azureUrlPathMode,
                organization,
                project,
                webhookSecret,
                webSocketLifecycle,
            )
        }
    }

    /**
     * Closes these client options, relinquishing any underlying resources.
     *
     * This is purposefully not inherited from [AutoCloseable] because the client options are
     * long-lived and usually should not be synchronously closed via try-with-resources.
     *
     * It's also usually not necessary to call this method at all. the default client automatically
     * releases threads and connections if they remain idle, but if you are writing an application
     * that needs to aggressively release unused resources, then you may call this method.
     */
    fun close() {
        webSocketLifecycle.closed.set(true)
        webSocketLifecycle.pending.forEach { it.cancel(true) }
        webSocketLifecycle.pending.clear()
        httpClient.close()
        (streamHandlerExecutor as? ExecutorService)?.shutdown()
        sleeper.close()
    }

    @JvmSynthetic
    internal fun isSecurityHeaderRemoved(name: String): Boolean =
        name.lowercase(Locale.ROOT) in removedSecurityHeaders

    @JvmSynthetic
    internal fun securityHeaders(security: SecurityOptions): Headers {
        val headers = Headers.builder()
        var isSatisfied =
            credential === HttpRequestAuthenticatorCredential &&
                (security.bearerAuth || security.adminApiKeyAuth)

        if (security.bearerAuth) {
            when {
                credential is BearerTokenCredential -> {
                    if (isSecurityHeaderRemoved("Authorization")) {
                        isSatisfied = true
                    } else {
                        val token = credential.token()
                        if (!token.isEmpty()) {
                            headers.replace("Authorization", "Bearer $token")
                            isSatisfied = true
                        }
                    }
                }
                credential is AzureApiKeyCredential -> {
                    headers.replace("api-key", credential.apiKey())
                    isSatisfied = true
                }
                credential is WorkloadIdentityCredential -> {
                    isSatisfied = true
                }
                credential === HttpRequestAuthenticatorCredential -> {
                    isSatisfied = true
                }
            }
        }
        if (security.adminApiKeyAuth) {
            adminApiKey?.let {
                if (!it.isEmpty()) {
                    headers.replace("Authorization", "Bearer $it")
                    isSatisfied = true
                }
            }
        }

        if (!isSatisfied && (security.bearerAuth || security.adminApiKeyAuth)) {
            throw IllegalStateException(
                when {
                    security.bearerAuth && security.adminApiKeyAuth ->
                        "This request requires apiKey, workloadIdentity, or adminApiKey"
                    security.bearerAuth -> "This request requires apiKey or workloadIdentity"
                    else -> "This request requires adminApiKey"
                }
            )
        }

        return headers.removeAll(removedSecurityHeaders).build()
    }
}

private object AdminApiKeyOnlyCredential : Credential

private object HttpRequestAuthenticatorCredential : Credential
