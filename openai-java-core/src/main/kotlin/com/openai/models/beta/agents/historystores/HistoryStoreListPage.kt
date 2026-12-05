// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.historystores

import com.openai.core.AutoPager
import com.openai.core.Page
import com.openai.core.checkRequired
import com.openai.services.blocking.beta.agents.HistoryStoreService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see HistoryStoreService.list */
class HistoryStoreListPage
private constructor(
    private val service: HistoryStoreService,
    private val params: HistoryStoreListParams,
    private val response: HistoryStoreListPageResponse,
) : Page<HistoryStore> {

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

    override fun nextPage(): HistoryStoreListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<HistoryStore> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): HistoryStoreListParams = params

    /** The response that this page was parsed from. */
    fun response(): HistoryStoreListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [HistoryStoreListPage].
         *
         * The following fields are required:
         * ```java
         * .service()
         * .params()
         * .response()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [HistoryStoreListPage]. */
    class Builder internal constructor() {

        private var service: HistoryStoreService? = null
        private var params: HistoryStoreListParams? = null
        private var response: HistoryStoreListPageResponse? = null

        @JvmSynthetic
        internal fun from(historyStoreListPage: HistoryStoreListPage) = apply {
            service = historyStoreListPage.service
            params = historyStoreListPage.params
            response = historyStoreListPage.response
        }

        fun service(service: HistoryStoreService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: HistoryStoreListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: HistoryStoreListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [HistoryStoreListPage].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .service()
         * .params()
         * .response()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): HistoryStoreListPage =
            HistoryStoreListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is HistoryStoreListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "HistoryStoreListPage{service=$service, params=$params, response=$response}"
}
