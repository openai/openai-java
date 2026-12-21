// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.sessions.outcomeevaluations

import com.openai.core.Params
import com.openai.core.checkRequired
import com.openai.core.http.Headers
import com.openai.core.http.QueryParams
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Returns one evaluation and its latest status. */
class OutcomeEvaluationRetrieveParams
private constructor(
    private val sessionId: String,
    private val outcomeId: String,
    private val evaluationId: String?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun sessionId(): String = sessionId

    fun outcomeId(): String = outcomeId

    fun evaluationId(): Optional<String> = Optional.ofNullable(evaluationId)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [OutcomeEvaluationRetrieveParams].
         *
         * The following fields are required:
         * ```java
         * .sessionId()
         * .outcomeId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [OutcomeEvaluationRetrieveParams]. */
    class Builder internal constructor() {

        private var sessionId: String? = null
        private var outcomeId: String? = null
        private var evaluationId: String? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(outcomeEvaluationRetrieveParams: OutcomeEvaluationRetrieveParams) =
            apply {
                sessionId = outcomeEvaluationRetrieveParams.sessionId
                outcomeId = outcomeEvaluationRetrieveParams.outcomeId
                evaluationId = outcomeEvaluationRetrieveParams.evaluationId
                additionalHeaders = outcomeEvaluationRetrieveParams.additionalHeaders.toBuilder()
                additionalQueryParams =
                    outcomeEvaluationRetrieveParams.additionalQueryParams.toBuilder()
            }

        fun sessionId(sessionId: String) = apply { this.sessionId = sessionId }

        fun outcomeId(outcomeId: String) = apply { this.outcomeId = outcomeId }

        fun evaluationId(evaluationId: String?) = apply { this.evaluationId = evaluationId }

        /** Alias for calling [Builder.evaluationId] with `evaluationId.orElse(null)`. */
        fun evaluationId(evaluationId: Optional<String>) = evaluationId(evaluationId.getOrNull())

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [OutcomeEvaluationRetrieveParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .sessionId()
         * .outcomeId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): OutcomeEvaluationRetrieveParams =
            OutcomeEvaluationRetrieveParams(
                checkRequired("sessionId", sessionId),
                checkRequired("outcomeId", outcomeId),
                evaluationId,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> sessionId
            1 -> outcomeId
            2 -> evaluationId ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is OutcomeEvaluationRetrieveParams &&
            sessionId == other.sessionId &&
            outcomeId == other.outcomeId &&
            evaluationId == other.evaluationId &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(sessionId, outcomeId, evaluationId, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "OutcomeEvaluationRetrieveParams{sessionId=$sessionId, outcomeId=$outcomeId, evaluationId=$evaluationId, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
