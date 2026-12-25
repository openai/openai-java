// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.usage

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.openai.core.BaseDeserializer
import com.openai.core.BaseSerializer
import com.openai.core.Enum
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
import com.openai.core.JsonNull
import com.openai.core.JsonValue
import com.openai.core.checkKnown
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.core.getOrThrow
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class UsageCostsResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val data: JsonField<List<Data>>,
    private val hasMore: JsonField<Boolean>,
    private val nextPage: JsonField<String>,
    private val object_: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("data") @ExcludeMissing data: JsonField<List<Data>> = JsonMissing.of(),
        @JsonProperty("has_more") @ExcludeMissing hasMore: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("next_page") @ExcludeMissing nextPage: JsonField<String> = JsonMissing.of(),
        @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
    ) : this(data.map { it.toImmutable() }, hasMore, nextPage, object_, mutableMapOf())

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun data(): java.util.Optional<List<Data>> = data.getOptional("data")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun dataOrThrow(): List<Data> = data.getRequired("data")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun hasMore(): java.util.Optional<Boolean> = hasMore.getOptional("has_more")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun hasMoreOrThrow(): Boolean = hasMore.getRequired("has_more")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun nextPage(): java.util.Optional<String> = nextPage.getOptional("next_page")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun nextPageOrThrow(): String = nextPage.getRequired("next_page")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun object_(): java.util.Optional<JsonValue> {
        val raw = object_
        return when {
            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
            !(raw == JsonValue.from("page")) ->
                throw OpenAIInvalidDataException("`object` is invalid")
            else -> java.util.Optional.of(raw)
        }
    }

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun object_OrThrow(): JsonValue = object_().orElseGet { object_.getRequired("object") }

    @JsonProperty("object") @ExcludeMissing fun _object_(): JsonField<JsonValue> = object_

    /**
     * Returns the raw JSON value of [data].
     *
     * Unlike [data], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data") @ExcludeMissing fun _data(): JsonField<List<Data>> = data

    /**
     * Returns the raw JSON value of [hasMore].
     *
     * Unlike [hasMore], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("has_more") @ExcludeMissing fun _hasMore(): JsonField<Boolean> = hasMore

    /**
     * Returns the raw JSON value of [nextPage].
     *
     * Unlike [nextPage], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("next_page") @ExcludeMissing fun _nextPage(): JsonField<String> = nextPage

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
        additionalProperties.put(key, value)
    }

    /**
     * Returns an immutable snapshot of all present JSON properties, including declared and
     * additional properties.
     *
     * Keys use their JSON names. Declared properties take precedence over additional properties
     * with the same name. Missing properties are omitted, while explicit nulls and unrecognized
     * values are preserved.
     */
    fun _allProperties(): Map<String, JsonValue> =
        collectAllProperties(
            additionalProperties,
            "data" to this.data,
            "has_more" to this.hasMore,
            "next_page" to this.nextPage,
            "object" to this.object_,
        )

    @JvmSynthetic
    internal fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    @JsonAnyGetter
    @ExcludeMissing
    private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [UsageCostsResponse].
         *
         * The following fields are required:
         * ```java
         * .data()
         * .hasMore()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [UsageCostsResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<MutableList<Data>>? = null
        private var hasMore: JsonField<Boolean>? = null
        private var nextPage: JsonField<String>? = JsonNull.of()
        private var object_: JsonValue = JsonValue.from("page")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(usageCostsResponse: UsageCostsResponse) = apply {
            data = usageCostsResponse.data.map { it.toMutableList() }
            hasMore = usageCostsResponse.hasMore
            nextPage = usageCostsResponse.nextPage
            object_ = usageCostsResponse.object_
            additionalProperties = usageCostsResponse.additionalProperties.toMutableMap()
        }

        fun data(data: List<Data>) = data(JsonField.of(data))

        /**
         * Sets [Builder.data] to an arbitrary JSON value.
         *
         * You should usually call [Builder.data] with a well-typed `List<Data>` value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun data(data: JsonField<List<Data>>) = apply {
            this.data = data.map { it.toMutableList() }
        }

        /**
         * Adds a single [Data] to [Builder.data].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addData(data: Data) = apply {
            this.data =
                (this.data ?: JsonField.of(mutableListOf())).also {
                    checkKnown("data", it).add(data)
                }
        }

        fun hasMore(hasMore: Boolean) = hasMore(JsonField.of(hasMore))

        /**
         * Sets [Builder.hasMore] to an arbitrary JSON value.
         *
         * You should usually call [Builder.hasMore] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun hasMore(hasMore: JsonField<Boolean>) = apply { this.hasMore = hasMore }

        fun nextPage(nextPage: String?) = nextPage(JsonField.ofNullable(nextPage))

        /** Alias for calling [Builder.nextPage] with `nextPage.orElse(null)`. */
        fun nextPage(nextPage: Optional<String>) = nextPage(nextPage.getOrNull())

        /**
         * Sets [Builder.nextPage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.nextPage] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun nextPage(nextPage: JsonField<String>) = apply { this.nextPage = nextPage }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("page")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun object_(object_: JsonValue) = apply { this.object_ = object_ }

        fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.clear()
            putAllAdditionalProperties(additionalProperties)
        }

        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
            additionalProperties.put(key, value)
        }

        fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.putAll(additionalProperties)
        }

        fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalProperty)
        }

        /**
         * Returns an immutable instance of [UsageCostsResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .data()
         * .hasMore()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): UsageCostsResponse =
            UsageCostsResponse(
                checkRequired("data", data).map { it.toImmutable() },
                checkRequired("hasMore", hasMore),
                checkRequired("nextPage", nextPage),
                object_,
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): UsageCostsResponse = apply {
        if (validated) {
            return@apply
        }

        dataOrThrow().forEach { it.validate() }
        hasMoreOrThrow()
        nextPage()
        object_OrThrow()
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (data.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (hasMore.asKnown().isPresent) 1 else 0) +
            (if (nextPage.asKnown().isPresent) 1 else 0) +
            object_.let { if (it == JsonValue.from("page")) 1 else 0 }

    class Data
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val endTime: JsonField<Long>,
        private val object_: JsonValue,
        private val results: JsonField<List<Result>>,
        private val startTime: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("end_time") @ExcludeMissing endTime: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
            @JsonProperty("results")
            @ExcludeMissing
            results: JsonField<List<Result>> = JsonMissing.of(),
            @JsonProperty("start_time")
            @ExcludeMissing
            startTime: JsonField<Long> = JsonMissing.of(),
        ) : this(endTime, object_, results.map { it.toImmutable() }, startTime, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun endTime(): java.util.Optional<Long> = endTime.getOptional("end_time")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun endTimeOrThrow(): Long = endTime.getRequired("end_time")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun object_(): java.util.Optional<JsonValue> {
            val raw = object_
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("bucket")) ->
                    throw OpenAIInvalidDataException("`object` is invalid")
                else -> java.util.Optional.of(raw)
            }
        }

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun object_OrThrow(): JsonValue = object_().orElseGet { object_.getRequired("object") }

        @JsonProperty("object") @ExcludeMissing fun _object_(): JsonField<JsonValue> = object_

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun results(): java.util.Optional<List<Result>> = results.getOptional("results")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun resultsOrThrow(): List<Result> = results.getRequired("results")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun startTime(): java.util.Optional<Long> = startTime.getOptional("start_time")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun startTimeOrThrow(): Long = startTime.getRequired("start_time")

        /**
         * Returns the raw JSON value of [endTime].
         *
         * Unlike [endTime], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("end_time") @ExcludeMissing fun _endTime(): JsonField<Long> = endTime

        /**
         * Returns the raw JSON value of [results].
         *
         * Unlike [results], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("results") @ExcludeMissing fun _results(): JsonField<List<Result>> = results

        /**
         * Returns the raw JSON value of [startTime].
         *
         * Unlike [startTime], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("start_time") @ExcludeMissing fun _startTime(): JsonField<Long> = startTime

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        /**
         * Returns an immutable snapshot of all present JSON properties, including declared and
         * additional properties.
         *
         * Keys use their JSON names. Declared properties take precedence over additional properties
         * with the same name. Missing properties are omitted, while explicit nulls and unrecognized
         * values are preserved.
         */
        fun _allProperties(): Map<String, JsonValue> =
            collectAllProperties(
                additionalProperties,
                "end_time" to this.endTime,
                "object" to this.object_,
                "results" to this.results,
                "start_time" to this.startTime,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [Data].
             *
             * The following fields are required:
             * ```java
             * .endTime()
             * .results()
             * .startTime()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Data]. */
        class Builder internal constructor() {

            private var endTime: JsonField<Long>? = null
            private var object_: JsonValue = JsonValue.from("bucket")
            private var results: JsonField<MutableList<Result>>? = null
            private var startTime: JsonField<Long>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                endTime = data.endTime
                object_ = data.object_
                results = data.results.map { it.toMutableList() }
                startTime = data.startTime
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            fun endTime(endTime: Long) = endTime(JsonField.of(endTime))

            /**
             * Sets [Builder.endTime] to an arbitrary JSON value.
             *
             * You should usually call [Builder.endTime] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun endTime(endTime: JsonField<Long>) = apply { this.endTime = endTime }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("bucket")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun object_(object_: JsonValue) = apply { this.object_ = object_ }

            fun results(results: List<Result>) = results(JsonField.of(results))

            /**
             * Sets [Builder.results] to an arbitrary JSON value.
             *
             * You should usually call [Builder.results] with a well-typed `List<Result>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun results(results: JsonField<List<Result>>) = apply {
                this.results = results.map { it.toMutableList() }
            }

            /**
             * Adds a single [Result] to [results].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addResult(result: Result) = apply {
                results =
                    (results ?: JsonField.of(mutableListOf())).also {
                        checkKnown("results", it).add(result)
                    }
            }

            /**
             * Alias for calling [addResult] with
             * `Result.ofOrganizationUsageCompletions(organizationUsageCompletions)`.
             */
            fun addResult(organizationUsageCompletions: Result.OrganizationUsageCompletionsResult) =
                addResult(Result.ofOrganizationUsageCompletions(organizationUsageCompletions))

            /**
             * Alias for calling [addResult] with
             * `Result.ofOrganizationUsageEmbeddings(organizationUsageEmbeddings)`.
             */
            fun addResult(organizationUsageEmbeddings: Result.OrganizationUsageEmbeddingsResult) =
                addResult(Result.ofOrganizationUsageEmbeddings(organizationUsageEmbeddings))

            /**
             * Alias for calling [addResult] with
             * `Result.ofOrganizationUsageModerations(organizationUsageModerations)`.
             */
            fun addResult(organizationUsageModerations: Result.OrganizationUsageModerationsResult) =
                addResult(Result.ofOrganizationUsageModerations(organizationUsageModerations))

            /**
             * Alias for calling [addResult] with
             * `Result.ofOrganizationUsageImages(organizationUsageImages)`.
             */
            fun addResult(organizationUsageImages: Result.OrganizationUsageImagesResult) =
                addResult(Result.ofOrganizationUsageImages(organizationUsageImages))

            /**
             * Alias for calling [addResult] with
             * `Result.ofOrganizationUsageAudioSpeeches(organizationUsageAudioSpeeches)`.
             */
            fun addResult(
                organizationUsageAudioSpeeches: Result.OrganizationUsageAudioSpeechesResult
            ) = addResult(Result.ofOrganizationUsageAudioSpeeches(organizationUsageAudioSpeeches))

            /**
             * Alias for calling [addResult] with
             * `Result.ofOrganizationUsageAudioTranscriptions(organizationUsageAudioTranscriptions)`.
             */
            fun addResult(
                organizationUsageAudioTranscriptions:
                    Result.OrganizationUsageAudioTranscriptionsResult
            ) =
                addResult(
                    Result.ofOrganizationUsageAudioTranscriptions(
                        organizationUsageAudioTranscriptions
                    )
                )

            /**
             * Alias for calling [addResult] with
             * `Result.ofOrganizationUsageVectorStores(organizationUsageVectorStores)`.
             */
            fun addResult(
                organizationUsageVectorStores: Result.OrganizationUsageVectorStoresResult
            ) = addResult(Result.ofOrganizationUsageVectorStores(organizationUsageVectorStores))

            /**
             * Alias for calling [addResult] with the following:
             * ```java
             * Result.OrganizationUsageVectorStoresResult.builder()
             *     .usageBytes(usageBytes)
             *     .build()
             * ```
             */
            fun addOrganizationUsageVectorStoresResult(usageBytes: Long) =
                addResult(
                    Result.OrganizationUsageVectorStoresResult.builder()
                        .usageBytes(usageBytes)
                        .build()
                )

            /**
             * Alias for calling [addResult] with
             * `Result.ofOrganizationUsageCodeInterpreterSessions(organizationUsageCodeInterpreterSessions)`.
             */
            fun addResult(
                organizationUsageCodeInterpreterSessions:
                    Result.OrganizationUsageCodeInterpreterSessionsResult
            ) =
                addResult(
                    Result.ofOrganizationUsageCodeInterpreterSessions(
                        organizationUsageCodeInterpreterSessions
                    )
                )

            /**
             * Alias for calling [addResult] with the following:
             * ```java
             * Result.OrganizationUsageCodeInterpreterSessionsResult.builder()
             *     .numSessions(numSessions)
             *     .build()
             * ```
             */
            fun addOrganizationUsageCodeInterpreterSessionsResult(numSessions: Long) =
                addResult(
                    Result.OrganizationUsageCodeInterpreterSessionsResult.builder()
                        .numSessions(numSessions)
                        .build()
                )

            /**
             * Alias for calling [addResult] with
             * `Result.ofOrganizationUsageFileSearches(organizationUsageFileSearches)`.
             */
            fun addResult(
                organizationUsageFileSearches: Result.OrganizationUsageFileSearchesResult
            ) = addResult(Result.ofOrganizationUsageFileSearches(organizationUsageFileSearches))

            /**
             * Alias for calling [addResult] with the following:
             * ```java
             * Result.OrganizationUsageFileSearchesResult.builder()
             *     .numRequests(numRequests)
             *     .build()
             * ```
             */
            fun addOrganizationUsageFileSearchesResult(numRequests: Long) =
                addResult(
                    Result.OrganizationUsageFileSearchesResult.builder()
                        .numRequests(numRequests)
                        .build()
                )

            /**
             * Alias for calling [addResult] with
             * `Result.ofOrganizationUsageWebSearches(organizationUsageWebSearches)`.
             */
            fun addResult(organizationUsageWebSearches: Result.OrganizationUsageWebSearchesResult) =
                addResult(Result.ofOrganizationUsageWebSearches(organizationUsageWebSearches))

            /**
             * Alias for calling [addResult] with `Result.ofOrganizationCosts(organizationCosts)`.
             */
            fun addResult(organizationCosts: Result.OrganizationCostsResult) =
                addResult(Result.ofOrganizationCosts(organizationCosts))

            fun startTime(startTime: Long) = startTime(JsonField.of(startTime))

            /**
             * Sets [Builder.startTime] to an arbitrary JSON value.
             *
             * You should usually call [Builder.startTime] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun startTime(startTime: JsonField<Long>) = apply { this.startTime = startTime }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [Data].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .endTime()
             * .results()
             * .startTime()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Data =
                Data(
                    checkRequired("endTime", endTime),
                    object_,
                    checkRequired("results", results).map { it.toImmutable() },
                    checkRequired("startTime", startTime),
                    additionalProperties.toMutableMap(),
                )
        }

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
        fun validate(): Data = apply {
            if (validated) {
                return@apply
            }

            endTimeOrThrow()
            object_OrThrow()
            resultsOrThrow().forEach { it.validate() }
            startTimeOrThrow()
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
        @JvmSynthetic
        internal fun validity(): Int =
            (if (endTime.asKnown().isPresent) 1 else 0) +
                object_.let { if (it == JsonValue.from("bucket")) 1 else 0 } +
                (results.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (startTime.asKnown().isPresent) 1 else 0)

        /** The aggregated completions usage details of the specific time bucket. */
        @JsonDeserialize(using = Result.Deserializer::class)
        @JsonSerialize(using = Result.Serializer::class)
        class Result
        private constructor(
            private val organizationUsageCompletions: OrganizationUsageCompletionsResult? = null,
            private val organizationUsageEmbeddings: OrganizationUsageEmbeddingsResult? = null,
            private val organizationUsageModerations: OrganizationUsageModerationsResult? = null,
            private val organizationUsageImages: OrganizationUsageImagesResult? = null,
            private val organizationUsageAudioSpeeches: OrganizationUsageAudioSpeechesResult? =
                null,
            private val organizationUsageAudioTranscriptions:
                OrganizationUsageAudioTranscriptionsResult? =
                null,
            private val organizationUsageVectorStores: OrganizationUsageVectorStoresResult? = null,
            private val organizationUsageCodeInterpreterSessions:
                OrganizationUsageCodeInterpreterSessionsResult? =
                null,
            private val organizationUsageFileSearches: OrganizationUsageFileSearchesResult? = null,
            private val organizationUsageWebSearches: OrganizationUsageWebSearchesResult? = null,
            private val organizationCosts: OrganizationCostsResult? = null,
            private val _json: JsonValue? = null,
        ) {

            /** The aggregated completions usage details of the specific time bucket. */
            fun organizationUsageCompletions(): Optional<OrganizationUsageCompletionsResult> =
                Optional.ofNullable(organizationUsageCompletions)

            /** The aggregated embeddings usage details of the specific time bucket. */
            fun organizationUsageEmbeddings(): Optional<OrganizationUsageEmbeddingsResult> =
                Optional.ofNullable(organizationUsageEmbeddings)

            /** The aggregated moderations usage details of the specific time bucket. */
            fun organizationUsageModerations(): Optional<OrganizationUsageModerationsResult> =
                Optional.ofNullable(organizationUsageModerations)

            /** The aggregated images usage details of the specific time bucket. */
            fun organizationUsageImages(): Optional<OrganizationUsageImagesResult> =
                Optional.ofNullable(organizationUsageImages)

            /** The aggregated audio speeches usage details of the specific time bucket. */
            fun organizationUsageAudioSpeeches(): Optional<OrganizationUsageAudioSpeechesResult> =
                Optional.ofNullable(organizationUsageAudioSpeeches)

            /** The aggregated audio transcriptions usage details of the specific time bucket. */
            fun organizationUsageAudioTranscriptions():
                Optional<OrganizationUsageAudioTranscriptionsResult> =
                Optional.ofNullable(organizationUsageAudioTranscriptions)

            /** The aggregated vector stores usage details of the specific time bucket. */
            fun organizationUsageVectorStores(): Optional<OrganizationUsageVectorStoresResult> =
                Optional.ofNullable(organizationUsageVectorStores)

            /**
             * The aggregated code interpreter sessions usage details of the specific time bucket.
             */
            fun organizationUsageCodeInterpreterSessions():
                Optional<OrganizationUsageCodeInterpreterSessionsResult> =
                Optional.ofNullable(organizationUsageCodeInterpreterSessions)

            /** The aggregated file search calls usage details of the specific time bucket. */
            fun organizationUsageFileSearches(): Optional<OrganizationUsageFileSearchesResult> =
                Optional.ofNullable(organizationUsageFileSearches)

            /** The aggregated web search calls usage details of the specific time bucket. */
            fun organizationUsageWebSearches(): Optional<OrganizationUsageWebSearchesResult> =
                Optional.ofNullable(organizationUsageWebSearches)

            /** The aggregated costs details of the specific time bucket. */
            fun organizationCosts(): Optional<OrganizationCostsResult> =
                Optional.ofNullable(organizationCosts)

            fun isOrganizationUsageCompletions(): Boolean = organizationUsageCompletions != null

            fun isOrganizationUsageEmbeddings(): Boolean = organizationUsageEmbeddings != null

            fun isOrganizationUsageModerations(): Boolean = organizationUsageModerations != null

            fun isOrganizationUsageImages(): Boolean = organizationUsageImages != null

            fun isOrganizationUsageAudioSpeeches(): Boolean = organizationUsageAudioSpeeches != null

            fun isOrganizationUsageAudioTranscriptions(): Boolean =
                organizationUsageAudioTranscriptions != null

            fun isOrganizationUsageVectorStores(): Boolean = organizationUsageVectorStores != null

            fun isOrganizationUsageCodeInterpreterSessions(): Boolean =
                organizationUsageCodeInterpreterSessions != null

            fun isOrganizationUsageFileSearches(): Boolean = organizationUsageFileSearches != null

            fun isOrganizationUsageWebSearches(): Boolean = organizationUsageWebSearches != null

            fun isOrganizationCosts(): Boolean = organizationCosts != null

            /** The aggregated completions usage details of the specific time bucket. */
            fun asOrganizationUsageCompletions(): OrganizationUsageCompletionsResult =
                organizationUsageCompletions.getOrThrow("organizationUsageCompletions")

            /** The aggregated embeddings usage details of the specific time bucket. */
            fun asOrganizationUsageEmbeddings(): OrganizationUsageEmbeddingsResult =
                organizationUsageEmbeddings.getOrThrow("organizationUsageEmbeddings")

            /** The aggregated moderations usage details of the specific time bucket. */
            fun asOrganizationUsageModerations(): OrganizationUsageModerationsResult =
                organizationUsageModerations.getOrThrow("organizationUsageModerations")

            /** The aggregated images usage details of the specific time bucket. */
            fun asOrganizationUsageImages(): OrganizationUsageImagesResult =
                organizationUsageImages.getOrThrow("organizationUsageImages")

            /** The aggregated audio speeches usage details of the specific time bucket. */
            fun asOrganizationUsageAudioSpeeches(): OrganizationUsageAudioSpeechesResult =
                organizationUsageAudioSpeeches.getOrThrow("organizationUsageAudioSpeeches")

            /** The aggregated audio transcriptions usage details of the specific time bucket. */
            fun asOrganizationUsageAudioTranscriptions():
                OrganizationUsageAudioTranscriptionsResult =
                organizationUsageAudioTranscriptions.getOrThrow(
                    "organizationUsageAudioTranscriptions"
                )

            /** The aggregated vector stores usage details of the specific time bucket. */
            fun asOrganizationUsageVectorStores(): OrganizationUsageVectorStoresResult =
                organizationUsageVectorStores.getOrThrow("organizationUsageVectorStores")

            /**
             * The aggregated code interpreter sessions usage details of the specific time bucket.
             */
            fun asOrganizationUsageCodeInterpreterSessions():
                OrganizationUsageCodeInterpreterSessionsResult =
                organizationUsageCodeInterpreterSessions.getOrThrow(
                    "organizationUsageCodeInterpreterSessions"
                )

            /** The aggregated file search calls usage details of the specific time bucket. */
            fun asOrganizationUsageFileSearches(): OrganizationUsageFileSearchesResult =
                organizationUsageFileSearches.getOrThrow("organizationUsageFileSearches")

            /** The aggregated web search calls usage details of the specific time bucket. */
            fun asOrganizationUsageWebSearches(): OrganizationUsageWebSearchesResult =
                organizationUsageWebSearches.getOrThrow("organizationUsageWebSearches")

            /** The aggregated costs details of the specific time bucket. */
            fun asOrganizationCosts(): OrganizationCostsResult =
                organizationCosts.getOrThrow("organizationCosts")

            fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

            /**
             * Maps this instance's current variant to a value of type [T] using the given
             * [visitor].
             *
             * Note that this method is _not_ forwards compatible with new variants from the API,
             * unless [visitor] overrides [Visitor.unknown]. To handle variants not known to this
             * version of the SDK gracefully, consider overriding [Visitor.unknown]:
             * ```java
             * import com.openai.core.JsonValue;
             * import java.util.Optional;
             *
             * Optional<String> result = result.accept(new Result.Visitor<Optional<String>>() {
             *     @Override
             *     public Optional<String> visitOrganizationUsageCompletions(OrganizationUsageCompletionsResult organizationUsageCompletions) {
             *         return Optional.of(organizationUsageCompletions.toString());
             *     }
             *
             *     // ...
             *
             *     @Override
             *     public Optional<String> unknown(JsonValue json) {
             *         // Or inspect the `json`.
             *         return Optional.empty();
             *     }
             * });
             * ```
             *
             * @throws OpenAIInvalidDataException if [Visitor.unknown] is not overridden in
             *   [visitor] and the current variant is unknown.
             */
            fun <T> accept(visitor: Visitor<T>): T =
                when {
                    organizationUsageCompletions != null ->
                        visitor.visitOrganizationUsageCompletions(organizationUsageCompletions)
                    organizationUsageEmbeddings != null ->
                        visitor.visitOrganizationUsageEmbeddings(organizationUsageEmbeddings)
                    organizationUsageModerations != null ->
                        visitor.visitOrganizationUsageModerations(organizationUsageModerations)
                    organizationUsageImages != null ->
                        visitor.visitOrganizationUsageImages(organizationUsageImages)
                    organizationUsageAudioSpeeches != null ->
                        visitor.visitOrganizationUsageAudioSpeeches(organizationUsageAudioSpeeches)
                    organizationUsageAudioTranscriptions != null ->
                        visitor.visitOrganizationUsageAudioTranscriptions(
                            organizationUsageAudioTranscriptions
                        )
                    organizationUsageVectorStores != null ->
                        visitor.visitOrganizationUsageVectorStores(organizationUsageVectorStores)
                    organizationUsageCodeInterpreterSessions != null ->
                        visitor.visitOrganizationUsageCodeInterpreterSessions(
                            organizationUsageCodeInterpreterSessions
                        )
                    organizationUsageFileSearches != null ->
                        visitor.visitOrganizationUsageFileSearches(organizationUsageFileSearches)
                    organizationUsageWebSearches != null ->
                        visitor.visitOrganizationUsageWebSearches(organizationUsageWebSearches)
                    organizationCosts != null -> visitor.visitOrganizationCosts(organizationCosts)
                    else -> visitor.unknown(_json)
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Result = apply {
                if (validated) {
                    return@apply
                }

                when {
                    organizationUsageCompletions != null -> organizationUsageCompletions.validate()
                    organizationUsageEmbeddings != null -> organizationUsageEmbeddings.validate()
                    organizationUsageModerations != null -> organizationUsageModerations.validate()
                    organizationUsageImages != null -> organizationUsageImages.validate()
                    organizationUsageAudioSpeeches != null ->
                        organizationUsageAudioSpeeches.validate()
                    organizationUsageAudioTranscriptions != null ->
                        organizationUsageAudioTranscriptions.validate()
                    organizationUsageVectorStores != null ->
                        organizationUsageVectorStores.validate()
                    organizationUsageCodeInterpreterSessions != null ->
                        organizationUsageCodeInterpreterSessions.validate()
                    organizationUsageFileSearches != null ->
                        organizationUsageFileSearches.validate()
                    organizationUsageWebSearches != null -> organizationUsageWebSearches.validate()
                    organizationCosts != null -> organizationCosts.validate()
                    else -> throw OpenAIInvalidDataException("Unknown Result")
                }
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
            @JvmSynthetic
            internal fun validity(): Int =
                when {
                    organizationUsageCompletions != null -> organizationUsageCompletions.validity()
                    organizationUsageEmbeddings != null -> organizationUsageEmbeddings.validity()
                    organizationUsageModerations != null -> organizationUsageModerations.validity()
                    organizationUsageImages != null -> organizationUsageImages.validity()
                    organizationUsageAudioSpeeches != null ->
                        organizationUsageAudioSpeeches.validity()
                    organizationUsageAudioTranscriptions != null ->
                        organizationUsageAudioTranscriptions.validity()
                    organizationUsageVectorStores != null ->
                        organizationUsageVectorStores.validity()
                    organizationUsageCodeInterpreterSessions != null ->
                        organizationUsageCodeInterpreterSessions.validity()
                    organizationUsageFileSearches != null ->
                        organizationUsageFileSearches.validity()
                    organizationUsageWebSearches != null -> organizationUsageWebSearches.validity()
                    organizationCosts != null -> organizationCosts.validity()
                    else -> 0
                }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Result &&
                    organizationUsageCompletions == other.organizationUsageCompletions &&
                    organizationUsageEmbeddings == other.organizationUsageEmbeddings &&
                    organizationUsageModerations == other.organizationUsageModerations &&
                    organizationUsageImages == other.organizationUsageImages &&
                    organizationUsageAudioSpeeches == other.organizationUsageAudioSpeeches &&
                    organizationUsageAudioTranscriptions ==
                        other.organizationUsageAudioTranscriptions &&
                    organizationUsageVectorStores == other.organizationUsageVectorStores &&
                    organizationUsageCodeInterpreterSessions ==
                        other.organizationUsageCodeInterpreterSessions &&
                    organizationUsageFileSearches == other.organizationUsageFileSearches &&
                    organizationUsageWebSearches == other.organizationUsageWebSearches &&
                    organizationCosts == other.organizationCosts &&
                    (organizationUsageCompletions != null ||
                        organizationUsageEmbeddings != null ||
                        organizationUsageModerations != null ||
                        organizationUsageImages != null ||
                        organizationUsageAudioSpeeches != null ||
                        organizationUsageAudioTranscriptions != null ||
                        organizationUsageVectorStores != null ||
                        organizationUsageCodeInterpreterSessions != null ||
                        organizationUsageFileSearches != null ||
                        organizationUsageWebSearches != null ||
                        organizationCosts != null ||
                        _json == other._json)
            }

            override fun hashCode(): Int =
                if (
                    organizationUsageCompletions == null &&
                        organizationUsageEmbeddings == null &&
                        organizationUsageModerations == null &&
                        organizationUsageImages == null &&
                        organizationUsageAudioSpeeches == null &&
                        organizationUsageAudioTranscriptions == null &&
                        organizationUsageVectorStores == null &&
                        organizationUsageCodeInterpreterSessions == null &&
                        organizationUsageFileSearches == null &&
                        organizationUsageWebSearches == null &&
                        organizationCosts == null
                )
                    Objects.hash(_json)
                else
                    Objects.hash(
                        organizationUsageCompletions,
                        organizationUsageEmbeddings,
                        organizationUsageModerations,
                        organizationUsageImages,
                        organizationUsageAudioSpeeches,
                        organizationUsageAudioTranscriptions,
                        organizationUsageVectorStores,
                        organizationUsageCodeInterpreterSessions,
                        organizationUsageFileSearches,
                        organizationUsageWebSearches,
                        organizationCosts,
                    )

            override fun toString(): String =
                when {
                    organizationUsageCompletions != null ->
                        "Result{organizationUsageCompletions=$organizationUsageCompletions}"
                    organizationUsageEmbeddings != null ->
                        "Result{organizationUsageEmbeddings=$organizationUsageEmbeddings}"
                    organizationUsageModerations != null ->
                        "Result{organizationUsageModerations=$organizationUsageModerations}"
                    organizationUsageImages != null ->
                        "Result{organizationUsageImages=$organizationUsageImages}"
                    organizationUsageAudioSpeeches != null ->
                        "Result{organizationUsageAudioSpeeches=$organizationUsageAudioSpeeches}"
                    organizationUsageAudioTranscriptions != null ->
                        "Result{organizationUsageAudioTranscriptions=$organizationUsageAudioTranscriptions}"
                    organizationUsageVectorStores != null ->
                        "Result{organizationUsageVectorStores=$organizationUsageVectorStores}"
                    organizationUsageCodeInterpreterSessions != null ->
                        "Result{organizationUsageCodeInterpreterSessions=$organizationUsageCodeInterpreterSessions}"
                    organizationUsageFileSearches != null ->
                        "Result{organizationUsageFileSearches=$organizationUsageFileSearches}"
                    organizationUsageWebSearches != null ->
                        "Result{organizationUsageWebSearches=$organizationUsageWebSearches}"
                    organizationCosts != null -> "Result{organizationCosts=$organizationCosts}"
                    _json != null -> "Result{_unknown=$_json}"
                    else -> throw IllegalStateException("Invalid Result")
                }

            companion object {

                /** The aggregated completions usage details of the specific time bucket. */
                @JvmStatic
                fun ofOrganizationUsageCompletions(
                    organizationUsageCompletions: OrganizationUsageCompletionsResult
                ) = Result(organizationUsageCompletions = organizationUsageCompletions)

                /** The aggregated embeddings usage details of the specific time bucket. */
                @JvmStatic
                fun ofOrganizationUsageEmbeddings(
                    organizationUsageEmbeddings: OrganizationUsageEmbeddingsResult
                ) = Result(organizationUsageEmbeddings = organizationUsageEmbeddings)

                /** The aggregated moderations usage details of the specific time bucket. */
                @JvmStatic
                fun ofOrganizationUsageModerations(
                    organizationUsageModerations: OrganizationUsageModerationsResult
                ) = Result(organizationUsageModerations = organizationUsageModerations)

                /** The aggregated images usage details of the specific time bucket. */
                @JvmStatic
                fun ofOrganizationUsageImages(
                    organizationUsageImages: OrganizationUsageImagesResult
                ) = Result(organizationUsageImages = organizationUsageImages)

                /** The aggregated audio speeches usage details of the specific time bucket. */
                @JvmStatic
                fun ofOrganizationUsageAudioSpeeches(
                    organizationUsageAudioSpeeches: OrganizationUsageAudioSpeechesResult
                ) = Result(organizationUsageAudioSpeeches = organizationUsageAudioSpeeches)

                /**
                 * The aggregated audio transcriptions usage details of the specific time bucket.
                 */
                @JvmStatic
                fun ofOrganizationUsageAudioTranscriptions(
                    organizationUsageAudioTranscriptions: OrganizationUsageAudioTranscriptionsResult
                ) =
                    Result(
                        organizationUsageAudioTranscriptions = organizationUsageAudioTranscriptions
                    )

                /** The aggregated vector stores usage details of the specific time bucket. */
                @JvmStatic
                fun ofOrganizationUsageVectorStores(
                    organizationUsageVectorStores: OrganizationUsageVectorStoresResult
                ) = Result(organizationUsageVectorStores = organizationUsageVectorStores)

                /**
                 * The aggregated code interpreter sessions usage details of the specific time
                 * bucket.
                 */
                @JvmStatic
                fun ofOrganizationUsageCodeInterpreterSessions(
                    organizationUsageCodeInterpreterSessions:
                        OrganizationUsageCodeInterpreterSessionsResult
                ) =
                    Result(
                        organizationUsageCodeInterpreterSessions =
                            organizationUsageCodeInterpreterSessions
                    )

                /** The aggregated file search calls usage details of the specific time bucket. */
                @JvmStatic
                fun ofOrganizationUsageFileSearches(
                    organizationUsageFileSearches: OrganizationUsageFileSearchesResult
                ) = Result(organizationUsageFileSearches = organizationUsageFileSearches)

                /** The aggregated web search calls usage details of the specific time bucket. */
                @JvmStatic
                fun ofOrganizationUsageWebSearches(
                    organizationUsageWebSearches: OrganizationUsageWebSearchesResult
                ) = Result(organizationUsageWebSearches = organizationUsageWebSearches)

                /** The aggregated costs details of the specific time bucket. */
                @JvmStatic
                fun ofOrganizationCosts(organizationCosts: OrganizationCostsResult) =
                    Result(organizationCosts = organizationCosts)
            }

            /**
             * An interface that defines how to map each variant of [Result] to a value of type [T].
             */
            interface Visitor<out T> {

                /** The aggregated completions usage details of the specific time bucket. */
                fun visitOrganizationUsageCompletions(
                    organizationUsageCompletions: OrganizationUsageCompletionsResult
                ): T = unknown(JsonValue.from(organizationUsageCompletions))

                /** The aggregated embeddings usage details of the specific time bucket. */
                fun visitOrganizationUsageEmbeddings(
                    organizationUsageEmbeddings: OrganizationUsageEmbeddingsResult
                ): T = unknown(JsonValue.from(organizationUsageEmbeddings))

                /** The aggregated moderations usage details of the specific time bucket. */
                fun visitOrganizationUsageModerations(
                    organizationUsageModerations: OrganizationUsageModerationsResult
                ): T = unknown(JsonValue.from(organizationUsageModerations))

                /** The aggregated images usage details of the specific time bucket. */
                fun visitOrganizationUsageImages(
                    organizationUsageImages: OrganizationUsageImagesResult
                ): T = unknown(JsonValue.from(organizationUsageImages))

                /** The aggregated audio speeches usage details of the specific time bucket. */
                fun visitOrganizationUsageAudioSpeeches(
                    organizationUsageAudioSpeeches: OrganizationUsageAudioSpeechesResult
                ): T = unknown(JsonValue.from(organizationUsageAudioSpeeches))

                /**
                 * The aggregated audio transcriptions usage details of the specific time bucket.
                 */
                fun visitOrganizationUsageAudioTranscriptions(
                    organizationUsageAudioTranscriptions: OrganizationUsageAudioTranscriptionsResult
                ): T = unknown(JsonValue.from(organizationUsageAudioTranscriptions))

                /** The aggregated vector stores usage details of the specific time bucket. */
                fun visitOrganizationUsageVectorStores(
                    organizationUsageVectorStores: OrganizationUsageVectorStoresResult
                ): T = unknown(JsonValue.from(organizationUsageVectorStores))

                /**
                 * The aggregated code interpreter sessions usage details of the specific time
                 * bucket.
                 */
                fun visitOrganizationUsageCodeInterpreterSessions(
                    organizationUsageCodeInterpreterSessions:
                        OrganizationUsageCodeInterpreterSessionsResult
                ): T = unknown(JsonValue.from(organizationUsageCodeInterpreterSessions))

                /** The aggregated file search calls usage details of the specific time bucket. */
                fun visitOrganizationUsageFileSearches(
                    organizationUsageFileSearches: OrganizationUsageFileSearchesResult
                ): T = unknown(JsonValue.from(organizationUsageFileSearches))

                /** The aggregated web search calls usage details of the specific time bucket. */
                fun visitOrganizationUsageWebSearches(
                    organizationUsageWebSearches: OrganizationUsageWebSearchesResult
                ): T = unknown(JsonValue.from(organizationUsageWebSearches))

                /** The aggregated costs details of the specific time bucket. */
                fun visitOrganizationCosts(organizationCosts: OrganizationCostsResult): T =
                    unknown(JsonValue.from(organizationCosts))

                /**
                 * Maps an unknown variant of [Result] to a value of type [T].
                 *
                 * An instance of [Result] can contain an unknown variant if it was deserialized
                 * from data that doesn't match any known variant. For example, if the SDK is on an
                 * older version than the API, then the API may respond with new variants that the
                 * SDK is unaware of.
                 *
                 * Unhandled known JSON variants reach this method as JSON values.
                 *
                 * @throws OpenAIInvalidDataException in the default implementation.
                 */
                fun unknown(json: JsonValue?): T {
                    throw OpenAIInvalidDataException("Unknown Result")
                }
            }

            internal class Deserializer : BaseDeserializer<Result>(Result::class) {

                override fun ObjectCodec.deserialize(node: JsonNode): Result {
                    val json = JsonValue.fromJsonNode(node)
                    val object_ =
                        json.asObject().getOrNull()?.get("object")?.asString()?.getOrNull()

                    when (object_) {
                        "organization.usage.completions.result" -> {
                            return tryDeserialize(
                                    node,
                                    OrganizationUsageCompletionsResult::class.javaObjectType,
                                )
                                ?.let { Result(organizationUsageCompletions = it, _json = json) }
                                ?: Result(_json = json)
                        }
                        "organization.usage.embeddings.result" -> {
                            return tryDeserialize(
                                    node,
                                    OrganizationUsageEmbeddingsResult::class.javaObjectType,
                                )
                                ?.let { Result(organizationUsageEmbeddings = it, _json = json) }
                                ?: Result(_json = json)
                        }
                        "organization.usage.moderations.result" -> {
                            return tryDeserialize(
                                    node,
                                    OrganizationUsageModerationsResult::class.javaObjectType,
                                )
                                ?.let { Result(organizationUsageModerations = it, _json = json) }
                                ?: Result(_json = json)
                        }
                        "organization.usage.images.result" -> {
                            return tryDeserialize(
                                    node,
                                    OrganizationUsageImagesResult::class.javaObjectType,
                                )
                                ?.let { Result(organizationUsageImages = it, _json = json) }
                                ?: Result(_json = json)
                        }
                        "organization.usage.audio_speeches.result" -> {
                            return tryDeserialize(
                                    node,
                                    OrganizationUsageAudioSpeechesResult::class.javaObjectType,
                                )
                                ?.let { Result(organizationUsageAudioSpeeches = it, _json = json) }
                                ?: Result(_json = json)
                        }
                        "organization.usage.audio_transcriptions.result" -> {
                            return tryDeserialize(
                                    node,
                                    OrganizationUsageAudioTranscriptionsResult::class.javaObjectType,
                                )
                                ?.let {
                                    Result(organizationUsageAudioTranscriptions = it, _json = json)
                                } ?: Result(_json = json)
                        }
                        "organization.usage.vector_stores.result" -> {
                            return tryDeserialize(
                                    node,
                                    OrganizationUsageVectorStoresResult::class.javaObjectType,
                                )
                                ?.let { Result(organizationUsageVectorStores = it, _json = json) }
                                ?: Result(_json = json)
                        }
                        "organization.usage.code_interpreter_sessions.result" -> {
                            return tryDeserialize(
                                    node,
                                    OrganizationUsageCodeInterpreterSessionsResult::class
                                        .javaObjectType,
                                )
                                ?.let {
                                    Result(
                                        organizationUsageCodeInterpreterSessions = it,
                                        _json = json,
                                    )
                                } ?: Result(_json = json)
                        }
                        "organization.usage.file_searches.result" -> {
                            return tryDeserialize(
                                    node,
                                    OrganizationUsageFileSearchesResult::class.javaObjectType,
                                )
                                ?.let { Result(organizationUsageFileSearches = it, _json = json) }
                                ?: Result(_json = json)
                        }
                        "organization.usage.web_searches.result" -> {
                            return tryDeserialize(
                                    node,
                                    OrganizationUsageWebSearchesResult::class.javaObjectType,
                                )
                                ?.let { Result(organizationUsageWebSearches = it, _json = json) }
                                ?: Result(_json = json)
                        }
                        "organization.costs.result" -> {
                            return tryDeserialize(
                                    node,
                                    OrganizationCostsResult::class.javaObjectType,
                                )
                                ?.let { Result(organizationCosts = it, _json = json) }
                                ?: Result(_json = json)
                        }
                    }

                    return Result(_json = json)
                }
            }

            internal class Serializer : BaseSerializer<Result>(Result::class) {

                override fun serialize(
                    value: Result,
                    generator: JsonGenerator,
                    provider: SerializerProvider,
                ) {
                    when {
                        value.organizationUsageCompletions != null ->
                            generator.writeObject(value.organizationUsageCompletions)
                        value.organizationUsageEmbeddings != null ->
                            generator.writeObject(value.organizationUsageEmbeddings)
                        value.organizationUsageModerations != null ->
                            generator.writeObject(value.organizationUsageModerations)
                        value.organizationUsageImages != null ->
                            generator.writeObject(value.organizationUsageImages)
                        value.organizationUsageAudioSpeeches != null ->
                            generator.writeObject(value.organizationUsageAudioSpeeches)
                        value.organizationUsageAudioTranscriptions != null ->
                            generator.writeObject(value.organizationUsageAudioTranscriptions)
                        value.organizationUsageVectorStores != null ->
                            generator.writeObject(value.organizationUsageVectorStores)
                        value.organizationUsageCodeInterpreterSessions != null ->
                            generator.writeObject(value.organizationUsageCodeInterpreterSessions)
                        value.organizationUsageFileSearches != null ->
                            generator.writeObject(value.organizationUsageFileSearches)
                        value.organizationUsageWebSearches != null ->
                            generator.writeObject(value.organizationUsageWebSearches)
                        value.organizationCosts != null ->
                            generator.writeObject(value.organizationCosts)
                        value._json != null -> generator.writeObject(value._json)
                        else -> throw IllegalStateException("Invalid Result")
                    }
                }
            }

            /** The aggregated completions usage details of the specific time bucket. */
            class OrganizationUsageCompletionsResult
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val inputTokens: JsonField<Long>,
                private val numModelRequests: JsonField<Long>,
                private val object_: JsonValue,
                private val outputTokens: JsonField<Long>,
                private val apiKeyId: JsonField<String>,
                private val apiSource: JsonField<ApiSource>,
                private val batch: JsonField<Boolean>,
                private val completionWindow: JsonField<CompletionWindow>,
                private val inputAudioTokens: JsonField<Long>,
                private val inputCacheWrite12hTokens: JsonField<Long>,
                private val inputCacheWrite30mTokens: JsonField<Long>,
                private val inputCacheWriteTokens: JsonField<Long>,
                private val inputCachedAudioTokens: JsonField<Long>,
                private val inputCachedImageTokens: JsonField<Long>,
                private val inputCachedTextTokens: JsonField<Long>,
                private val inputCachedTokens: JsonField<Long>,
                private val inputImageTokens: JsonField<Long>,
                private val inputTextTokens: JsonField<Long>,
                private val inputUncachedTokens: JsonField<Long>,
                private val model: JsonField<String>,
                private val outputAudioTokens: JsonField<Long>,
                private val outputImageTokens: JsonField<Long>,
                private val outputTextTokens: JsonField<Long>,
                private val projectId: JsonField<String>,
                private val serviceTier: JsonField<String>,
                private val userId: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("input_tokens")
                    @ExcludeMissing
                    inputTokens: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("num_model_requests")
                    @ExcludeMissing
                    numModelRequests: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
                    @JsonProperty("output_tokens")
                    @ExcludeMissing
                    outputTokens: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("api_key_id")
                    @ExcludeMissing
                    apiKeyId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("api_source")
                    @ExcludeMissing
                    apiSource: JsonField<ApiSource> = JsonMissing.of(),
                    @JsonProperty("batch")
                    @ExcludeMissing
                    batch: JsonField<Boolean> = JsonMissing.of(),
                    @JsonProperty("completion_window")
                    @ExcludeMissing
                    completionWindow: JsonField<CompletionWindow> = JsonMissing.of(),
                    @JsonProperty("input_audio_tokens")
                    @ExcludeMissing
                    inputAudioTokens: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("input_cache_write_12h_tokens")
                    @ExcludeMissing
                    inputCacheWrite12hTokens: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("input_cache_write_30m_tokens")
                    @ExcludeMissing
                    inputCacheWrite30mTokens: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("input_cache_write_tokens")
                    @ExcludeMissing
                    inputCacheWriteTokens: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("input_cached_audio_tokens")
                    @ExcludeMissing
                    inputCachedAudioTokens: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("input_cached_image_tokens")
                    @ExcludeMissing
                    inputCachedImageTokens: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("input_cached_text_tokens")
                    @ExcludeMissing
                    inputCachedTextTokens: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("input_cached_tokens")
                    @ExcludeMissing
                    inputCachedTokens: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("input_image_tokens")
                    @ExcludeMissing
                    inputImageTokens: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("input_text_tokens")
                    @ExcludeMissing
                    inputTextTokens: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("input_uncached_tokens")
                    @ExcludeMissing
                    inputUncachedTokens: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("model")
                    @ExcludeMissing
                    model: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("output_audio_tokens")
                    @ExcludeMissing
                    outputAudioTokens: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("output_image_tokens")
                    @ExcludeMissing
                    outputImageTokens: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("output_text_tokens")
                    @ExcludeMissing
                    outputTextTokens: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("project_id")
                    @ExcludeMissing
                    projectId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("service_tier")
                    @ExcludeMissing
                    serviceTier: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("user_id")
                    @ExcludeMissing
                    userId: JsonField<String> = JsonMissing.of(),
                ) : this(
                    inputTokens,
                    numModelRequests,
                    object_,
                    outputTokens,
                    apiKeyId,
                    apiSource,
                    batch,
                    completionWindow,
                    inputAudioTokens,
                    inputCacheWrite12hTokens,
                    inputCacheWrite30mTokens,
                    inputCacheWriteTokens,
                    inputCachedAudioTokens,
                    inputCachedImageTokens,
                    inputCachedTextTokens,
                    inputCachedTokens,
                    inputImageTokens,
                    inputTextTokens,
                    inputUncachedTokens,
                    model,
                    outputAudioTokens,
                    outputImageTokens,
                    outputTextTokens,
                    projectId,
                    serviceTier,
                    userId,
                    mutableMapOf(),
                )

                /**
                 * The aggregated number of input tokens used, including cached and cache-write
                 * tokens. This includes text, audio, and image tokens. For customers subscribed to
                 * Scale Tier, this includes Scale Tier tokens. The schema requires this property.
                 * Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun inputTokens(): java.util.Optional<Long> =
                    inputTokens.getOptional("input_tokens")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun inputTokensOrThrow(): Long = inputTokens.getRequired("input_tokens")

                /**
                 * The count of requests made to the model. The schema requires this property.
                 * Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun numModelRequests(): java.util.Optional<Long> =
                    numModelRequests.getOptional("num_model_requests")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun numModelRequestsOrThrow(): Long =
                    numModelRequests.getRequired("num_model_requests")

                /**
                 * The schema requires this property. Returns empty if the JSON property is missing
                 * or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun object_(): java.util.Optional<JsonValue> {
                    val raw = object_
                    return when {
                        raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                        !(raw == JsonValue.from("organization.usage.completions.result")) ->
                            throw OpenAIInvalidDataException("`object` is invalid")
                        else -> java.util.Optional.of(raw)
                    }
                }

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun object_OrThrow(): JsonValue =
                    object_().orElseGet { object_.getRequired("object") }

                @JsonProperty("object")
                @ExcludeMissing
                fun _object_(): JsonField<JsonValue> = object_

                /**
                 * The aggregated number of output tokens used across text, audio, and image
                 * outputs. For customers subscribed to Scale Tier, this includes Scale Tier tokens.
                 * The schema requires this property. Returns empty if the JSON property is missing
                 * or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun outputTokens(): java.util.Optional<Long> =
                    outputTokens.getOptional("output_tokens")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun outputTokensOrThrow(): Long = outputTokens.getRequired("output_tokens")

                /**
                 * When `group_by=api_key_id`, this field provides the API key ID of the grouped
                 * usage result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun apiKeyId(): java.util.Optional<String> = apiKeyId.getOptional("api_key_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun apiKeyIdOrThrow(): String = apiKeyId.getRequired("api_key_id")

                /**
                 * When grouped by `api_source`, `agents_api` identifies attributed Agents API
                 * activity and `unlabeled` includes all records without published source
                 * attribution, including historical and unknown origins. Unlabeled does not imply
                 * direct API usage. Without source grouping, this field is null. Returns empty if
                 * the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun apiSource(): java.util.Optional<ApiSource> = apiSource.getOptional("api_source")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun apiSourceOrThrow(): ApiSource = apiSource.getRequired("api_source")

                /**
                 * When `group_by=batch`, this field tells whether the grouped usage result is batch
                 * or not. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun batch(): java.util.Optional<Boolean> = batch.getOptional("batch")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun batchOrThrow(): Boolean = batch.getRequired("batch")

                /**
                 * Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun completionWindow(): java.util.Optional<CompletionWindow> =
                    completionWindow.getOptional("completion_window")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun completionWindowOrThrow(): CompletionWindow =
                    completionWindow.getRequired("completion_window")

                /**
                 * The aggregated number of uncached audio input tokens used. Returns empty if the
                 * JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun inputAudioTokens(): java.util.Optional<Long> =
                    inputAudioTokens.getOptional("input_audio_tokens")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun inputAudioTokensOrThrow(): Long =
                    inputAudioTokens.getRequired("input_audio_tokens")

                /**
                 * The aggregated number of input tokens written to the cache with a 12-hour
                 * retention period. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun inputCacheWrite12hTokens(): java.util.Optional<Long> =
                    inputCacheWrite12hTokens.getOptional("input_cache_write_12h_tokens")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun inputCacheWrite12hTokensOrThrow(): Long =
                    inputCacheWrite12hTokens.getRequired("input_cache_write_12h_tokens")

                /**
                 * The aggregated number of input tokens written to the cache with a 30-minute
                 * retention period. May be absent or null for older responses. Returns empty if the
                 * JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun inputCacheWrite30mTokens(): java.util.Optional<Long> =
                    inputCacheWrite30mTokens.getOptional("input_cache_write_30m_tokens")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun inputCacheWrite30mTokensOrThrow(): Long =
                    inputCacheWrite30mTokens.getRequired("input_cache_write_30m_tokens")

                /**
                 * The aggregated number of input tokens written to the cache across 30-minute and
                 * 12-hour retention periods. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun inputCacheWriteTokens(): java.util.Optional<Long> =
                    inputCacheWriteTokens.getOptional("input_cache_write_tokens")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun inputCacheWriteTokensOrThrow(): Long =
                    inputCacheWriteTokens.getRequired("input_cache_write_tokens")

                /**
                 * The aggregated number of cached audio input tokens used. Returns empty if the
                 * JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun inputCachedAudioTokens(): java.util.Optional<Long> =
                    inputCachedAudioTokens.getOptional("input_cached_audio_tokens")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun inputCachedAudioTokensOrThrow(): Long =
                    inputCachedAudioTokens.getRequired("input_cached_audio_tokens")

                /**
                 * The aggregated number of cached image input tokens used. Returns empty if the
                 * JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun inputCachedImageTokens(): java.util.Optional<Long> =
                    inputCachedImageTokens.getOptional("input_cached_image_tokens")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun inputCachedImageTokensOrThrow(): Long =
                    inputCachedImageTokens.getRequired("input_cached_image_tokens")

                /**
                 * The aggregated number of cached text input tokens used. Returns empty if the JSON
                 * property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun inputCachedTextTokens(): java.util.Optional<Long> =
                    inputCachedTextTokens.getOptional("input_cached_text_tokens")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun inputCachedTextTokensOrThrow(): Long =
                    inputCachedTextTokens.getRequired("input_cached_text_tokens")

                /**
                 * The aggregated number of cached input tokens used across text, audio, and image
                 * inputs. For customers subscribed to Scale Tier, this includes Scale Tier tokens.
                 * Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun inputCachedTokens(): java.util.Optional<Long> =
                    inputCachedTokens.getOptional("input_cached_tokens")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun inputCachedTokensOrThrow(): Long =
                    inputCachedTokens.getRequired("input_cached_tokens")

                /**
                 * The aggregated number of uncached image input tokens used. Returns empty if the
                 * JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun inputImageTokens(): java.util.Optional<Long> =
                    inputImageTokens.getOptional("input_image_tokens")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun inputImageTokensOrThrow(): Long =
                    inputImageTokens.getRequired("input_image_tokens")

                /**
                 * The aggregated number of uncached text input tokens used, excluding cache-write
                 * tokens. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun inputTextTokens(): java.util.Optional<Long> =
                    inputTextTokens.getOptional("input_text_tokens")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun inputTextTokensOrThrow(): Long =
                    inputTextTokens.getRequired("input_text_tokens")

                /**
                 * The aggregated number of uncached input tokens used across text, audio, and image
                 * inputs, excluding cache-write tokens. Returns empty if the JSON property is
                 * missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun inputUncachedTokens(): java.util.Optional<Long> =
                    inputUncachedTokens.getOptional("input_uncached_tokens")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun inputUncachedTokensOrThrow(): Long =
                    inputUncachedTokens.getRequired("input_uncached_tokens")

                /**
                 * When `group_by=model`, this field provides the model name of the grouped usage
                 * result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun model(): java.util.Optional<String> = model.getOptional("model")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun modelOrThrow(): String = model.getRequired("model")

                /**
                 * The aggregated number of audio output tokens used. Returns empty if the JSON
                 * property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun outputAudioTokens(): java.util.Optional<Long> =
                    outputAudioTokens.getOptional("output_audio_tokens")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun outputAudioTokensOrThrow(): Long =
                    outputAudioTokens.getRequired("output_audio_tokens")

                /**
                 * The aggregated number of image output tokens used. Returns empty if the JSON
                 * property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun outputImageTokens(): java.util.Optional<Long> =
                    outputImageTokens.getOptional("output_image_tokens")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun outputImageTokensOrThrow(): Long =
                    outputImageTokens.getRequired("output_image_tokens")

                /**
                 * The aggregated number of text output tokens used. Returns empty if the JSON
                 * property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun outputTextTokens(): java.util.Optional<Long> =
                    outputTextTokens.getOptional("output_text_tokens")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun outputTextTokensOrThrow(): Long =
                    outputTextTokens.getRequired("output_text_tokens")

                /**
                 * When `group_by=project_id`, this field provides the project ID of the grouped
                 * usage result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun projectId(): java.util.Optional<String> = projectId.getOptional("project_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun projectIdOrThrow(): String = projectId.getRequired("project_id")

                /**
                 * When `group_by=service_tier`, this field provides the service tier of the grouped
                 * usage result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun serviceTier(): java.util.Optional<String> =
                    serviceTier.getOptional("service_tier")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun serviceTierOrThrow(): String = serviceTier.getRequired("service_tier")

                /**
                 * When `group_by=user_id`, this field provides the user ID of the grouped usage
                 * result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun userId(): java.util.Optional<String> = userId.getOptional("user_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun userIdOrThrow(): String = userId.getRequired("user_id")

                /**
                 * Returns the raw JSON value of [inputTokens].
                 *
                 * Unlike [inputTokens], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("input_tokens")
                @ExcludeMissing
                fun _inputTokens(): JsonField<Long> = inputTokens

                /**
                 * Returns the raw JSON value of [numModelRequests].
                 *
                 * Unlike [numModelRequests], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("num_model_requests")
                @ExcludeMissing
                fun _numModelRequests(): JsonField<Long> = numModelRequests

                /**
                 * Returns the raw JSON value of [outputTokens].
                 *
                 * Unlike [outputTokens], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("output_tokens")
                @ExcludeMissing
                fun _outputTokens(): JsonField<Long> = outputTokens

                /**
                 * Returns the raw JSON value of [apiKeyId].
                 *
                 * Unlike [apiKeyId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("api_key_id")
                @ExcludeMissing
                fun _apiKeyId(): JsonField<String> = apiKeyId

                /**
                 * Returns the raw JSON value of [apiSource].
                 *
                 * Unlike [apiSource], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("api_source")
                @ExcludeMissing
                fun _apiSource(): JsonField<ApiSource> = apiSource

                /**
                 * Returns the raw JSON value of [batch].
                 *
                 * Unlike [batch], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("batch") @ExcludeMissing fun _batch(): JsonField<Boolean> = batch

                /**
                 * Returns the raw JSON value of [completionWindow].
                 *
                 * Unlike [completionWindow], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("completion_window")
                @ExcludeMissing
                fun _completionWindow(): JsonField<CompletionWindow> = completionWindow

                /**
                 * Returns the raw JSON value of [inputAudioTokens].
                 *
                 * Unlike [inputAudioTokens], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("input_audio_tokens")
                @ExcludeMissing
                fun _inputAudioTokens(): JsonField<Long> = inputAudioTokens

                /**
                 * Returns the raw JSON value of [inputCacheWrite12hTokens].
                 *
                 * Unlike [inputCacheWrite12hTokens], this method doesn't throw if the JSON field
                 * has an unexpected type.
                 */
                @JsonProperty("input_cache_write_12h_tokens")
                @ExcludeMissing
                fun _inputCacheWrite12hTokens(): JsonField<Long> = inputCacheWrite12hTokens

                /**
                 * Returns the raw JSON value of [inputCacheWrite30mTokens].
                 *
                 * Unlike [inputCacheWrite30mTokens], this method doesn't throw if the JSON field
                 * has an unexpected type.
                 */
                @JsonProperty("input_cache_write_30m_tokens")
                @ExcludeMissing
                fun _inputCacheWrite30mTokens(): JsonField<Long> = inputCacheWrite30mTokens

                /**
                 * Returns the raw JSON value of [inputCacheWriteTokens].
                 *
                 * Unlike [inputCacheWriteTokens], this method doesn't throw if the JSON field has
                 * an unexpected type.
                 */
                @JsonProperty("input_cache_write_tokens")
                @ExcludeMissing
                fun _inputCacheWriteTokens(): JsonField<Long> = inputCacheWriteTokens

                /**
                 * Returns the raw JSON value of [inputCachedAudioTokens].
                 *
                 * Unlike [inputCachedAudioTokens], this method doesn't throw if the JSON field has
                 * an unexpected type.
                 */
                @JsonProperty("input_cached_audio_tokens")
                @ExcludeMissing
                fun _inputCachedAudioTokens(): JsonField<Long> = inputCachedAudioTokens

                /**
                 * Returns the raw JSON value of [inputCachedImageTokens].
                 *
                 * Unlike [inputCachedImageTokens], this method doesn't throw if the JSON field has
                 * an unexpected type.
                 */
                @JsonProperty("input_cached_image_tokens")
                @ExcludeMissing
                fun _inputCachedImageTokens(): JsonField<Long> = inputCachedImageTokens

                /**
                 * Returns the raw JSON value of [inputCachedTextTokens].
                 *
                 * Unlike [inputCachedTextTokens], this method doesn't throw if the JSON field has
                 * an unexpected type.
                 */
                @JsonProperty("input_cached_text_tokens")
                @ExcludeMissing
                fun _inputCachedTextTokens(): JsonField<Long> = inputCachedTextTokens

                /**
                 * Returns the raw JSON value of [inputCachedTokens].
                 *
                 * Unlike [inputCachedTokens], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("input_cached_tokens")
                @ExcludeMissing
                fun _inputCachedTokens(): JsonField<Long> = inputCachedTokens

                /**
                 * Returns the raw JSON value of [inputImageTokens].
                 *
                 * Unlike [inputImageTokens], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("input_image_tokens")
                @ExcludeMissing
                fun _inputImageTokens(): JsonField<Long> = inputImageTokens

                /**
                 * Returns the raw JSON value of [inputTextTokens].
                 *
                 * Unlike [inputTextTokens], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("input_text_tokens")
                @ExcludeMissing
                fun _inputTextTokens(): JsonField<Long> = inputTextTokens

                /**
                 * Returns the raw JSON value of [inputUncachedTokens].
                 *
                 * Unlike [inputUncachedTokens], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("input_uncached_tokens")
                @ExcludeMissing
                fun _inputUncachedTokens(): JsonField<Long> = inputUncachedTokens

                /**
                 * Returns the raw JSON value of [model].
                 *
                 * Unlike [model], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<String> = model

                /**
                 * Returns the raw JSON value of [outputAudioTokens].
                 *
                 * Unlike [outputAudioTokens], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("output_audio_tokens")
                @ExcludeMissing
                fun _outputAudioTokens(): JsonField<Long> = outputAudioTokens

                /**
                 * Returns the raw JSON value of [outputImageTokens].
                 *
                 * Unlike [outputImageTokens], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("output_image_tokens")
                @ExcludeMissing
                fun _outputImageTokens(): JsonField<Long> = outputImageTokens

                /**
                 * Returns the raw JSON value of [outputTextTokens].
                 *
                 * Unlike [outputTextTokens], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("output_text_tokens")
                @ExcludeMissing
                fun _outputTextTokens(): JsonField<Long> = outputTextTokens

                /**
                 * Returns the raw JSON value of [projectId].
                 *
                 * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("project_id")
                @ExcludeMissing
                fun _projectId(): JsonField<String> = projectId

                /**
                 * Returns the raw JSON value of [serviceTier].
                 *
                 * Unlike [serviceTier], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("service_tier")
                @ExcludeMissing
                fun _serviceTier(): JsonField<String> = serviceTier

                /**
                 * Returns the raw JSON value of [userId].
                 *
                 * Unlike [userId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("user_id") @ExcludeMissing fun _userId(): JsonField<String> = userId

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                /**
                 * Returns an immutable snapshot of all present JSON properties, including declared
                 * and additional properties.
                 *
                 * Keys use their JSON names. Declared properties take precedence over additional
                 * properties with the same name. Missing properties are omitted, while explicit
                 * nulls and unrecognized values are preserved.
                 */
                fun _allProperties(): Map<String, JsonValue> =
                    collectAllProperties(
                        additionalProperties,
                        "input_tokens" to this.inputTokens,
                        "num_model_requests" to this.numModelRequests,
                        "object" to this.object_,
                        "output_tokens" to this.outputTokens,
                        "api_key_id" to this.apiKeyId,
                        "api_source" to this.apiSource,
                        "batch" to this.batch,
                        "completion_window" to this.completionWindow,
                        "input_audio_tokens" to this.inputAudioTokens,
                        "input_cache_write_12h_tokens" to this.inputCacheWrite12hTokens,
                        "input_cache_write_30m_tokens" to this.inputCacheWrite30mTokens,
                        "input_cache_write_tokens" to this.inputCacheWriteTokens,
                        "input_cached_audio_tokens" to this.inputCachedAudioTokens,
                        "input_cached_image_tokens" to this.inputCachedImageTokens,
                        "input_cached_text_tokens" to this.inputCachedTextTokens,
                        "input_cached_tokens" to this.inputCachedTokens,
                        "input_image_tokens" to this.inputImageTokens,
                        "input_text_tokens" to this.inputTextTokens,
                        "input_uncached_tokens" to this.inputUncachedTokens,
                        "model" to this.model,
                        "output_audio_tokens" to this.outputAudioTokens,
                        "output_image_tokens" to this.outputImageTokens,
                        "output_text_tokens" to this.outputTextTokens,
                        "project_id" to this.projectId,
                        "service_tier" to this.serviceTier,
                        "user_id" to this.userId,
                    )

                @JvmSynthetic
                internal fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                @JsonAnyGetter
                @ExcludeMissing
                private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of
                     * [OrganizationUsageCompletionsResult].
                     *
                     * The following fields are required:
                     * ```java
                     * .inputTokens()
                     * .numModelRequests()
                     * .outputTokens()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [OrganizationUsageCompletionsResult]. */
                class Builder internal constructor() {

                    private var inputTokens: JsonField<Long>? = null
                    private var numModelRequests: JsonField<Long>? = null
                    private var object_: JsonValue =
                        JsonValue.from("organization.usage.completions.result")
                    private var outputTokens: JsonField<Long>? = null
                    private var apiKeyId: JsonField<String> = JsonMissing.of()
                    private var apiSource: JsonField<ApiSource> = JsonMissing.of()
                    private var batch: JsonField<Boolean> = JsonMissing.of()
                    private var completionWindow: JsonField<CompletionWindow> = JsonMissing.of()
                    private var inputAudioTokens: JsonField<Long> = JsonMissing.of()
                    private var inputCacheWrite12hTokens: JsonField<Long> = JsonMissing.of()
                    private var inputCacheWrite30mTokens: JsonField<Long> = JsonMissing.of()
                    private var inputCacheWriteTokens: JsonField<Long> = JsonMissing.of()
                    private var inputCachedAudioTokens: JsonField<Long> = JsonMissing.of()
                    private var inputCachedImageTokens: JsonField<Long> = JsonMissing.of()
                    private var inputCachedTextTokens: JsonField<Long> = JsonMissing.of()
                    private var inputCachedTokens: JsonField<Long> = JsonMissing.of()
                    private var inputImageTokens: JsonField<Long> = JsonMissing.of()
                    private var inputTextTokens: JsonField<Long> = JsonMissing.of()
                    private var inputUncachedTokens: JsonField<Long> = JsonMissing.of()
                    private var model: JsonField<String> = JsonMissing.of()
                    private var outputAudioTokens: JsonField<Long> = JsonMissing.of()
                    private var outputImageTokens: JsonField<Long> = JsonMissing.of()
                    private var outputTextTokens: JsonField<Long> = JsonMissing.of()
                    private var projectId: JsonField<String> = JsonMissing.of()
                    private var serviceTier: JsonField<String> = JsonMissing.of()
                    private var userId: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(
                        organizationUsageCompletionsResult: OrganizationUsageCompletionsResult
                    ) = apply {
                        inputTokens = organizationUsageCompletionsResult.inputTokens
                        numModelRequests = organizationUsageCompletionsResult.numModelRequests
                        object_ = organizationUsageCompletionsResult.object_
                        outputTokens = organizationUsageCompletionsResult.outputTokens
                        apiKeyId = organizationUsageCompletionsResult.apiKeyId
                        apiSource = organizationUsageCompletionsResult.apiSource
                        batch = organizationUsageCompletionsResult.batch
                        completionWindow = organizationUsageCompletionsResult.completionWindow
                        inputAudioTokens = organizationUsageCompletionsResult.inputAudioTokens
                        inputCacheWrite12hTokens =
                            organizationUsageCompletionsResult.inputCacheWrite12hTokens
                        inputCacheWrite30mTokens =
                            organizationUsageCompletionsResult.inputCacheWrite30mTokens
                        inputCacheWriteTokens =
                            organizationUsageCompletionsResult.inputCacheWriteTokens
                        inputCachedAudioTokens =
                            organizationUsageCompletionsResult.inputCachedAudioTokens
                        inputCachedImageTokens =
                            organizationUsageCompletionsResult.inputCachedImageTokens
                        inputCachedTextTokens =
                            organizationUsageCompletionsResult.inputCachedTextTokens
                        inputCachedTokens = organizationUsageCompletionsResult.inputCachedTokens
                        inputImageTokens = organizationUsageCompletionsResult.inputImageTokens
                        inputTextTokens = organizationUsageCompletionsResult.inputTextTokens
                        inputUncachedTokens = organizationUsageCompletionsResult.inputUncachedTokens
                        model = organizationUsageCompletionsResult.model
                        outputAudioTokens = organizationUsageCompletionsResult.outputAudioTokens
                        outputImageTokens = organizationUsageCompletionsResult.outputImageTokens
                        outputTextTokens = organizationUsageCompletionsResult.outputTextTokens
                        projectId = organizationUsageCompletionsResult.projectId
                        serviceTier = organizationUsageCompletionsResult.serviceTier
                        userId = organizationUsageCompletionsResult.userId
                        additionalProperties =
                            organizationUsageCompletionsResult.additionalProperties.toMutableMap()
                    }

                    /**
                     * The aggregated number of input tokens used, including cached and cache-write
                     * tokens. This includes text, audio, and image tokens. For customers subscribed
                     * to Scale Tier, this includes Scale Tier tokens.
                     */
                    fun inputTokens(inputTokens: Long) = inputTokens(JsonField.of(inputTokens))

                    /**
                     * Sets [Builder.inputTokens] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.inputTokens] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun inputTokens(inputTokens: JsonField<Long>) = apply {
                        this.inputTokens = inputTokens
                    }

                    /** The count of requests made to the model. */
                    fun numModelRequests(numModelRequests: Long) =
                        numModelRequests(JsonField.of(numModelRequests))

                    /**
                     * Sets [Builder.numModelRequests] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.numModelRequests] with a well-typed [Long]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun numModelRequests(numModelRequests: JsonField<Long>) = apply {
                        this.numModelRequests = numModelRequests
                    }

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from("organization.usage.completions.result")
                     * ```
                     *
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun object_(object_: JsonValue) = apply { this.object_ = object_ }

                    /**
                     * The aggregated number of output tokens used across text, audio, and image
                     * outputs. For customers subscribed to Scale Tier, this includes Scale Tier
                     * tokens.
                     */
                    fun outputTokens(outputTokens: Long) = outputTokens(JsonField.of(outputTokens))

                    /**
                     * Sets [Builder.outputTokens] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.outputTokens] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun outputTokens(outputTokens: JsonField<Long>) = apply {
                        this.outputTokens = outputTokens
                    }

                    /**
                     * When `group_by=api_key_id`, this field provides the API key ID of the grouped
                     * usage result.
                     */
                    fun apiKeyId(apiKeyId: String?) = apiKeyId(JsonField.ofNullable(apiKeyId))

                    /** Alias for calling [Builder.apiKeyId] with `apiKeyId.orElse(null)`. */
                    fun apiKeyId(apiKeyId: Optional<String>) = apiKeyId(apiKeyId.getOrNull())

                    /**
                     * Sets [Builder.apiKeyId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.apiKeyId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun apiKeyId(apiKeyId: JsonField<String>) = apply { this.apiKeyId = apiKeyId }

                    /**
                     * When grouped by `api_source`, `agents_api` identifies attributed Agents API
                     * activity and `unlabeled` includes all records without published source
                     * attribution, including historical and unknown origins. Unlabeled does not
                     * imply direct API usage. Without source grouping, this field is null.
                     */
                    fun apiSource(apiSource: ApiSource?) =
                        apiSource(JsonField.ofNullable(apiSource))

                    /** Alias for calling [Builder.apiSource] with `apiSource.orElse(null)`. */
                    fun apiSource(apiSource: Optional<ApiSource>) = apiSource(apiSource.getOrNull())

                    /**
                     * Sets [Builder.apiSource] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.apiSource] with a well-typed [ApiSource]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun apiSource(apiSource: JsonField<ApiSource>) = apply {
                        this.apiSource = apiSource
                    }

                    /**
                     * When `group_by=batch`, this field tells whether the grouped usage result is
                     * batch or not.
                     */
                    fun batch(batch: Boolean?) = batch(JsonField.ofNullable(batch))

                    /**
                     * Alias for [Builder.batch].
                     *
                     * This unboxed primitive overload exists for backwards compatibility.
                     */
                    fun batch(batch: Boolean) = batch(batch as Boolean?)

                    /** Alias for calling [Builder.batch] with `batch.orElse(null)`. */
                    fun batch(batch: Optional<Boolean>) = batch(batch.getOrNull())

                    /**
                     * Sets [Builder.batch] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.batch] with a well-typed [Boolean] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun batch(batch: JsonField<Boolean>) = apply { this.batch = batch }

                    fun completionWindow(completionWindow: CompletionWindow?) =
                        completionWindow(JsonField.ofNullable(completionWindow))

                    /**
                     * Alias for calling [Builder.completionWindow] with
                     * `completionWindow.orElse(null)`.
                     */
                    fun completionWindow(completionWindow: Optional<CompletionWindow>) =
                        completionWindow(completionWindow.getOrNull())

                    /**
                     * Sets [Builder.completionWindow] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.completionWindow] with a well-typed
                     * [CompletionWindow] value instead. This method is primarily for setting the
                     * field to an undocumented or not yet supported value.
                     */
                    fun completionWindow(completionWindow: JsonField<CompletionWindow>) = apply {
                        this.completionWindow = completionWindow
                    }

                    /** The aggregated number of uncached audio input tokens used. */
                    fun inputAudioTokens(inputAudioTokens: Long) =
                        inputAudioTokens(JsonField.of(inputAudioTokens))

                    /**
                     * Sets [Builder.inputAudioTokens] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.inputAudioTokens] with a well-typed [Long]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun inputAudioTokens(inputAudioTokens: JsonField<Long>) = apply {
                        this.inputAudioTokens = inputAudioTokens
                    }

                    /**
                     * The aggregated number of input tokens written to the cache with a 12-hour
                     * retention period.
                     */
                    fun inputCacheWrite12hTokens(inputCacheWrite12hTokens: Long) =
                        inputCacheWrite12hTokens(JsonField.of(inputCacheWrite12hTokens))

                    /**
                     * Sets [Builder.inputCacheWrite12hTokens] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.inputCacheWrite12hTokens] with a well-typed
                     * [Long] value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun inputCacheWrite12hTokens(inputCacheWrite12hTokens: JsonField<Long>) =
                        apply {
                            this.inputCacheWrite12hTokens = inputCacheWrite12hTokens
                        }

                    /**
                     * The aggregated number of input tokens written to the cache with a 30-minute
                     * retention period. May be absent or null for older responses.
                     */
                    fun inputCacheWrite30mTokens(inputCacheWrite30mTokens: Long?) =
                        inputCacheWrite30mTokens(JsonField.ofNullable(inputCacheWrite30mTokens))

                    /**
                     * Alias for [Builder.inputCacheWrite30mTokens].
                     *
                     * This unboxed primitive overload exists for backwards compatibility.
                     */
                    fun inputCacheWrite30mTokens(inputCacheWrite30mTokens: Long) =
                        inputCacheWrite30mTokens(inputCacheWrite30mTokens as Long?)

                    /**
                     * Alias for calling [Builder.inputCacheWrite30mTokens] with
                     * `inputCacheWrite30mTokens.orElse(null)`.
                     */
                    fun inputCacheWrite30mTokens(inputCacheWrite30mTokens: Optional<Long>) =
                        inputCacheWrite30mTokens(inputCacheWrite30mTokens.getOrNull())

                    /**
                     * Sets [Builder.inputCacheWrite30mTokens] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.inputCacheWrite30mTokens] with a well-typed
                     * [Long] value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun inputCacheWrite30mTokens(inputCacheWrite30mTokens: JsonField<Long>) =
                        apply {
                            this.inputCacheWrite30mTokens = inputCacheWrite30mTokens
                        }

                    /**
                     * The aggregated number of input tokens written to the cache across 30-minute
                     * and 12-hour retention periods.
                     */
                    fun inputCacheWriteTokens(inputCacheWriteTokens: Long) =
                        inputCacheWriteTokens(JsonField.of(inputCacheWriteTokens))

                    /**
                     * Sets [Builder.inputCacheWriteTokens] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.inputCacheWriteTokens] with a well-typed
                     * [Long] value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun inputCacheWriteTokens(inputCacheWriteTokens: JsonField<Long>) = apply {
                        this.inputCacheWriteTokens = inputCacheWriteTokens
                    }

                    /** The aggregated number of cached audio input tokens used. */
                    fun inputCachedAudioTokens(inputCachedAudioTokens: Long) =
                        inputCachedAudioTokens(JsonField.of(inputCachedAudioTokens))

                    /**
                     * Sets [Builder.inputCachedAudioTokens] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.inputCachedAudioTokens] with a well-typed
                     * [Long] value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun inputCachedAudioTokens(inputCachedAudioTokens: JsonField<Long>) = apply {
                        this.inputCachedAudioTokens = inputCachedAudioTokens
                    }

                    /** The aggregated number of cached image input tokens used. */
                    fun inputCachedImageTokens(inputCachedImageTokens: Long) =
                        inputCachedImageTokens(JsonField.of(inputCachedImageTokens))

                    /**
                     * Sets [Builder.inputCachedImageTokens] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.inputCachedImageTokens] with a well-typed
                     * [Long] value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun inputCachedImageTokens(inputCachedImageTokens: JsonField<Long>) = apply {
                        this.inputCachedImageTokens = inputCachedImageTokens
                    }

                    /** The aggregated number of cached text input tokens used. */
                    fun inputCachedTextTokens(inputCachedTextTokens: Long) =
                        inputCachedTextTokens(JsonField.of(inputCachedTextTokens))

                    /**
                     * Sets [Builder.inputCachedTextTokens] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.inputCachedTextTokens] with a well-typed
                     * [Long] value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun inputCachedTextTokens(inputCachedTextTokens: JsonField<Long>) = apply {
                        this.inputCachedTextTokens = inputCachedTextTokens
                    }

                    /**
                     * The aggregated number of cached input tokens used across text, audio, and
                     * image inputs. For customers subscribed to Scale Tier, this includes Scale
                     * Tier tokens.
                     */
                    fun inputCachedTokens(inputCachedTokens: Long) =
                        inputCachedTokens(JsonField.of(inputCachedTokens))

                    /**
                     * Sets [Builder.inputCachedTokens] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.inputCachedTokens] with a well-typed [Long]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun inputCachedTokens(inputCachedTokens: JsonField<Long>) = apply {
                        this.inputCachedTokens = inputCachedTokens
                    }

                    /** The aggregated number of uncached image input tokens used. */
                    fun inputImageTokens(inputImageTokens: Long) =
                        inputImageTokens(JsonField.of(inputImageTokens))

                    /**
                     * Sets [Builder.inputImageTokens] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.inputImageTokens] with a well-typed [Long]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun inputImageTokens(inputImageTokens: JsonField<Long>) = apply {
                        this.inputImageTokens = inputImageTokens
                    }

                    /**
                     * The aggregated number of uncached text input tokens used, excluding
                     * cache-write tokens.
                     */
                    fun inputTextTokens(inputTextTokens: Long) =
                        inputTextTokens(JsonField.of(inputTextTokens))

                    /**
                     * Sets [Builder.inputTextTokens] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.inputTextTokens] with a well-typed [Long]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun inputTextTokens(inputTextTokens: JsonField<Long>) = apply {
                        this.inputTextTokens = inputTextTokens
                    }

                    /**
                     * The aggregated number of uncached input tokens used across text, audio, and
                     * image inputs, excluding cache-write tokens.
                     */
                    fun inputUncachedTokens(inputUncachedTokens: Long) =
                        inputUncachedTokens(JsonField.of(inputUncachedTokens))

                    /**
                     * Sets [Builder.inputUncachedTokens] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.inputUncachedTokens] with a well-typed
                     * [Long] value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun inputUncachedTokens(inputUncachedTokens: JsonField<Long>) = apply {
                        this.inputUncachedTokens = inputUncachedTokens
                    }

                    /**
                     * When `group_by=model`, this field provides the model name of the grouped
                     * usage result.
                     */
                    fun model(model: String?) = model(JsonField.ofNullable(model))

                    /** Alias for calling [Builder.model] with `model.orElse(null)`. */
                    fun model(model: Optional<String>) = model(model.getOrNull())

                    /**
                     * Sets [Builder.model] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.model] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun model(model: JsonField<String>) = apply { this.model = model }

                    /** The aggregated number of audio output tokens used. */
                    fun outputAudioTokens(outputAudioTokens: Long) =
                        outputAudioTokens(JsonField.of(outputAudioTokens))

                    /**
                     * Sets [Builder.outputAudioTokens] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.outputAudioTokens] with a well-typed [Long]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun outputAudioTokens(outputAudioTokens: JsonField<Long>) = apply {
                        this.outputAudioTokens = outputAudioTokens
                    }

                    /** The aggregated number of image output tokens used. */
                    fun outputImageTokens(outputImageTokens: Long) =
                        outputImageTokens(JsonField.of(outputImageTokens))

                    /**
                     * Sets [Builder.outputImageTokens] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.outputImageTokens] with a well-typed [Long]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun outputImageTokens(outputImageTokens: JsonField<Long>) = apply {
                        this.outputImageTokens = outputImageTokens
                    }

                    /** The aggregated number of text output tokens used. */
                    fun outputTextTokens(outputTextTokens: Long) =
                        outputTextTokens(JsonField.of(outputTextTokens))

                    /**
                     * Sets [Builder.outputTextTokens] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.outputTextTokens] with a well-typed [Long]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun outputTextTokens(outputTextTokens: JsonField<Long>) = apply {
                        this.outputTextTokens = outputTextTokens
                    }

                    /**
                     * When `group_by=project_id`, this field provides the project ID of the grouped
                     * usage result.
                     */
                    fun projectId(projectId: String?) = projectId(JsonField.ofNullable(projectId))

                    /** Alias for calling [Builder.projectId] with `projectId.orElse(null)`. */
                    fun projectId(projectId: Optional<String>) = projectId(projectId.getOrNull())

                    /**
                     * Sets [Builder.projectId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.projectId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun projectId(projectId: JsonField<String>) = apply {
                        this.projectId = projectId
                    }

                    /**
                     * When `group_by=service_tier`, this field provides the service tier of the
                     * grouped usage result.
                     */
                    fun serviceTier(serviceTier: String?) =
                        serviceTier(JsonField.ofNullable(serviceTier))

                    /** Alias for calling [Builder.serviceTier] with `serviceTier.orElse(null)`. */
                    fun serviceTier(serviceTier: Optional<String>) =
                        serviceTier(serviceTier.getOrNull())

                    /**
                     * Sets [Builder.serviceTier] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.serviceTier] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun serviceTier(serviceTier: JsonField<String>) = apply {
                        this.serviceTier = serviceTier
                    }

                    /**
                     * When `group_by=user_id`, this field provides the user ID of the grouped usage
                     * result.
                     */
                    fun userId(userId: String?) = userId(JsonField.ofNullable(userId))

                    /** Alias for calling [Builder.userId] with `userId.orElse(null)`. */
                    fun userId(userId: Optional<String>) = userId(userId.getOrNull())

                    /**
                     * Sets [Builder.userId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.userId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun userId(userId: JsonField<String>) = apply { this.userId = userId }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [OrganizationUsageCompletionsResult].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .inputTokens()
                     * .numModelRequests()
                     * .outputTokens()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): OrganizationUsageCompletionsResult =
                        OrganizationUsageCompletionsResult(
                            checkRequired("inputTokens", inputTokens),
                            checkRequired("numModelRequests", numModelRequests),
                            object_,
                            checkRequired("outputTokens", outputTokens),
                            apiKeyId,
                            apiSource,
                            batch,
                            completionWindow,
                            inputAudioTokens,
                            inputCacheWrite12hTokens,
                            inputCacheWrite30mTokens,
                            inputCacheWriteTokens,
                            inputCachedAudioTokens,
                            inputCachedImageTokens,
                            inputCachedTextTokens,
                            inputCachedTokens,
                            inputImageTokens,
                            inputTextTokens,
                            inputUncachedTokens,
                            model,
                            outputAudioTokens,
                            outputImageTokens,
                            outputTextTokens,
                            projectId,
                            serviceTier,
                            userId,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): OrganizationUsageCompletionsResult = apply {
                    if (validated) {
                        return@apply
                    }

                    inputTokensOrThrow()
                    numModelRequestsOrThrow()
                    object_OrThrow()
                    outputTokensOrThrow()
                    apiKeyId()
                    apiSource().ifPresent { it.validate() }
                    batch()
                    completionWindow().ifPresent { it.validate() }
                    inputAudioTokens()
                    inputCacheWrite12hTokens()
                    inputCacheWrite30mTokens()
                    inputCacheWriteTokens()
                    inputCachedAudioTokens()
                    inputCachedImageTokens()
                    inputCachedTextTokens()
                    inputCachedTokens()
                    inputImageTokens()
                    inputTextTokens()
                    inputUncachedTokens()
                    model()
                    outputAudioTokens()
                    outputImageTokens()
                    outputTextTokens()
                    projectId()
                    serviceTier()
                    userId()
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
                @JvmSynthetic
                internal fun validity(): Int =
                    (if (inputTokens.asKnown().isPresent) 1 else 0) +
                        (if (numModelRequests.asKnown().isPresent) 1 else 0) +
                        object_.let {
                            if (it == JsonValue.from("organization.usage.completions.result")) 1
                            else 0
                        } +
                        (if (outputTokens.asKnown().isPresent) 1 else 0) +
                        (if (apiKeyId.asKnown().isPresent) 1 else 0) +
                        (apiSource.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (batch.asKnown().isPresent) 1 else 0) +
                        (completionWindow.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (inputAudioTokens.asKnown().isPresent) 1 else 0) +
                        (if (inputCacheWrite12hTokens.asKnown().isPresent) 1 else 0) +
                        (if (inputCacheWrite30mTokens.asKnown().isPresent) 1 else 0) +
                        (if (inputCacheWriteTokens.asKnown().isPresent) 1 else 0) +
                        (if (inputCachedAudioTokens.asKnown().isPresent) 1 else 0) +
                        (if (inputCachedImageTokens.asKnown().isPresent) 1 else 0) +
                        (if (inputCachedTextTokens.asKnown().isPresent) 1 else 0) +
                        (if (inputCachedTokens.asKnown().isPresent) 1 else 0) +
                        (if (inputImageTokens.asKnown().isPresent) 1 else 0) +
                        (if (inputTextTokens.asKnown().isPresent) 1 else 0) +
                        (if (inputUncachedTokens.asKnown().isPresent) 1 else 0) +
                        (if (model.asKnown().isPresent) 1 else 0) +
                        (if (outputAudioTokens.asKnown().isPresent) 1 else 0) +
                        (if (outputImageTokens.asKnown().isPresent) 1 else 0) +
                        (if (outputTextTokens.asKnown().isPresent) 1 else 0) +
                        (if (projectId.asKnown().isPresent) 1 else 0) +
                        (if (serviceTier.asKnown().isPresent) 1 else 0) +
                        (if (userId.asKnown().isPresent) 1 else 0)

                /**
                 * When grouped by `api_source`, `agents_api` identifies attributed Agents API
                 * activity and `unlabeled` includes all records without published source
                 * attribution, including historical and unknown origins. Unlabeled does not imply
                 * direct API usage. Without source grouping, this field is null.
                 */
                class ApiSource
                @JsonCreator
                private constructor(private val value: JsonField<String>) : Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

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
                     * An enum containing [ApiSource]'s known values, as well as an [_UNKNOWN]
                     * member.
                     *
                     * An instance of [ApiSource] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        AGENTS_API,
                        UNLABELED,
                        /**
                         * An enum member indicating that [ApiSource] was instantiated with an
                         * unknown value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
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
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws OpenAIInvalidDataException if this class instance's value is a not a
                     *   known member.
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
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws OpenAIInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            OpenAIInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws OpenAIInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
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
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is ApiSource && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                class CompletionWindow
                @JsonCreator
                private constructor(private val value: JsonField<String>) : Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val _2H = of("2h")

                        @JvmField val _8H = of("8h")

                        @JvmField val UNLABELED = of("unlabeled")

                        @JvmStatic fun of(value: String) = CompletionWindow(JsonField.of(value))
                    }

                    /** An enum containing [CompletionWindow]'s known values. */
                    enum class Known {
                        _2H,
                        _8H,
                        UNLABELED,
                    }

                    /**
                     * An enum containing [CompletionWindow]'s known values, as well as an
                     * [_UNKNOWN] member.
                     *
                     * An instance of [CompletionWindow] can contain an unknown value in a couple of
                     * cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        _2H,
                        _8H,
                        UNLABELED,
                        /**
                         * An enum member indicating that [CompletionWindow] was instantiated with
                         * an unknown value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            _2H -> Value._2H
                            _8H -> Value._8H
                            UNLABELED -> Value.UNLABELED
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws OpenAIInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            _2H -> Known._2H
                            _8H -> Known._8H
                            UNLABELED -> Known.UNLABELED
                            else ->
                                throw OpenAIInvalidDataException("Unknown CompletionWindow: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws OpenAIInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            OpenAIInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws OpenAIInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): CompletionWindow = apply {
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
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is CompletionWindow && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is OrganizationUsageCompletionsResult &&
                        inputTokens == other.inputTokens &&
                        numModelRequests == other.numModelRequests &&
                        object_ == other.object_ &&
                        outputTokens == other.outputTokens &&
                        apiKeyId == other.apiKeyId &&
                        apiSource == other.apiSource &&
                        batch == other.batch &&
                        completionWindow == other.completionWindow &&
                        inputAudioTokens == other.inputAudioTokens &&
                        inputCacheWrite12hTokens == other.inputCacheWrite12hTokens &&
                        inputCacheWrite30mTokens == other.inputCacheWrite30mTokens &&
                        inputCacheWriteTokens == other.inputCacheWriteTokens &&
                        inputCachedAudioTokens == other.inputCachedAudioTokens &&
                        inputCachedImageTokens == other.inputCachedImageTokens &&
                        inputCachedTextTokens == other.inputCachedTextTokens &&
                        inputCachedTokens == other.inputCachedTokens &&
                        inputImageTokens == other.inputImageTokens &&
                        inputTextTokens == other.inputTextTokens &&
                        inputUncachedTokens == other.inputUncachedTokens &&
                        model == other.model &&
                        outputAudioTokens == other.outputAudioTokens &&
                        outputImageTokens == other.outputImageTokens &&
                        outputTextTokens == other.outputTextTokens &&
                        projectId == other.projectId &&
                        serviceTier == other.serviceTier &&
                        userId == other.userId &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(
                        inputTokens,
                        numModelRequests,
                        object_,
                        outputTokens,
                        apiKeyId,
                        apiSource,
                        batch,
                        completionWindow,
                        inputAudioTokens,
                        inputCacheWrite12hTokens,
                        inputCacheWrite30mTokens,
                        inputCacheWriteTokens,
                        inputCachedAudioTokens,
                        inputCachedImageTokens,
                        inputCachedTextTokens,
                        inputCachedTokens,
                        inputImageTokens,
                        inputTextTokens,
                        inputUncachedTokens,
                        model,
                        outputAudioTokens,
                        outputImageTokens,
                        outputTextTokens,
                        projectId,
                        serviceTier,
                        userId,
                        additionalProperties,
                    )
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "OrganizationUsageCompletionsResult{inputTokens=$inputTokens, numModelRequests=$numModelRequests, object_=$object_, outputTokens=$outputTokens, apiKeyId=$apiKeyId, apiSource=$apiSource, batch=$batch, completionWindow=$completionWindow, inputAudioTokens=$inputAudioTokens, inputCacheWrite12hTokens=$inputCacheWrite12hTokens, inputCacheWrite30mTokens=$inputCacheWrite30mTokens, inputCacheWriteTokens=$inputCacheWriteTokens, inputCachedAudioTokens=$inputCachedAudioTokens, inputCachedImageTokens=$inputCachedImageTokens, inputCachedTextTokens=$inputCachedTextTokens, inputCachedTokens=$inputCachedTokens, inputImageTokens=$inputImageTokens, inputTextTokens=$inputTextTokens, inputUncachedTokens=$inputUncachedTokens, model=$model, outputAudioTokens=$outputAudioTokens, outputImageTokens=$outputImageTokens, outputTextTokens=$outputTextTokens, projectId=$projectId, serviceTier=$serviceTier, userId=$userId, additionalProperties=$additionalProperties}"
            }

            /** The aggregated embeddings usage details of the specific time bucket. */
            class OrganizationUsageEmbeddingsResult
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val inputTokens: JsonField<Long>,
                private val numModelRequests: JsonField<Long>,
                private val object_: JsonValue,
                private val apiKeyId: JsonField<String>,
                private val model: JsonField<String>,
                private val projectId: JsonField<String>,
                private val userId: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("input_tokens")
                    @ExcludeMissing
                    inputTokens: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("num_model_requests")
                    @ExcludeMissing
                    numModelRequests: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
                    @JsonProperty("api_key_id")
                    @ExcludeMissing
                    apiKeyId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("model")
                    @ExcludeMissing
                    model: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("project_id")
                    @ExcludeMissing
                    projectId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("user_id")
                    @ExcludeMissing
                    userId: JsonField<String> = JsonMissing.of(),
                ) : this(
                    inputTokens,
                    numModelRequests,
                    object_,
                    apiKeyId,
                    model,
                    projectId,
                    userId,
                    mutableMapOf(),
                )

                /**
                 * The aggregated number of input tokens used. The schema requires this property.
                 * Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun inputTokens(): java.util.Optional<Long> =
                    inputTokens.getOptional("input_tokens")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun inputTokensOrThrow(): Long = inputTokens.getRequired("input_tokens")

                /**
                 * The count of requests made to the model. The schema requires this property.
                 * Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun numModelRequests(): java.util.Optional<Long> =
                    numModelRequests.getOptional("num_model_requests")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun numModelRequestsOrThrow(): Long =
                    numModelRequests.getRequired("num_model_requests")

                /**
                 * The schema requires this property. Returns empty if the JSON property is missing
                 * or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun object_(): java.util.Optional<JsonValue> {
                    val raw = object_
                    return when {
                        raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                        !(raw == JsonValue.from("organization.usage.embeddings.result")) ->
                            throw OpenAIInvalidDataException("`object` is invalid")
                        else -> java.util.Optional.of(raw)
                    }
                }

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun object_OrThrow(): JsonValue =
                    object_().orElseGet { object_.getRequired("object") }

                @JsonProperty("object")
                @ExcludeMissing
                fun _object_(): JsonField<JsonValue> = object_

                /**
                 * When `group_by=api_key_id`, this field provides the API key ID of the grouped
                 * usage result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun apiKeyId(): java.util.Optional<String> = apiKeyId.getOptional("api_key_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun apiKeyIdOrThrow(): String = apiKeyId.getRequired("api_key_id")

                /**
                 * When grouped by `model`, the resolved model identifier for this usage bucket. It
                 * can differ from the alias used in the request. Otherwise this field is null.
                 * Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun model(): java.util.Optional<String> = model.getOptional("model")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun modelOrThrow(): String = model.getRequired("model")

                /**
                 * When `group_by=project_id`, this field provides the project ID of the grouped
                 * usage result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun projectId(): java.util.Optional<String> = projectId.getOptional("project_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun projectIdOrThrow(): String = projectId.getRequired("project_id")

                /**
                 * When `group_by=user_id`, this field provides the user ID of the grouped usage
                 * result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun userId(): java.util.Optional<String> = userId.getOptional("user_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun userIdOrThrow(): String = userId.getRequired("user_id")

                /**
                 * Returns the raw JSON value of [inputTokens].
                 *
                 * Unlike [inputTokens], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("input_tokens")
                @ExcludeMissing
                fun _inputTokens(): JsonField<Long> = inputTokens

                /**
                 * Returns the raw JSON value of [numModelRequests].
                 *
                 * Unlike [numModelRequests], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("num_model_requests")
                @ExcludeMissing
                fun _numModelRequests(): JsonField<Long> = numModelRequests

                /**
                 * Returns the raw JSON value of [apiKeyId].
                 *
                 * Unlike [apiKeyId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("api_key_id")
                @ExcludeMissing
                fun _apiKeyId(): JsonField<String> = apiKeyId

                /**
                 * Returns the raw JSON value of [model].
                 *
                 * Unlike [model], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<String> = model

                /**
                 * Returns the raw JSON value of [projectId].
                 *
                 * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("project_id")
                @ExcludeMissing
                fun _projectId(): JsonField<String> = projectId

                /**
                 * Returns the raw JSON value of [userId].
                 *
                 * Unlike [userId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("user_id") @ExcludeMissing fun _userId(): JsonField<String> = userId

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                /**
                 * Returns an immutable snapshot of all present JSON properties, including declared
                 * and additional properties.
                 *
                 * Keys use their JSON names. Declared properties take precedence over additional
                 * properties with the same name. Missing properties are omitted, while explicit
                 * nulls and unrecognized values are preserved.
                 */
                fun _allProperties(): Map<String, JsonValue> =
                    collectAllProperties(
                        additionalProperties,
                        "input_tokens" to this.inputTokens,
                        "num_model_requests" to this.numModelRequests,
                        "object" to this.object_,
                        "api_key_id" to this.apiKeyId,
                        "model" to this.model,
                        "project_id" to this.projectId,
                        "user_id" to this.userId,
                    )

                @JvmSynthetic
                internal fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                @JsonAnyGetter
                @ExcludeMissing
                private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of
                     * [OrganizationUsageEmbeddingsResult].
                     *
                     * The following fields are required:
                     * ```java
                     * .inputTokens()
                     * .numModelRequests()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [OrganizationUsageEmbeddingsResult]. */
                class Builder internal constructor() {

                    private var inputTokens: JsonField<Long>? = null
                    private var numModelRequests: JsonField<Long>? = null
                    private var object_: JsonValue =
                        JsonValue.from("organization.usage.embeddings.result")
                    private var apiKeyId: JsonField<String> = JsonMissing.of()
                    private var model: JsonField<String> = JsonMissing.of()
                    private var projectId: JsonField<String> = JsonMissing.of()
                    private var userId: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(
                        organizationUsageEmbeddingsResult: OrganizationUsageEmbeddingsResult
                    ) = apply {
                        inputTokens = organizationUsageEmbeddingsResult.inputTokens
                        numModelRequests = organizationUsageEmbeddingsResult.numModelRequests
                        object_ = organizationUsageEmbeddingsResult.object_
                        apiKeyId = organizationUsageEmbeddingsResult.apiKeyId
                        model = organizationUsageEmbeddingsResult.model
                        projectId = organizationUsageEmbeddingsResult.projectId
                        userId = organizationUsageEmbeddingsResult.userId
                        additionalProperties =
                            organizationUsageEmbeddingsResult.additionalProperties.toMutableMap()
                    }

                    /** The aggregated number of input tokens used. */
                    fun inputTokens(inputTokens: Long) = inputTokens(JsonField.of(inputTokens))

                    /**
                     * Sets [Builder.inputTokens] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.inputTokens] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun inputTokens(inputTokens: JsonField<Long>) = apply {
                        this.inputTokens = inputTokens
                    }

                    /** The count of requests made to the model. */
                    fun numModelRequests(numModelRequests: Long) =
                        numModelRequests(JsonField.of(numModelRequests))

                    /**
                     * Sets [Builder.numModelRequests] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.numModelRequests] with a well-typed [Long]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun numModelRequests(numModelRequests: JsonField<Long>) = apply {
                        this.numModelRequests = numModelRequests
                    }

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from("organization.usage.embeddings.result")
                     * ```
                     *
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun object_(object_: JsonValue) = apply { this.object_ = object_ }

                    /**
                     * When `group_by=api_key_id`, this field provides the API key ID of the grouped
                     * usage result.
                     */
                    fun apiKeyId(apiKeyId: String?) = apiKeyId(JsonField.ofNullable(apiKeyId))

                    /** Alias for calling [Builder.apiKeyId] with `apiKeyId.orElse(null)`. */
                    fun apiKeyId(apiKeyId: Optional<String>) = apiKeyId(apiKeyId.getOrNull())

                    /**
                     * Sets [Builder.apiKeyId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.apiKeyId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun apiKeyId(apiKeyId: JsonField<String>) = apply { this.apiKeyId = apiKeyId }

                    /**
                     * When grouped by `model`, the resolved model identifier for this usage bucket.
                     * It can differ from the alias used in the request. Otherwise this field is
                     * null.
                     */
                    fun model(model: String?) = model(JsonField.ofNullable(model))

                    /** Alias for calling [Builder.model] with `model.orElse(null)`. */
                    fun model(model: Optional<String>) = model(model.getOrNull())

                    /**
                     * Sets [Builder.model] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.model] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun model(model: JsonField<String>) = apply { this.model = model }

                    /**
                     * When `group_by=project_id`, this field provides the project ID of the grouped
                     * usage result.
                     */
                    fun projectId(projectId: String?) = projectId(JsonField.ofNullable(projectId))

                    /** Alias for calling [Builder.projectId] with `projectId.orElse(null)`. */
                    fun projectId(projectId: Optional<String>) = projectId(projectId.getOrNull())

                    /**
                     * Sets [Builder.projectId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.projectId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun projectId(projectId: JsonField<String>) = apply {
                        this.projectId = projectId
                    }

                    /**
                     * When `group_by=user_id`, this field provides the user ID of the grouped usage
                     * result.
                     */
                    fun userId(userId: String?) = userId(JsonField.ofNullable(userId))

                    /** Alias for calling [Builder.userId] with `userId.orElse(null)`. */
                    fun userId(userId: Optional<String>) = userId(userId.getOrNull())

                    /**
                     * Sets [Builder.userId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.userId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun userId(userId: JsonField<String>) = apply { this.userId = userId }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [OrganizationUsageEmbeddingsResult].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .inputTokens()
                     * .numModelRequests()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): OrganizationUsageEmbeddingsResult =
                        OrganizationUsageEmbeddingsResult(
                            checkRequired("inputTokens", inputTokens),
                            checkRequired("numModelRequests", numModelRequests),
                            object_,
                            apiKeyId,
                            model,
                            projectId,
                            userId,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): OrganizationUsageEmbeddingsResult = apply {
                    if (validated) {
                        return@apply
                    }

                    inputTokensOrThrow()
                    numModelRequestsOrThrow()
                    object_OrThrow()
                    apiKeyId()
                    model()
                    projectId()
                    userId()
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
                @JvmSynthetic
                internal fun validity(): Int =
                    (if (inputTokens.asKnown().isPresent) 1 else 0) +
                        (if (numModelRequests.asKnown().isPresent) 1 else 0) +
                        object_.let {
                            if (it == JsonValue.from("organization.usage.embeddings.result")) 1
                            else 0
                        } +
                        (if (apiKeyId.asKnown().isPresent) 1 else 0) +
                        (if (model.asKnown().isPresent) 1 else 0) +
                        (if (projectId.asKnown().isPresent) 1 else 0) +
                        (if (userId.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is OrganizationUsageEmbeddingsResult &&
                        inputTokens == other.inputTokens &&
                        numModelRequests == other.numModelRequests &&
                        object_ == other.object_ &&
                        apiKeyId == other.apiKeyId &&
                        model == other.model &&
                        projectId == other.projectId &&
                        userId == other.userId &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(
                        inputTokens,
                        numModelRequests,
                        object_,
                        apiKeyId,
                        model,
                        projectId,
                        userId,
                        additionalProperties,
                    )
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "OrganizationUsageEmbeddingsResult{inputTokens=$inputTokens, numModelRequests=$numModelRequests, object_=$object_, apiKeyId=$apiKeyId, model=$model, projectId=$projectId, userId=$userId, additionalProperties=$additionalProperties}"
            }

            /** The aggregated moderations usage details of the specific time bucket. */
            class OrganizationUsageModerationsResult
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val inputTokens: JsonField<Long>,
                private val numModelRequests: JsonField<Long>,
                private val object_: JsonValue,
                private val apiKeyId: JsonField<String>,
                private val model: JsonField<String>,
                private val projectId: JsonField<String>,
                private val userId: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("input_tokens")
                    @ExcludeMissing
                    inputTokens: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("num_model_requests")
                    @ExcludeMissing
                    numModelRequests: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
                    @JsonProperty("api_key_id")
                    @ExcludeMissing
                    apiKeyId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("model")
                    @ExcludeMissing
                    model: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("project_id")
                    @ExcludeMissing
                    projectId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("user_id")
                    @ExcludeMissing
                    userId: JsonField<String> = JsonMissing.of(),
                ) : this(
                    inputTokens,
                    numModelRequests,
                    object_,
                    apiKeyId,
                    model,
                    projectId,
                    userId,
                    mutableMapOf(),
                )

                /**
                 * The aggregated number of input tokens used. The schema requires this property.
                 * Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun inputTokens(): java.util.Optional<Long> =
                    inputTokens.getOptional("input_tokens")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun inputTokensOrThrow(): Long = inputTokens.getRequired("input_tokens")

                /**
                 * The count of requests made to the model. The schema requires this property.
                 * Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun numModelRequests(): java.util.Optional<Long> =
                    numModelRequests.getOptional("num_model_requests")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun numModelRequestsOrThrow(): Long =
                    numModelRequests.getRequired("num_model_requests")

                /**
                 * The schema requires this property. Returns empty if the JSON property is missing
                 * or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun object_(): java.util.Optional<JsonValue> {
                    val raw = object_
                    return when {
                        raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                        !(raw == JsonValue.from("organization.usage.moderations.result")) ->
                            throw OpenAIInvalidDataException("`object` is invalid")
                        else -> java.util.Optional.of(raw)
                    }
                }

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun object_OrThrow(): JsonValue =
                    object_().orElseGet { object_.getRequired("object") }

                @JsonProperty("object")
                @ExcludeMissing
                fun _object_(): JsonField<JsonValue> = object_

                /**
                 * When `group_by=api_key_id`, this field provides the API key ID of the grouped
                 * usage result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun apiKeyId(): java.util.Optional<String> = apiKeyId.getOptional("api_key_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun apiKeyIdOrThrow(): String = apiKeyId.getRequired("api_key_id")

                /**
                 * When grouped by `model`, the resolved model identifier for this usage bucket. It
                 * can differ from the alias used in the request. Otherwise this field is null.
                 * Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun model(): java.util.Optional<String> = model.getOptional("model")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun modelOrThrow(): String = model.getRequired("model")

                /**
                 * When `group_by=project_id`, this field provides the project ID of the grouped
                 * usage result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun projectId(): java.util.Optional<String> = projectId.getOptional("project_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun projectIdOrThrow(): String = projectId.getRequired("project_id")

                /**
                 * When `group_by=user_id`, this field provides the user ID of the grouped usage
                 * result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun userId(): java.util.Optional<String> = userId.getOptional("user_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun userIdOrThrow(): String = userId.getRequired("user_id")

                /**
                 * Returns the raw JSON value of [inputTokens].
                 *
                 * Unlike [inputTokens], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("input_tokens")
                @ExcludeMissing
                fun _inputTokens(): JsonField<Long> = inputTokens

                /**
                 * Returns the raw JSON value of [numModelRequests].
                 *
                 * Unlike [numModelRequests], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("num_model_requests")
                @ExcludeMissing
                fun _numModelRequests(): JsonField<Long> = numModelRequests

                /**
                 * Returns the raw JSON value of [apiKeyId].
                 *
                 * Unlike [apiKeyId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("api_key_id")
                @ExcludeMissing
                fun _apiKeyId(): JsonField<String> = apiKeyId

                /**
                 * Returns the raw JSON value of [model].
                 *
                 * Unlike [model], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<String> = model

                /**
                 * Returns the raw JSON value of [projectId].
                 *
                 * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("project_id")
                @ExcludeMissing
                fun _projectId(): JsonField<String> = projectId

                /**
                 * Returns the raw JSON value of [userId].
                 *
                 * Unlike [userId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("user_id") @ExcludeMissing fun _userId(): JsonField<String> = userId

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                /**
                 * Returns an immutable snapshot of all present JSON properties, including declared
                 * and additional properties.
                 *
                 * Keys use their JSON names. Declared properties take precedence over additional
                 * properties with the same name. Missing properties are omitted, while explicit
                 * nulls and unrecognized values are preserved.
                 */
                fun _allProperties(): Map<String, JsonValue> =
                    collectAllProperties(
                        additionalProperties,
                        "input_tokens" to this.inputTokens,
                        "num_model_requests" to this.numModelRequests,
                        "object" to this.object_,
                        "api_key_id" to this.apiKeyId,
                        "model" to this.model,
                        "project_id" to this.projectId,
                        "user_id" to this.userId,
                    )

                @JvmSynthetic
                internal fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                @JsonAnyGetter
                @ExcludeMissing
                private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of
                     * [OrganizationUsageModerationsResult].
                     *
                     * The following fields are required:
                     * ```java
                     * .inputTokens()
                     * .numModelRequests()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [OrganizationUsageModerationsResult]. */
                class Builder internal constructor() {

                    private var inputTokens: JsonField<Long>? = null
                    private var numModelRequests: JsonField<Long>? = null
                    private var object_: JsonValue =
                        JsonValue.from("organization.usage.moderations.result")
                    private var apiKeyId: JsonField<String> = JsonMissing.of()
                    private var model: JsonField<String> = JsonMissing.of()
                    private var projectId: JsonField<String> = JsonMissing.of()
                    private var userId: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(
                        organizationUsageModerationsResult: OrganizationUsageModerationsResult
                    ) = apply {
                        inputTokens = organizationUsageModerationsResult.inputTokens
                        numModelRequests = organizationUsageModerationsResult.numModelRequests
                        object_ = organizationUsageModerationsResult.object_
                        apiKeyId = organizationUsageModerationsResult.apiKeyId
                        model = organizationUsageModerationsResult.model
                        projectId = organizationUsageModerationsResult.projectId
                        userId = organizationUsageModerationsResult.userId
                        additionalProperties =
                            organizationUsageModerationsResult.additionalProperties.toMutableMap()
                    }

                    /** The aggregated number of input tokens used. */
                    fun inputTokens(inputTokens: Long) = inputTokens(JsonField.of(inputTokens))

                    /**
                     * Sets [Builder.inputTokens] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.inputTokens] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun inputTokens(inputTokens: JsonField<Long>) = apply {
                        this.inputTokens = inputTokens
                    }

                    /** The count of requests made to the model. */
                    fun numModelRequests(numModelRequests: Long) =
                        numModelRequests(JsonField.of(numModelRequests))

                    /**
                     * Sets [Builder.numModelRequests] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.numModelRequests] with a well-typed [Long]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun numModelRequests(numModelRequests: JsonField<Long>) = apply {
                        this.numModelRequests = numModelRequests
                    }

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from("organization.usage.moderations.result")
                     * ```
                     *
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun object_(object_: JsonValue) = apply { this.object_ = object_ }

                    /**
                     * When `group_by=api_key_id`, this field provides the API key ID of the grouped
                     * usage result.
                     */
                    fun apiKeyId(apiKeyId: String?) = apiKeyId(JsonField.ofNullable(apiKeyId))

                    /** Alias for calling [Builder.apiKeyId] with `apiKeyId.orElse(null)`. */
                    fun apiKeyId(apiKeyId: Optional<String>) = apiKeyId(apiKeyId.getOrNull())

                    /**
                     * Sets [Builder.apiKeyId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.apiKeyId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun apiKeyId(apiKeyId: JsonField<String>) = apply { this.apiKeyId = apiKeyId }

                    /**
                     * When grouped by `model`, the resolved model identifier for this usage bucket.
                     * It can differ from the alias used in the request. Otherwise this field is
                     * null.
                     */
                    fun model(model: String?) = model(JsonField.ofNullable(model))

                    /** Alias for calling [Builder.model] with `model.orElse(null)`. */
                    fun model(model: Optional<String>) = model(model.getOrNull())

                    /**
                     * Sets [Builder.model] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.model] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun model(model: JsonField<String>) = apply { this.model = model }

                    /**
                     * When `group_by=project_id`, this field provides the project ID of the grouped
                     * usage result.
                     */
                    fun projectId(projectId: String?) = projectId(JsonField.ofNullable(projectId))

                    /** Alias for calling [Builder.projectId] with `projectId.orElse(null)`. */
                    fun projectId(projectId: Optional<String>) = projectId(projectId.getOrNull())

                    /**
                     * Sets [Builder.projectId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.projectId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun projectId(projectId: JsonField<String>) = apply {
                        this.projectId = projectId
                    }

                    /**
                     * When `group_by=user_id`, this field provides the user ID of the grouped usage
                     * result.
                     */
                    fun userId(userId: String?) = userId(JsonField.ofNullable(userId))

                    /** Alias for calling [Builder.userId] with `userId.orElse(null)`. */
                    fun userId(userId: Optional<String>) = userId(userId.getOrNull())

                    /**
                     * Sets [Builder.userId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.userId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun userId(userId: JsonField<String>) = apply { this.userId = userId }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [OrganizationUsageModerationsResult].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .inputTokens()
                     * .numModelRequests()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): OrganizationUsageModerationsResult =
                        OrganizationUsageModerationsResult(
                            checkRequired("inputTokens", inputTokens),
                            checkRequired("numModelRequests", numModelRequests),
                            object_,
                            apiKeyId,
                            model,
                            projectId,
                            userId,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): OrganizationUsageModerationsResult = apply {
                    if (validated) {
                        return@apply
                    }

                    inputTokensOrThrow()
                    numModelRequestsOrThrow()
                    object_OrThrow()
                    apiKeyId()
                    model()
                    projectId()
                    userId()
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
                @JvmSynthetic
                internal fun validity(): Int =
                    (if (inputTokens.asKnown().isPresent) 1 else 0) +
                        (if (numModelRequests.asKnown().isPresent) 1 else 0) +
                        object_.let {
                            if (it == JsonValue.from("organization.usage.moderations.result")) 1
                            else 0
                        } +
                        (if (apiKeyId.asKnown().isPresent) 1 else 0) +
                        (if (model.asKnown().isPresent) 1 else 0) +
                        (if (projectId.asKnown().isPresent) 1 else 0) +
                        (if (userId.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is OrganizationUsageModerationsResult &&
                        inputTokens == other.inputTokens &&
                        numModelRequests == other.numModelRequests &&
                        object_ == other.object_ &&
                        apiKeyId == other.apiKeyId &&
                        model == other.model &&
                        projectId == other.projectId &&
                        userId == other.userId &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(
                        inputTokens,
                        numModelRequests,
                        object_,
                        apiKeyId,
                        model,
                        projectId,
                        userId,
                        additionalProperties,
                    )
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "OrganizationUsageModerationsResult{inputTokens=$inputTokens, numModelRequests=$numModelRequests, object_=$object_, apiKeyId=$apiKeyId, model=$model, projectId=$projectId, userId=$userId, additionalProperties=$additionalProperties}"
            }

            /** The aggregated images usage details of the specific time bucket. */
            class OrganizationUsageImagesResult
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val images: JsonField<Long>,
                private val numModelRequests: JsonField<Long>,
                private val object_: JsonValue,
                private val apiKeyId: JsonField<String>,
                private val model: JsonField<String>,
                private val projectId: JsonField<String>,
                private val size: JsonField<String>,
                private val source: JsonField<String>,
                private val userId: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("images")
                    @ExcludeMissing
                    images: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("num_model_requests")
                    @ExcludeMissing
                    numModelRequests: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
                    @JsonProperty("api_key_id")
                    @ExcludeMissing
                    apiKeyId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("model")
                    @ExcludeMissing
                    model: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("project_id")
                    @ExcludeMissing
                    projectId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("size")
                    @ExcludeMissing
                    size: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("source")
                    @ExcludeMissing
                    source: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("user_id")
                    @ExcludeMissing
                    userId: JsonField<String> = JsonMissing.of(),
                ) : this(
                    images,
                    numModelRequests,
                    object_,
                    apiKeyId,
                    model,
                    projectId,
                    size,
                    source,
                    userId,
                    mutableMapOf(),
                )

                /**
                 * The number of images processed. The schema requires this property. Returns empty
                 * if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun images(): java.util.Optional<Long> = images.getOptional("images")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun imagesOrThrow(): Long = images.getRequired("images")

                /**
                 * The count of requests made to the model. The schema requires this property.
                 * Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun numModelRequests(): java.util.Optional<Long> =
                    numModelRequests.getOptional("num_model_requests")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun numModelRequestsOrThrow(): Long =
                    numModelRequests.getRequired("num_model_requests")

                /**
                 * The schema requires this property. Returns empty if the JSON property is missing
                 * or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun object_(): java.util.Optional<JsonValue> {
                    val raw = object_
                    return when {
                        raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                        !(raw == JsonValue.from("organization.usage.images.result")) ->
                            throw OpenAIInvalidDataException("`object` is invalid")
                        else -> java.util.Optional.of(raw)
                    }
                }

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun object_OrThrow(): JsonValue =
                    object_().orElseGet { object_.getRequired("object") }

                @JsonProperty("object")
                @ExcludeMissing
                fun _object_(): JsonField<JsonValue> = object_

                /**
                 * When `group_by=api_key_id`, this field provides the API key ID of the grouped
                 * usage result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun apiKeyId(): java.util.Optional<String> = apiKeyId.getOptional("api_key_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun apiKeyIdOrThrow(): String = apiKeyId.getRequired("api_key_id")

                /**
                 * When grouped by `model`, the resolved model identifier for this usage bucket. It
                 * can differ from the alias used in the request. Otherwise this field is null.
                 * Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun model(): java.util.Optional<String> = model.getOptional("model")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun modelOrThrow(): String = model.getRequired("model")

                /**
                 * When `group_by=project_id`, this field provides the project ID of the grouped
                 * usage result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun projectId(): java.util.Optional<String> = projectId.getOptional("project_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun projectIdOrThrow(): String = projectId.getRequired("project_id")

                /**
                 * When `group_by=size`, this field provides the image size of the grouped usage
                 * result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun size(): java.util.Optional<String> = size.getOptional("size")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun sizeOrThrow(): String = size.getRequired("size")

                /**
                 * When `group_by=source`, this field provides the source of the grouped usage
                 * result, possible values are `image.generation`, `image.edit`, `image.variation`.
                 * Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun source(): java.util.Optional<String> = source.getOptional("source")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun sourceOrThrow(): String = source.getRequired("source")

                /**
                 * When `group_by=user_id`, this field provides the user ID of the grouped usage
                 * result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun userId(): java.util.Optional<String> = userId.getOptional("user_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun userIdOrThrow(): String = userId.getRequired("user_id")

                /**
                 * Returns the raw JSON value of [images].
                 *
                 * Unlike [images], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("images") @ExcludeMissing fun _images(): JsonField<Long> = images

                /**
                 * Returns the raw JSON value of [numModelRequests].
                 *
                 * Unlike [numModelRequests], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("num_model_requests")
                @ExcludeMissing
                fun _numModelRequests(): JsonField<Long> = numModelRequests

                /**
                 * Returns the raw JSON value of [apiKeyId].
                 *
                 * Unlike [apiKeyId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("api_key_id")
                @ExcludeMissing
                fun _apiKeyId(): JsonField<String> = apiKeyId

                /**
                 * Returns the raw JSON value of [model].
                 *
                 * Unlike [model], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<String> = model

                /**
                 * Returns the raw JSON value of [projectId].
                 *
                 * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("project_id")
                @ExcludeMissing
                fun _projectId(): JsonField<String> = projectId

                /**
                 * Returns the raw JSON value of [size].
                 *
                 * Unlike [size], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("size") @ExcludeMissing fun _size(): JsonField<String> = size

                /**
                 * Returns the raw JSON value of [source].
                 *
                 * Unlike [source], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("source") @ExcludeMissing fun _source(): JsonField<String> = source

                /**
                 * Returns the raw JSON value of [userId].
                 *
                 * Unlike [userId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("user_id") @ExcludeMissing fun _userId(): JsonField<String> = userId

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                /**
                 * Returns an immutable snapshot of all present JSON properties, including declared
                 * and additional properties.
                 *
                 * Keys use their JSON names. Declared properties take precedence over additional
                 * properties with the same name. Missing properties are omitted, while explicit
                 * nulls and unrecognized values are preserved.
                 */
                fun _allProperties(): Map<String, JsonValue> =
                    collectAllProperties(
                        additionalProperties,
                        "images" to this.images,
                        "num_model_requests" to this.numModelRequests,
                        "object" to this.object_,
                        "api_key_id" to this.apiKeyId,
                        "model" to this.model,
                        "project_id" to this.projectId,
                        "size" to this.size,
                        "source" to this.source,
                        "user_id" to this.userId,
                    )

                @JvmSynthetic
                internal fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                @JsonAnyGetter
                @ExcludeMissing
                private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of
                     * [OrganizationUsageImagesResult].
                     *
                     * The following fields are required:
                     * ```java
                     * .images()
                     * .numModelRequests()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [OrganizationUsageImagesResult]. */
                class Builder internal constructor() {

                    private var images: JsonField<Long>? = null
                    private var numModelRequests: JsonField<Long>? = null
                    private var object_: JsonValue =
                        JsonValue.from("organization.usage.images.result")
                    private var apiKeyId: JsonField<String> = JsonMissing.of()
                    private var model: JsonField<String> = JsonMissing.of()
                    private var projectId: JsonField<String> = JsonMissing.of()
                    private var size: JsonField<String> = JsonMissing.of()
                    private var source: JsonField<String> = JsonMissing.of()
                    private var userId: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(
                        organizationUsageImagesResult: OrganizationUsageImagesResult
                    ) = apply {
                        images = organizationUsageImagesResult.images
                        numModelRequests = organizationUsageImagesResult.numModelRequests
                        object_ = organizationUsageImagesResult.object_
                        apiKeyId = organizationUsageImagesResult.apiKeyId
                        model = organizationUsageImagesResult.model
                        projectId = organizationUsageImagesResult.projectId
                        size = organizationUsageImagesResult.size
                        source = organizationUsageImagesResult.source
                        userId = organizationUsageImagesResult.userId
                        additionalProperties =
                            organizationUsageImagesResult.additionalProperties.toMutableMap()
                    }

                    /** The number of images processed. */
                    fun images(images: Long) = images(JsonField.of(images))

                    /**
                     * Sets [Builder.images] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.images] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun images(images: JsonField<Long>) = apply { this.images = images }

                    /** The count of requests made to the model. */
                    fun numModelRequests(numModelRequests: Long) =
                        numModelRequests(JsonField.of(numModelRequests))

                    /**
                     * Sets [Builder.numModelRequests] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.numModelRequests] with a well-typed [Long]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun numModelRequests(numModelRequests: JsonField<Long>) = apply {
                        this.numModelRequests = numModelRequests
                    }

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from("organization.usage.images.result")
                     * ```
                     *
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun object_(object_: JsonValue) = apply { this.object_ = object_ }

                    /**
                     * When `group_by=api_key_id`, this field provides the API key ID of the grouped
                     * usage result.
                     */
                    fun apiKeyId(apiKeyId: String?) = apiKeyId(JsonField.ofNullable(apiKeyId))

                    /** Alias for calling [Builder.apiKeyId] with `apiKeyId.orElse(null)`. */
                    fun apiKeyId(apiKeyId: Optional<String>) = apiKeyId(apiKeyId.getOrNull())

                    /**
                     * Sets [Builder.apiKeyId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.apiKeyId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun apiKeyId(apiKeyId: JsonField<String>) = apply { this.apiKeyId = apiKeyId }

                    /**
                     * When grouped by `model`, the resolved model identifier for this usage bucket.
                     * It can differ from the alias used in the request. Otherwise this field is
                     * null.
                     */
                    fun model(model: String?) = model(JsonField.ofNullable(model))

                    /** Alias for calling [Builder.model] with `model.orElse(null)`. */
                    fun model(model: Optional<String>) = model(model.getOrNull())

                    /**
                     * Sets [Builder.model] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.model] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun model(model: JsonField<String>) = apply { this.model = model }

                    /**
                     * When `group_by=project_id`, this field provides the project ID of the grouped
                     * usage result.
                     */
                    fun projectId(projectId: String?) = projectId(JsonField.ofNullable(projectId))

                    /** Alias for calling [Builder.projectId] with `projectId.orElse(null)`. */
                    fun projectId(projectId: Optional<String>) = projectId(projectId.getOrNull())

                    /**
                     * Sets [Builder.projectId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.projectId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun projectId(projectId: JsonField<String>) = apply {
                        this.projectId = projectId
                    }

                    /**
                     * When `group_by=size`, this field provides the image size of the grouped usage
                     * result.
                     */
                    fun size(size: String?) = size(JsonField.ofNullable(size))

                    /** Alias for calling [Builder.size] with `size.orElse(null)`. */
                    fun size(size: Optional<String>) = size(size.getOrNull())

                    /**
                     * Sets [Builder.size] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.size] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun size(size: JsonField<String>) = apply { this.size = size }

                    /**
                     * When `group_by=source`, this field provides the source of the grouped usage
                     * result, possible values are `image.generation`, `image.edit`,
                     * `image.variation`.
                     */
                    fun source(source: String?) = source(JsonField.ofNullable(source))

                    /** Alias for calling [Builder.source] with `source.orElse(null)`. */
                    fun source(source: Optional<String>) = source(source.getOrNull())

                    /**
                     * Sets [Builder.source] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.source] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun source(source: JsonField<String>) = apply { this.source = source }

                    /**
                     * When `group_by=user_id`, this field provides the user ID of the grouped usage
                     * result.
                     */
                    fun userId(userId: String?) = userId(JsonField.ofNullable(userId))

                    /** Alias for calling [Builder.userId] with `userId.orElse(null)`. */
                    fun userId(userId: Optional<String>) = userId(userId.getOrNull())

                    /**
                     * Sets [Builder.userId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.userId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun userId(userId: JsonField<String>) = apply { this.userId = userId }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [OrganizationUsageImagesResult].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .images()
                     * .numModelRequests()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): OrganizationUsageImagesResult =
                        OrganizationUsageImagesResult(
                            checkRequired("images", images),
                            checkRequired("numModelRequests", numModelRequests),
                            object_,
                            apiKeyId,
                            model,
                            projectId,
                            size,
                            source,
                            userId,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): OrganizationUsageImagesResult = apply {
                    if (validated) {
                        return@apply
                    }

                    imagesOrThrow()
                    numModelRequestsOrThrow()
                    object_OrThrow()
                    apiKeyId()
                    model()
                    projectId()
                    size()
                    source()
                    userId()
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
                @JvmSynthetic
                internal fun validity(): Int =
                    (if (images.asKnown().isPresent) 1 else 0) +
                        (if (numModelRequests.asKnown().isPresent) 1 else 0) +
                        object_.let {
                            if (it == JsonValue.from("organization.usage.images.result")) 1 else 0
                        } +
                        (if (apiKeyId.asKnown().isPresent) 1 else 0) +
                        (if (model.asKnown().isPresent) 1 else 0) +
                        (if (projectId.asKnown().isPresent) 1 else 0) +
                        (if (size.asKnown().isPresent) 1 else 0) +
                        (if (source.asKnown().isPresent) 1 else 0) +
                        (if (userId.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is OrganizationUsageImagesResult &&
                        images == other.images &&
                        numModelRequests == other.numModelRequests &&
                        object_ == other.object_ &&
                        apiKeyId == other.apiKeyId &&
                        model == other.model &&
                        projectId == other.projectId &&
                        size == other.size &&
                        source == other.source &&
                        userId == other.userId &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(
                        images,
                        numModelRequests,
                        object_,
                        apiKeyId,
                        model,
                        projectId,
                        size,
                        source,
                        userId,
                        additionalProperties,
                    )
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "OrganizationUsageImagesResult{images=$images, numModelRequests=$numModelRequests, object_=$object_, apiKeyId=$apiKeyId, model=$model, projectId=$projectId, size=$size, source=$source, userId=$userId, additionalProperties=$additionalProperties}"
            }

            /** The aggregated audio speeches usage details of the specific time bucket. */
            class OrganizationUsageAudioSpeechesResult
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val characters: JsonField<Long>,
                private val numModelRequests: JsonField<Long>,
                private val object_: JsonValue,
                private val apiKeyId: JsonField<String>,
                private val model: JsonField<String>,
                private val projectId: JsonField<String>,
                private val userId: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("characters")
                    @ExcludeMissing
                    characters: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("num_model_requests")
                    @ExcludeMissing
                    numModelRequests: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
                    @JsonProperty("api_key_id")
                    @ExcludeMissing
                    apiKeyId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("model")
                    @ExcludeMissing
                    model: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("project_id")
                    @ExcludeMissing
                    projectId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("user_id")
                    @ExcludeMissing
                    userId: JsonField<String> = JsonMissing.of(),
                ) : this(
                    characters,
                    numModelRequests,
                    object_,
                    apiKeyId,
                    model,
                    projectId,
                    userId,
                    mutableMapOf(),
                )

                /**
                 * The number of characters processed. The schema requires this property. Returns
                 * empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun characters(): java.util.Optional<Long> = characters.getOptional("characters")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun charactersOrThrow(): Long = characters.getRequired("characters")

                /**
                 * The count of requests made to the model. The schema requires this property.
                 * Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun numModelRequests(): java.util.Optional<Long> =
                    numModelRequests.getOptional("num_model_requests")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun numModelRequestsOrThrow(): Long =
                    numModelRequests.getRequired("num_model_requests")

                /**
                 * The schema requires this property. Returns empty if the JSON property is missing
                 * or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun object_(): java.util.Optional<JsonValue> {
                    val raw = object_
                    return when {
                        raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                        !(raw == JsonValue.from("organization.usage.audio_speeches.result")) ->
                            throw OpenAIInvalidDataException("`object` is invalid")
                        else -> java.util.Optional.of(raw)
                    }
                }

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun object_OrThrow(): JsonValue =
                    object_().orElseGet { object_.getRequired("object") }

                @JsonProperty("object")
                @ExcludeMissing
                fun _object_(): JsonField<JsonValue> = object_

                /**
                 * When `group_by=api_key_id`, this field provides the API key ID of the grouped
                 * usage result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun apiKeyId(): java.util.Optional<String> = apiKeyId.getOptional("api_key_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun apiKeyIdOrThrow(): String = apiKeyId.getRequired("api_key_id")

                /**
                 * When grouped by `model`, the resolved model identifier for this usage bucket. It
                 * can differ from the alias used in the request. Otherwise this field is null.
                 * Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun model(): java.util.Optional<String> = model.getOptional("model")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun modelOrThrow(): String = model.getRequired("model")

                /**
                 * When `group_by=project_id`, this field provides the project ID of the grouped
                 * usage result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun projectId(): java.util.Optional<String> = projectId.getOptional("project_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun projectIdOrThrow(): String = projectId.getRequired("project_id")

                /**
                 * When `group_by=user_id`, this field provides the user ID of the grouped usage
                 * result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun userId(): java.util.Optional<String> = userId.getOptional("user_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun userIdOrThrow(): String = userId.getRequired("user_id")

                /**
                 * Returns the raw JSON value of [characters].
                 *
                 * Unlike [characters], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("characters")
                @ExcludeMissing
                fun _characters(): JsonField<Long> = characters

                /**
                 * Returns the raw JSON value of [numModelRequests].
                 *
                 * Unlike [numModelRequests], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("num_model_requests")
                @ExcludeMissing
                fun _numModelRequests(): JsonField<Long> = numModelRequests

                /**
                 * Returns the raw JSON value of [apiKeyId].
                 *
                 * Unlike [apiKeyId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("api_key_id")
                @ExcludeMissing
                fun _apiKeyId(): JsonField<String> = apiKeyId

                /**
                 * Returns the raw JSON value of [model].
                 *
                 * Unlike [model], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<String> = model

                /**
                 * Returns the raw JSON value of [projectId].
                 *
                 * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("project_id")
                @ExcludeMissing
                fun _projectId(): JsonField<String> = projectId

                /**
                 * Returns the raw JSON value of [userId].
                 *
                 * Unlike [userId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("user_id") @ExcludeMissing fun _userId(): JsonField<String> = userId

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                /**
                 * Returns an immutable snapshot of all present JSON properties, including declared
                 * and additional properties.
                 *
                 * Keys use their JSON names. Declared properties take precedence over additional
                 * properties with the same name. Missing properties are omitted, while explicit
                 * nulls and unrecognized values are preserved.
                 */
                fun _allProperties(): Map<String, JsonValue> =
                    collectAllProperties(
                        additionalProperties,
                        "characters" to this.characters,
                        "num_model_requests" to this.numModelRequests,
                        "object" to this.object_,
                        "api_key_id" to this.apiKeyId,
                        "model" to this.model,
                        "project_id" to this.projectId,
                        "user_id" to this.userId,
                    )

                @JvmSynthetic
                internal fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                @JsonAnyGetter
                @ExcludeMissing
                private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of
                     * [OrganizationUsageAudioSpeechesResult].
                     *
                     * The following fields are required:
                     * ```java
                     * .characters()
                     * .numModelRequests()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [OrganizationUsageAudioSpeechesResult]. */
                class Builder internal constructor() {

                    private var characters: JsonField<Long>? = null
                    private var numModelRequests: JsonField<Long>? = null
                    private var object_: JsonValue =
                        JsonValue.from("organization.usage.audio_speeches.result")
                    private var apiKeyId: JsonField<String> = JsonMissing.of()
                    private var model: JsonField<String> = JsonMissing.of()
                    private var projectId: JsonField<String> = JsonMissing.of()
                    private var userId: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(
                        organizationUsageAudioSpeechesResult: OrganizationUsageAudioSpeechesResult
                    ) = apply {
                        characters = organizationUsageAudioSpeechesResult.characters
                        numModelRequests = organizationUsageAudioSpeechesResult.numModelRequests
                        object_ = organizationUsageAudioSpeechesResult.object_
                        apiKeyId = organizationUsageAudioSpeechesResult.apiKeyId
                        model = organizationUsageAudioSpeechesResult.model
                        projectId = organizationUsageAudioSpeechesResult.projectId
                        userId = organizationUsageAudioSpeechesResult.userId
                        additionalProperties =
                            organizationUsageAudioSpeechesResult.additionalProperties.toMutableMap()
                    }

                    /** The number of characters processed. */
                    fun characters(characters: Long) = characters(JsonField.of(characters))

                    /**
                     * Sets [Builder.characters] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.characters] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun characters(characters: JsonField<Long>) = apply {
                        this.characters = characters
                    }

                    /** The count of requests made to the model. */
                    fun numModelRequests(numModelRequests: Long) =
                        numModelRequests(JsonField.of(numModelRequests))

                    /**
                     * Sets [Builder.numModelRequests] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.numModelRequests] with a well-typed [Long]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun numModelRequests(numModelRequests: JsonField<Long>) = apply {
                        this.numModelRequests = numModelRequests
                    }

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from("organization.usage.audio_speeches.result")
                     * ```
                     *
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun object_(object_: JsonValue) = apply { this.object_ = object_ }

                    /**
                     * When `group_by=api_key_id`, this field provides the API key ID of the grouped
                     * usage result.
                     */
                    fun apiKeyId(apiKeyId: String?) = apiKeyId(JsonField.ofNullable(apiKeyId))

                    /** Alias for calling [Builder.apiKeyId] with `apiKeyId.orElse(null)`. */
                    fun apiKeyId(apiKeyId: Optional<String>) = apiKeyId(apiKeyId.getOrNull())

                    /**
                     * Sets [Builder.apiKeyId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.apiKeyId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun apiKeyId(apiKeyId: JsonField<String>) = apply { this.apiKeyId = apiKeyId }

                    /**
                     * When grouped by `model`, the resolved model identifier for this usage bucket.
                     * It can differ from the alias used in the request. Otherwise this field is
                     * null.
                     */
                    fun model(model: String?) = model(JsonField.ofNullable(model))

                    /** Alias for calling [Builder.model] with `model.orElse(null)`. */
                    fun model(model: Optional<String>) = model(model.getOrNull())

                    /**
                     * Sets [Builder.model] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.model] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun model(model: JsonField<String>) = apply { this.model = model }

                    /**
                     * When `group_by=project_id`, this field provides the project ID of the grouped
                     * usage result.
                     */
                    fun projectId(projectId: String?) = projectId(JsonField.ofNullable(projectId))

                    /** Alias for calling [Builder.projectId] with `projectId.orElse(null)`. */
                    fun projectId(projectId: Optional<String>) = projectId(projectId.getOrNull())

                    /**
                     * Sets [Builder.projectId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.projectId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun projectId(projectId: JsonField<String>) = apply {
                        this.projectId = projectId
                    }

                    /**
                     * When `group_by=user_id`, this field provides the user ID of the grouped usage
                     * result.
                     */
                    fun userId(userId: String?) = userId(JsonField.ofNullable(userId))

                    /** Alias for calling [Builder.userId] with `userId.orElse(null)`. */
                    fun userId(userId: Optional<String>) = userId(userId.getOrNull())

                    /**
                     * Sets [Builder.userId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.userId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun userId(userId: JsonField<String>) = apply { this.userId = userId }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [OrganizationUsageAudioSpeechesResult].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .characters()
                     * .numModelRequests()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): OrganizationUsageAudioSpeechesResult =
                        OrganizationUsageAudioSpeechesResult(
                            checkRequired("characters", characters),
                            checkRequired("numModelRequests", numModelRequests),
                            object_,
                            apiKeyId,
                            model,
                            projectId,
                            userId,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): OrganizationUsageAudioSpeechesResult = apply {
                    if (validated) {
                        return@apply
                    }

                    charactersOrThrow()
                    numModelRequestsOrThrow()
                    object_OrThrow()
                    apiKeyId()
                    model()
                    projectId()
                    userId()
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
                @JvmSynthetic
                internal fun validity(): Int =
                    (if (characters.asKnown().isPresent) 1 else 0) +
                        (if (numModelRequests.asKnown().isPresent) 1 else 0) +
                        object_.let {
                            if (it == JsonValue.from("organization.usage.audio_speeches.result")) 1
                            else 0
                        } +
                        (if (apiKeyId.asKnown().isPresent) 1 else 0) +
                        (if (model.asKnown().isPresent) 1 else 0) +
                        (if (projectId.asKnown().isPresent) 1 else 0) +
                        (if (userId.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is OrganizationUsageAudioSpeechesResult &&
                        characters == other.characters &&
                        numModelRequests == other.numModelRequests &&
                        object_ == other.object_ &&
                        apiKeyId == other.apiKeyId &&
                        model == other.model &&
                        projectId == other.projectId &&
                        userId == other.userId &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(
                        characters,
                        numModelRequests,
                        object_,
                        apiKeyId,
                        model,
                        projectId,
                        userId,
                        additionalProperties,
                    )
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "OrganizationUsageAudioSpeechesResult{characters=$characters, numModelRequests=$numModelRequests, object_=$object_, apiKeyId=$apiKeyId, model=$model, projectId=$projectId, userId=$userId, additionalProperties=$additionalProperties}"
            }

            /** The aggregated audio transcriptions usage details of the specific time bucket. */
            class OrganizationUsageAudioTranscriptionsResult
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val numModelRequests: JsonField<Long>,
                private val object_: JsonValue,
                private val seconds: JsonField<Long>,
                private val apiKeyId: JsonField<String>,
                private val model: JsonField<String>,
                private val projectId: JsonField<String>,
                private val userId: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("num_model_requests")
                    @ExcludeMissing
                    numModelRequests: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
                    @JsonProperty("seconds")
                    @ExcludeMissing
                    seconds: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("api_key_id")
                    @ExcludeMissing
                    apiKeyId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("model")
                    @ExcludeMissing
                    model: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("project_id")
                    @ExcludeMissing
                    projectId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("user_id")
                    @ExcludeMissing
                    userId: JsonField<String> = JsonMissing.of(),
                ) : this(
                    numModelRequests,
                    object_,
                    seconds,
                    apiKeyId,
                    model,
                    projectId,
                    userId,
                    mutableMapOf(),
                )

                /**
                 * The count of requests made to the model. The schema requires this property.
                 * Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun numModelRequests(): java.util.Optional<Long> =
                    numModelRequests.getOptional("num_model_requests")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun numModelRequestsOrThrow(): Long =
                    numModelRequests.getRequired("num_model_requests")

                /**
                 * The schema requires this property. Returns empty if the JSON property is missing
                 * or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun object_(): java.util.Optional<JsonValue> {
                    val raw = object_
                    return when {
                        raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                        !(raw ==
                            JsonValue.from("organization.usage.audio_transcriptions.result")) ->
                            throw OpenAIInvalidDataException("`object` is invalid")
                        else -> java.util.Optional.of(raw)
                    }
                }

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun object_OrThrow(): JsonValue =
                    object_().orElseGet { object_.getRequired("object") }

                @JsonProperty("object")
                @ExcludeMissing
                fun _object_(): JsonField<JsonValue> = object_

                /**
                 * The number of seconds processed. The schema requires this property. Returns empty
                 * if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun seconds(): java.util.Optional<Long> = seconds.getOptional("seconds")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun secondsOrThrow(): Long = seconds.getRequired("seconds")

                /**
                 * When `group_by=api_key_id`, this field provides the API key ID of the grouped
                 * usage result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun apiKeyId(): java.util.Optional<String> = apiKeyId.getOptional("api_key_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun apiKeyIdOrThrow(): String = apiKeyId.getRequired("api_key_id")

                /**
                 * When grouped by `model`, the resolved model identifier for this usage bucket. It
                 * can differ from the alias used in the request. Otherwise this field is null.
                 * Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun model(): java.util.Optional<String> = model.getOptional("model")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun modelOrThrow(): String = model.getRequired("model")

                /**
                 * When `group_by=project_id`, this field provides the project ID of the grouped
                 * usage result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun projectId(): java.util.Optional<String> = projectId.getOptional("project_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun projectIdOrThrow(): String = projectId.getRequired("project_id")

                /**
                 * When `group_by=user_id`, this field provides the user ID of the grouped usage
                 * result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun userId(): java.util.Optional<String> = userId.getOptional("user_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun userIdOrThrow(): String = userId.getRequired("user_id")

                /**
                 * Returns the raw JSON value of [numModelRequests].
                 *
                 * Unlike [numModelRequests], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("num_model_requests")
                @ExcludeMissing
                fun _numModelRequests(): JsonField<Long> = numModelRequests

                /**
                 * Returns the raw JSON value of [seconds].
                 *
                 * Unlike [seconds], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("seconds") @ExcludeMissing fun _seconds(): JsonField<Long> = seconds

                /**
                 * Returns the raw JSON value of [apiKeyId].
                 *
                 * Unlike [apiKeyId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("api_key_id")
                @ExcludeMissing
                fun _apiKeyId(): JsonField<String> = apiKeyId

                /**
                 * Returns the raw JSON value of [model].
                 *
                 * Unlike [model], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<String> = model

                /**
                 * Returns the raw JSON value of [projectId].
                 *
                 * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("project_id")
                @ExcludeMissing
                fun _projectId(): JsonField<String> = projectId

                /**
                 * Returns the raw JSON value of [userId].
                 *
                 * Unlike [userId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("user_id") @ExcludeMissing fun _userId(): JsonField<String> = userId

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                /**
                 * Returns an immutable snapshot of all present JSON properties, including declared
                 * and additional properties.
                 *
                 * Keys use their JSON names. Declared properties take precedence over additional
                 * properties with the same name. Missing properties are omitted, while explicit
                 * nulls and unrecognized values are preserved.
                 */
                fun _allProperties(): Map<String, JsonValue> =
                    collectAllProperties(
                        additionalProperties,
                        "num_model_requests" to this.numModelRequests,
                        "object" to this.object_,
                        "seconds" to this.seconds,
                        "api_key_id" to this.apiKeyId,
                        "model" to this.model,
                        "project_id" to this.projectId,
                        "user_id" to this.userId,
                    )

                @JvmSynthetic
                internal fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                @JsonAnyGetter
                @ExcludeMissing
                private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of
                     * [OrganizationUsageAudioTranscriptionsResult].
                     *
                     * The following fields are required:
                     * ```java
                     * .numModelRequests()
                     * .seconds()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [OrganizationUsageAudioTranscriptionsResult]. */
                class Builder internal constructor() {

                    private var numModelRequests: JsonField<Long>? = null
                    private var object_: JsonValue =
                        JsonValue.from("organization.usage.audio_transcriptions.result")
                    private var seconds: JsonField<Long>? = null
                    private var apiKeyId: JsonField<String> = JsonMissing.of()
                    private var model: JsonField<String> = JsonMissing.of()
                    private var projectId: JsonField<String> = JsonMissing.of()
                    private var userId: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(
                        organizationUsageAudioTranscriptionsResult:
                            OrganizationUsageAudioTranscriptionsResult
                    ) = apply {
                        numModelRequests =
                            organizationUsageAudioTranscriptionsResult.numModelRequests
                        object_ = organizationUsageAudioTranscriptionsResult.object_
                        seconds = organizationUsageAudioTranscriptionsResult.seconds
                        apiKeyId = organizationUsageAudioTranscriptionsResult.apiKeyId
                        model = organizationUsageAudioTranscriptionsResult.model
                        projectId = organizationUsageAudioTranscriptionsResult.projectId
                        userId = organizationUsageAudioTranscriptionsResult.userId
                        additionalProperties =
                            organizationUsageAudioTranscriptionsResult.additionalProperties
                                .toMutableMap()
                    }

                    /** The count of requests made to the model. */
                    fun numModelRequests(numModelRequests: Long) =
                        numModelRequests(JsonField.of(numModelRequests))

                    /**
                     * Sets [Builder.numModelRequests] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.numModelRequests] with a well-typed [Long]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun numModelRequests(numModelRequests: JsonField<Long>) = apply {
                        this.numModelRequests = numModelRequests
                    }

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from("organization.usage.audio_transcriptions.result")
                     * ```
                     *
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun object_(object_: JsonValue) = apply { this.object_ = object_ }

                    /** The number of seconds processed. */
                    fun seconds(seconds: Long) = seconds(JsonField.of(seconds))

                    /**
                     * Sets [Builder.seconds] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.seconds] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun seconds(seconds: JsonField<Long>) = apply { this.seconds = seconds }

                    /**
                     * When `group_by=api_key_id`, this field provides the API key ID of the grouped
                     * usage result.
                     */
                    fun apiKeyId(apiKeyId: String?) = apiKeyId(JsonField.ofNullable(apiKeyId))

                    /** Alias for calling [Builder.apiKeyId] with `apiKeyId.orElse(null)`. */
                    fun apiKeyId(apiKeyId: Optional<String>) = apiKeyId(apiKeyId.getOrNull())

                    /**
                     * Sets [Builder.apiKeyId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.apiKeyId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun apiKeyId(apiKeyId: JsonField<String>) = apply { this.apiKeyId = apiKeyId }

                    /**
                     * When grouped by `model`, the resolved model identifier for this usage bucket.
                     * It can differ from the alias used in the request. Otherwise this field is
                     * null.
                     */
                    fun model(model: String?) = model(JsonField.ofNullable(model))

                    /** Alias for calling [Builder.model] with `model.orElse(null)`. */
                    fun model(model: Optional<String>) = model(model.getOrNull())

                    /**
                     * Sets [Builder.model] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.model] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun model(model: JsonField<String>) = apply { this.model = model }

                    /**
                     * When `group_by=project_id`, this field provides the project ID of the grouped
                     * usage result.
                     */
                    fun projectId(projectId: String?) = projectId(JsonField.ofNullable(projectId))

                    /** Alias for calling [Builder.projectId] with `projectId.orElse(null)`. */
                    fun projectId(projectId: Optional<String>) = projectId(projectId.getOrNull())

                    /**
                     * Sets [Builder.projectId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.projectId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun projectId(projectId: JsonField<String>) = apply {
                        this.projectId = projectId
                    }

                    /**
                     * When `group_by=user_id`, this field provides the user ID of the grouped usage
                     * result.
                     */
                    fun userId(userId: String?) = userId(JsonField.ofNullable(userId))

                    /** Alias for calling [Builder.userId] with `userId.orElse(null)`. */
                    fun userId(userId: Optional<String>) = userId(userId.getOrNull())

                    /**
                     * Sets [Builder.userId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.userId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun userId(userId: JsonField<String>) = apply { this.userId = userId }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of
                     * [OrganizationUsageAudioTranscriptionsResult].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .numModelRequests()
                     * .seconds()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): OrganizationUsageAudioTranscriptionsResult =
                        OrganizationUsageAudioTranscriptionsResult(
                            checkRequired("numModelRequests", numModelRequests),
                            object_,
                            checkRequired("seconds", seconds),
                            apiKeyId,
                            model,
                            projectId,
                            userId,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): OrganizationUsageAudioTranscriptionsResult = apply {
                    if (validated) {
                        return@apply
                    }

                    numModelRequestsOrThrow()
                    object_OrThrow()
                    secondsOrThrow()
                    apiKeyId()
                    model()
                    projectId()
                    userId()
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
                @JvmSynthetic
                internal fun validity(): Int =
                    (if (numModelRequests.asKnown().isPresent) 1 else 0) +
                        object_.let {
                            if (
                                it ==
                                    JsonValue.from("organization.usage.audio_transcriptions.result")
                            )
                                1
                            else 0
                        } +
                        (if (seconds.asKnown().isPresent) 1 else 0) +
                        (if (apiKeyId.asKnown().isPresent) 1 else 0) +
                        (if (model.asKnown().isPresent) 1 else 0) +
                        (if (projectId.asKnown().isPresent) 1 else 0) +
                        (if (userId.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is OrganizationUsageAudioTranscriptionsResult &&
                        numModelRequests == other.numModelRequests &&
                        object_ == other.object_ &&
                        seconds == other.seconds &&
                        apiKeyId == other.apiKeyId &&
                        model == other.model &&
                        projectId == other.projectId &&
                        userId == other.userId &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(
                        numModelRequests,
                        object_,
                        seconds,
                        apiKeyId,
                        model,
                        projectId,
                        userId,
                        additionalProperties,
                    )
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "OrganizationUsageAudioTranscriptionsResult{numModelRequests=$numModelRequests, object_=$object_, seconds=$seconds, apiKeyId=$apiKeyId, model=$model, projectId=$projectId, userId=$userId, additionalProperties=$additionalProperties}"
            }

            /** The aggregated vector stores usage details of the specific time bucket. */
            class OrganizationUsageVectorStoresResult
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val object_: JsonValue,
                private val usageBytes: JsonField<Long>,
                private val projectId: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
                    @JsonProperty("usage_bytes")
                    @ExcludeMissing
                    usageBytes: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("project_id")
                    @ExcludeMissing
                    projectId: JsonField<String> = JsonMissing.of(),
                ) : this(object_, usageBytes, projectId, mutableMapOf())

                /**
                 * The schema requires this property. Returns empty if the JSON property is missing
                 * or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun object_(): java.util.Optional<JsonValue> {
                    val raw = object_
                    return when {
                        raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                        !(raw == JsonValue.from("organization.usage.vector_stores.result")) ->
                            throw OpenAIInvalidDataException("`object` is invalid")
                        else -> java.util.Optional.of(raw)
                    }
                }

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun object_OrThrow(): JsonValue =
                    object_().orElseGet { object_.getRequired("object") }

                @JsonProperty("object")
                @ExcludeMissing
                fun _object_(): JsonField<JsonValue> = object_

                /**
                 * The vector stores usage in bytes. The schema requires this property. Returns
                 * empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun usageBytes(): java.util.Optional<Long> = usageBytes.getOptional("usage_bytes")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun usageBytesOrThrow(): Long = usageBytes.getRequired("usage_bytes")

                /**
                 * When `group_by=project_id`, this field provides the project ID of the grouped
                 * usage result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun projectId(): java.util.Optional<String> = projectId.getOptional("project_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun projectIdOrThrow(): String = projectId.getRequired("project_id")

                /**
                 * Returns the raw JSON value of [usageBytes].
                 *
                 * Unlike [usageBytes], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("usage_bytes")
                @ExcludeMissing
                fun _usageBytes(): JsonField<Long> = usageBytes

                /**
                 * Returns the raw JSON value of [projectId].
                 *
                 * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("project_id")
                @ExcludeMissing
                fun _projectId(): JsonField<String> = projectId

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                /**
                 * Returns an immutable snapshot of all present JSON properties, including declared
                 * and additional properties.
                 *
                 * Keys use their JSON names. Declared properties take precedence over additional
                 * properties with the same name. Missing properties are omitted, while explicit
                 * nulls and unrecognized values are preserved.
                 */
                fun _allProperties(): Map<String, JsonValue> =
                    collectAllProperties(
                        additionalProperties,
                        "object" to this.object_,
                        "usage_bytes" to this.usageBytes,
                        "project_id" to this.projectId,
                    )

                @JvmSynthetic
                internal fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                @JsonAnyGetter
                @ExcludeMissing
                private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of
                     * [OrganizationUsageVectorStoresResult].
                     *
                     * The following fields are required:
                     * ```java
                     * .usageBytes()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [OrganizationUsageVectorStoresResult]. */
                class Builder internal constructor() {

                    private var object_: JsonValue =
                        JsonValue.from("organization.usage.vector_stores.result")
                    private var usageBytes: JsonField<Long>? = null
                    private var projectId: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(
                        organizationUsageVectorStoresResult: OrganizationUsageVectorStoresResult
                    ) = apply {
                        object_ = organizationUsageVectorStoresResult.object_
                        usageBytes = organizationUsageVectorStoresResult.usageBytes
                        projectId = organizationUsageVectorStoresResult.projectId
                        additionalProperties =
                            organizationUsageVectorStoresResult.additionalProperties.toMutableMap()
                    }

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from("organization.usage.vector_stores.result")
                     * ```
                     *
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun object_(object_: JsonValue) = apply { this.object_ = object_ }

                    /** The vector stores usage in bytes. */
                    fun usageBytes(usageBytes: Long) = usageBytes(JsonField.of(usageBytes))

                    /**
                     * Sets [Builder.usageBytes] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.usageBytes] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun usageBytes(usageBytes: JsonField<Long>) = apply {
                        this.usageBytes = usageBytes
                    }

                    /**
                     * When `group_by=project_id`, this field provides the project ID of the grouped
                     * usage result.
                     */
                    fun projectId(projectId: String?) = projectId(JsonField.ofNullable(projectId))

                    /** Alias for calling [Builder.projectId] with `projectId.orElse(null)`. */
                    fun projectId(projectId: Optional<String>) = projectId(projectId.getOrNull())

                    /**
                     * Sets [Builder.projectId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.projectId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun projectId(projectId: JsonField<String>) = apply {
                        this.projectId = projectId
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [OrganizationUsageVectorStoresResult].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .usageBytes()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): OrganizationUsageVectorStoresResult =
                        OrganizationUsageVectorStoresResult(
                            object_,
                            checkRequired("usageBytes", usageBytes),
                            projectId,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): OrganizationUsageVectorStoresResult = apply {
                    if (validated) {
                        return@apply
                    }

                    object_OrThrow()
                    usageBytesOrThrow()
                    projectId()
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
                @JvmSynthetic
                internal fun validity(): Int =
                    object_.let {
                        if (it == JsonValue.from("organization.usage.vector_stores.result")) 1
                        else 0
                    } +
                        (if (usageBytes.asKnown().isPresent) 1 else 0) +
                        (if (projectId.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is OrganizationUsageVectorStoresResult &&
                        object_ == other.object_ &&
                        usageBytes == other.usageBytes &&
                        projectId == other.projectId &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(object_, usageBytes, projectId, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "OrganizationUsageVectorStoresResult{object_=$object_, usageBytes=$usageBytes, projectId=$projectId, additionalProperties=$additionalProperties}"
            }

            /**
             * The aggregated code interpreter sessions usage details of the specific time bucket.
             */
            class OrganizationUsageCodeInterpreterSessionsResult
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val numSessions: JsonField<Long>,
                private val object_: JsonValue,
                private val projectId: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("num_sessions")
                    @ExcludeMissing
                    numSessions: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
                    @JsonProperty("project_id")
                    @ExcludeMissing
                    projectId: JsonField<String> = JsonMissing.of(),
                ) : this(numSessions, object_, projectId, mutableMapOf())

                /**
                 * The number of code interpreter sessions. The schema requires this property.
                 * Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun numSessions(): java.util.Optional<Long> =
                    numSessions.getOptional("num_sessions")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun numSessionsOrThrow(): Long = numSessions.getRequired("num_sessions")

                /**
                 * The schema requires this property. Returns empty if the JSON property is missing
                 * or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun object_(): java.util.Optional<JsonValue> {
                    val raw = object_
                    return when {
                        raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                        !(raw ==
                            JsonValue.from(
                                "organization.usage.code_interpreter_sessions.result"
                            )) -> throw OpenAIInvalidDataException("`object` is invalid")
                        else -> java.util.Optional.of(raw)
                    }
                }

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun object_OrThrow(): JsonValue =
                    object_().orElseGet { object_.getRequired("object") }

                @JsonProperty("object")
                @ExcludeMissing
                fun _object_(): JsonField<JsonValue> = object_

                /**
                 * When `group_by=project_id`, this field provides the project ID of the grouped
                 * usage result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun projectId(): java.util.Optional<String> = projectId.getOptional("project_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun projectIdOrThrow(): String = projectId.getRequired("project_id")

                /**
                 * Returns the raw JSON value of [numSessions].
                 *
                 * Unlike [numSessions], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("num_sessions")
                @ExcludeMissing
                fun _numSessions(): JsonField<Long> = numSessions

                /**
                 * Returns the raw JSON value of [projectId].
                 *
                 * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("project_id")
                @ExcludeMissing
                fun _projectId(): JsonField<String> = projectId

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                /**
                 * Returns an immutable snapshot of all present JSON properties, including declared
                 * and additional properties.
                 *
                 * Keys use their JSON names. Declared properties take precedence over additional
                 * properties with the same name. Missing properties are omitted, while explicit
                 * nulls and unrecognized values are preserved.
                 */
                fun _allProperties(): Map<String, JsonValue> =
                    collectAllProperties(
                        additionalProperties,
                        "num_sessions" to this.numSessions,
                        "object" to this.object_,
                        "project_id" to this.projectId,
                    )

                @JvmSynthetic
                internal fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                @JsonAnyGetter
                @ExcludeMissing
                private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of
                     * [OrganizationUsageCodeInterpreterSessionsResult].
                     *
                     * The following fields are required:
                     * ```java
                     * .numSessions()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [OrganizationUsageCodeInterpreterSessionsResult]. */
                class Builder internal constructor() {

                    private var numSessions: JsonField<Long>? = null
                    private var object_: JsonValue =
                        JsonValue.from("organization.usage.code_interpreter_sessions.result")
                    private var projectId: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(
                        organizationUsageCodeInterpreterSessionsResult:
                            OrganizationUsageCodeInterpreterSessionsResult
                    ) = apply {
                        numSessions = organizationUsageCodeInterpreterSessionsResult.numSessions
                        object_ = organizationUsageCodeInterpreterSessionsResult.object_
                        projectId = organizationUsageCodeInterpreterSessionsResult.projectId
                        additionalProperties =
                            organizationUsageCodeInterpreterSessionsResult.additionalProperties
                                .toMutableMap()
                    }

                    /** The number of code interpreter sessions. */
                    fun numSessions(numSessions: Long) = numSessions(JsonField.of(numSessions))

                    /**
                     * Sets [Builder.numSessions] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.numSessions] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun numSessions(numSessions: JsonField<Long>) = apply {
                        this.numSessions = numSessions
                    }

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from("organization.usage.code_interpreter_sessions.result")
                     * ```
                     *
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun object_(object_: JsonValue) = apply { this.object_ = object_ }

                    /**
                     * When `group_by=project_id`, this field provides the project ID of the grouped
                     * usage result.
                     */
                    fun projectId(projectId: String?) = projectId(JsonField.ofNullable(projectId))

                    /** Alias for calling [Builder.projectId] with `projectId.orElse(null)`. */
                    fun projectId(projectId: Optional<String>) = projectId(projectId.getOrNull())

                    /**
                     * Sets [Builder.projectId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.projectId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun projectId(projectId: JsonField<String>) = apply {
                        this.projectId = projectId
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of
                     * [OrganizationUsageCodeInterpreterSessionsResult].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .numSessions()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): OrganizationUsageCodeInterpreterSessionsResult =
                        OrganizationUsageCodeInterpreterSessionsResult(
                            checkRequired("numSessions", numSessions),
                            object_,
                            projectId,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): OrganizationUsageCodeInterpreterSessionsResult = apply {
                    if (validated) {
                        return@apply
                    }

                    numSessionsOrThrow()
                    object_OrThrow()
                    projectId()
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
                @JvmSynthetic
                internal fun validity(): Int =
                    (if (numSessions.asKnown().isPresent) 1 else 0) +
                        object_.let {
                            if (
                                it ==
                                    JsonValue.from(
                                        "organization.usage.code_interpreter_sessions.result"
                                    )
                            )
                                1
                            else 0
                        } +
                        (if (projectId.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is OrganizationUsageCodeInterpreterSessionsResult &&
                        numSessions == other.numSessions &&
                        object_ == other.object_ &&
                        projectId == other.projectId &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(numSessions, object_, projectId, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "OrganizationUsageCodeInterpreterSessionsResult{numSessions=$numSessions, object_=$object_, projectId=$projectId, additionalProperties=$additionalProperties}"
            }

            /** The aggregated file search calls usage details of the specific time bucket. */
            class OrganizationUsageFileSearchesResult
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val numRequests: JsonField<Long>,
                private val object_: JsonValue,
                private val apiKeyId: JsonField<String>,
                private val projectId: JsonField<String>,
                private val userId: JsonField<String>,
                private val vectorStoreId: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("num_requests")
                    @ExcludeMissing
                    numRequests: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
                    @JsonProperty("api_key_id")
                    @ExcludeMissing
                    apiKeyId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("project_id")
                    @ExcludeMissing
                    projectId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("user_id")
                    @ExcludeMissing
                    userId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("vector_store_id")
                    @ExcludeMissing
                    vectorStoreId: JsonField<String> = JsonMissing.of(),
                ) : this(
                    numRequests,
                    object_,
                    apiKeyId,
                    projectId,
                    userId,
                    vectorStoreId,
                    mutableMapOf(),
                )

                /**
                 * The count of file search calls. The schema requires this property. Returns empty
                 * if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun numRequests(): java.util.Optional<Long> =
                    numRequests.getOptional("num_requests")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun numRequestsOrThrow(): Long = numRequests.getRequired("num_requests")

                /**
                 * The schema requires this property. Returns empty if the JSON property is missing
                 * or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun object_(): java.util.Optional<JsonValue> {
                    val raw = object_
                    return when {
                        raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                        !(raw == JsonValue.from("organization.usage.file_searches.result")) ->
                            throw OpenAIInvalidDataException("`object` is invalid")
                        else -> java.util.Optional.of(raw)
                    }
                }

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun object_OrThrow(): JsonValue =
                    object_().orElseGet { object_.getRequired("object") }

                @JsonProperty("object")
                @ExcludeMissing
                fun _object_(): JsonField<JsonValue> = object_

                /**
                 * When `group_by=api_key_id`, this field provides the API key ID of the grouped
                 * usage result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun apiKeyId(): java.util.Optional<String> = apiKeyId.getOptional("api_key_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun apiKeyIdOrThrow(): String = apiKeyId.getRequired("api_key_id")

                /**
                 * When `group_by=project_id`, this field provides the project ID of the grouped
                 * usage result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun projectId(): java.util.Optional<String> = projectId.getOptional("project_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun projectIdOrThrow(): String = projectId.getRequired("project_id")

                /**
                 * When `group_by=user_id`, this field provides the user ID of the grouped usage
                 * result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun userId(): java.util.Optional<String> = userId.getOptional("user_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun userIdOrThrow(): String = userId.getRequired("user_id")

                /**
                 * When `group_by=vector_store_id`, this field provides the vector store ID of the
                 * grouped usage result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun vectorStoreId(): java.util.Optional<String> =
                    vectorStoreId.getOptional("vector_store_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun vectorStoreIdOrThrow(): String = vectorStoreId.getRequired("vector_store_id")

                /**
                 * Returns the raw JSON value of [numRequests].
                 *
                 * Unlike [numRequests], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("num_requests")
                @ExcludeMissing
                fun _numRequests(): JsonField<Long> = numRequests

                /**
                 * Returns the raw JSON value of [apiKeyId].
                 *
                 * Unlike [apiKeyId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("api_key_id")
                @ExcludeMissing
                fun _apiKeyId(): JsonField<String> = apiKeyId

                /**
                 * Returns the raw JSON value of [projectId].
                 *
                 * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("project_id")
                @ExcludeMissing
                fun _projectId(): JsonField<String> = projectId

                /**
                 * Returns the raw JSON value of [userId].
                 *
                 * Unlike [userId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("user_id") @ExcludeMissing fun _userId(): JsonField<String> = userId

                /**
                 * Returns the raw JSON value of [vectorStoreId].
                 *
                 * Unlike [vectorStoreId], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("vector_store_id")
                @ExcludeMissing
                fun _vectorStoreId(): JsonField<String> = vectorStoreId

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                /**
                 * Returns an immutable snapshot of all present JSON properties, including declared
                 * and additional properties.
                 *
                 * Keys use their JSON names. Declared properties take precedence over additional
                 * properties with the same name. Missing properties are omitted, while explicit
                 * nulls and unrecognized values are preserved.
                 */
                fun _allProperties(): Map<String, JsonValue> =
                    collectAllProperties(
                        additionalProperties,
                        "num_requests" to this.numRequests,
                        "object" to this.object_,
                        "api_key_id" to this.apiKeyId,
                        "project_id" to this.projectId,
                        "user_id" to this.userId,
                        "vector_store_id" to this.vectorStoreId,
                    )

                @JvmSynthetic
                internal fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                @JsonAnyGetter
                @ExcludeMissing
                private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of
                     * [OrganizationUsageFileSearchesResult].
                     *
                     * The following fields are required:
                     * ```java
                     * .numRequests()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [OrganizationUsageFileSearchesResult]. */
                class Builder internal constructor() {

                    private var numRequests: JsonField<Long>? = null
                    private var object_: JsonValue =
                        JsonValue.from("organization.usage.file_searches.result")
                    private var apiKeyId: JsonField<String> = JsonMissing.of()
                    private var projectId: JsonField<String> = JsonMissing.of()
                    private var userId: JsonField<String> = JsonMissing.of()
                    private var vectorStoreId: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(
                        organizationUsageFileSearchesResult: OrganizationUsageFileSearchesResult
                    ) = apply {
                        numRequests = organizationUsageFileSearchesResult.numRequests
                        object_ = organizationUsageFileSearchesResult.object_
                        apiKeyId = organizationUsageFileSearchesResult.apiKeyId
                        projectId = organizationUsageFileSearchesResult.projectId
                        userId = organizationUsageFileSearchesResult.userId
                        vectorStoreId = organizationUsageFileSearchesResult.vectorStoreId
                        additionalProperties =
                            organizationUsageFileSearchesResult.additionalProperties.toMutableMap()
                    }

                    /** The count of file search calls. */
                    fun numRequests(numRequests: Long) = numRequests(JsonField.of(numRequests))

                    /**
                     * Sets [Builder.numRequests] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.numRequests] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun numRequests(numRequests: JsonField<Long>) = apply {
                        this.numRequests = numRequests
                    }

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from("organization.usage.file_searches.result")
                     * ```
                     *
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun object_(object_: JsonValue) = apply { this.object_ = object_ }

                    /**
                     * When `group_by=api_key_id`, this field provides the API key ID of the grouped
                     * usage result.
                     */
                    fun apiKeyId(apiKeyId: String?) = apiKeyId(JsonField.ofNullable(apiKeyId))

                    /** Alias for calling [Builder.apiKeyId] with `apiKeyId.orElse(null)`. */
                    fun apiKeyId(apiKeyId: Optional<String>) = apiKeyId(apiKeyId.getOrNull())

                    /**
                     * Sets [Builder.apiKeyId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.apiKeyId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun apiKeyId(apiKeyId: JsonField<String>) = apply { this.apiKeyId = apiKeyId }

                    /**
                     * When `group_by=project_id`, this field provides the project ID of the grouped
                     * usage result.
                     */
                    fun projectId(projectId: String?) = projectId(JsonField.ofNullable(projectId))

                    /** Alias for calling [Builder.projectId] with `projectId.orElse(null)`. */
                    fun projectId(projectId: Optional<String>) = projectId(projectId.getOrNull())

                    /**
                     * Sets [Builder.projectId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.projectId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun projectId(projectId: JsonField<String>) = apply {
                        this.projectId = projectId
                    }

                    /**
                     * When `group_by=user_id`, this field provides the user ID of the grouped usage
                     * result.
                     */
                    fun userId(userId: String?) = userId(JsonField.ofNullable(userId))

                    /** Alias for calling [Builder.userId] with `userId.orElse(null)`. */
                    fun userId(userId: Optional<String>) = userId(userId.getOrNull())

                    /**
                     * Sets [Builder.userId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.userId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun userId(userId: JsonField<String>) = apply { this.userId = userId }

                    /**
                     * When `group_by=vector_store_id`, this field provides the vector store ID of
                     * the grouped usage result.
                     */
                    fun vectorStoreId(vectorStoreId: String?) =
                        vectorStoreId(JsonField.ofNullable(vectorStoreId))

                    /**
                     * Alias for calling [Builder.vectorStoreId] with `vectorStoreId.orElse(null)`.
                     */
                    fun vectorStoreId(vectorStoreId: Optional<String>) =
                        vectorStoreId(vectorStoreId.getOrNull())

                    /**
                     * Sets [Builder.vectorStoreId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.vectorStoreId] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun vectorStoreId(vectorStoreId: JsonField<String>) = apply {
                        this.vectorStoreId = vectorStoreId
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [OrganizationUsageFileSearchesResult].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .numRequests()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): OrganizationUsageFileSearchesResult =
                        OrganizationUsageFileSearchesResult(
                            checkRequired("numRequests", numRequests),
                            object_,
                            apiKeyId,
                            projectId,
                            userId,
                            vectorStoreId,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): OrganizationUsageFileSearchesResult = apply {
                    if (validated) {
                        return@apply
                    }

                    numRequestsOrThrow()
                    object_OrThrow()
                    apiKeyId()
                    projectId()
                    userId()
                    vectorStoreId()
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
                @JvmSynthetic
                internal fun validity(): Int =
                    (if (numRequests.asKnown().isPresent) 1 else 0) +
                        object_.let {
                            if (it == JsonValue.from("organization.usage.file_searches.result")) 1
                            else 0
                        } +
                        (if (apiKeyId.asKnown().isPresent) 1 else 0) +
                        (if (projectId.asKnown().isPresent) 1 else 0) +
                        (if (userId.asKnown().isPresent) 1 else 0) +
                        (if (vectorStoreId.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is OrganizationUsageFileSearchesResult &&
                        numRequests == other.numRequests &&
                        object_ == other.object_ &&
                        apiKeyId == other.apiKeyId &&
                        projectId == other.projectId &&
                        userId == other.userId &&
                        vectorStoreId == other.vectorStoreId &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(
                        numRequests,
                        object_,
                        apiKeyId,
                        projectId,
                        userId,
                        vectorStoreId,
                        additionalProperties,
                    )
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "OrganizationUsageFileSearchesResult{numRequests=$numRequests, object_=$object_, apiKeyId=$apiKeyId, projectId=$projectId, userId=$userId, vectorStoreId=$vectorStoreId, additionalProperties=$additionalProperties}"
            }

            /** The aggregated web search calls usage details of the specific time bucket. */
            class OrganizationUsageWebSearchesResult
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val numModelRequests: JsonField<Long>,
                private val numRequests: JsonField<Long>,
                private val object_: JsonValue,
                private val apiKeyId: JsonField<String>,
                private val apiSource: JsonField<ApiSource>,
                private val contextLevel: JsonField<String>,
                private val model: JsonField<String>,
                private val projectId: JsonField<String>,
                private val userId: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("num_model_requests")
                    @ExcludeMissing
                    numModelRequests: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("num_requests")
                    @ExcludeMissing
                    numRequests: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
                    @JsonProperty("api_key_id")
                    @ExcludeMissing
                    apiKeyId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("api_source")
                    @ExcludeMissing
                    apiSource: JsonField<ApiSource> = JsonMissing.of(),
                    @JsonProperty("context_level")
                    @ExcludeMissing
                    contextLevel: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("model")
                    @ExcludeMissing
                    model: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("project_id")
                    @ExcludeMissing
                    projectId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("user_id")
                    @ExcludeMissing
                    userId: JsonField<String> = JsonMissing.of(),
                ) : this(
                    numModelRequests,
                    numRequests,
                    object_,
                    apiKeyId,
                    apiSource,
                    contextLevel,
                    model,
                    projectId,
                    userId,
                    mutableMapOf(),
                )

                /**
                 * The count of model requests. The schema requires this property. Returns empty if
                 * the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun numModelRequests(): java.util.Optional<Long> =
                    numModelRequests.getOptional("num_model_requests")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun numModelRequestsOrThrow(): Long =
                    numModelRequests.getRequired("num_model_requests")

                /**
                 * The count of web search calls. The schema requires this property. Returns empty
                 * if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun numRequests(): java.util.Optional<Long> =
                    numRequests.getOptional("num_requests")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun numRequestsOrThrow(): Long = numRequests.getRequired("num_requests")

                /**
                 * The schema requires this property. Returns empty if the JSON property is missing
                 * or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun object_(): java.util.Optional<JsonValue> {
                    val raw = object_
                    return when {
                        raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                        !(raw == JsonValue.from("organization.usage.web_searches.result")) ->
                            throw OpenAIInvalidDataException("`object` is invalid")
                        else -> java.util.Optional.of(raw)
                    }
                }

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun object_OrThrow(): JsonValue =
                    object_().orElseGet { object_.getRequired("object") }

                @JsonProperty("object")
                @ExcludeMissing
                fun _object_(): JsonField<JsonValue> = object_

                /**
                 * When `group_by=api_key_id`, this field provides the API key ID of the grouped
                 * usage result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun apiKeyId(): java.util.Optional<String> = apiKeyId.getOptional("api_key_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun apiKeyIdOrThrow(): String = apiKeyId.getRequired("api_key_id")

                /**
                 * When grouped by `api_source`, `agents_api` identifies attributed Agents API
                 * activity and `unlabeled` includes all records without published source
                 * attribution, including historical and unknown origins. Unlabeled does not imply
                 * direct API usage. Without source grouping, this field is null. Returns empty if
                 * the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun apiSource(): java.util.Optional<ApiSource> = apiSource.getOptional("api_source")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun apiSourceOrThrow(): ApiSource = apiSource.getRequired("api_source")

                /**
                 * When `group_by=context_level`, this field provides the search context size of the
                 * grouped usage result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun contextLevel(): java.util.Optional<String> =
                    contextLevel.getOptional("context_level")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun contextLevelOrThrow(): String = contextLevel.getRequired("context_level")

                /**
                 * When `group_by=model`, this field provides the model name of the grouped usage
                 * result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun model(): java.util.Optional<String> = model.getOptional("model")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun modelOrThrow(): String = model.getRequired("model")

                /**
                 * When `group_by=project_id`, this field provides the project ID of the grouped
                 * usage result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun projectId(): java.util.Optional<String> = projectId.getOptional("project_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun projectIdOrThrow(): String = projectId.getRequired("project_id")

                /**
                 * When `group_by=user_id`, this field provides the user ID of the grouped usage
                 * result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun userId(): java.util.Optional<String> = userId.getOptional("user_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun userIdOrThrow(): String = userId.getRequired("user_id")

                /**
                 * Returns the raw JSON value of [numModelRequests].
                 *
                 * Unlike [numModelRequests], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("num_model_requests")
                @ExcludeMissing
                fun _numModelRequests(): JsonField<Long> = numModelRequests

                /**
                 * Returns the raw JSON value of [numRequests].
                 *
                 * Unlike [numRequests], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("num_requests")
                @ExcludeMissing
                fun _numRequests(): JsonField<Long> = numRequests

                /**
                 * Returns the raw JSON value of [apiKeyId].
                 *
                 * Unlike [apiKeyId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("api_key_id")
                @ExcludeMissing
                fun _apiKeyId(): JsonField<String> = apiKeyId

                /**
                 * Returns the raw JSON value of [apiSource].
                 *
                 * Unlike [apiSource], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("api_source")
                @ExcludeMissing
                fun _apiSource(): JsonField<ApiSource> = apiSource

                /**
                 * Returns the raw JSON value of [contextLevel].
                 *
                 * Unlike [contextLevel], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("context_level")
                @ExcludeMissing
                fun _contextLevel(): JsonField<String> = contextLevel

                /**
                 * Returns the raw JSON value of [model].
                 *
                 * Unlike [model], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<String> = model

                /**
                 * Returns the raw JSON value of [projectId].
                 *
                 * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("project_id")
                @ExcludeMissing
                fun _projectId(): JsonField<String> = projectId

                /**
                 * Returns the raw JSON value of [userId].
                 *
                 * Unlike [userId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("user_id") @ExcludeMissing fun _userId(): JsonField<String> = userId

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                /**
                 * Returns an immutable snapshot of all present JSON properties, including declared
                 * and additional properties.
                 *
                 * Keys use their JSON names. Declared properties take precedence over additional
                 * properties with the same name. Missing properties are omitted, while explicit
                 * nulls and unrecognized values are preserved.
                 */
                fun _allProperties(): Map<String, JsonValue> =
                    collectAllProperties(
                        additionalProperties,
                        "num_model_requests" to this.numModelRequests,
                        "num_requests" to this.numRequests,
                        "object" to this.object_,
                        "api_key_id" to this.apiKeyId,
                        "api_source" to this.apiSource,
                        "context_level" to this.contextLevel,
                        "model" to this.model,
                        "project_id" to this.projectId,
                        "user_id" to this.userId,
                    )

                @JvmSynthetic
                internal fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                @JsonAnyGetter
                @ExcludeMissing
                private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of
                     * [OrganizationUsageWebSearchesResult].
                     *
                     * The following fields are required:
                     * ```java
                     * .numModelRequests()
                     * .numRequests()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [OrganizationUsageWebSearchesResult]. */
                class Builder internal constructor() {

                    private var numModelRequests: JsonField<Long>? = null
                    private var numRequests: JsonField<Long>? = null
                    private var object_: JsonValue =
                        JsonValue.from("organization.usage.web_searches.result")
                    private var apiKeyId: JsonField<String> = JsonMissing.of()
                    private var apiSource: JsonField<ApiSource> = JsonMissing.of()
                    private var contextLevel: JsonField<String> = JsonMissing.of()
                    private var model: JsonField<String> = JsonMissing.of()
                    private var projectId: JsonField<String> = JsonMissing.of()
                    private var userId: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(
                        organizationUsageWebSearchesResult: OrganizationUsageWebSearchesResult
                    ) = apply {
                        numModelRequests = organizationUsageWebSearchesResult.numModelRequests
                        numRequests = organizationUsageWebSearchesResult.numRequests
                        object_ = organizationUsageWebSearchesResult.object_
                        apiKeyId = organizationUsageWebSearchesResult.apiKeyId
                        apiSource = organizationUsageWebSearchesResult.apiSource
                        contextLevel = organizationUsageWebSearchesResult.contextLevel
                        model = organizationUsageWebSearchesResult.model
                        projectId = organizationUsageWebSearchesResult.projectId
                        userId = organizationUsageWebSearchesResult.userId
                        additionalProperties =
                            organizationUsageWebSearchesResult.additionalProperties.toMutableMap()
                    }

                    /** The count of model requests. */
                    fun numModelRequests(numModelRequests: Long) =
                        numModelRequests(JsonField.of(numModelRequests))

                    /**
                     * Sets [Builder.numModelRequests] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.numModelRequests] with a well-typed [Long]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun numModelRequests(numModelRequests: JsonField<Long>) = apply {
                        this.numModelRequests = numModelRequests
                    }

                    /** The count of web search calls. */
                    fun numRequests(numRequests: Long) = numRequests(JsonField.of(numRequests))

                    /**
                     * Sets [Builder.numRequests] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.numRequests] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun numRequests(numRequests: JsonField<Long>) = apply {
                        this.numRequests = numRequests
                    }

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from("organization.usage.web_searches.result")
                     * ```
                     *
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun object_(object_: JsonValue) = apply { this.object_ = object_ }

                    /**
                     * When `group_by=api_key_id`, this field provides the API key ID of the grouped
                     * usage result.
                     */
                    fun apiKeyId(apiKeyId: String?) = apiKeyId(JsonField.ofNullable(apiKeyId))

                    /** Alias for calling [Builder.apiKeyId] with `apiKeyId.orElse(null)`. */
                    fun apiKeyId(apiKeyId: Optional<String>) = apiKeyId(apiKeyId.getOrNull())

                    /**
                     * Sets [Builder.apiKeyId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.apiKeyId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun apiKeyId(apiKeyId: JsonField<String>) = apply { this.apiKeyId = apiKeyId }

                    /**
                     * When grouped by `api_source`, `agents_api` identifies attributed Agents API
                     * activity and `unlabeled` includes all records without published source
                     * attribution, including historical and unknown origins. Unlabeled does not
                     * imply direct API usage. Without source grouping, this field is null.
                     */
                    fun apiSource(apiSource: ApiSource?) =
                        apiSource(JsonField.ofNullable(apiSource))

                    /** Alias for calling [Builder.apiSource] with `apiSource.orElse(null)`. */
                    fun apiSource(apiSource: Optional<ApiSource>) = apiSource(apiSource.getOrNull())

                    /**
                     * Sets [Builder.apiSource] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.apiSource] with a well-typed [ApiSource]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun apiSource(apiSource: JsonField<ApiSource>) = apply {
                        this.apiSource = apiSource
                    }

                    /**
                     * When `group_by=context_level`, this field provides the search context size of
                     * the grouped usage result.
                     */
                    fun contextLevel(contextLevel: String?) =
                        contextLevel(JsonField.ofNullable(contextLevel))

                    /**
                     * Alias for calling [Builder.contextLevel] with `contextLevel.orElse(null)`.
                     */
                    fun contextLevel(contextLevel: Optional<String>) =
                        contextLevel(contextLevel.getOrNull())

                    /**
                     * Sets [Builder.contextLevel] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.contextLevel] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun contextLevel(contextLevel: JsonField<String>) = apply {
                        this.contextLevel = contextLevel
                    }

                    /**
                     * When `group_by=model`, this field provides the model name of the grouped
                     * usage result.
                     */
                    fun model(model: String?) = model(JsonField.ofNullable(model))

                    /** Alias for calling [Builder.model] with `model.orElse(null)`. */
                    fun model(model: Optional<String>) = model(model.getOrNull())

                    /**
                     * Sets [Builder.model] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.model] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun model(model: JsonField<String>) = apply { this.model = model }

                    /**
                     * When `group_by=project_id`, this field provides the project ID of the grouped
                     * usage result.
                     */
                    fun projectId(projectId: String?) = projectId(JsonField.ofNullable(projectId))

                    /** Alias for calling [Builder.projectId] with `projectId.orElse(null)`. */
                    fun projectId(projectId: Optional<String>) = projectId(projectId.getOrNull())

                    /**
                     * Sets [Builder.projectId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.projectId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun projectId(projectId: JsonField<String>) = apply {
                        this.projectId = projectId
                    }

                    /**
                     * When `group_by=user_id`, this field provides the user ID of the grouped usage
                     * result.
                     */
                    fun userId(userId: String?) = userId(JsonField.ofNullable(userId))

                    /** Alias for calling [Builder.userId] with `userId.orElse(null)`. */
                    fun userId(userId: Optional<String>) = userId(userId.getOrNull())

                    /**
                     * Sets [Builder.userId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.userId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun userId(userId: JsonField<String>) = apply { this.userId = userId }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [OrganizationUsageWebSearchesResult].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .numModelRequests()
                     * .numRequests()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): OrganizationUsageWebSearchesResult =
                        OrganizationUsageWebSearchesResult(
                            checkRequired("numModelRequests", numModelRequests),
                            checkRequired("numRequests", numRequests),
                            object_,
                            apiKeyId,
                            apiSource,
                            contextLevel,
                            model,
                            projectId,
                            userId,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): OrganizationUsageWebSearchesResult = apply {
                    if (validated) {
                        return@apply
                    }

                    numModelRequestsOrThrow()
                    numRequestsOrThrow()
                    object_OrThrow()
                    apiKeyId()
                    apiSource().ifPresent { it.validate() }
                    contextLevel()
                    model()
                    projectId()
                    userId()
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
                @JvmSynthetic
                internal fun validity(): Int =
                    (if (numModelRequests.asKnown().isPresent) 1 else 0) +
                        (if (numRequests.asKnown().isPresent) 1 else 0) +
                        object_.let {
                            if (it == JsonValue.from("organization.usage.web_searches.result")) 1
                            else 0
                        } +
                        (if (apiKeyId.asKnown().isPresent) 1 else 0) +
                        (apiSource.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (contextLevel.asKnown().isPresent) 1 else 0) +
                        (if (model.asKnown().isPresent) 1 else 0) +
                        (if (projectId.asKnown().isPresent) 1 else 0) +
                        (if (userId.asKnown().isPresent) 1 else 0)

                /**
                 * When grouped by `api_source`, `agents_api` identifies attributed Agents API
                 * activity and `unlabeled` includes all records without published source
                 * attribution, including historical and unknown origins. Unlabeled does not imply
                 * direct API usage. Without source grouping, this field is null.
                 */
                class ApiSource
                @JsonCreator
                private constructor(private val value: JsonField<String>) : Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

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
                     * An enum containing [ApiSource]'s known values, as well as an [_UNKNOWN]
                     * member.
                     *
                     * An instance of [ApiSource] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        AGENTS_API,
                        UNLABELED,
                        /**
                         * An enum member indicating that [ApiSource] was instantiated with an
                         * unknown value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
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
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws OpenAIInvalidDataException if this class instance's value is a not a
                     *   known member.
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
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws OpenAIInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            OpenAIInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws OpenAIInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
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
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is ApiSource && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is OrganizationUsageWebSearchesResult &&
                        numModelRequests == other.numModelRequests &&
                        numRequests == other.numRequests &&
                        object_ == other.object_ &&
                        apiKeyId == other.apiKeyId &&
                        apiSource == other.apiSource &&
                        contextLevel == other.contextLevel &&
                        model == other.model &&
                        projectId == other.projectId &&
                        userId == other.userId &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(
                        numModelRequests,
                        numRequests,
                        object_,
                        apiKeyId,
                        apiSource,
                        contextLevel,
                        model,
                        projectId,
                        userId,
                        additionalProperties,
                    )
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "OrganizationUsageWebSearchesResult{numModelRequests=$numModelRequests, numRequests=$numRequests, object_=$object_, apiKeyId=$apiKeyId, apiSource=$apiSource, contextLevel=$contextLevel, model=$model, projectId=$projectId, userId=$userId, additionalProperties=$additionalProperties}"
            }

            /** The aggregated costs details of the specific time bucket. */
            class OrganizationCostsResult
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val object_: JsonValue,
                private val amount: JsonField<Amount>,
                private val apiKeyId: JsonField<String>,
                private val apiSource: JsonField<ApiSource>,
                private val completionWindow: JsonField<CompletionWindow>,
                private val lineItem: JsonField<String>,
                private val listAmount: JsonField<ListAmount>,
                private val model: JsonField<String>,
                private val modelFamily: JsonField<String>,
                private val projectId: JsonField<String>,
                private val quantity: JsonField<Double>,
                private val quantityUnit: JsonField<CostQuantityUnit>,
                private val tokenType: JsonField<String>,
                private val userId: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
                    @JsonProperty("amount")
                    @ExcludeMissing
                    amount: JsonField<Amount> = JsonMissing.of(),
                    @JsonProperty("api_key_id")
                    @ExcludeMissing
                    apiKeyId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("api_source")
                    @ExcludeMissing
                    apiSource: JsonField<ApiSource> = JsonMissing.of(),
                    @JsonProperty("completion_window")
                    @ExcludeMissing
                    completionWindow: JsonField<CompletionWindow> = JsonMissing.of(),
                    @JsonProperty("line_item")
                    @ExcludeMissing
                    lineItem: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("list_amount")
                    @ExcludeMissing
                    listAmount: JsonField<ListAmount> = JsonMissing.of(),
                    @JsonProperty("model")
                    @ExcludeMissing
                    model: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("model_family")
                    @ExcludeMissing
                    modelFamily: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("project_id")
                    @ExcludeMissing
                    projectId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("quantity")
                    @ExcludeMissing
                    quantity: JsonField<Double> = JsonMissing.of(),
                    @JsonProperty("quantity_unit")
                    @ExcludeMissing
                    quantityUnit: JsonField<CostQuantityUnit> = JsonMissing.of(),
                    @JsonProperty("token_type")
                    @ExcludeMissing
                    tokenType: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("user_id")
                    @ExcludeMissing
                    userId: JsonField<String> = JsonMissing.of(),
                ) : this(
                    object_,
                    amount,
                    apiKeyId,
                    apiSource,
                    completionWindow,
                    lineItem,
                    listAmount,
                    model,
                    modelFamily,
                    projectId,
                    quantity,
                    quantityUnit,
                    tokenType,
                    userId,
                    mutableMapOf(),
                )

                /**
                 * The schema requires this property. Returns empty if the JSON property is missing
                 * or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun object_(): java.util.Optional<JsonValue> {
                    val raw = object_
                    return when {
                        raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                        !(raw == JsonValue.from("organization.costs.result")) ->
                            throw OpenAIInvalidDataException("`object` is invalid")
                        else -> java.util.Optional.of(raw)
                    }
                }

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun object_OrThrow(): JsonValue =
                    object_().orElseGet { object_.getRequired("object") }

                @JsonProperty("object")
                @ExcludeMissing
                fun _object_(): JsonField<JsonValue> = object_

                /**
                 * The monetary value in its associated currency. Returns empty if the JSON property
                 * is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun amount(): java.util.Optional<Amount> = amount.getOptional("amount")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun amountOrThrow(): Amount = amount.getRequired("amount")

                /**
                 * When `group_by=api_key_id`, this field provides the API Key ID of the grouped
                 * costs result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun apiKeyId(): java.util.Optional<String> = apiKeyId.getOptional("api_key_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun apiKeyIdOrThrow(): String = apiKeyId.getRequired("api_key_id")

                /**
                 * When grouped by `api_source`, `agents_api` identifies attributed Agents API
                 * activity and `unlabeled` includes all records without published source
                 * attribution, including historical and unknown origins. Unlabeled does not imply
                 * direct API usage. Without source grouping, this field is null. Returns empty if
                 * the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun apiSource(): java.util.Optional<ApiSource> = apiSource.getOptional("api_source")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun apiSourceOrThrow(): ApiSource = apiSource.getRequired("api_source")

                /**
                 * The background completion window for this result. When group_by includes
                 * completion_window, the value is 2h, 8h, or unlabeled if the window is unknown or
                 * does not apply. Otherwise, the value is null. Returns empty if the JSON property
                 * is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun completionWindow(): java.util.Optional<CompletionWindow> =
                    completionWindow.getOptional("completion_window")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun completionWindowOrThrow(): CompletionWindow =
                    completionWindow.getRequired("completion_window")

                /**
                 * When `group_by=line_item`, this field provides the line item of the grouped costs
                 * result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun lineItem(): java.util.Optional<String> = lineItem.getOptional("line_item")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun lineItemOrThrow(): String = lineItem.getRequired("line_item")

                /**
                 * Cost at the list prices in effect when the usage occurred, before discounts and
                 * incentives. Includes signed adjustments. Null for buckets before December 17,
                 * 2026 (UTC). Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun listAmount(): java.util.Optional<ListAmount> =
                    listAmount.getOptional("list_amount")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun listAmountOrThrow(): ListAmount = listAmount.getRequired("list_amount")

                /**
                 * The model associated with the billed product, including purchased capacity. This
                 * may differ from the model ID used in a request, including fine-tuned model IDs.
                 * Null when line_item is null or a model association is unavailable or not
                 * applicable. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun model(): java.util.Optional<String> = model.getOptional("model")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun modelOrThrow(): String = model.getRequired("model")

                /**
                 * Billing reporting-family label when grouped by model_family. Null for charges
                 * without a mapping, or when not grouped by family, even if filtered. New labels
                 * may be added, and some labels describe non-model charges. Returns empty if the
                 * JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun modelFamily(): java.util.Optional<String> =
                    modelFamily.getOptional("model_family")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun modelFamilyOrThrow(): String = modelFamily.getRequired("model_family")

                /**
                 * When `group_by=project_id`, this field provides the project ID of the grouped
                 * costs result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun projectId(): java.util.Optional<String> = projectId.getOptional("project_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun projectIdOrThrow(): String = projectId.getRequired("project_id")

                /**
                 * When `group_by=line_item`, this field provides the quantity of the grouped costs
                 * result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun quantity(): java.util.Optional<Double> = quantity.getOptional("quantity")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun quantityOrThrow(): Double = quantity.getRequired("quantity")

                /**
                 * The unit of the `quantity` value. If no single supported unit applies to the
                 * result, this field is `null`. Returns empty if the JSON property is missing or
                 * null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun quantityUnit(): java.util.Optional<CostQuantityUnit> =
                    quantityUnit.getOptional("quantity_unit")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun quantityUnitOrThrow(): CostQuantityUnit =
                    quantityUnit.getRequired("quantity_unit")

                /**
                 * The billed token category: `input`, `output`, `input_cached`,
                 * `input_cache_write_30m`, `input_cache_write_12h`, or `total`. For inference
                 * charges, `input` excludes separately billed cache reads and writes. For Scale
                 * Tier purchases, these categories describe purchased capacity. Null when line_item
                 * is null or when the category is unknown or inapplicable. Additional values may be
                 * introduced in the future. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun tokenType(): java.util.Optional<String> = tokenType.getOptional("token_type")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun tokenTypeOrThrow(): String = tokenType.getRequired("token_type")

                /**
                 * When `group_by=user_id`, this field provides the user ID of the grouped costs
                 * result. Returns empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun userId(): java.util.Optional<String> = userId.getOptional("user_id")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun userIdOrThrow(): String = userId.getRequired("user_id")

                /**
                 * Returns the raw JSON value of [amount].
                 *
                 * Unlike [amount], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("amount") @ExcludeMissing fun _amount(): JsonField<Amount> = amount

                /**
                 * Returns the raw JSON value of [apiKeyId].
                 *
                 * Unlike [apiKeyId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("api_key_id")
                @ExcludeMissing
                fun _apiKeyId(): JsonField<String> = apiKeyId

                /**
                 * Returns the raw JSON value of [apiSource].
                 *
                 * Unlike [apiSource], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("api_source")
                @ExcludeMissing
                fun _apiSource(): JsonField<ApiSource> = apiSource

                /**
                 * Returns the raw JSON value of [completionWindow].
                 *
                 * Unlike [completionWindow], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("completion_window")
                @ExcludeMissing
                fun _completionWindow(): JsonField<CompletionWindow> = completionWindow

                /**
                 * Returns the raw JSON value of [lineItem].
                 *
                 * Unlike [lineItem], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("line_item")
                @ExcludeMissing
                fun _lineItem(): JsonField<String> = lineItem

                /**
                 * Returns the raw JSON value of [listAmount].
                 *
                 * Unlike [listAmount], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("list_amount")
                @ExcludeMissing
                fun _listAmount(): JsonField<ListAmount> = listAmount

                /**
                 * Returns the raw JSON value of [model].
                 *
                 * Unlike [model], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<String> = model

                /**
                 * Returns the raw JSON value of [modelFamily].
                 *
                 * Unlike [modelFamily], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("model_family")
                @ExcludeMissing
                fun _modelFamily(): JsonField<String> = modelFamily

                /**
                 * Returns the raw JSON value of [projectId].
                 *
                 * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("project_id")
                @ExcludeMissing
                fun _projectId(): JsonField<String> = projectId

                /**
                 * Returns the raw JSON value of [quantity].
                 *
                 * Unlike [quantity], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("quantity")
                @ExcludeMissing
                fun _quantity(): JsonField<Double> = quantity

                /**
                 * Returns the raw JSON value of [quantityUnit].
                 *
                 * Unlike [quantityUnit], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("quantity_unit")
                @ExcludeMissing
                fun _quantityUnit(): JsonField<CostQuantityUnit> = quantityUnit

                /**
                 * Returns the raw JSON value of [tokenType].
                 *
                 * Unlike [tokenType], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("token_type")
                @ExcludeMissing
                fun _tokenType(): JsonField<String> = tokenType

                /**
                 * Returns the raw JSON value of [userId].
                 *
                 * Unlike [userId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("user_id") @ExcludeMissing fun _userId(): JsonField<String> = userId

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                /**
                 * Returns an immutable snapshot of all present JSON properties, including declared
                 * and additional properties.
                 *
                 * Keys use their JSON names. Declared properties take precedence over additional
                 * properties with the same name. Missing properties are omitted, while explicit
                 * nulls and unrecognized values are preserved.
                 */
                fun _allProperties(): Map<String, JsonValue> =
                    collectAllProperties(
                        additionalProperties,
                        "object" to this.object_,
                        "amount" to this.amount,
                        "api_key_id" to this.apiKeyId,
                        "api_source" to this.apiSource,
                        "completion_window" to this.completionWindow,
                        "line_item" to this.lineItem,
                        "list_amount" to this.listAmount,
                        "model" to this.model,
                        "model_family" to this.modelFamily,
                        "project_id" to this.projectId,
                        "quantity" to this.quantity,
                        "quantity_unit" to this.quantityUnit,
                        "token_type" to this.tokenType,
                        "user_id" to this.userId,
                    )

                @JvmSynthetic
                internal fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                @JsonAnyGetter
                @ExcludeMissing
                private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of
                     * [OrganizationCostsResult].
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [OrganizationCostsResult]. */
                class Builder internal constructor() {

                    private var object_: JsonValue = JsonValue.from("organization.costs.result")
                    private var amount: JsonField<Amount> = JsonMissing.of()
                    private var apiKeyId: JsonField<String> = JsonMissing.of()
                    private var apiSource: JsonField<ApiSource> = JsonMissing.of()
                    private var completionWindow: JsonField<CompletionWindow> = JsonMissing.of()
                    private var lineItem: JsonField<String> = JsonMissing.of()
                    private var listAmount: JsonField<ListAmount> = JsonMissing.of()
                    private var model: JsonField<String> = JsonMissing.of()
                    private var modelFamily: JsonField<String> = JsonMissing.of()
                    private var projectId: JsonField<String> = JsonMissing.of()
                    private var quantity: JsonField<Double> = JsonMissing.of()
                    private var quantityUnit: JsonField<CostQuantityUnit> = JsonMissing.of()
                    private var tokenType: JsonField<String> = JsonMissing.of()
                    private var userId: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(organizationCostsResult: OrganizationCostsResult) = apply {
                        object_ = organizationCostsResult.object_
                        amount = organizationCostsResult.amount
                        apiKeyId = organizationCostsResult.apiKeyId
                        apiSource = organizationCostsResult.apiSource
                        completionWindow = organizationCostsResult.completionWindow
                        lineItem = organizationCostsResult.lineItem
                        listAmount = organizationCostsResult.listAmount
                        model = organizationCostsResult.model
                        modelFamily = organizationCostsResult.modelFamily
                        projectId = organizationCostsResult.projectId
                        quantity = organizationCostsResult.quantity
                        quantityUnit = organizationCostsResult.quantityUnit
                        tokenType = organizationCostsResult.tokenType
                        userId = organizationCostsResult.userId
                        additionalProperties =
                            organizationCostsResult.additionalProperties.toMutableMap()
                    }

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from("organization.costs.result")
                     * ```
                     *
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun object_(object_: JsonValue) = apply { this.object_ = object_ }

                    /** The monetary value in its associated currency. */
                    fun amount(amount: Amount) = amount(JsonField.of(amount))

                    /**
                     * Sets [Builder.amount] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.amount] with a well-typed [Amount] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun amount(amount: JsonField<Amount>) = apply { this.amount = amount }

                    /**
                     * When `group_by=api_key_id`, this field provides the API Key ID of the grouped
                     * costs result.
                     */
                    fun apiKeyId(apiKeyId: String?) = apiKeyId(JsonField.ofNullable(apiKeyId))

                    /** Alias for calling [Builder.apiKeyId] with `apiKeyId.orElse(null)`. */
                    fun apiKeyId(apiKeyId: Optional<String>) = apiKeyId(apiKeyId.getOrNull())

                    /**
                     * Sets [Builder.apiKeyId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.apiKeyId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun apiKeyId(apiKeyId: JsonField<String>) = apply { this.apiKeyId = apiKeyId }

                    /**
                     * When grouped by `api_source`, `agents_api` identifies attributed Agents API
                     * activity and `unlabeled` includes all records without published source
                     * attribution, including historical and unknown origins. Unlabeled does not
                     * imply direct API usage. Without source grouping, this field is null.
                     */
                    fun apiSource(apiSource: ApiSource?) =
                        apiSource(JsonField.ofNullable(apiSource))

                    /** Alias for calling [Builder.apiSource] with `apiSource.orElse(null)`. */
                    fun apiSource(apiSource: Optional<ApiSource>) = apiSource(apiSource.getOrNull())

                    /**
                     * Sets [Builder.apiSource] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.apiSource] with a well-typed [ApiSource]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun apiSource(apiSource: JsonField<ApiSource>) = apply {
                        this.apiSource = apiSource
                    }

                    /**
                     * The background completion window for this result. When group_by includes
                     * completion_window, the value is 2h, 8h, or unlabeled if the window is unknown
                     * or does not apply. Otherwise, the value is null.
                     */
                    fun completionWindow(completionWindow: CompletionWindow?) =
                        completionWindow(JsonField.ofNullable(completionWindow))

                    /**
                     * Alias for calling [Builder.completionWindow] with
                     * `completionWindow.orElse(null)`.
                     */
                    fun completionWindow(completionWindow: Optional<CompletionWindow>) =
                        completionWindow(completionWindow.getOrNull())

                    /**
                     * Sets [Builder.completionWindow] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.completionWindow] with a well-typed
                     * [CompletionWindow] value instead. This method is primarily for setting the
                     * field to an undocumented or not yet supported value.
                     */
                    fun completionWindow(completionWindow: JsonField<CompletionWindow>) = apply {
                        this.completionWindow = completionWindow
                    }

                    /**
                     * When `group_by=line_item`, this field provides the line item of the grouped
                     * costs result.
                     */
                    fun lineItem(lineItem: String?) = lineItem(JsonField.ofNullable(lineItem))

                    /** Alias for calling [Builder.lineItem] with `lineItem.orElse(null)`. */
                    fun lineItem(lineItem: Optional<String>) = lineItem(lineItem.getOrNull())

                    /**
                     * Sets [Builder.lineItem] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.lineItem] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun lineItem(lineItem: JsonField<String>) = apply { this.lineItem = lineItem }

                    /**
                     * Cost at the list prices in effect when the usage occurred, before discounts
                     * and incentives. Includes signed adjustments. Null for buckets before December
                     * 17, 2026 (UTC).
                     */
                    fun listAmount(listAmount: ListAmount?) =
                        listAmount(JsonField.ofNullable(listAmount))

                    /** Alias for calling [Builder.listAmount] with `listAmount.orElse(null)`. */
                    fun listAmount(listAmount: Optional<ListAmount>) =
                        listAmount(listAmount.getOrNull())

                    /**
                     * Sets [Builder.listAmount] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.listAmount] with a well-typed [ListAmount]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun listAmount(listAmount: JsonField<ListAmount>) = apply {
                        this.listAmount = listAmount
                    }

                    /**
                     * The model associated with the billed product, including purchased capacity.
                     * This may differ from the model ID used in a request, including fine-tuned
                     * model IDs. Null when line_item is null or a model association is unavailable
                     * or not applicable.
                     */
                    fun model(model: String?) = model(JsonField.ofNullable(model))

                    /** Alias for calling [Builder.model] with `model.orElse(null)`. */
                    fun model(model: Optional<String>) = model(model.getOrNull())

                    /**
                     * Sets [Builder.model] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.model] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun model(model: JsonField<String>) = apply { this.model = model }

                    /**
                     * Billing reporting-family label when grouped by model_family. Null for charges
                     * without a mapping, or when not grouped by family, even if filtered. New
                     * labels may be added, and some labels describe non-model charges.
                     */
                    fun modelFamily(modelFamily: String?) =
                        modelFamily(JsonField.ofNullable(modelFamily))

                    /** Alias for calling [Builder.modelFamily] with `modelFamily.orElse(null)`. */
                    fun modelFamily(modelFamily: Optional<String>) =
                        modelFamily(modelFamily.getOrNull())

                    /**
                     * Sets [Builder.modelFamily] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.modelFamily] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun modelFamily(modelFamily: JsonField<String>) = apply {
                        this.modelFamily = modelFamily
                    }

                    /**
                     * When `group_by=project_id`, this field provides the project ID of the grouped
                     * costs result.
                     */
                    fun projectId(projectId: String?) = projectId(JsonField.ofNullable(projectId))

                    /** Alias for calling [Builder.projectId] with `projectId.orElse(null)`. */
                    fun projectId(projectId: Optional<String>) = projectId(projectId.getOrNull())

                    /**
                     * Sets [Builder.projectId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.projectId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun projectId(projectId: JsonField<String>) = apply {
                        this.projectId = projectId
                    }

                    /**
                     * When `group_by=line_item`, this field provides the quantity of the grouped
                     * costs result.
                     */
                    fun quantity(quantity: Double?) = quantity(JsonField.ofNullable(quantity))

                    /**
                     * Alias for [Builder.quantity].
                     *
                     * This unboxed primitive overload exists for backwards compatibility.
                     */
                    fun quantity(quantity: Double) = quantity(quantity as Double?)

                    /** Alias for calling [Builder.quantity] with `quantity.orElse(null)`. */
                    fun quantity(quantity: Optional<Double>) = quantity(quantity.getOrNull())

                    /**
                     * Sets [Builder.quantity] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.quantity] with a well-typed [Double] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun quantity(quantity: JsonField<Double>) = apply { this.quantity = quantity }

                    /**
                     * The unit of the `quantity` value. If no single supported unit applies to the
                     * result, this field is `null`.
                     */
                    fun quantityUnit(quantityUnit: CostQuantityUnit?) =
                        quantityUnit(JsonField.ofNullable(quantityUnit))

                    /**
                     * Alias for calling [Builder.quantityUnit] with `quantityUnit.orElse(null)`.
                     */
                    fun quantityUnit(quantityUnit: Optional<CostQuantityUnit>) =
                        quantityUnit(quantityUnit.getOrNull())

                    /**
                     * Sets [Builder.quantityUnit] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.quantityUnit] with a well-typed
                     * [CostQuantityUnit] value instead. This method is primarily for setting the
                     * field to an undocumented or not yet supported value.
                     */
                    fun quantityUnit(quantityUnit: JsonField<CostQuantityUnit>) = apply {
                        this.quantityUnit = quantityUnit
                    }

                    /**
                     * Sets [quantityUnit] to an arbitrary [String].
                     *
                     * You should usually call [quantityUnit] with a well-typed [CostQuantityUnit]
                     * constant instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun quantityUnit(value: String) = quantityUnit(CostQuantityUnit.of(value))

                    /**
                     * The billed token category: `input`, `output`, `input_cached`,
                     * `input_cache_write_30m`, `input_cache_write_12h`, or `total`. For inference
                     * charges, `input` excludes separately billed cache reads and writes. For Scale
                     * Tier purchases, these categories describe purchased capacity. Null when
                     * line_item is null or when the category is unknown or inapplicable. Additional
                     * values may be introduced in the future.
                     */
                    fun tokenType(tokenType: String?) = tokenType(JsonField.ofNullable(tokenType))

                    /** Alias for calling [Builder.tokenType] with `tokenType.orElse(null)`. */
                    fun tokenType(tokenType: Optional<String>) = tokenType(tokenType.getOrNull())

                    /**
                     * Sets [Builder.tokenType] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.tokenType] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun tokenType(tokenType: JsonField<String>) = apply {
                        this.tokenType = tokenType
                    }

                    /**
                     * When `group_by=user_id`, this field provides the user ID of the grouped costs
                     * result.
                     */
                    fun userId(userId: String?) = userId(JsonField.ofNullable(userId))

                    /** Alias for calling [Builder.userId] with `userId.orElse(null)`. */
                    fun userId(userId: Optional<String>) = userId(userId.getOrNull())

                    /**
                     * Sets [Builder.userId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.userId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun userId(userId: JsonField<String>) = apply { this.userId = userId }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [OrganizationCostsResult].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     */
                    fun build(): OrganizationCostsResult =
                        OrganizationCostsResult(
                            object_,
                            amount,
                            apiKeyId,
                            apiSource,
                            completionWindow,
                            lineItem,
                            listAmount,
                            model,
                            modelFamily,
                            projectId,
                            quantity,
                            quantityUnit,
                            tokenType,
                            userId,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OpenAIInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): OrganizationCostsResult = apply {
                    if (validated) {
                        return@apply
                    }

                    object_OrThrow()
                    amount().ifPresent { it.validate() }
                    apiKeyId()
                    apiSource().ifPresent { it.validate() }
                    completionWindow().ifPresent { it.validate() }
                    lineItem()
                    listAmount().ifPresent { it.validate() }
                    model()
                    modelFamily()
                    projectId()
                    quantity()
                    quantityUnit()
                    tokenType()
                    userId()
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
                @JvmSynthetic
                internal fun validity(): Int =
                    object_.let {
                        if (it == JsonValue.from("organization.costs.result")) 1 else 0
                    } +
                        (amount.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (apiKeyId.asKnown().isPresent) 1 else 0) +
                        (apiSource.asKnown().getOrNull()?.validity() ?: 0) +
                        (completionWindow.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (lineItem.asKnown().isPresent) 1 else 0) +
                        (listAmount.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (model.asKnown().isPresent) 1 else 0) +
                        (if (modelFamily.asKnown().isPresent) 1 else 0) +
                        (if (projectId.asKnown().isPresent) 1 else 0) +
                        (if (quantity.asKnown().isPresent) 1 else 0) +
                        (if (quantityUnit.asKnown().isPresent) 1 else 0) +
                        (if (tokenType.asKnown().isPresent) 1 else 0) +
                        (if (userId.asKnown().isPresent) 1 else 0)

                /** The monetary value in its associated currency. */
                class Amount
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val currency: JsonField<String>,
                    private val value: JsonField<Double>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("currency")
                        @ExcludeMissing
                        currency: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("value")
                        @ExcludeMissing
                        value: JsonField<Double> = JsonMissing.of(),
                    ) : this(currency, value, mutableMapOf())

                    /**
                     * Lowercase ISO-4217 currency e.g. "usd" Returns empty if the JSON property is
                     * missing or null.
                     *
                     * @throws OpenAIInvalidDataException if the value has an unexpected type.
                     */
                    fun currency(): java.util.Optional<String> = currency.getOptional("currency")

                    /**
                     * Returns the value or throws [OpenAIInvalidDataException] if it is missing,
                     * null, or invalid.
                     */
                    fun currencyOrThrow(): String = currency.getRequired("currency")

                    /**
                     * The numeric value of the cost. Returns empty if the JSON property is missing
                     * or null.
                     *
                     * @throws OpenAIInvalidDataException if the value has an unexpected type.
                     */
                    fun value(): java.util.Optional<Double> = value.getOptional("value")

                    /**
                     * Returns the value or throws [OpenAIInvalidDataException] if it is missing,
                     * null, or invalid.
                     */
                    fun valueOrThrow(): Double = value.getRequired("value")

                    /**
                     * Returns the raw JSON value of [currency].
                     *
                     * Unlike [currency], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("currency")
                    @ExcludeMissing
                    fun _currency(): JsonField<String> = currency

                    /**
                     * Returns the raw JSON value of [value].
                     *
                     * Unlike [value], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("value") @ExcludeMissing fun _value(): JsonField<Double> = value

                    @JsonAnySetter
                    private fun putAdditionalProperty(key: String, value: JsonValue) {
                        additionalProperties.put(key, value)
                    }

                    /**
                     * Returns an immutable snapshot of all present JSON properties, including
                     * declared and additional properties.
                     *
                     * Keys use their JSON names. Declared properties take precedence over
                     * additional properties with the same name. Missing properties are omitted,
                     * while explicit nulls and unrecognized values are preserved.
                     */
                    fun _allProperties(): Map<String, JsonValue> =
                        collectAllProperties(
                            additionalProperties,
                            "currency" to this.currency,
                            "value" to this.value,
                        )

                    @JvmSynthetic
                    internal fun _additionalProperties(): Map<String, JsonValue> =
                        Collections.unmodifiableMap(additionalProperties)

                    @JsonAnyGetter
                    @ExcludeMissing
                    private fun additionalProperties(): Map<String, JsonValue> =
                        additionalProperties

                    fun toBuilder() = Builder().from(this)

                    companion object {

                        /** Returns a mutable builder for constructing an instance of [Amount]. */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [Amount]. */
                    class Builder internal constructor() {

                        private var currency: JsonField<String> = JsonMissing.of()
                        private var value: JsonField<Double> = JsonMissing.of()
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(amount: Amount) = apply {
                            currency = amount.currency
                            value = amount.value
                            additionalProperties = amount.additionalProperties.toMutableMap()
                        }

                        /** Lowercase ISO-4217 currency e.g. "usd" */
                        fun currency(currency: String) = currency(JsonField.of(currency))

                        /**
                         * Sets [Builder.currency] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.currency] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun currency(currency: JsonField<String>) = apply {
                            this.currency = currency
                        }

                        /** The numeric value of the cost. */
                        fun value(value: Double) = value(JsonField.of(value))

                        /**
                         * Sets [Builder.value] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.value] with a well-typed [Double] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun value(value: JsonField<Double>) = apply { this.value = value }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [Amount].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         */
                        fun build(): Amount =
                            Amount(currency, value, additionalProperties.toMutableMap())
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws OpenAIInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Amount = apply {
                        if (validated) {
                            return@apply
                        }

                        currency()
                        value()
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
                    @JvmSynthetic
                    internal fun validity(): Int =
                        (if (currency.asKnown().isPresent) 1 else 0) +
                            (if (value.asKnown().isPresent) 1 else 0)

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Amount &&
                            currency == other.currency &&
                            value == other.value &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(currency, value, additionalProperties)
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "Amount{currency=$currency, value=$value, additionalProperties=$additionalProperties}"
                }

                /**
                 * When grouped by `api_source`, `agents_api` identifies attributed Agents API
                 * activity and `unlabeled` includes all records without published source
                 * attribution, including historical and unknown origins. Unlabeled does not imply
                 * direct API usage. Without source grouping, this field is null.
                 */
                class ApiSource
                @JsonCreator
                private constructor(private val value: JsonField<String>) : Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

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
                     * An enum containing [ApiSource]'s known values, as well as an [_UNKNOWN]
                     * member.
                     *
                     * An instance of [ApiSource] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        AGENTS_API,
                        UNLABELED,
                        /**
                         * An enum member indicating that [ApiSource] was instantiated with an
                         * unknown value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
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
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws OpenAIInvalidDataException if this class instance's value is a not a
                     *   known member.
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
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws OpenAIInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            OpenAIInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws OpenAIInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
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
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is ApiSource && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                /**
                 * The background completion window for this result. When group_by includes
                 * completion_window, the value is 2h, 8h, or unlabeled if the window is unknown or
                 * does not apply. Otherwise, the value is null.
                 */
                class CompletionWindow
                @JsonCreator
                private constructor(private val value: JsonField<String>) : Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val _2H = of("2h")

                        @JvmField val _8H = of("8h")

                        @JvmField val UNLABELED = of("unlabeled")

                        @JvmStatic fun of(value: String) = CompletionWindow(JsonField.of(value))
                    }

                    /** An enum containing [CompletionWindow]'s known values. */
                    enum class Known {
                        _2H,
                        _8H,
                        UNLABELED,
                    }

                    /**
                     * An enum containing [CompletionWindow]'s known values, as well as an
                     * [_UNKNOWN] member.
                     *
                     * An instance of [CompletionWindow] can contain an unknown value in a couple of
                     * cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        _2H,
                        _8H,
                        UNLABELED,
                        /**
                         * An enum member indicating that [CompletionWindow] was instantiated with
                         * an unknown value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            _2H -> Value._2H
                            _8H -> Value._8H
                            UNLABELED -> Value.UNLABELED
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws OpenAIInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            _2H -> Known._2H
                            _8H -> Known._8H
                            UNLABELED -> Known.UNLABELED
                            else ->
                                throw OpenAIInvalidDataException("Unknown CompletionWindow: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws OpenAIInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            OpenAIInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws OpenAIInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): CompletionWindow = apply {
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
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is CompletionWindow && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                /**
                 * Cost at the list prices in effect when the usage occurred, before discounts and
                 * incentives. Includes signed adjustments. Null for buckets before December 17,
                 * 2026 (UTC).
                 */
                class ListAmount
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val currency: JsonField<String>,
                    private val value: JsonField<Double>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("currency")
                        @ExcludeMissing
                        currency: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("value")
                        @ExcludeMissing
                        value: JsonField<Double> = JsonMissing.of(),
                    ) : this(currency, value, mutableMapOf())

                    /**
                     * The schema requires this property. Returns empty if the JSON property is
                     * missing or null.
                     *
                     * @throws OpenAIInvalidDataException if the value has an unexpected type.
                     */
                    fun currency(): java.util.Optional<String> = currency.getOptional("currency")

                    /**
                     * Returns the value or throws [OpenAIInvalidDataException] if it is missing,
                     * null, or invalid.
                     */
                    fun currencyOrThrow(): String = currency.getRequired("currency")

                    /**
                     * The schema requires this property. Returns empty if the JSON property is
                     * missing or null.
                     *
                     * @throws OpenAIInvalidDataException if the value has an unexpected type.
                     */
                    fun value(): java.util.Optional<Double> = value.getOptional("value")

                    /**
                     * Returns the value or throws [OpenAIInvalidDataException] if it is missing,
                     * null, or invalid.
                     */
                    fun valueOrThrow(): Double = value.getRequired("value")

                    /**
                     * Returns the raw JSON value of [currency].
                     *
                     * Unlike [currency], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("currency")
                    @ExcludeMissing
                    fun _currency(): JsonField<String> = currency

                    /**
                     * Returns the raw JSON value of [value].
                     *
                     * Unlike [value], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("value") @ExcludeMissing fun _value(): JsonField<Double> = value

                    @JsonAnySetter
                    private fun putAdditionalProperty(key: String, value: JsonValue) {
                        additionalProperties.put(key, value)
                    }

                    /**
                     * Returns an immutable snapshot of all present JSON properties, including
                     * declared and additional properties.
                     *
                     * Keys use their JSON names. Declared properties take precedence over
                     * additional properties with the same name. Missing properties are omitted,
                     * while explicit nulls and unrecognized values are preserved.
                     */
                    fun _allProperties(): Map<String, JsonValue> =
                        collectAllProperties(
                            additionalProperties,
                            "currency" to this.currency,
                            "value" to this.value,
                        )

                    @JvmSynthetic
                    internal fun _additionalProperties(): Map<String, JsonValue> =
                        Collections.unmodifiableMap(additionalProperties)

                    @JsonAnyGetter
                    @ExcludeMissing
                    private fun additionalProperties(): Map<String, JsonValue> =
                        additionalProperties

                    fun toBuilder() = Builder().from(this)

                    companion object {

                        /**
                         * Returns a mutable builder for constructing an instance of [ListAmount].
                         *
                         * The following fields are required:
                         * ```java
                         * .currency()
                         * .value()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [ListAmount]. */
                    class Builder internal constructor() {

                        private var currency: JsonField<String>? = null
                        private var value: JsonField<Double>? = null
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(listAmount: ListAmount) = apply {
                            currency = listAmount.currency
                            value = listAmount.value
                            additionalProperties = listAmount.additionalProperties.toMutableMap()
                        }

                        fun currency(currency: String) = currency(JsonField.of(currency))

                        /**
                         * Sets [Builder.currency] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.currency] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun currency(currency: JsonField<String>) = apply {
                            this.currency = currency
                        }

                        fun value(value: Double) = value(JsonField.of(value))

                        /**
                         * Sets [Builder.value] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.value] with a well-typed [Double] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun value(value: JsonField<Double>) = apply { this.value = value }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [ListAmount].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .currency()
                         * .value()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): ListAmount =
                            ListAmount(
                                checkRequired("currency", currency),
                                checkRequired("value", value),
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws OpenAIInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): ListAmount = apply {
                        if (validated) {
                            return@apply
                        }

                        currencyOrThrow()
                        valueOrThrow()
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
                    @JvmSynthetic
                    internal fun validity(): Int =
                        (if (currency.asKnown().isPresent) 1 else 0) +
                            (if (value.asKnown().isPresent) 1 else 0)

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is ListAmount &&
                            currency == other.currency &&
                            value == other.value &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(currency, value, additionalProperties)
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "ListAmount{currency=$currency, value=$value, additionalProperties=$additionalProperties}"
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is OrganizationCostsResult &&
                        object_ == other.object_ &&
                        amount == other.amount &&
                        apiKeyId == other.apiKeyId &&
                        apiSource == other.apiSource &&
                        completionWindow == other.completionWindow &&
                        lineItem == other.lineItem &&
                        listAmount == other.listAmount &&
                        model == other.model &&
                        modelFamily == other.modelFamily &&
                        projectId == other.projectId &&
                        quantity == other.quantity &&
                        quantityUnit == other.quantityUnit &&
                        tokenType == other.tokenType &&
                        userId == other.userId &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(
                        object_,
                        amount,
                        apiKeyId,
                        apiSource,
                        completionWindow,
                        lineItem,
                        listAmount,
                        model,
                        modelFamily,
                        projectId,
                        quantity,
                        quantityUnit,
                        tokenType,
                        userId,
                        additionalProperties,
                    )
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "OrganizationCostsResult{object_=$object_, amount=$amount, apiKeyId=$apiKeyId, apiSource=$apiSource, completionWindow=$completionWindow, lineItem=$lineItem, listAmount=$listAmount, model=$model, modelFamily=$modelFamily, projectId=$projectId, quantity=$quantity, quantityUnit=$quantityUnit, tokenType=$tokenType, userId=$userId, additionalProperties=$additionalProperties}"
            }
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                endTime == other.endTime &&
                object_ == other.object_ &&
                results == other.results &&
                startTime == other.startTime &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(endTime, object_, results, startTime, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{endTime=$endTime, object_=$object_, results=$results, startTime=$startTime, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UsageCostsResponse &&
            data == other.data &&
            hasMore == other.hasMore &&
            nextPage == other.nextPage &&
            object_ == other.object_ &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(data, hasMore, nextPage, object_, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "UsageCostsResponse{data=$data, hasMore=$hasMore, nextPage=$nextPage, object_=$object_, additionalProperties=$additionalProperties}"
}
