package com.openai.core.http

import com.openai.core.RequestOptions
import com.openai.core.registerPhantomCleanup
import java.util.concurrent.CompletableFuture

/** A transport that performs its own authentication and counts dispatch at its API delegate. */
internal interface DeferredDispatchHttpClient : HttpClient

/**
 * A delegating wrapper around an `HttpClient` that closes it once it's only phantom reachable.
 *
 * This class ensures the `HttpClient` is closed even if the user forgets to close it.
 */
internal class PhantomReachableClosingHttpClient(private val httpClient: HttpClient) : HttpClient {
    companion object {
        @JvmSynthetic
        internal fun wrap(httpClient: HttpClient): HttpClient {
            val wrapper = PhantomReachableClosingHttpClient(httpClient)
            return if (httpClient is WebSocketClient) {
                object : HttpClient by wrapper, WebSocketClient by httpClient {}
            } else wrapper
        }
    }

    private val cleanup: AutoCloseable

    init {
        cleanup = registerPhantomCleanup(this, httpClient::close)
    }

    override fun execute(request: HttpRequest, requestOptions: RequestOptions): HttpResponse {
        if (httpClient !is DeferredDispatchHttpClient) requestOptions.dispatch()
        return httpClient.execute(request, requestOptions).also {
            requestOptions.observation?.response(it)
        }
    }

    override fun executeAsync(
        request: HttpRequest,
        requestOptions: RequestOptions,
    ): CompletableFuture<HttpResponse> {
        if (httpClient !is DeferredDispatchHttpClient) requestOptions.dispatch()
        val observation = requestOptions.observation
        val cancellation = requestOptions.retryCancellation
        val transport = httpClient.executeAsync(request, requestOptions)
        if (observation == null && cancellation == null) return transport
        // A dependent thenApply future would lose cancellation of non-repeatable uploads.
        val result = object : ResponseFuture<HttpResponse>() {}
        transport.whenComplete { response, failure ->
            if (failure != null) {
                result.completeExceptionally(failure)
            } else {
                try {
                    observation?.response(response)
                    val received = cancellation?.trackRateLimit(response) ?: response
                    if (!result.complete(received)) received.close()
                } catch (failure: Throwable) {
                    result.completeExceptionally(failure)
                }
            }
        }
        result.whenComplete { _, _ -> if (result.isCancelled) transport.cancel(true) }
        return result
    }

    override fun close() = cleanup.close()
}
