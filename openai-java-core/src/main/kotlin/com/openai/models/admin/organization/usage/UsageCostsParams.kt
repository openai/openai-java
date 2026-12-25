// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.usage

import com.fasterxml.jackson.annotation.JsonCreator
import com.openai.core.Enum
import com.openai.core.JsonField
import com.openai.core.Params
import com.openai.core.checkRequired
import com.openai.core.http.Headers
import com.openai.core.http.QueryParams
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Get costs details for the organization. */
class UsageCostsParams
private constructor(
    private val startTime: Long,
    private val apiKeyIds: List<String>?,
    private val apiSource: ApiSource?,
    private val bucketWidth: BucketWidth?,
    private val endTime: Long?,
    private val groupBy: List<GroupBy>?,
    private val limit: Long?,
    private val lineItems: List<String>?,
    private val modelFamilies: List<CostModelFamily>?,
    private val page: String?,
    private val projectIds: List<String>?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** Start time (Unix seconds) of the query time range, inclusive. */
    fun startTime(): Long = startTime

    /** Return only costs for these API keys. */
    fun apiKeyIds(): Optional<List<String>> = Optional.ofNullable(apiKeyIds)

    /**
     * Filter by product attribution. agents_api selects activity attributed to Agents; unlabeled
     * selects all other activity this endpoint reports, including missing or unknown attribution.
     * Unlabeled does not necessarily mean Direct API usage. Omit to include all eligible sources.
     */
    fun apiSource(): Optional<ApiSource> = Optional.ofNullable(apiSource)

    /** Width of each time bucket in response. Currently only `1d` is supported, default to `1d`. */
    fun bucketWidth(): Optional<BucketWidth> = Optional.ofNullable(bucketWidth)

    /** End time (Unix seconds) of the query time range, exclusive. */
    fun endTime(): Optional<Long> = Optional.ofNullable(endTime)

    /**
     * Group the costs by the specified fields. Supported fields include `project_id`, `user_id`,
     * `line_item`, `api_key_id`, `model_family`, `api_source`, and `completion_window`. Support for
     * combining `user_id` with `project_id` grouping or the `project_ids` filter depends on the
     * organization and requested time range. Unsupported combinations return HTTP 400. When grouped
     * by `api_source`, results use `agents_api` for attributed Agents API activity and `unlabeled`
     * for all other activity. Without source grouping, `api_source` is null. When grouped by
     * `model_family`, results include the billing reporting-family label. Charges without a mapping
     * remain in the null family group so totals still reconcile. Without family grouping,
     * `model_family` is null, including when a family filter is used. Family names may be added
     * over time; clients should accept names they do not recognize. When grouped by
     * `completion_window`, results use `2h`, `8h`, or `unlabeled` when no known or applicable
     * window is available. Without window grouping, `completion_window` is null. Unlabeled does not
     * imply Standard traffic. The field may be omitted when completion-window reporting is
     * unavailable. Batch's 24h window and legacy Flex scheduling are not included. Existing line
     * item names and exact-name filters are unchanged. Keep the same grouping and filters when
     * following `next_page`.
     */
    fun groupBy(): Optional<List<GroupBy>> = Optional.ofNullable(groupBy)

    /**
     * A limit on the number of buckets to be returned. Limit can range between 1 and 180, and the
     * default is 7.
     */
    fun limit(): Optional<Long> = Optional.ofNullable(limit)

    /**
     * Return only costs for these exact line item names. Each value must match the complete
     * `line_item` value, for example `gpt-6.3-astra, input_tokens`.
     */
    fun lineItems(): Optional<List<String>> = Optional.ofNullable(lineItems)

    /**
     * Filter by exact billing reporting-family names. Pass one name or repeat model_families[] for
     * multiple names; any listed name may match, and other filters still apply. Unknown nonempty
     * names match no records. Omit for all families. Empty strings, empty arrays, and empty array
     * entries are invalid. Wildcards, aliases, and a selector for the null family are not
     * supported.
     */
    fun modelFamilies(): Optional<List<CostModelFamily>> = Optional.ofNullable(modelFamilies)

    /**
     * A cursor for use in pagination. Corresponding to the `next_page` field from the previous
     * response.
     */
    fun page(): Optional<String> = Optional.ofNullable(page)

    /** Return only costs for these projects. */
    fun projectIds(): Optional<List<String>> = Optional.ofNullable(projectIds)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [UsageCostsParams].
         *
         * The following fields are required:
         * ```java
         * .startTime()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [UsageCostsParams]. */
    class Builder internal constructor() {

        private var startTime: Long? = null
        private var apiKeyIds: MutableList<String>? = null
        private var apiSource: ApiSource? = null
        private var bucketWidth: BucketWidth? = null
        private var endTime: Long? = null
        private var groupBy: MutableList<GroupBy>? = null
        private var limit: Long? = null
        private var lineItems: MutableList<String>? = null
        private var modelFamilies: MutableList<CostModelFamily>? = null
        private var page: String? = null
        private var projectIds: MutableList<String>? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(usageCostsParams: UsageCostsParams) = apply {
            startTime = usageCostsParams.startTime
            apiKeyIds = usageCostsParams.apiKeyIds?.toMutableList()
            apiSource = usageCostsParams.apiSource
            bucketWidth = usageCostsParams.bucketWidth
            endTime = usageCostsParams.endTime
            groupBy = usageCostsParams.groupBy?.toMutableList()
            limit = usageCostsParams.limit
            lineItems = usageCostsParams.lineItems?.toMutableList()
            modelFamilies = usageCostsParams.modelFamilies?.toMutableList()
            page = usageCostsParams.page
            projectIds = usageCostsParams.projectIds?.toMutableList()
            additionalHeaders = usageCostsParams.additionalHeaders.toBuilder()
            additionalQueryParams = usageCostsParams.additionalQueryParams.toBuilder()
        }

        /** Start time (Unix seconds) of the query time range, inclusive. */
        fun startTime(startTime: Long) = apply { this.startTime = startTime }

        /** Return only costs for these API keys. */
        fun apiKeyIds(apiKeyIds: List<String>?) = apply {
            this.apiKeyIds = apiKeyIds?.toMutableList()
        }

        /** Alias for calling [Builder.apiKeyIds] with `apiKeyIds.orElse(null)`. */
        fun apiKeyIds(apiKeyIds: Optional<List<String>>) = apiKeyIds(apiKeyIds.getOrNull())

        /**
         * Adds a single [String] to [apiKeyIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addApiKeyId(apiKeyId: String) = apply {
            apiKeyIds = (apiKeyIds ?: mutableListOf()).apply { add(apiKeyId) }
        }

        /**
         * Filter by product attribution. agents_api selects activity attributed to Agents;
         * unlabeled selects all other activity this endpoint reports, including missing or unknown
         * attribution. Unlabeled does not necessarily mean Direct API usage. Omit to include all
         * eligible sources.
         */
        fun apiSource(apiSource: ApiSource?) = apply { this.apiSource = apiSource }

        /** Alias for calling [Builder.apiSource] with `apiSource.orElse(null)`. */
        fun apiSource(apiSource: Optional<ApiSource>) = apiSource(apiSource.getOrNull())

        /**
         * Width of each time bucket in response. Currently only `1d` is supported, default to `1d`.
         */
        fun bucketWidth(bucketWidth: BucketWidth?) = apply { this.bucketWidth = bucketWidth }

        /** Alias for calling [Builder.bucketWidth] with `bucketWidth.orElse(null)`. */
        fun bucketWidth(bucketWidth: Optional<BucketWidth>) = bucketWidth(bucketWidth.getOrNull())

        /** End time (Unix seconds) of the query time range, exclusive. */
        fun endTime(endTime: Long?) = apply { this.endTime = endTime }

        /**
         * Alias for [Builder.endTime].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun endTime(endTime: Long) = endTime(endTime as Long?)

        /** Alias for calling [Builder.endTime] with `endTime.orElse(null)`. */
        fun endTime(endTime: Optional<Long>) = endTime(endTime.getOrNull())

        /**
         * Group the costs by the specified fields. Supported fields include `project_id`,
         * `user_id`, `line_item`, `api_key_id`, `model_family`, `api_source`, and
         * `completion_window`. Support for combining `user_id` with `project_id` grouping or the
         * `project_ids` filter depends on the organization and requested time range. Unsupported
         * combinations return HTTP 400. When grouped by `api_source`, results use `agents_api` for
         * attributed Agents API activity and `unlabeled` for all other activity. Without source
         * grouping, `api_source` is null. When grouped by `model_family`, results include the
         * billing reporting-family label. Charges without a mapping remain in the null family group
         * so totals still reconcile. Without family grouping, `model_family` is null, including
         * when a family filter is used. Family names may be added over time; clients should accept
         * names they do not recognize. When grouped by `completion_window`, results use `2h`, `8h`,
         * or `unlabeled` when no known or applicable window is available. Without window grouping,
         * `completion_window` is null. Unlabeled does not imply Standard traffic. The field may be
         * omitted when completion-window reporting is unavailable. Batch's 24h window and legacy
         * Flex scheduling are not included. Existing line item names and exact-name filters are
         * unchanged. Keep the same grouping and filters when following `next_page`.
         */
        fun groupBy(groupBy: List<GroupBy>?) = apply { this.groupBy = groupBy?.toMutableList() }

        /** Alias for calling [Builder.groupBy] with `groupBy.orElse(null)`. */
        fun groupBy(groupBy: Optional<List<GroupBy>>) = groupBy(groupBy.getOrNull())

        /**
         * Adds a single [GroupBy] to [Builder.groupBy].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addGroupBy(groupBy: GroupBy) = apply {
            this.groupBy = (this.groupBy ?: mutableListOf()).apply { add(groupBy) }
        }

        /**
         * A limit on the number of buckets to be returned. Limit can range between 1 and 180, and
         * the default is 7.
         */
        fun limit(limit: Long?) = apply { this.limit = limit }

        /**
         * Alias for [Builder.limit].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun limit(limit: Long) = limit(limit as Long?)

        /** Alias for calling [Builder.limit] with `limit.orElse(null)`. */
        fun limit(limit: Optional<Long>) = limit(limit.getOrNull())

        /**
         * Return only costs for these exact line item names. Each value must match the complete
         * `line_item` value, for example `gpt-6.3-astra, input_tokens`.
         */
        fun lineItems(lineItems: List<String>?) = apply {
            this.lineItems = lineItems?.toMutableList()
        }

        /** Alias for calling [Builder.lineItems] with `lineItems.orElse(null)`. */
        fun lineItems(lineItems: Optional<List<String>>) = lineItems(lineItems.getOrNull())

        /**
         * Adds a single [String] to [lineItems].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addLineItem(lineItem: String) = apply {
            lineItems = (lineItems ?: mutableListOf()).apply { add(lineItem) }
        }

        /**
         * Filter by exact billing reporting-family names. Pass one name or repeat model_families[]
         * for multiple names; any listed name may match, and other filters still apply. Unknown
         * nonempty names match no records. Omit for all families. Empty strings, empty arrays, and
         * empty array entries are invalid. Wildcards, aliases, and a selector for the null family
         * are not supported.
         */
        fun modelFamilies(modelFamilies: List<CostModelFamily>?) = apply {
            this.modelFamilies = modelFamilies?.toMutableList()
        }

        /** Alias for calling [Builder.modelFamilies] with `modelFamilies.orElse(null)`. */
        fun modelFamilies(modelFamilies: Optional<List<CostModelFamily>>) =
            modelFamilies(modelFamilies.getOrNull())

        /**
         * Adds a single [CostModelFamily] to [modelFamilies].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addModelFamily(modelFamily: CostModelFamily) = apply {
            modelFamilies = (modelFamilies ?: mutableListOf()).apply { add(modelFamily) }
        }

        /**
         * A cursor for use in pagination. Corresponding to the `next_page` field from the previous
         * response.
         */
        fun page(page: String?) = apply { this.page = page }

        /** Alias for calling [Builder.page] with `page.orElse(null)`. */
        fun page(page: Optional<String>) = page(page.getOrNull())

        /** Return only costs for these projects. */
        fun projectIds(projectIds: List<String>?) = apply {
            this.projectIds = projectIds?.toMutableList()
        }

        /** Alias for calling [Builder.projectIds] with `projectIds.orElse(null)`. */
        fun projectIds(projectIds: Optional<List<String>>) = projectIds(projectIds.getOrNull())

        /**
         * Adds a single [String] to [projectIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addProjectId(projectId: String) = apply {
            projectIds = (projectIds ?: mutableListOf()).apply { add(projectId) }
        }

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
         * Returns an immutable instance of [UsageCostsParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .startTime()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): UsageCostsParams =
            UsageCostsParams(
                checkRequired("startTime", startTime),
                apiKeyIds?.toImmutable(),
                apiSource,
                bucketWidth,
                endTime,
                groupBy?.toImmutable(),
                limit,
                lineItems?.toImmutable(),
                modelFamilies?.toImmutable(),
                page,
                projectIds?.toImmutable(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                put("start_time", startTime.toString())
                apiKeyIds?.forEach { put("api_key_ids[]", it) }
                apiSource?.let { put("api_source", it.toString()) }
                bucketWidth?.let { put("bucket_width", it.toString()) }
                endTime?.let { put("end_time", it.toString()) }
                groupBy?.forEach { put("group_by[]", it.toString()) }
                limit?.let { put("limit", it.toString()) }
                lineItems?.forEach { put("line_items[]", it) }
                require(modelFamilies == null || modelFamilies.size >= 1) {
                    "modelFamilies must contain at least 1 item(s)"
                }
                modelFamilies?.forEach { put("model_families[]", it.toString()) }
                page?.let { put("page", it) }
                projectIds?.forEach { put("project_ids[]", it) }
                putAll(additionalQueryParams)
            }
            .build()

    /**
     * Filter by product attribution. agents_api selects activity attributed to Agents; unlabeled
     * selects all other activity this endpoint reports, including missing or unknown attribution.
     * Unlabeled does not necessarily mean Direct API usage. Omit to include all eligible sources.
     */
    class ApiSource @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val AGENTS_API = of("agents_api")

            @JvmField val UNLABELED = of("unlabeled")

            @JvmStatic fun of(value: String) = ApiSource(JsonField.of(value))
        }

        /** An enum containing [ApiSource]'s known values. */
        enum class Known {
            AGENTS_API,
            UNLABELED,
        }

        /**
         * An enum containing [ApiSource]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [ApiSource] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            AGENTS_API,
            UNLABELED,
            /**
             * An enum member indicating that [ApiSource] was instantiated with an unknown value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                AGENTS_API -> Value.AGENTS_API
                UNLABELED -> Value.UNLABELED
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws OpenAIInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                AGENTS_API -> Known.AGENTS_API
                UNLABELED -> Known.UNLABELED
                else -> throw OpenAIInvalidDataException("Unknown ApiSource: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws OpenAIInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow { OpenAIInvalidDataException("Value is not a String") }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): ApiSource = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: OpenAIInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ApiSource && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Width of each time bucket in response. Currently only `1d` is supported, default to `1d`. */
    class BucketWidth @JsonCreator private constructor(private val value: JsonField<String>) :
        Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val _1D = of("1d")

            @JvmStatic fun of(value: String) = BucketWidth(JsonField.of(value))
        }

        /** An enum containing [BucketWidth]'s known values. */
        enum class Known {
            _1D
        }

        /**
         * An enum containing [BucketWidth]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [BucketWidth] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            _1D,
            /**
             * An enum member indicating that [BucketWidth] was instantiated with an unknown value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                _1D -> Value._1D
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws OpenAIInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                _1D -> Known._1D
                else -> throw OpenAIInvalidDataException("Unknown BucketWidth: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws OpenAIInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow { OpenAIInvalidDataException("Value is not a String") }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): BucketWidth = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: OpenAIInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is BucketWidth && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    class GroupBy @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val PROJECT_ID = of("project_id")

            @JvmField val USER_ID = of("user_id")

            @JvmField val LINE_ITEM = of("line_item")

            @JvmField val API_KEY_ID = of("api_key_id")

            @JvmField val MODEL_FAMILY = of("model_family")

            @JvmField val API_SOURCE = of("api_source")

            @JvmField val COMPLETION_WINDOW = of("completion_window")

            @JvmStatic fun of(value: String) = GroupBy(JsonField.of(value))
        }

        /** An enum containing [GroupBy]'s known values. */
        enum class Known {
            PROJECT_ID,
            USER_ID,
            LINE_ITEM,
            API_KEY_ID,
            MODEL_FAMILY,
            API_SOURCE,
            COMPLETION_WINDOW,
        }

        /**
         * An enum containing [GroupBy]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [GroupBy] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            PROJECT_ID,
            USER_ID,
            LINE_ITEM,
            API_KEY_ID,
            MODEL_FAMILY,
            API_SOURCE,
            COMPLETION_WINDOW,
            /** An enum member indicating that [GroupBy] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                PROJECT_ID -> Value.PROJECT_ID
                USER_ID -> Value.USER_ID
                LINE_ITEM -> Value.LINE_ITEM
                API_KEY_ID -> Value.API_KEY_ID
                MODEL_FAMILY -> Value.MODEL_FAMILY
                API_SOURCE -> Value.API_SOURCE
                COMPLETION_WINDOW -> Value.COMPLETION_WINDOW
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws OpenAIInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                PROJECT_ID -> Known.PROJECT_ID
                USER_ID -> Known.USER_ID
                LINE_ITEM -> Known.LINE_ITEM
                API_KEY_ID -> Known.API_KEY_ID
                MODEL_FAMILY -> Known.MODEL_FAMILY
                API_SOURCE -> Known.API_SOURCE
                COMPLETION_WINDOW -> Known.COMPLETION_WINDOW
                else -> throw OpenAIInvalidDataException("Unknown GroupBy: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws OpenAIInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow { OpenAIInvalidDataException("Value is not a String") }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): GroupBy = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: OpenAIInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is GroupBy && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UsageCostsParams &&
            startTime == other.startTime &&
            apiKeyIds == other.apiKeyIds &&
            apiSource == other.apiSource &&
            bucketWidth == other.bucketWidth &&
            endTime == other.endTime &&
            groupBy == other.groupBy &&
            limit == other.limit &&
            lineItems == other.lineItems &&
            modelFamilies == other.modelFamilies &&
            page == other.page &&
            projectIds == other.projectIds &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            startTime,
            apiKeyIds,
            apiSource,
            bucketWidth,
            endTime,
            groupBy,
            limit,
            lineItems,
            modelFamilies,
            page,
            projectIds,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "UsageCostsParams{startTime=$startTime, apiKeyIds=$apiKeyIds, apiSource=$apiSource, bucketWidth=$bucketWidth, endTime=$endTime, groupBy=$groupBy, limit=$limit, lineItems=$lineItems, modelFamilies=$modelFamilies, page=$page, projectIds=$projectIds, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
