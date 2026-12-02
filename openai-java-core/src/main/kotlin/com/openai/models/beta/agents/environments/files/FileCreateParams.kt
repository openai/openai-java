// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.environments.files

import com.openai.core.Params
import com.openai.core.http.Headers
import com.openai.core.http.QueryParams
import com.openai.models.beta.agents.HostedEnvironmentFileParam
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Writes inline bytes or a Files API file, replacing an existing regular file at the same path.
 * Uploading wakes a suspended session-owned sandbox that supports restore. Early in that restore,
 * uploads can return success once their files are durably saved. Later uploads wait for the sandbox
 * to connect. Upload between turns and wait for all uploads to succeed before sending input. The
 * next turn waits for all accepted files to be installed. If installation fails after a successful
 * upload, the session fails and its error identifies the file. See
 * [environment files](https://developers.openai.com/api/docs/guides/agents-api/environments/files).
 */
class FileCreateParams
private constructor(
    private val environmentId: String?,
    private val hostedEnvironmentFileParam: HostedEnvironmentFileParam?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun environmentId(): Optional<String> = Optional.ofNullable(environmentId)

    /** A file materialized in an OpenAI-hosted execution environment. */
    fun hostedEnvironmentFileParam(): Optional<HostedEnvironmentFileParam> =
        Optional.ofNullable(hostedEnvironmentFileParam)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): FileCreateParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [FileCreateParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [FileCreateParams]. */
    class Builder internal constructor() {

        private var environmentId: String? = null
        private var hostedEnvironmentFileParam: HostedEnvironmentFileParam? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(fileCreateParams: FileCreateParams) = apply {
            environmentId = fileCreateParams.environmentId
            hostedEnvironmentFileParam = fileCreateParams.hostedEnvironmentFileParam
            additionalHeaders = fileCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = fileCreateParams.additionalQueryParams.toBuilder()
        }

        fun environmentId(environmentId: String?) = apply { this.environmentId = environmentId }

        /** Alias for calling [Builder.environmentId] with `environmentId.orElse(null)`. */
        fun environmentId(environmentId: Optional<String>) =
            environmentId(environmentId.getOrNull())

        /** A file materialized in an OpenAI-hosted execution environment. */
        fun hostedEnvironmentFileParam(hostedEnvironmentFileParam: HostedEnvironmentFileParam?) =
            apply {
                this.hostedEnvironmentFileParam = hostedEnvironmentFileParam
            }

        /**
         * Alias for calling [Builder.hostedEnvironmentFileParam] with
         * `hostedEnvironmentFileParam.orElse(null)`.
         */
        fun hostedEnvironmentFileParam(
            hostedEnvironmentFileParam: Optional<HostedEnvironmentFileParam>
        ) = hostedEnvironmentFileParam(hostedEnvironmentFileParam.getOrNull())

        /**
         * Alias for calling [hostedEnvironmentFileParam] with
         * `HostedEnvironmentFileParam.ofFileId(fileId)`.
         */
        fun hostedEnvironmentFileParam(fileId: HostedEnvironmentFileParam.FileId) =
            hostedEnvironmentFileParam(HostedEnvironmentFileParam.ofFileId(fileId))

        /**
         * Alias for calling [hostedEnvironmentFileParam] with
         * `HostedEnvironmentFileParam.ofInline(inline)`.
         */
        fun hostedEnvironmentFileParam(inline: HostedEnvironmentFileParam.Inline) =
            hostedEnvironmentFileParam(HostedEnvironmentFileParam.ofInline(inline))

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
         * Returns an immutable instance of [FileCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): FileCreateParams =
            FileCreateParams(
                environmentId,
                hostedEnvironmentFileParam,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Optional<HostedEnvironmentFileParam> =
        Optional.ofNullable(hostedEnvironmentFileParam)

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> environmentId ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is FileCreateParams &&
            environmentId == other.environmentId &&
            hostedEnvironmentFileParam == other.hostedEnvironmentFileParam &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            environmentId,
            hostedEnvironmentFileParam,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "FileCreateParams{environmentId=$environmentId, hostedEnvironmentFileParam=$hostedEnvironmentFileParam, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
