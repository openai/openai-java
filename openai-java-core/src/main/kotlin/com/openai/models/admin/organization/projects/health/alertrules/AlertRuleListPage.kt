// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.health.alertrules

import com.openai.core.AutoPager
import com.openai.core.Page
import com.openai.core.checkRequired
import com.openai.models.admin.organization.health.alertrules.HealthAlertRule
import com.openai.services.blocking.admin.organization.projects.health.AlertRuleService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see AlertRuleService.list */
class AlertRuleListPage
private constructor(
    private val service: AlertRuleService,
    private val params: AlertRuleListParams,
    private val response: AlertRuleListPageResponse,
) : Page<HealthAlertRule> {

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

    override fun nextPage(): AlertRuleListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<HealthAlertRule> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): AlertRuleListParams = params

    /** The response that this page was parsed from. */
    fun response(): AlertRuleListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [AlertRuleListPage].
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

    /** A builder for [AlertRuleListPage]. */
    class Builder internal constructor() {

        private var service: AlertRuleService? = null
        private var params: AlertRuleListParams? = null
        private var response: AlertRuleListPageResponse? = null

        @JvmSynthetic
        internal fun from(alertRuleListPage: AlertRuleListPage) = apply {
            service = alertRuleListPage.service
            params = alertRuleListPage.params
            response = alertRuleListPage.response
        }

        fun service(service: AlertRuleService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: AlertRuleListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: AlertRuleListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [AlertRuleListPage].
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
        fun build(): AlertRuleListPage =
            AlertRuleListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AlertRuleListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "AlertRuleListPage{service=$service, params=$params, response=$response}"
}
