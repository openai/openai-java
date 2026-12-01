// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.health.alertrules

import com.openai.core.AutoPagerAsync
import com.openai.core.PageAsync
import com.openai.core.checkRequired
import com.openai.models.admin.organization.health.alertrules.HealthAlertRule
import com.openai.services.async.admin.organization.projects.health.AlertRuleServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see AlertRuleServiceAsync.list */
class AlertRuleListPageAsync
private constructor(
    private val service: AlertRuleServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: AlertRuleListParams,
    private val response: AlertRuleListPageResponse,
) : PageAsync<HealthAlertRule> {

    /**
     * Delegates to [AlertRuleListPageResponse], but gracefully handles missing data.
     *
     * @see AlertRuleListPageResponse.data
     */
    fun data(): List<HealthAlertRule> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [AlertRuleListPageResponse], but gracefully handles missing data.
     *
     * @see AlertRuleListPageResponse.hasMore
     */
    fun hasMore(): Optional<Boolean> = response._hasMore().getOptional("has_more")

    /**
     * Delegates to [AlertRuleListPageResponse], but gracefully handles missing data.
     *
     * @see AlertRuleListPageResponse.next
     */
    fun next(): Optional<String> = response._next().getOptional("next")

    override fun items(): List<HealthAlertRule> = data()

    override fun hasNextPage(): Boolean = hasMore().orElse(items().isNotEmpty()) && next().isPresent

    fun nextPageParams(): AlertRuleListParams {
        val nextCursor =
            next().getOrNull() ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().page(nextCursor).build()
    }

    override fun nextPage(): CompletableFuture<AlertRuleListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<HealthAlertRule> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): AlertRuleListParams = params

    /** The response that this page was parsed from. */
    fun response(): AlertRuleListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [AlertRuleListPageAsync].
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

    /** A builder for [AlertRuleListPageAsync]. */
    class Builder internal constructor() {

        private var service: AlertRuleServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: AlertRuleListParams? = null
        private var response: AlertRuleListPageResponse? = null

        @JvmSynthetic
        internal fun from(alertRuleListPageAsync: AlertRuleListPageAsync) = apply {
            service = alertRuleListPageAsync.service
            streamHandlerExecutor = alertRuleListPageAsync.streamHandlerExecutor
            params = alertRuleListPageAsync.params
            response = alertRuleListPageAsync.response
        }

        fun service(service: AlertRuleServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: AlertRuleListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: AlertRuleListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [AlertRuleListPageAsync].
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
        fun build(): AlertRuleListPageAsync =
            AlertRuleListPageAsync(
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

        return other is AlertRuleListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "AlertRuleListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
