// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.sessions.outcomeevaluations

import com.openai.core.AutoPager
import com.openai.core.Page
import com.openai.core.checkRequired
import com.openai.services.blocking.beta.agents.sessions.OutcomeEvaluationService
import java.util.Objects

/** @see OutcomeEvaluationService.list */
class OutcomeEvaluationListPage
private constructor(
    private val service: OutcomeEvaluationService,
    private val params: OutcomeEvaluationListParams,
    private val response: OutcomeEvaluationListPageResponse,
) : Page<OutcomeEvaluation> {

    /** @see OutcomeEvaluationListPageResponse.data */
    fun data() = response.data()

    fun dataOrThrow(): List<OutcomeEvaluation> =
        data().orElseGet { response._data().getRequired("data") }

    fun _data() = response._data()

    /** @see OutcomeEvaluationListPageResponse.hasMore */
    fun hasMore() = response.hasMore()

    fun hasMoreOrThrow(): Boolean =
        hasMore().orElseGet { response._hasMore().getRequired("has_more") }

    fun _hasMore() = response._hasMore()

    override fun items(): List<OutcomeEvaluation> = data().orElseGet { emptyList() }

    override fun hasNextPage(): Boolean = hasMore().orElse(true) && items().isNotEmpty()

    fun nextPageParams(): OutcomeEvaluationListParams =
        params.toBuilder().after(items().last()._id().getOptional("id")).build()

    override fun nextPage(): OutcomeEvaluationListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<OutcomeEvaluation> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): OutcomeEvaluationListParams = params

    /** The response that this page was parsed from. */
    fun response(): OutcomeEvaluationListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [OutcomeEvaluationListPage].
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

    /** A builder for [OutcomeEvaluationListPage]. */
    class Builder internal constructor() {

        private var service: OutcomeEvaluationService? = null
        private var params: OutcomeEvaluationListParams? = null
        private var response: OutcomeEvaluationListPageResponse? = null

        @JvmSynthetic
        internal fun from(outcomeEvaluationListPage: OutcomeEvaluationListPage) = apply {
            service = outcomeEvaluationListPage.service
            params = outcomeEvaluationListPage.params
            response = outcomeEvaluationListPage.response
        }

        fun service(service: OutcomeEvaluationService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: OutcomeEvaluationListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: OutcomeEvaluationListPageResponse) = apply {
            this.response = response
        }

        /**
         * Returns an immutable instance of [OutcomeEvaluationListPage].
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
        fun build(): OutcomeEvaluationListPage =
            OutcomeEvaluationListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is OutcomeEvaluationListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "OutcomeEvaluationListPage{service=$service, params=$params, response=$response}"
}
