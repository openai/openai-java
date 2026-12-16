// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.sessions.outcomeevaluations

import com.openai.core.AutoPagerAsync
import com.openai.core.PageAsync
import com.openai.core.checkRequired
import com.openai.services.async.beta.agents.sessions.OutcomeEvaluationServiceAsync
import java.util.Objects
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor

/** @see OutcomeEvaluationServiceAsync.list */
class OutcomeEvaluationListPageAsync
private constructor(
    private val service: OutcomeEvaluationServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: OutcomeEvaluationListParams,
    private val response: OutcomeEvaluationListPageResponse,
) : PageAsync<OutcomeEvaluation> {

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

    override fun nextPage(): CompletableFuture<OutcomeEvaluationListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<OutcomeEvaluation> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): OutcomeEvaluationListParams = params

    /** The response that this page was parsed from. */
    fun response(): OutcomeEvaluationListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [OutcomeEvaluationListPageAsync].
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

    /** A builder for [OutcomeEvaluationListPageAsync]. */
    class Builder internal constructor() {

        private var service: OutcomeEvaluationServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: OutcomeEvaluationListParams? = null
        private var response: OutcomeEvaluationListPageResponse? = null

        @JvmSynthetic
        internal fun from(outcomeEvaluationListPageAsync: OutcomeEvaluationListPageAsync) = apply {
            service = outcomeEvaluationListPageAsync.service
            streamHandlerExecutor = outcomeEvaluationListPageAsync.streamHandlerExecutor
            params = outcomeEvaluationListPageAsync.params
            response = outcomeEvaluationListPageAsync.response
        }

        fun service(service: OutcomeEvaluationServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: OutcomeEvaluationListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: OutcomeEvaluationListPageResponse) = apply {
            this.response = response
        }

        /**
         * Returns an immutable instance of [OutcomeEvaluationListPageAsync].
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
        fun build(): OutcomeEvaluationListPageAsync =
            OutcomeEvaluationListPageAsync(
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

        return other is OutcomeEvaluationListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "OutcomeEvaluationListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
