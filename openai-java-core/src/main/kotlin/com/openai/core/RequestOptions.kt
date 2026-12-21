package com.openai.core

import com.openai.core.http.MultipartUploadCancellation
import com.openai.core.http.ResponseFuture
import java.time.Duration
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
) {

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
            disableTelemetry = disableTelemetry ?: options.disableTelemetry,
            timeout =
                if (options.timeout != null && timeout != null) timeout.assign(options.timeout)
                else timeout ?: options.timeout,
        )

    // Authentication can finish after cancellation. Check at the API transport boundary.
    @JvmSynthetic
    internal fun dispatch() {
        if (retryCancellation?.cancelled == true) throw CancellationException()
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
        return RequestOptions(
            responseValidation,
            timeout,
            onRetry,
            onCallFinished,
            if (observed) CallObservation(retry, finished) else null,
            disableTelemetry,
            if (async) RetryCancellation() else null,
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

    fun cancel() {
        cancelled = true
        pending?.cancel(false)
    }
}
