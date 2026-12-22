package com.openai.core

import com.openai.core.http.HttpResponse
import com.openai.core.http.MultipartUploadCancellation
import com.openai.core.http.ResponseFuture
import java.time.Duration
import java.time.Instant
import java.util.Optional
import java.util.concurrent.CancellationException
import java.util.concurrent.CompletableFuture
import java.util.concurrent.atomic.AtomicReference
import java.util.function.Consumer

class RequestOptions
private constructor(
    val responseValidation: Boolean?,
    val timeout: Timeout?,
    private val onRetry: Optional<Consumer<in RetryEvent>>?,
    private val onCallFinished: Optional<Consumer<in CallFinishedEvent>>?,
    @get:JvmSynthetic internal val observation: CallObservation?,
    @get:JvmSynthetic internal val disableTelemetry: Boolean?,
    @get:JvmSynthetic internal val retryCancellation: RetryCancellation? = null,
    private val retryBudget: RetryBudget? = null,
    private val beforeRetryDispatch: (() -> Unit)? = null,
) {

    private class RetryBudget(val deadline: Instant, val maxSavedErrorBytes: Int)

    val retryDeadline: Instant?
        get() = retryBudget?.deadline

    @get:JvmSynthetic
    internal val maxSavedErrorBytes: Int
        get() = checkNotNull(retryBudget).maxSavedErrorBytes

    companion object {

        private val NONE = builder().build()

        @JvmStatic fun none() = NONE

        @JvmSynthetic
        internal fun from(clientOptions: ClientOptions): RequestOptions =
            builder()
                .responseValidation(clientOptions.responseValidation)
                .timeout(clientOptions.timeout)
                .disableTelemetry(clientOptions.disableTelemetry)
                .build()

        @JvmStatic fun builder() = Builder()

        // Only transports that close an undeliverable response may register their own future.
        @get:JvmSynthetic
        internal val attemptCancellationRegistrar: RequestOptions.(CompletableFuture<*>) -> Unit
            get() = { attempt -> retryCancellation?.track(attempt) }
    }

    fun applyDefaults(options: RequestOptions): RequestOptions =
        RequestOptions(
            responseValidation = responseValidation ?: options.responseValidation,
            onRetry = onRetry ?: options.onRetry,
            onCallFinished = onCallFinished ?: options.onCallFinished,
            observation = observation ?: options.observation,
            retryCancellation = retryCancellation ?: options.retryCancellation,
            retryBudget = retryBudget ?: options.retryBudget,
            beforeRetryDispatch = beforeRetryDispatch ?: options.beforeRetryDispatch,
            disableTelemetry = disableTelemetry ?: options.disableTelemetry,
            timeout =
                if (options.timeout != null && timeout != null) timeout.assign(options.timeout)
                else timeout ?: options.timeout,
        )

    private fun withCallState(
        observation: CallObservation? = this.observation,
        cancellation: RetryCancellation? = retryCancellation,
        check: (() -> Unit)? = beforeRetryDispatch,
    ) =
        RequestOptions(
            responseValidation,
            timeout,
            onRetry,
            onCallFinished,
            observation,
            disableTelemetry,
            cancellation,
            retryBudget,
            check,
        )

    @JvmSynthetic internal fun beforeRetryDispatch(check: () -> Unit) = withCallState(check = check)

    @JvmSynthetic
    internal fun <T> directRetryAsync(
        call: (RequestOptions) -> CompletableFuture<T>
    ): CompletableFuture<T> {
        val options = withCallState(cancellation = RetryCancellation())
        return CallFuture(call(options), options)
    }

    // Authentication may finish after cancellation or a 429 retry deadline.
    @JvmSynthetic
    internal fun checkDispatch() {
        if (retryCancellation?.cancelled == true) throw CancellationException()
        beforeRetryDispatch?.invoke()
    }

    @JvmSynthetic
    internal fun dispatch() {
        checkDispatch()
        observation?.dispatch()
    }

    private fun startCall(client: ClientOptions, async: Boolean = false): RequestOptions? {
        // Typed methods delegate to raw methods. Only the outermost call owns completion.
        if (observation != null || retryCancellation != null) return null
        val retry: Consumer<in RetryEvent>? =
            if (onRetry == null) client.onRetry else onRetry.orElse(null)
        val finished: Consumer<in CallFinishedEvent>? =
            if (onCallFinished == null) client.onCallFinished else onCallFinished.orElse(null)
        val observed = retry != null || finished != null
        // An async call owns late responses even with no retries or observers.
        if (!observed && !async) return null
        return withCallState(
            observation = if (observed) CallObservation(retry, finished) else null,
            cancellation = if (async) RetryCancellation() else null,
        )
    }

    @JvmSynthetic
    internal fun <T> observeCall(client: ClientOptions, call: (RequestOptions) -> T): T {
        val options = startCall(client) ?: return call(this)
        val observer = checkNotNull(options.observation)
        return try {
            call(options).also { observer.finish(null) }
        } catch (failure: Throwable) {
            observer.finish(failure)
            throw failure
        }
    }

    @JvmSynthetic
    internal fun <T> observeCallAsync(
        client: ClientOptions,
        call: (RequestOptions) -> CompletableFuture<T>,
    ): CompletableFuture<T> {
        val options = startCall(client, async = true) ?: return call(this)
        return try {
            CallFuture(call(options), options)
        } catch (failure: Throwable) {
            options.observation?.finish(failure)
            throw failure
        }
    }

    // Complete a separate public future. A caller's whenComplete on the same future can
    // otherwise run before the SDK has stopped retries or recorded the final elapsed time.
    private class CallFuture<T>(source: CompletableFuture<T>, options: RequestOptions) :
        ResponseFuture<T>() {
        private val active = AtomicReference<RequestOptions?>(options)

        // Cancelling a plain thenApply future skips its parser and can leak the response.
        // Only forward cancellation to sources that clean up undelivered responses.
        @Volatile
        private var cancellable =
            source.takeIf { it is ResponseFuture<*> || it is MultipartUploadCancellation }

        init {
            source.whenComplete { value, failure ->
                val call = active.getAndSet(null)
                cancellable = null
                if (call == null) {
                    (value as? AutoCloseable)?.close()
                    return@whenComplete
                }
                try {
                    if (source.isCancelled) call.retryCancellation?.cancel()
                    call.observation?.finish(failure)
                } finally {
                    if (failure != null) {
                        completeExceptionally(failure)
                    } else if (!complete(value)) {
                        // A caller timeout can win the handoff. We still own the late response.
                        (value as? AutoCloseable)?.close()
                    }
                }
            }
        }

        override fun cancel(mayInterruptIfRunning: Boolean): Boolean {
            if (isDone) return isCancelled
            val upstream = cancellable
            if (upstream != null) {
                upstream.cancel(mayInterruptIfRunning)
            } else {
                active.getAndSet(null)?.let { call ->
                    call.retryCancellation?.cancel()
                    call.observation?.finish(CancellationException())
                }
            }
            return super.cancel(mayInterruptIfRunning)
        }
    }

    class Builder internal constructor() {

        private var responseValidation: Boolean? = null
        private var timeout: Timeout? = null
        private var retryBudget: RetryBudget? = null
        private var disableTelemetry: Boolean? = null
        // null inherits the client setting. Optional.empty() explicitly disables a callback.
        private var onRetry: Optional<Consumer<in RetryEvent>>? = null
        private var onCallFinished: Optional<Consumer<in CallFinishedEvent>>? = null

        @JvmSynthetic
        internal fun disableTelemetry(disableTelemetry: Boolean) = apply {
            this.disableTelemetry = disableTelemetry
        }

        /**
         * Whether to call `validate` on the response before returning it.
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

        fun timeout(timeout: Timeout) = apply { this.timeout = timeout }

        fun timeout(timeout: Duration) = timeout(Timeout.builder().request(timeout).build())

        /**
         * Latest time to start a retry after HTTP 429. With a deadline the SDK honors the full
         * server delay or skips the retry. Without one it caps the wait at 8 seconds. The deadline
         * does not interrupt an attempt in progress or change the per-attempt [timeout]. The SDK
         * can save up to 4 MiB of a streamed error body in case time runs out before dispatch.
         */
        fun retryDeadline(deadline: Instant) = retryDeadline(deadline, 4 * 1024 * 1024)

        /**
         * Also sets how many streamed error bytes to keep during the retry. Larger bodies still
         * allow a retry. If the deadline expires after the SDK discards a larger body, only the
         * HTTP status and headers remain available. Does not limit ordinary terminal errors or
         * bodies already buffered in memory. Set [maxSavedErrorBytes] to zero to skip the copy.
         */
        fun retryDeadline(deadline: Instant, maxSavedErrorBytes: Int) = apply {
            require(maxSavedErrorBytes >= 0) { "maxSavedErrorBytes must be nonnegative" }
            retryBudget = RetryBudget(deadline, maxSavedErrorBytes)
        }

        /** Called before each SDK retry wait. Pass null to disable. */
        fun onRetry(callback: Consumer<in RetryEvent>?) = apply {
            this.onRetry = Optional.ofNullable(callback)
        }

        /**
         * Called once after parsing, failure, cancellation or response handoff. Pass null to
         * disable.
         */
        fun onCallFinished(callback: Consumer<in CallFinishedEvent>?) = apply {
            this.onCallFinished = Optional.ofNullable(callback)
        }

        fun build(): RequestOptions =
            RequestOptions(
                responseValidation,
                timeout,
                onRetry,
                onCallFinished,
                null,
                disableTelemetry,
                retryBudget = retryBudget,
            )
    }
}

/** An async call can be cancelled during a transport attempt or a retry wait. */
internal class RetryCancellation {
    @Volatile
    var cancelled = false
        private set

    @Volatile private var pending: CompletableFuture<*>? = null

    fun track(operation: CompletableFuture<*>) {
        pending = operation
        if (cancelled) operation.cancel(false)
    }

    @Volatile private var rateLimit: AutoCloseable? = null

    // A completed transport future can still own a live body. Keep cancellation
    // wired until the normal error handler or retry planner releases it.
    fun trackRateLimit(response: HttpResponse): HttpResponse {
        if (response.statusCode() != 429) return response
        val live = AtomicReference<HttpResponse?>(response)
        val release = AutoCloseable { live.getAndSet(null)?.close() }
        rateLimit = release
        if (cancelled) {
            release.close()
            throw CancellationException()
        }
        return object : HttpResponse by response {
            override fun close() = release.close()
        }
    }

    fun cancel() {
        cancelled = true
        try {
            pending?.cancel(false)
        } finally {
            try {
                rateLimit?.close()
            } catch (failure: Exception) {
                // A transport cleanup error must not leave the cancelled call unfinished.
                if (failure is InterruptedException) Thread.currentThread().interrupt()
            }
        }
    }
}
