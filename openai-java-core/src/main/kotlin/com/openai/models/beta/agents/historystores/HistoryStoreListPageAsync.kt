// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.historystores

import com.openai.core.AutoPagerAsync
import com.openai.core.PageAsync
import com.openai.core.checkRequired
import com.openai.services.async.beta.agents.HistoryStoreServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see HistoryStoreServiceAsync.list */
class HistoryStoreListPageAsync
private constructor(
    private val service: HistoryStoreServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: HistoryStoreListParams,
    private val response: HistoryStoreListPageResponse,
) : PageAsync<HistoryStore> {

    /**
     * Delegates to [HistoryStoreListPageResponse], but gracefully handles missing data.
     *
     * @see HistoryStoreListPageResponse.data
     */
    fun data(): List<HistoryStore> = response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [HistoryStoreListPageResponse], but gracefully handles missing data.
     *
     * @see HistoryStoreListPageResponse.hasMore
     */
    fun hasMore(): Optional<Boolean> = response._hasMore().getOptional("has_more")

    /**
     * Delegates to [HistoryStoreListPageResponse], but gracefully handles missing data.
     *
     * @see HistoryStoreListPageResponse.next
     */
    fun next(): Optional<String> = response._next().getOptional("next")

    override fun items(): List<HistoryStore> = data()

    override fun hasNextPage(): Boolean = hasMore().orElse(items().isNotEmpty()) && next().isPresent

    fun nextPageParams(): HistoryStoreListParams {
        val nextCursor =
            next().getOrNull() ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().page(nextCursor).build()
    }

    override fun nextPage(): CompletableFuture<HistoryStoreListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<HistoryStore> = AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): HistoryStoreListParams = params

    /** The response that this page was parsed from. */
    fun response(): HistoryStoreListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [HistoryStoreListPageAsync].
         *
         * The following fields are required:
         * ```java
         * .service()
         * .streamHandlerExecutor()
         * .params()
         * .response()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [HistoryStoreListPageAsync]. */
    class Builder internal constructor() {

        private var service: HistoryStoreServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: HistoryStoreListParams? = null
        private var response: HistoryStoreListPageResponse? = null

        @JvmSynthetic
        internal fun from(historyStoreListPageAsync: HistoryStoreListPageAsync) = apply {
            service = historyStoreListPageAsync.service
            streamHandlerExecutor = historyStoreListPageAsync.streamHandlerExecutor
            params = historyStoreListPageAsync.params
            response = historyStoreListPageAsync.response
        }

        fun service(service: HistoryStoreServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: HistoryStoreListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: HistoryStoreListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [HistoryStoreListPageAsync].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .service()
         * .streamHandlerExecutor()
         * .params()
         * .response()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): HistoryStoreListPageAsync =
            HistoryStoreListPageAsync(
                checkRequired("service", service),
                checkRequired("streamHandlerExecutor", streamHandlerExecutor),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is HistoryStoreListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "HistoryStoreListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
