// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.apikeys

import com.openai.core.Params
import com.openai.core.checkRequired
import com.openai.core.http.Headers
import com.openai.core.http.QueryParams
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Retrieves an API key's current retained metadata in the project.
 *
 * Set `include_disabled=true` to retrieve disabled or revoked keys, or active keys whose owners
 * have lost project access. Revoked keys return `status: "inactive"`. Without this option, existing
 * not-found responses are preserved. Keys whose owner or redacted value is no longer retained
 * return `404` even when `include_disabled=true`.
 */
class ApiKeyRetrieveParams
private constructor(
    private val projectId: String,
    private val apiKeyId: String?,
    private val includeDisabled: Boolean?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun projectId(): String = projectId

    fun apiKeyId(): Optional<String> = Optional.ofNullable(apiKeyId)

    /**
     * Allow retrieval of disabled or revoked keys with retained owner and redacted metadata. Also
     * returns active keys whose owners have lost project access; their `owner_project_access` is
     * `inactive`. Defaults to `false`, preserving existing not-found responses.
     */
    fun includeDisabled(): Optional<Boolean> = Optional.ofNullable(includeDisabled)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ApiKeyRetrieveParams].
         *
         * The following fields are required:
         * ```java
         * .projectId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ApiKeyRetrieveParams]. */
    class Builder internal constructor() {

        private var projectId: String? = null
        private var apiKeyId: String? = null
        private var includeDisabled: Boolean? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(apiKeyRetrieveParams: ApiKeyRetrieveParams) = apply {
            projectId = apiKeyRetrieveParams.projectId
            apiKeyId = apiKeyRetrieveParams.apiKeyId
            includeDisabled = apiKeyRetrieveParams.includeDisabled
            additionalHeaders = apiKeyRetrieveParams.additionalHeaders.toBuilder()
            additionalQueryParams = apiKeyRetrieveParams.additionalQueryParams.toBuilder()
        }

        fun projectId(projectId: String) = apply { this.projectId = projectId }

        fun apiKeyId(apiKeyId: String?) = apply { this.apiKeyId = apiKeyId }

        /** Alias for calling [Builder.apiKeyId] with `apiKeyId.orElse(null)`. */
        fun apiKeyId(apiKeyId: Optional<String>) = apiKeyId(apiKeyId.getOrNull())

        /**
         * Allow retrieval of disabled or revoked keys with retained owner and redacted metadata.
         * Also returns active keys whose owners have lost project access; their
         * `owner_project_access` is `inactive`. Defaults to `false`, preserving existing not-found
         * responses.
         */
        fun includeDisabled(includeDisabled: Boolean?) = apply {
            this.includeDisabled = includeDisabled
        }

        /**
         * Alias for [Builder.includeDisabled].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun includeDisabled(includeDisabled: Boolean) = includeDisabled(includeDisabled as Boolean?)

        /** Alias for calling [Builder.includeDisabled] with `includeDisabled.orElse(null)`. */
        fun includeDisabled(includeDisabled: Optional<Boolean>) =
            includeDisabled(includeDisabled.getOrNull())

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
         * Returns an immutable instance of [ApiKeyRetrieveParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .projectId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ApiKeyRetrieveParams =
            ApiKeyRetrieveParams(
                checkRequired("projectId", projectId),
                apiKeyId,
                includeDisabled,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> projectId
            1 -> apiKeyId ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                includeDisabled?.let { put("include_disabled", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ApiKeyRetrieveParams &&
            projectId == other.projectId &&
            apiKeyId == other.apiKeyId &&
            includeDisabled == other.includeDisabled &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(projectId, apiKeyId, includeDisabled, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "ApiKeyRetrieveParams{projectId=$projectId, apiKeyId=$apiKeyId, includeDisabled=$includeDisabled, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
