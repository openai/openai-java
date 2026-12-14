// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.health.alerts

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
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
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

class HealthAlert
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val alertRuleId: JsonField<String>,
    private val createdAt: JsonField<Long>,
    private val dimensions: JsonField<Dimensions>,
    private val measurement: JsonField<Measurement>,
    private val object_: JsonField<Object>,
    private val occurredAt: JsonField<Long>,
    private val type: JsonField<Type>,
    private val window: JsonField<Window>,
    private val groupBy: JsonField<List<String>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("alert_rule_id")
        @ExcludeMissing
        alertRuleId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at") @ExcludeMissing createdAt: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("dimensions")
        @ExcludeMissing
        dimensions: JsonField<Dimensions> = JsonMissing.of(),
        @JsonProperty("measurement")
        @ExcludeMissing
        measurement: JsonField<Measurement> = JsonMissing.of(),
        @JsonProperty("object") @ExcludeMissing object_: JsonField<Object> = JsonMissing.of(),
        @JsonProperty("occurred_at") @ExcludeMissing occurredAt: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
        @JsonProperty("window") @ExcludeMissing window: JsonField<Window> = JsonMissing.of(),
        @JsonProperty("group_by")
        @ExcludeMissing
        groupBy: JsonField<List<String>> = JsonMissing.of(),
    ) : this(
        id,
        alertRuleId,
        createdAt,
        dimensions,
        measurement,
        object_,
        occurredAt,
        type,
        window,
        groupBy.map { it.toImmutable() },
        mutableMapOf(),
    )

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun id(): java.util.Optional<String> = id.getOptional("id")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun idOrThrow(): String = id.getRequired("id")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun alertRuleId(): java.util.Optional<String> = alertRuleId.getOptional("alert_rule_id")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun alertRuleIdOrThrow(): String = alertRuleId.getRequired("alert_rule_id")

    /**
     * Initial notification persistence, in Unix seconds. The schema requires this property. Returns
     * empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun createdAt(): java.util.Optional<Long> = createdAt.getOptional("created_at")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun createdAtOrThrow(): Long = createdAt.getRequired("created_at")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun dimensions(): java.util.Optional<Dimensions> = dimensions.getOptional("dimensions")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun dimensionsOrThrow(): Dimensions = dimensions.getRequired("dimensions")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun measurement(): java.util.Optional<Measurement> = measurement.getOptional("measurement")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun measurementOrThrow(): Measurement = measurement.getRequired("measurement")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun object_(): java.util.Optional<Object> = object_.getOptional("object")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun object_OrThrow(): Object = object_.getRequired("object")

    /**
     * Evaluated transition time, in Unix seconds. The schema requires this property. Returns empty
     * if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun occurredAt(): java.util.Optional<Long> = occurredAt.getOptional("occurred_at")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun occurredAtOrThrow(): Long = occurredAt.getRequired("occurred_at")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun type(): java.util.Optional<Type> = type.getOptional("type")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun typeOrThrow(): Type = type.getRequired("type")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun window(): java.util.Optional<Window> = window.getOptional("window")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun windowOrThrow(): Window = window.getRequired("window")

    /**
     * Present only on legacy notifications. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun groupBy(): java.util.Optional<List<String>> = groupBy.getOptional("group_by")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun groupByOrThrow(): List<String> = groupBy.getRequired("group_by")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [alertRuleId].
     *
     * Unlike [alertRuleId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("alert_rule_id")
    @ExcludeMissing
    fun _alertRuleId(): JsonField<String> = alertRuleId

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at") @ExcludeMissing fun _createdAt(): JsonField<Long> = createdAt

    /**
     * Returns the raw JSON value of [dimensions].
     *
     * Unlike [dimensions], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("dimensions")
    @ExcludeMissing
    fun _dimensions(): JsonField<Dimensions> = dimensions

    /**
     * Returns the raw JSON value of [measurement].
     *
     * Unlike [measurement], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("measurement")
    @ExcludeMissing
    fun _measurement(): JsonField<Measurement> = measurement

    /**
     * Returns the raw JSON value of [object_].
     *
     * Unlike [object_], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("object") @ExcludeMissing fun _object_(): JsonField<Object> = object_

    /**
     * Returns the raw JSON value of [occurredAt].
     *
     * Unlike [occurredAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("occurred_at") @ExcludeMissing fun _occurredAt(): JsonField<Long> = occurredAt

    /**
     * Returns the raw JSON value of [type].
     *
     * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

    /**
     * Returns the raw JSON value of [window].
     *
     * Unlike [window], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("window") @ExcludeMissing fun _window(): JsonField<Window> = window

    /**
     * Returns the raw JSON value of [groupBy].
     *
     * Unlike [groupBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("group_by") @ExcludeMissing fun _groupBy(): JsonField<List<String>> = groupBy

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
            "id" to this.id,
            "alert_rule_id" to this.alertRuleId,
            "created_at" to this.createdAt,
            "dimensions" to this.dimensions,
            "measurement" to this.measurement,
            "object" to this.object_,
            "occurred_at" to this.occurredAt,
            "type" to this.type,
            "window" to this.window,
            "group_by" to this.groupBy,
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
         * Returns a mutable builder for constructing an instance of [HealthAlert].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .alertRuleId()
         * .createdAt()
         * .dimensions()
         * .measurement()
         * .object_()
         * .occurredAt()
         * .type()
         * .window()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [HealthAlert]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var alertRuleId: JsonField<String>? = null
        private var createdAt: JsonField<Long>? = null
        private var dimensions: JsonField<Dimensions>? = null
        private var measurement: JsonField<Measurement>? = null
        private var object_: JsonField<Object>? = null
        private var occurredAt: JsonField<Long>? = null
        private var type: JsonField<Type>? = null
        private var window: JsonField<Window>? = null
        private var groupBy: JsonField<MutableList<String>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(healthAlert: HealthAlert) = apply {
            id = healthAlert.id
            alertRuleId = healthAlert.alertRuleId
            createdAt = healthAlert.createdAt
            dimensions = healthAlert.dimensions
            measurement = healthAlert.measurement
            object_ = healthAlert.object_
            occurredAt = healthAlert.occurredAt
            type = healthAlert.type
            window = healthAlert.window
            groupBy = healthAlert.groupBy.map { it.toMutableList() }
            additionalProperties = healthAlert.additionalProperties.toMutableMap()
        }

        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        fun alertRuleId(alertRuleId: String) = alertRuleId(JsonField.of(alertRuleId))

        /**
         * Sets [Builder.alertRuleId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.alertRuleId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun alertRuleId(alertRuleId: JsonField<String>) = apply { this.alertRuleId = alertRuleId }

        /** Initial notification persistence, in Unix seconds. */
        fun createdAt(createdAt: Long) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun createdAt(createdAt: JsonField<Long>) = apply { this.createdAt = createdAt }

        fun dimensions(dimensions: Dimensions) = dimensions(JsonField.of(dimensions))

        /**
         * Sets [Builder.dimensions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dimensions] with a well-typed [Dimensions] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun dimensions(dimensions: JsonField<Dimensions>) = apply { this.dimensions = dimensions }

        fun measurement(measurement: Measurement) = measurement(JsonField.of(measurement))

        /**
         * Sets [Builder.measurement] to an arbitrary JSON value.
         *
         * You should usually call [Builder.measurement] with a well-typed [Measurement] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun measurement(measurement: JsonField<Measurement>) = apply {
            this.measurement = measurement
        }

        /** Alias for calling [measurement] with `Measurement.ofErrorRate(errorRate)`. */
        fun measurement(errorRate: Measurement.ErrorRate) =
            measurement(Measurement.ofErrorRate(errorRate))

        /**
         * Alias for calling [measurement] with
         * `Measurement.ofPromptCacheHitRate(promptCacheHitRate)`.
         */
        fun measurement(promptCacheHitRate: Measurement.PromptCacheHitRate) =
            measurement(Measurement.ofPromptCacheHitRate(promptCacheHitRate))

        /**
         * Alias for calling [measurement] with
         * `Measurement.ofRateLimitUtilization(rateLimitUtilization)`.
         */
        fun measurement(rateLimitUtilization: Measurement.RateLimitUtilization) =
            measurement(Measurement.ofRateLimitUtilization(rateLimitUtilization))

        /**
         * Alias for calling [measurement] with
         * `Measurement.ofServiceTierFallbackRate(serviceTierFallbackRate)`.
         */
        fun measurement(serviceTierFallbackRate: Measurement.ServiceTierFallbackRate) =
            measurement(Measurement.ofServiceTierFallbackRate(serviceTierFallbackRate))

        fun object_(object_: Object) = object_(JsonField.of(object_))

        /**
         * Sets [Builder.object_] to an arbitrary JSON value.
         *
         * You should usually call [Builder.object_] with a well-typed [Object] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun object_(object_: JsonField<Object>) = apply { this.object_ = object_ }

        /** Evaluated transition time, in Unix seconds. */
        fun occurredAt(occurredAt: Long) = occurredAt(JsonField.of(occurredAt))

        /**
         * Sets [Builder.occurredAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.occurredAt] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun occurredAt(occurredAt: JsonField<Long>) = apply { this.occurredAt = occurredAt }

        fun type(type: Type) = type(JsonField.of(type))

        /**
         * Sets [Builder.type] to an arbitrary JSON value.
         *
         * You should usually call [Builder.type] with a well-typed [Type] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun type(type: JsonField<Type>) = apply { this.type = type }

        fun window(window: Window) = window(JsonField.of(window))

        /**
         * Sets [Builder.window] to an arbitrary JSON value.
         *
         * You should usually call [Builder.window] with a well-typed [Window] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun window(window: JsonField<Window>) = apply { this.window = window }

        /** Present only on legacy notifications. */
        fun groupBy(groupBy: List<String>) = groupBy(JsonField.of(groupBy))

        /**
         * Sets [Builder.groupBy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.groupBy] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun groupBy(groupBy: JsonField<List<String>>) = apply {
            this.groupBy = groupBy.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [Builder.groupBy].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addGroupBy(groupBy: String) = apply {
            this.groupBy =
                (this.groupBy?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf()))
                    .also { checkKnown("groupBy", it).add(groupBy) }
        }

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
         * Returns an immutable instance of [HealthAlert].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .alertRuleId()
         * .createdAt()
         * .dimensions()
         * .measurement()
         * .object_()
         * .occurredAt()
         * .type()
         * .window()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): HealthAlert =
            HealthAlert(
                checkRequired("id", id),
                checkRequired("alertRuleId", alertRuleId),
                checkRequired("createdAt", createdAt),
                checkRequired("dimensions", dimensions),
                checkRequired("measurement", measurement),
                checkRequired("object_", object_),
                checkRequired("occurredAt", occurredAt),
                checkRequired("type", type),
                checkRequired("window", window),
                (groupBy ?: JsonMissing.of()).map { it.toImmutable() },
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
    fun validate(): HealthAlert = apply {
        if (validated) {
            return@apply
        }

        idOrThrow()
        alertRuleIdOrThrow()
        createdAtOrThrow()
        dimensionsOrThrow().validate()
        measurementOrThrow().validate()
        object_OrThrow().validate()
        occurredAtOrThrow()
        typeOrThrow().validate()
        windowOrThrow().validate()
        groupBy()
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
        (if (id.asKnown().isPresent) 1 else 0) +
            (if (alertRuleId.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (dimensions.asKnown().getOrNull()?.validity() ?: 0) +
            (measurement.asKnown().getOrNull()?.validity() ?: 0) +
            (object_.asKnown().getOrNull()?.validity() ?: 0) +
            (if (occurredAt.asKnown().isPresent) 1 else 0) +
            (type.asKnown().getOrNull()?.validity() ?: 0) +
            (window.asKnown().getOrNull()?.validity() ?: 0) +
            (groupBy.asKnown().getOrNull()?.size ?: 0)

    class Dimensions
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val model: JsonField<String>,
        private val projectId: JsonField<String>,
        private val serviceTier: JsonField<String>,
        private val httpStatus: JsonField<Long>,
        private val observabilityTag: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("model") @ExcludeMissing model: JsonField<String> = JsonMissing.of(),
            @JsonProperty("project_id")
            @ExcludeMissing
            projectId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("service_tier")
            @ExcludeMissing
            serviceTier: JsonField<String> = JsonMissing.of(),
            @JsonProperty("http_status")
            @ExcludeMissing
            httpStatus: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("observability_tag")
            @ExcludeMissing
            observabilityTag: JsonField<String> = JsonMissing.of(),
        ) : this(model, projectId, serviceTier, httpStatus, observabilityTag, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun model(): java.util.Optional<String> = model.getOptional("model")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun modelOrThrow(): String = model.getRequired("model")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun projectId(): java.util.Optional<String> = projectId.getOptional("project_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun projectIdOrThrow(): String = projectId.getRequired("project_id")

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun serviceTier(): java.util.Optional<String> = serviceTier.getOptional("service_tier")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun serviceTierOrThrow(): String = serviceTier.getRequired("service_tier")

        /**
         * Independently evaluated 4xx or 5xx code. Omitted for legacy aggregate snapshots and other
         * alert types. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun httpStatus(): java.util.Optional<Long> = httpStatus.getOptional("http_status")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun httpStatusOrThrow(): Long = httpStatus.getRequired("http_status")

        /**
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun observabilityTag(): java.util.Optional<String> =
            observabilityTag.getOptional("observability_tag")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun observabilityTagOrThrow(): String = observabilityTag.getRequired("observability_tag")

        /**
         * Returns the raw JSON value of [model].
         *
         * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<String> = model

        /**
         * Returns the raw JSON value of [projectId].
         *
         * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("project_id") @ExcludeMissing fun _projectId(): JsonField<String> = projectId

        /**
         * Returns the raw JSON value of [serviceTier].
         *
         * Unlike [serviceTier], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("service_tier")
        @ExcludeMissing
        fun _serviceTier(): JsonField<String> = serviceTier

        /**
         * Returns the raw JSON value of [httpStatus].
         *
         * Unlike [httpStatus], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("http_status") @ExcludeMissing fun _httpStatus(): JsonField<Long> = httpStatus

        /**
         * Returns the raw JSON value of [observabilityTag].
         *
         * Unlike [observabilityTag], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("observability_tag")
        @ExcludeMissing
        fun _observabilityTag(): JsonField<String> = observabilityTag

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
                "model" to this.model,
                "project_id" to this.projectId,
                "service_tier" to this.serviceTier,
                "http_status" to this.httpStatus,
                "observability_tag" to this.observabilityTag,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Dimensions]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Dimensions]. */
        class Builder internal constructor() {

            private var model: JsonField<String>? = JsonNull.of()
            private var projectId: JsonField<String>? = JsonNull.of()
            private var serviceTier: JsonField<String>? = JsonNull.of()
            private var httpStatus: JsonField<Long> = JsonMissing.of()
            private var observabilityTag: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(dimensions: Dimensions) = apply {
                model = dimensions.model
                projectId = dimensions.projectId
                serviceTier = dimensions.serviceTier
                httpStatus = dimensions.httpStatus
                observabilityTag = dimensions.observabilityTag
                additionalProperties = dimensions.additionalProperties.toMutableMap()
            }

            fun model(model: String?) = model(JsonField.ofNullable(model))

            /** Alias for calling [Builder.model] with `model.orElse(null)`. */
            fun model(model: Optional<String>) = model(model.getOrNull())

            /**
             * Sets [Builder.model] to an arbitrary JSON value.
             *
             * You should usually call [Builder.model] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun model(model: JsonField<String>) = apply { this.model = model }

            fun projectId(projectId: String?) = projectId(JsonField.ofNullable(projectId))

            /** Alias for calling [Builder.projectId] with `projectId.orElse(null)`. */
            fun projectId(projectId: Optional<String>) = projectId(projectId.getOrNull())

            /**
             * Sets [Builder.projectId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.projectId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun projectId(projectId: JsonField<String>) = apply { this.projectId = projectId }

            fun serviceTier(serviceTier: String?) = serviceTier(JsonField.ofNullable(serviceTier))

            /** Alias for calling [Builder.serviceTier] with `serviceTier.orElse(null)`. */
            fun serviceTier(serviceTier: Optional<String>) = serviceTier(serviceTier.getOrNull())

            /**
             * Sets [Builder.serviceTier] to an arbitrary JSON value.
             *
             * You should usually call [Builder.serviceTier] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun serviceTier(serviceTier: JsonField<String>) = apply {
                this.serviceTier = serviceTier
            }

            /**
             * Independently evaluated 4xx or 5xx code. Omitted for legacy aggregate snapshots and
             * other alert types.
             */
            fun httpStatus(httpStatus: Long) = httpStatus(JsonField.of(httpStatus))

            /**
             * Sets [Builder.httpStatus] to an arbitrary JSON value.
             *
             * You should usually call [Builder.httpStatus] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun httpStatus(httpStatus: JsonField<Long>) = apply { this.httpStatus = httpStatus }

            fun observabilityTag(observabilityTag: String) =
                observabilityTag(JsonField.of(observabilityTag))

            /**
             * Sets [Builder.observabilityTag] to an arbitrary JSON value.
             *
             * You should usually call [Builder.observabilityTag] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun observabilityTag(observabilityTag: JsonField<String>) = apply {
                this.observabilityTag = observabilityTag
            }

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
             * Returns an immutable instance of [Dimensions].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Dimensions =
                Dimensions(
                    checkRequired("model", model),
                    checkRequired("projectId", projectId),
                    checkRequired("serviceTier", serviceTier),
                    httpStatus,
                    observabilityTag,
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
        fun validate(): Dimensions = apply {
            if (validated) {
                return@apply
            }

            model()
            projectId()
            serviceTier()
            httpStatus()
            observabilityTag()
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
            (if (model.asKnown().isPresent) 1 else 0) +
                (if (projectId.asKnown().isPresent) 1 else 0) +
                (if (serviceTier.asKnown().isPresent) 1 else 0) +
                (if (httpStatus.asKnown().isPresent) 1 else 0) +
                (if (observabilityTag.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Dimensions &&
                model == other.model &&
                projectId == other.projectId &&
                serviceTier == other.serviceTier &&
                httpStatus == other.httpStatus &&
                observabilityTag == other.observabilityTag &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                model,
                projectId,
                serviceTier,
                httpStatus,
                observabilityTag,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Dimensions{model=$model, projectId=$projectId, serviceTier=$serviceTier, httpStatus=$httpStatus, observabilityTag=$observabilityTag, additionalProperties=$additionalProperties}"
    }

    @JsonDeserialize(using = Measurement.Deserializer::class)
    @JsonSerialize(using = Measurement.Serializer::class)
    class Measurement
    private constructor(
        private val errorRate: ErrorRate? = null,
        private val promptCacheHitRate: PromptCacheHitRate? = null,
        private val rateLimitUtilization: RateLimitUtilization? = null,
        private val serviceTierFallbackRate: ServiceTierFallbackRate? = null,
        private val _json: JsonValue? = null,
    ) {

        fun errorRate(): Optional<ErrorRate> = Optional.ofNullable(errorRate)

        fun promptCacheHitRate(): Optional<PromptCacheHitRate> =
            Optional.ofNullable(promptCacheHitRate)

        fun rateLimitUtilization(): Optional<RateLimitUtilization> =
            Optional.ofNullable(rateLimitUtilization)

        fun serviceTierFallbackRate(): Optional<ServiceTierFallbackRate> =
            Optional.ofNullable(serviceTierFallbackRate)

        fun isErrorRate(): Boolean = errorRate != null

        fun isPromptCacheHitRate(): Boolean = promptCacheHitRate != null

        fun isRateLimitUtilization(): Boolean = rateLimitUtilization != null

        fun isServiceTierFallbackRate(): Boolean = serviceTierFallbackRate != null

        fun asErrorRate(): ErrorRate = errorRate.getOrThrow("errorRate")

        fun asPromptCacheHitRate(): PromptCacheHitRate =
            promptCacheHitRate.getOrThrow("promptCacheHitRate")

        fun asRateLimitUtilization(): RateLimitUtilization =
            rateLimitUtilization.getOrThrow("rateLimitUtilization")

        fun asServiceTierFallbackRate(): ServiceTierFallbackRate =
            serviceTierFallbackRate.getOrThrow("serviceTierFallbackRate")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import com.openai.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = measurement.accept(new Measurement.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitErrorRate(ErrorRate errorRate) {
         *         return Optional.of(errorRate.toString());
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
         * @throws OpenAIInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
         *   and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                errorRate != null -> visitor.visitErrorRate(errorRate)
                promptCacheHitRate != null -> visitor.visitPromptCacheHitRate(promptCacheHitRate)
                rateLimitUtilization != null ->
                    visitor.visitRateLimitUtilization(rateLimitUtilization)
                serviceTierFallbackRate != null ->
                    visitor.visitServiceTierFallbackRate(serviceTierFallbackRate)
                else -> visitor.unknown(_json)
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
        fun validate(): Measurement = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitErrorRate(errorRate: ErrorRate) {
                        errorRate.validate()
                    }

                    override fun visitPromptCacheHitRate(promptCacheHitRate: PromptCacheHitRate) {
                        promptCacheHitRate.validate()
                    }

                    override fun visitRateLimitUtilization(
                        rateLimitUtilization: RateLimitUtilization
                    ) {
                        rateLimitUtilization.validate()
                    }

                    override fun visitServiceTierFallbackRate(
                        serviceTierFallbackRate: ServiceTierFallbackRate
                    ) {
                        serviceTierFallbackRate.validate()
                    }
                }
            )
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
            accept(
                object : Visitor<Int> {
                    override fun visitErrorRate(errorRate: ErrorRate) = errorRate.validity()

                    override fun visitPromptCacheHitRate(promptCacheHitRate: PromptCacheHitRate) =
                        promptCacheHitRate.validity()

                    override fun visitRateLimitUtilization(
                        rateLimitUtilization: RateLimitUtilization
                    ) = rateLimitUtilization.validity()

                    override fun visitServiceTierFallbackRate(
                        serviceTierFallbackRate: ServiceTierFallbackRate
                    ) = serviceTierFallbackRate.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Measurement &&
                errorRate == other.errorRate &&
                promptCacheHitRate == other.promptCacheHitRate &&
                rateLimitUtilization == other.rateLimitUtilization &&
                serviceTierFallbackRate == other.serviceTierFallbackRate &&
                (errorRate != null ||
                    promptCacheHitRate != null ||
                    rateLimitUtilization != null ||
                    serviceTierFallbackRate != null ||
                    _json == other._json)
        }

        override fun hashCode(): Int =
            if (
                errorRate == null &&
                    promptCacheHitRate == null &&
                    rateLimitUtilization == null &&
                    serviceTierFallbackRate == null
            )
                Objects.hash(_json)
            else
                Objects.hash(
                    errorRate,
                    promptCacheHitRate,
                    rateLimitUtilization,
                    serviceTierFallbackRate,
                )

        override fun toString(): String =
            when {
                errorRate != null -> "Measurement{errorRate=$errorRate}"
                promptCacheHitRate != null -> "Measurement{promptCacheHitRate=$promptCacheHitRate}"
                rateLimitUtilization != null ->
                    "Measurement{rateLimitUtilization=$rateLimitUtilization}"
                serviceTierFallbackRate != null ->
                    "Measurement{serviceTierFallbackRate=$serviceTierFallbackRate}"
                _json != null -> "Measurement{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Measurement")
            }

        companion object {

            @JvmStatic fun ofErrorRate(errorRate: ErrorRate) = Measurement(errorRate = errorRate)

            @JvmStatic
            fun ofPromptCacheHitRate(promptCacheHitRate: PromptCacheHitRate) =
                Measurement(promptCacheHitRate = promptCacheHitRate)

            @JvmStatic
            fun ofRateLimitUtilization(rateLimitUtilization: RateLimitUtilization) =
                Measurement(rateLimitUtilization = rateLimitUtilization)

            @JvmStatic
            fun ofServiceTierFallbackRate(serviceTierFallbackRate: ServiceTierFallbackRate) =
                Measurement(serviceTierFallbackRate = serviceTierFallbackRate)
        }

        /**
         * An interface that defines how to map each variant of [Measurement] to a value of type
         * [T].
         */
        interface Visitor<out T> {

            fun visitErrorRate(errorRate: ErrorRate): T = unknown(JsonValue.from(errorRate))

            fun visitPromptCacheHitRate(promptCacheHitRate: PromptCacheHitRate): T =
                unknown(JsonValue.from(promptCacheHitRate))

            fun visitRateLimitUtilization(rateLimitUtilization: RateLimitUtilization): T =
                unknown(JsonValue.from(rateLimitUtilization))

            fun visitServiceTierFallbackRate(serviceTierFallbackRate: ServiceTierFallbackRate): T =
                unknown(JsonValue.from(serviceTierFallbackRate))

            /**
             * Maps an unknown variant of [Measurement] to a value of type [T].
             *
             * An instance of [Measurement] can contain an unknown variant if it was deserialized
             * from data that doesn't match any known variant. For example, if the SDK is on an
             * older version than the API, then the API may respond with new variants that the SDK
             * is unaware of.
             *
             * Unhandled known JSON variants reach this method as JSON values.
             *
             * @throws OpenAIInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw OpenAIInvalidDataException("Unknown Measurement")
            }
        }

        internal class Deserializer : BaseDeserializer<Measurement>(Measurement::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Measurement {
                val json = JsonValue.fromJsonNode(node)
                val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                when (type) {
                    "error_rate" -> {
                        return tryDeserialize(node, jacksonTypeRef<ErrorRate>())?.let {
                            Measurement(errorRate = it, _json = json)
                        } ?: Measurement(_json = json)
                    }
                    "prompt_cache_hit_rate" -> {
                        return tryDeserialize(node, jacksonTypeRef<PromptCacheHitRate>())?.let {
                            Measurement(promptCacheHitRate = it, _json = json)
                        } ?: Measurement(_json = json)
                    }
                    "rate_limit_utilization" -> {
                        return tryDeserialize(node, jacksonTypeRef<RateLimitUtilization>())?.let {
                            Measurement(rateLimitUtilization = it, _json = json)
                        } ?: Measurement(_json = json)
                    }
                    "service_tier_fallback_rate" -> {
                        return tryDeserialize(node, jacksonTypeRef<ServiceTierFallbackRate>())
                            ?.let { Measurement(serviceTierFallbackRate = it, _json = json) }
                            ?: Measurement(_json = json)
                    }
                }

                return Measurement(_json = json)
            }
        }

        internal class Serializer : BaseSerializer<Measurement>(Measurement::class) {

            override fun serialize(
                value: Measurement,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.errorRate != null -> generator.writeObject(value.errorRate)
                    value.promptCacheHitRate != null ->
                        generator.writeObject(value.promptCacheHitRate)
                    value.rateLimitUtilization != null ->
                        generator.writeObject(value.rateLimitUtilization)
                    value.serviceTierFallbackRate != null ->
                        generator.writeObject(value.serviceTierFallbackRate)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Measurement")
                }
            }
        }

        class ErrorRate
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val errorCount: JsonField<Long>,
            private val requestCount: JsonField<Long>,
            private val threshold: JsonField<Double>,
            private val type: JsonValue,
            private val value: JsonField<Double>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("error_count")
                @ExcludeMissing
                errorCount: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("request_count")
                @ExcludeMissing
                requestCount: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("threshold")
                @ExcludeMissing
                threshold: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                @JsonProperty("value") @ExcludeMissing value: JsonField<Double> = JsonMissing.of(),
            ) : this(errorCount, requestCount, threshold, type, value, mutableMapOf())

            /**
             * Requests with dimensions.http_status for per-status rules; all 5xx errors for legacy
             * aggregate snapshots. The schema requires this property. Returns empty if the JSON
             * property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun errorCount(): java.util.Optional<Long> = errorCount.getOptional("error_count")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun errorCountOrThrow(): Long = errorCount.getRequired("error_count")

            /**
             * All matching requests, including successes and other HTTP statuses. The schema
             * requires this property. Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun requestCount(): java.util.Optional<Long> = requestCount.getOptional("request_count")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun requestCountOrThrow(): Long = requestCount.getRequired("request_count")

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun threshold(): java.util.Optional<Double> = threshold.getOptional("threshold")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun thresholdOrThrow(): Double = threshold.getRequired("threshold")

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun type(): java.util.Optional<JsonValue> {
                val raw = type
                return when {
                    raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                    !(raw == JsonValue.from("error_rate")) ->
                        throw OpenAIInvalidDataException("`type` is invalid")
                    else -> java.util.Optional.of(raw)
                }
            }

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

            @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun value(): java.util.Optional<Double> = value.getOptional("value")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun valueOrThrow(): Double = value.getRequired("value")

            /**
             * Returns the raw JSON value of [errorCount].
             *
             * Unlike [errorCount], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("error_count")
            @ExcludeMissing
            fun _errorCount(): JsonField<Long> = errorCount

            /**
             * Returns the raw JSON value of [requestCount].
             *
             * Unlike [requestCount], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("request_count")
            @ExcludeMissing
            fun _requestCount(): JsonField<Long> = requestCount

            /**
             * Returns the raw JSON value of [threshold].
             *
             * Unlike [threshold], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("threshold")
            @ExcludeMissing
            fun _threshold(): JsonField<Double> = threshold

            /**
             * Returns the raw JSON value of [value].
             *
             * Unlike [value], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("value") @ExcludeMissing fun _value(): JsonField<Double> = value

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            /**
             * Returns an immutable snapshot of all present JSON properties, including declared and
             * additional properties.
             *
             * Keys use their JSON names. Declared properties take precedence over additional
             * properties with the same name. Missing properties are omitted, while explicit nulls
             * and unrecognized values are preserved.
             */
            fun _allProperties(): Map<String, JsonValue> =
                collectAllProperties(
                    additionalProperties,
                    "error_count" to this.errorCount,
                    "request_count" to this.requestCount,
                    "threshold" to this.threshold,
                    "type" to this.type,
                    "value" to this.value,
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
                 * Returns a mutable builder for constructing an instance of [ErrorRate].
                 *
                 * The following fields are required:
                 * ```java
                 * .errorCount()
                 * .requestCount()
                 * .threshold()
                 * .value()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [ErrorRate]. */
            class Builder internal constructor() {

                private var errorCount: JsonField<Long>? = null
                private var requestCount: JsonField<Long>? = null
                private var threshold: JsonField<Double>? = null
                private var type: JsonValue = JsonValue.from("error_rate")
                private var value: JsonField<Double>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(errorRate: ErrorRate) = apply {
                    errorCount = errorRate.errorCount
                    requestCount = errorRate.requestCount
                    threshold = errorRate.threshold
                    type = errorRate.type
                    value = errorRate.value
                    additionalProperties = errorRate.additionalProperties.toMutableMap()
                }

                /**
                 * Requests with dimensions.http_status for per-status rules; all 5xx errors for
                 * legacy aggregate snapshots.
                 */
                fun errorCount(errorCount: Long) = errorCount(JsonField.of(errorCount))

                /**
                 * Sets [Builder.errorCount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.errorCount] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun errorCount(errorCount: JsonField<Long>) = apply { this.errorCount = errorCount }

                /** All matching requests, including successes and other HTTP statuses. */
                fun requestCount(requestCount: Long) = requestCount(JsonField.of(requestCount))

                /**
                 * Sets [Builder.requestCount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.requestCount] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun requestCount(requestCount: JsonField<Long>) = apply {
                    this.requestCount = requestCount
                }

                fun threshold(threshold: Double) = threshold(JsonField.of(threshold))

                /**
                 * Sets [Builder.threshold] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.threshold] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun threshold(threshold: JsonField<Double>) = apply { this.threshold = threshold }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("error_rate")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonValue) = apply { this.type = type }

                fun value(value: Double) = value(JsonField.of(value))

                /**
                 * Sets [Builder.value] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.value] with a well-typed [Double] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun value(value: JsonField<Double>) = apply { this.value = value }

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
                 * Returns an immutable instance of [ErrorRate].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .errorCount()
                 * .requestCount()
                 * .threshold()
                 * .value()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): ErrorRate =
                    ErrorRate(
                        checkRequired("errorCount", errorCount),
                        checkRequired("requestCount", requestCount),
                        checkRequired("threshold", threshold),
                        type,
                        checkRequired("value", value),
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
             * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): ErrorRate = apply {
                if (validated) {
                    return@apply
                }

                errorCountOrThrow()
                requestCountOrThrow()
                thresholdOrThrow()
                typeOrThrow()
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
                (if (errorCount.asKnown().isPresent) 1 else 0) +
                    (if (requestCount.asKnown().isPresent) 1 else 0) +
                    (if (threshold.asKnown().isPresent) 1 else 0) +
                    type.let { if (it == JsonValue.from("error_rate")) 1 else 0 } +
                    (if (value.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is ErrorRate &&
                    errorCount == other.errorCount &&
                    requestCount == other.requestCount &&
                    threshold == other.threshold &&
                    type == other.type &&
                    value == other.value &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(errorCount, requestCount, threshold, type, value, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "ErrorRate{errorCount=$errorCount, requestCount=$requestCount, threshold=$threshold, type=$type, value=$value, additionalProperties=$additionalProperties}"
        }

        class PromptCacheHitRate
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val cachedInputTokenCount: JsonField<Long>,
            private val inputTokenCount: JsonField<Long>,
            private val threshold: JsonField<Double>,
            private val type: JsonValue,
            private val value: JsonField<Double>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("cached_input_token_count")
                @ExcludeMissing
                cachedInputTokenCount: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("input_token_count")
                @ExcludeMissing
                inputTokenCount: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("threshold")
                @ExcludeMissing
                threshold: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                @JsonProperty("value") @ExcludeMissing value: JsonField<Double> = JsonMissing.of(),
            ) : this(cachedInputTokenCount, inputTokenCount, threshold, type, value, mutableMapOf())

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun cachedInputTokenCount(): java.util.Optional<Long> =
                cachedInputTokenCount.getOptional("cached_input_token_count")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun cachedInputTokenCountOrThrow(): Long =
                cachedInputTokenCount.getRequired("cached_input_token_count")

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun inputTokenCount(): java.util.Optional<Long> =
                inputTokenCount.getOptional("input_token_count")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun inputTokenCountOrThrow(): Long = inputTokenCount.getRequired("input_token_count")

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun threshold(): java.util.Optional<Double> = threshold.getOptional("threshold")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun thresholdOrThrow(): Double = threshold.getRequired("threshold")

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun type(): java.util.Optional<JsonValue> {
                val raw = type
                return when {
                    raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                    !(raw == JsonValue.from("prompt_cache_hit_rate")) ->
                        throw OpenAIInvalidDataException("`type` is invalid")
                    else -> java.util.Optional.of(raw)
                }
            }

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

            @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun value(): java.util.Optional<Double> = value.getOptional("value")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun valueOrThrow(): Double = value.getRequired("value")

            /**
             * Returns the raw JSON value of [cachedInputTokenCount].
             *
             * Unlike [cachedInputTokenCount], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("cached_input_token_count")
            @ExcludeMissing
            fun _cachedInputTokenCount(): JsonField<Long> = cachedInputTokenCount

            /**
             * Returns the raw JSON value of [inputTokenCount].
             *
             * Unlike [inputTokenCount], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("input_token_count")
            @ExcludeMissing
            fun _inputTokenCount(): JsonField<Long> = inputTokenCount

            /**
             * Returns the raw JSON value of [threshold].
             *
             * Unlike [threshold], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("threshold")
            @ExcludeMissing
            fun _threshold(): JsonField<Double> = threshold

            /**
             * Returns the raw JSON value of [value].
             *
             * Unlike [value], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("value") @ExcludeMissing fun _value(): JsonField<Double> = value

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            /**
             * Returns an immutable snapshot of all present JSON properties, including declared and
             * additional properties.
             *
             * Keys use their JSON names. Declared properties take precedence over additional
             * properties with the same name. Missing properties are omitted, while explicit nulls
             * and unrecognized values are preserved.
             */
            fun _allProperties(): Map<String, JsonValue> =
                collectAllProperties(
                    additionalProperties,
                    "cached_input_token_count" to this.cachedInputTokenCount,
                    "input_token_count" to this.inputTokenCount,
                    "threshold" to this.threshold,
                    "type" to this.type,
                    "value" to this.value,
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
                 * Returns a mutable builder for constructing an instance of [PromptCacheHitRate].
                 *
                 * The following fields are required:
                 * ```java
                 * .cachedInputTokenCount()
                 * .inputTokenCount()
                 * .threshold()
                 * .value()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [PromptCacheHitRate]. */
            class Builder internal constructor() {

                private var cachedInputTokenCount: JsonField<Long>? = null
                private var inputTokenCount: JsonField<Long>? = null
                private var threshold: JsonField<Double>? = null
                private var type: JsonValue = JsonValue.from("prompt_cache_hit_rate")
                private var value: JsonField<Double>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(promptCacheHitRate: PromptCacheHitRate) = apply {
                    cachedInputTokenCount = promptCacheHitRate.cachedInputTokenCount
                    inputTokenCount = promptCacheHitRate.inputTokenCount
                    threshold = promptCacheHitRate.threshold
                    type = promptCacheHitRate.type
                    value = promptCacheHitRate.value
                    additionalProperties = promptCacheHitRate.additionalProperties.toMutableMap()
                }

                fun cachedInputTokenCount(cachedInputTokenCount: Long) =
                    cachedInputTokenCount(JsonField.of(cachedInputTokenCount))

                /**
                 * Sets [Builder.cachedInputTokenCount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.cachedInputTokenCount] with a well-typed [Long]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun cachedInputTokenCount(cachedInputTokenCount: JsonField<Long>) = apply {
                    this.cachedInputTokenCount = cachedInputTokenCount
                }

                fun inputTokenCount(inputTokenCount: Long) =
                    inputTokenCount(JsonField.of(inputTokenCount))

                /**
                 * Sets [Builder.inputTokenCount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.inputTokenCount] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun inputTokenCount(inputTokenCount: JsonField<Long>) = apply {
                    this.inputTokenCount = inputTokenCount
                }

                fun threshold(threshold: Double) = threshold(JsonField.of(threshold))

                /**
                 * Sets [Builder.threshold] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.threshold] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun threshold(threshold: JsonField<Double>) = apply { this.threshold = threshold }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("prompt_cache_hit_rate")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonValue) = apply { this.type = type }

                fun value(value: Double) = value(JsonField.of(value))

                /**
                 * Sets [Builder.value] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.value] with a well-typed [Double] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun value(value: JsonField<Double>) = apply { this.value = value }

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
                 * Returns an immutable instance of [PromptCacheHitRate].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .cachedInputTokenCount()
                 * .inputTokenCount()
                 * .threshold()
                 * .value()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): PromptCacheHitRate =
                    PromptCacheHitRate(
                        checkRequired("cachedInputTokenCount", cachedInputTokenCount),
                        checkRequired("inputTokenCount", inputTokenCount),
                        checkRequired("threshold", threshold),
                        type,
                        checkRequired("value", value),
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
             * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): PromptCacheHitRate = apply {
                if (validated) {
                    return@apply
                }

                cachedInputTokenCountOrThrow()
                inputTokenCountOrThrow()
                thresholdOrThrow()
                typeOrThrow()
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
                (if (cachedInputTokenCount.asKnown().isPresent) 1 else 0) +
                    (if (inputTokenCount.asKnown().isPresent) 1 else 0) +
                    (if (threshold.asKnown().isPresent) 1 else 0) +
                    type.let { if (it == JsonValue.from("prompt_cache_hit_rate")) 1 else 0 } +
                    (if (value.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is PromptCacheHitRate &&
                    cachedInputTokenCount == other.cachedInputTokenCount &&
                    inputTokenCount == other.inputTokenCount &&
                    threshold == other.threshold &&
                    type == other.type &&
                    value == other.value &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    cachedInputTokenCount,
                    inputTokenCount,
                    threshold,
                    type,
                    value,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "PromptCacheHitRate{cachedInputTokenCount=$cachedInputTokenCount, inputTokenCount=$inputTokenCount, threshold=$threshold, type=$type, value=$value, additionalProperties=$additionalProperties}"
        }

        class RateLimitUtilization
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val consecutiveMinutes: JsonField<Long>,
            private val metric: JsonField<Metric>,
            private val rateLimitScope: JsonField<String>,
            private val threshold: JsonField<Double>,
            private val type: JsonValue,
            private val value: JsonField<Double>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("consecutive_minutes")
                @ExcludeMissing
                consecutiveMinutes: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("metric")
                @ExcludeMissing
                metric: JsonField<Metric> = JsonMissing.of(),
                @JsonProperty("rate_limit_scope")
                @ExcludeMissing
                rateLimitScope: JsonField<String> = JsonMissing.of(),
                @JsonProperty("threshold")
                @ExcludeMissing
                threshold: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                @JsonProperty("value") @ExcludeMissing value: JsonField<Double> = JsonMissing.of(),
            ) : this(
                consecutiveMinutes,
                metric,
                rateLimitScope,
                threshold,
                type,
                value,
                mutableMapOf(),
            )

            /**
             * Configured consecutive breaching minutes required to trigger. The schema requires
             * this property. Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun consecutiveMinutes(): java.util.Optional<Long> =
                consecutiveMinutes.getOptional("consecutive_minutes")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun consecutiveMinutesOrThrow(): Long =
                consecutiveMinutes.getRequired("consecutive_minutes")

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun metric(): java.util.Optional<Metric> = metric.getOptional("metric")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun metricOrThrow(): Metric = metric.getRequired("metric")

            /**
             * Enforced quota scope, which can be shared by multiple models. The schema requires
             * this property. Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun rateLimitScope(): java.util.Optional<String> =
                rateLimitScope.getOptional("rate_limit_scope")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun rateLimitScopeOrThrow(): String = rateLimitScope.getRequired("rate_limit_scope")

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun threshold(): java.util.Optional<Double> = threshold.getOptional("threshold")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun thresholdOrThrow(): Double = threshold.getRequired("threshold")

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun type(): java.util.Optional<JsonValue> {
                val raw = type
                return when {
                    raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                    !(raw == JsonValue.from("rate_limit_utilization")) ->
                        throw OpenAIInvalidDataException("`type` is invalid")
                    else -> java.util.Optional.of(raw)
                }
            }

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

            @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

            /**
             * Peak utilization of the enforced bucket in the evaluated minute. The schema requires
             * this property. Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun value(): java.util.Optional<Double> = value.getOptional("value")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun valueOrThrow(): Double = value.getRequired("value")

            /**
             * Returns the raw JSON value of [consecutiveMinutes].
             *
             * Unlike [consecutiveMinutes], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("consecutive_minutes")
            @ExcludeMissing
            fun _consecutiveMinutes(): JsonField<Long> = consecutiveMinutes

            /**
             * Returns the raw JSON value of [metric].
             *
             * Unlike [metric], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("metric") @ExcludeMissing fun _metric(): JsonField<Metric> = metric

            /**
             * Returns the raw JSON value of [rateLimitScope].
             *
             * Unlike [rateLimitScope], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("rate_limit_scope")
            @ExcludeMissing
            fun _rateLimitScope(): JsonField<String> = rateLimitScope

            /**
             * Returns the raw JSON value of [threshold].
             *
             * Unlike [threshold], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("threshold")
            @ExcludeMissing
            fun _threshold(): JsonField<Double> = threshold

            /**
             * Returns the raw JSON value of [value].
             *
             * Unlike [value], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("value") @ExcludeMissing fun _value(): JsonField<Double> = value

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            /**
             * Returns an immutable snapshot of all present JSON properties, including declared and
             * additional properties.
             *
             * Keys use their JSON names. Declared properties take precedence over additional
             * properties with the same name. Missing properties are omitted, while explicit nulls
             * and unrecognized values are preserved.
             */
            fun _allProperties(): Map<String, JsonValue> =
                collectAllProperties(
                    additionalProperties,
                    "consecutive_minutes" to this.consecutiveMinutes,
                    "metric" to this.metric,
                    "rate_limit_scope" to this.rateLimitScope,
                    "threshold" to this.threshold,
                    "type" to this.type,
                    "value" to this.value,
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
                 * Returns a mutable builder for constructing an instance of [RateLimitUtilization].
                 *
                 * The following fields are required:
                 * ```java
                 * .consecutiveMinutes()
                 * .metric()
                 * .rateLimitScope()
                 * .threshold()
                 * .value()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [RateLimitUtilization]. */
            class Builder internal constructor() {

                private var consecutiveMinutes: JsonField<Long>? = null
                private var metric: JsonField<Metric>? = null
                private var rateLimitScope: JsonField<String>? = null
                private var threshold: JsonField<Double>? = null
                private var type: JsonValue = JsonValue.from("rate_limit_utilization")
                private var value: JsonField<Double>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(rateLimitUtilization: RateLimitUtilization) = apply {
                    consecutiveMinutes = rateLimitUtilization.consecutiveMinutes
                    metric = rateLimitUtilization.metric
                    rateLimitScope = rateLimitUtilization.rateLimitScope
                    threshold = rateLimitUtilization.threshold
                    type = rateLimitUtilization.type
                    value = rateLimitUtilization.value
                    additionalProperties = rateLimitUtilization.additionalProperties.toMutableMap()
                }

                /** Configured consecutive breaching minutes required to trigger. */
                fun consecutiveMinutes(consecutiveMinutes: Long) =
                    consecutiveMinutes(JsonField.of(consecutiveMinutes))

                /**
                 * Sets [Builder.consecutiveMinutes] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.consecutiveMinutes] with a well-typed [Long]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun consecutiveMinutes(consecutiveMinutes: JsonField<Long>) = apply {
                    this.consecutiveMinutes = consecutiveMinutes
                }

                fun metric(metric: Metric) = metric(JsonField.of(metric))

                /**
                 * Sets [Builder.metric] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.metric] with a well-typed [Metric] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun metric(metric: JsonField<Metric>) = apply { this.metric = metric }

                /** Enforced quota scope, which can be shared by multiple models. */
                fun rateLimitScope(rateLimitScope: String) =
                    rateLimitScope(JsonField.of(rateLimitScope))

                /**
                 * Sets [Builder.rateLimitScope] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.rateLimitScope] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun rateLimitScope(rateLimitScope: JsonField<String>) = apply {
                    this.rateLimitScope = rateLimitScope
                }

                fun threshold(threshold: Double) = threshold(JsonField.of(threshold))

                /**
                 * Sets [Builder.threshold] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.threshold] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun threshold(threshold: JsonField<Double>) = apply { this.threshold = threshold }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("rate_limit_utilization")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonValue) = apply { this.type = type }

                /** Peak utilization of the enforced bucket in the evaluated minute. */
                fun value(value: Double) = value(JsonField.of(value))

                /**
                 * Sets [Builder.value] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.value] with a well-typed [Double] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun value(value: JsonField<Double>) = apply { this.value = value }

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
                 * Returns an immutable instance of [RateLimitUtilization].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .consecutiveMinutes()
                 * .metric()
                 * .rateLimitScope()
                 * .threshold()
                 * .value()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): RateLimitUtilization =
                    RateLimitUtilization(
                        checkRequired("consecutiveMinutes", consecutiveMinutes),
                        checkRequired("metric", metric),
                        checkRequired("rateLimitScope", rateLimitScope),
                        checkRequired("threshold", threshold),
                        type,
                        checkRequired("value", value),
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
             * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): RateLimitUtilization = apply {
                if (validated) {
                    return@apply
                }

                consecutiveMinutesOrThrow()
                metricOrThrow().validate()
                rateLimitScopeOrThrow()
                thresholdOrThrow()
                typeOrThrow()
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
                (if (consecutiveMinutes.asKnown().isPresent) 1 else 0) +
                    (metric.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (rateLimitScope.asKnown().isPresent) 1 else 0) +
                    (if (threshold.asKnown().isPresent) 1 else 0) +
                    type.let { if (it == JsonValue.from("rate_limit_utilization")) 1 else 0 } +
                    (if (value.asKnown().isPresent) 1 else 0)

            class Metric @JsonCreator private constructor(private val value: JsonField<String>) :
                Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    @JvmField val RPM = of("rpm")

                    @JvmField val TPM = of("tpm")

                    @JvmStatic fun of(value: String) = Metric(JsonField.of(value))
                }

                /** An enum containing [Metric]'s known values. */
                enum class Known {
                    RPM,
                    TPM,
                }

                /**
                 * An enum containing [Metric]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Metric] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    RPM,
                    TPM,
                    /**
                     * An enum member indicating that [Metric] was instantiated with an unknown
                     * value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        RPM -> Value.RPM
                        TPM -> Value.TPM
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws OpenAIInvalidDataException if this class instance's value is a not a
                 *   known member.
                 */
                fun known(): Known =
                    when (this) {
                        RPM -> Known.RPM
                        TPM -> Known.TPM
                        else -> throw OpenAIInvalidDataException("Unknown Metric: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws OpenAIInvalidDataException if this class instance's value does not have
                 *   the expected primitive type.
                 */
                fun asString(): String =
                    _value().asString().orElseThrow {
                        OpenAIInvalidDataException("Value is not a String")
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
                fun validate(): Metric = apply {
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

                    return other is Metric && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is RateLimitUtilization &&
                    consecutiveMinutes == other.consecutiveMinutes &&
                    metric == other.metric &&
                    rateLimitScope == other.rateLimitScope &&
                    threshold == other.threshold &&
                    type == other.type &&
                    value == other.value &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    consecutiveMinutes,
                    metric,
                    rateLimitScope,
                    threshold,
                    type,
                    value,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "RateLimitUtilization{consecutiveMinutes=$consecutiveMinutes, metric=$metric, rateLimitScope=$rateLimitScope, threshold=$threshold, type=$type, value=$value, additionalProperties=$additionalProperties}"
        }

        class ServiceTierFallbackRate
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val eligibleAttemptCount: JsonField<Long>,
            private val fallbackCount: JsonField<Long>,
            private val sourceTier: JsonField<SourceTier>,
            private val threshold: JsonField<Double>,
            private val type: JsonValue,
            private val value: JsonField<Double>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("eligible_attempt_count")
                @ExcludeMissing
                eligibleAttemptCount: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("fallback_count")
                @ExcludeMissing
                fallbackCount: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("source_tier")
                @ExcludeMissing
                sourceTier: JsonField<SourceTier> = JsonMissing.of(),
                @JsonProperty("threshold")
                @ExcludeMissing
                threshold: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                @JsonProperty("value") @ExcludeMissing value: JsonField<Double> = JsonMissing.of(),
            ) : this(
                eligibleAttemptCount,
                fallbackCount,
                sourceTier,
                threshold,
                type,
                value,
                mutableMapOf(),
            )

            /**
             * Eligible routing attempts in the evaluated window. The schema requires this property.
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun eligibleAttemptCount(): java.util.Optional<Long> =
                eligibleAttemptCount.getOptional("eligible_attempt_count")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun eligibleAttemptCountOrThrow(): Long =
                eligibleAttemptCount.getRequired("eligible_attempt_count")

            /**
             * Eligible attempts downgraded to standard due to capacity. The schema requires this
             * property. Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun fallbackCount(): java.util.Optional<Long> =
                fallbackCount.getOptional("fallback_count")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun fallbackCountOrThrow(): Long = fallbackCount.getRequired("fallback_count")

            /**
             * Effective requested service tier. The schema requires this property. Returns empty if
             * the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun sourceTier(): java.util.Optional<SourceTier> = sourceTier.getOptional("source_tier")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun sourceTierOrThrow(): SourceTier = sourceTier.getRequired("source_tier")

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun threshold(): java.util.Optional<Double> = threshold.getOptional("threshold")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun thresholdOrThrow(): Double = threshold.getRequired("threshold")

            /**
             * The schema requires this property. Returns empty if the JSON property is missing or
             * null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun type(): java.util.Optional<JsonValue> {
                val raw = type
                return when {
                    raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                    !(raw == JsonValue.from("service_tier_fallback_rate")) ->
                        throw OpenAIInvalidDataException("`type` is invalid")
                    else -> java.util.Optional.of(raw)
                }
            }

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

            @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

            /**
             * Fallback count divided by eligible attempt count. The schema requires this property.
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun value(): java.util.Optional<Double> = value.getOptional("value")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun valueOrThrow(): Double = value.getRequired("value")

            /**
             * Returns the raw JSON value of [eligibleAttemptCount].
             *
             * Unlike [eligibleAttemptCount], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("eligible_attempt_count")
            @ExcludeMissing
            fun _eligibleAttemptCount(): JsonField<Long> = eligibleAttemptCount

            /**
             * Returns the raw JSON value of [fallbackCount].
             *
             * Unlike [fallbackCount], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("fallback_count")
            @ExcludeMissing
            fun _fallbackCount(): JsonField<Long> = fallbackCount

            /**
             * Returns the raw JSON value of [sourceTier].
             *
             * Unlike [sourceTier], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("source_tier")
            @ExcludeMissing
            fun _sourceTier(): JsonField<SourceTier> = sourceTier

            /**
             * Returns the raw JSON value of [threshold].
             *
             * Unlike [threshold], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("threshold")
            @ExcludeMissing
            fun _threshold(): JsonField<Double> = threshold

            /**
             * Returns the raw JSON value of [value].
             *
             * Unlike [value], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("value") @ExcludeMissing fun _value(): JsonField<Double> = value

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            /**
             * Returns an immutable snapshot of all present JSON properties, including declared and
             * additional properties.
             *
             * Keys use their JSON names. Declared properties take precedence over additional
             * properties with the same name. Missing properties are omitted, while explicit nulls
             * and unrecognized values are preserved.
             */
            fun _allProperties(): Map<String, JsonValue> =
                collectAllProperties(
                    additionalProperties,
                    "eligible_attempt_count" to this.eligibleAttemptCount,
                    "fallback_count" to this.fallbackCount,
                    "source_tier" to this.sourceTier,
                    "threshold" to this.threshold,
                    "type" to this.type,
                    "value" to this.value,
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
                 * [ServiceTierFallbackRate].
                 *
                 * The following fields are required:
                 * ```java
                 * .eligibleAttemptCount()
                 * .fallbackCount()
                 * .sourceTier()
                 * .threshold()
                 * .value()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [ServiceTierFallbackRate]. */
            class Builder internal constructor() {

                private var eligibleAttemptCount: JsonField<Long>? = null
                private var fallbackCount: JsonField<Long>? = null
                private var sourceTier: JsonField<SourceTier>? = null
                private var threshold: JsonField<Double>? = null
                private var type: JsonValue = JsonValue.from("service_tier_fallback_rate")
                private var value: JsonField<Double>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(serviceTierFallbackRate: ServiceTierFallbackRate) = apply {
                    eligibleAttemptCount = serviceTierFallbackRate.eligibleAttemptCount
                    fallbackCount = serviceTierFallbackRate.fallbackCount
                    sourceTier = serviceTierFallbackRate.sourceTier
                    threshold = serviceTierFallbackRate.threshold
                    type = serviceTierFallbackRate.type
                    value = serviceTierFallbackRate.value
                    additionalProperties =
                        serviceTierFallbackRate.additionalProperties.toMutableMap()
                }

                /** Eligible routing attempts in the evaluated window. */
                fun eligibleAttemptCount(eligibleAttemptCount: Long) =
                    eligibleAttemptCount(JsonField.of(eligibleAttemptCount))

                /**
                 * Sets [Builder.eligibleAttemptCount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.eligibleAttemptCount] with a well-typed [Long]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun eligibleAttemptCount(eligibleAttemptCount: JsonField<Long>) = apply {
                    this.eligibleAttemptCount = eligibleAttemptCount
                }

                /** Eligible attempts downgraded to standard due to capacity. */
                fun fallbackCount(fallbackCount: Long) = fallbackCount(JsonField.of(fallbackCount))

                /**
                 * Sets [Builder.fallbackCount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.fallbackCount] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun fallbackCount(fallbackCount: JsonField<Long>) = apply {
                    this.fallbackCount = fallbackCount
                }

                /** Effective requested service tier. */
                fun sourceTier(sourceTier: SourceTier) = sourceTier(JsonField.of(sourceTier))

                /**
                 * Sets [Builder.sourceTier] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.sourceTier] with a well-typed [SourceTier] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun sourceTier(sourceTier: JsonField<SourceTier>) = apply {
                    this.sourceTier = sourceTier
                }

                fun threshold(threshold: Double) = threshold(JsonField.of(threshold))

                /**
                 * Sets [Builder.threshold] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.threshold] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun threshold(threshold: JsonField<Double>) = apply { this.threshold = threshold }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("service_tier_fallback_rate")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonValue) = apply { this.type = type }

                /** Fallback count divided by eligible attempt count. */
                fun value(value: Double) = value(JsonField.of(value))

                /**
                 * Sets [Builder.value] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.value] with a well-typed [Double] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun value(value: JsonField<Double>) = apply { this.value = value }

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
                 * Returns an immutable instance of [ServiceTierFallbackRate].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .eligibleAttemptCount()
                 * .fallbackCount()
                 * .sourceTier()
                 * .threshold()
                 * .value()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): ServiceTierFallbackRate =
                    ServiceTierFallbackRate(
                        checkRequired("eligibleAttemptCount", eligibleAttemptCount),
                        checkRequired("fallbackCount", fallbackCount),
                        checkRequired("sourceTier", sourceTier),
                        checkRequired("threshold", threshold),
                        type,
                        checkRequired("value", value),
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
             * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): ServiceTierFallbackRate = apply {
                if (validated) {
                    return@apply
                }

                eligibleAttemptCountOrThrow()
                fallbackCountOrThrow()
                sourceTierOrThrow().validate()
                thresholdOrThrow()
                typeOrThrow()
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
                (if (eligibleAttemptCount.asKnown().isPresent) 1 else 0) +
                    (if (fallbackCount.asKnown().isPresent) 1 else 0) +
                    (sourceTier.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (threshold.asKnown().isPresent) 1 else 0) +
                    type.let { if (it == JsonValue.from("service_tier_fallback_rate")) 1 else 0 } +
                    (if (value.asKnown().isPresent) 1 else 0)

            /** Effective requested service tier. */
            class SourceTier
            @JsonCreator
            private constructor(private val value: JsonField<String>) : Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    @JvmField val FAST = of("fast")

                    @JvmStatic fun of(value: String) = SourceTier(JsonField.of(value))
                }

                /** An enum containing [SourceTier]'s known values. */
                enum class Known {
                    FAST
                }

                /**
                 * An enum containing [SourceTier]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [SourceTier] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    FAST,
                    /**
                     * An enum member indicating that [SourceTier] was instantiated with an unknown
                     * value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        FAST -> Value.FAST
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws OpenAIInvalidDataException if this class instance's value is a not a
                 *   known member.
                 */
                fun known(): Known =
                    when (this) {
                        FAST -> Known.FAST
                        else -> throw OpenAIInvalidDataException("Unknown SourceTier: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws OpenAIInvalidDataException if this class instance's value does not have
                 *   the expected primitive type.
                 */
                fun asString(): String =
                    _value().asString().orElseThrow {
                        OpenAIInvalidDataException("Value is not a String")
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
                fun validate(): SourceTier = apply {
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

                    return other is SourceTier && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is ServiceTierFallbackRate &&
                    eligibleAttemptCount == other.eligibleAttemptCount &&
                    fallbackCount == other.fallbackCount &&
                    sourceTier == other.sourceTier &&
                    threshold == other.threshold &&
                    type == other.type &&
                    value == other.value &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    eligibleAttemptCount,
                    fallbackCount,
                    sourceTier,
                    threshold,
                    type,
                    value,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "ServiceTierFallbackRate{eligibleAttemptCount=$eligibleAttemptCount, fallbackCount=$fallbackCount, sourceTier=$sourceTier, threshold=$threshold, type=$type, value=$value, additionalProperties=$additionalProperties}"
        }
    }

    class Object @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val HEALTH_ALERT = of("health.alert")

            @JvmField val SERVICE_HEALTH_ALERT = of("service_health.alert")

            @JvmStatic fun of(value: String) = Object(JsonField.of(value))
        }

        /** An enum containing [Object]'s known values. */
        enum class Known {
            HEALTH_ALERT,
            SERVICE_HEALTH_ALERT,
        }

        /**
         * An enum containing [Object]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Object] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            HEALTH_ALERT,
            SERVICE_HEALTH_ALERT,
            /** An enum member indicating that [Object] was instantiated with an unknown value. */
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
                HEALTH_ALERT -> Value.HEALTH_ALERT
                SERVICE_HEALTH_ALERT -> Value.SERVICE_HEALTH_ALERT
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
                HEALTH_ALERT -> Known.HEALTH_ALERT
                SERVICE_HEALTH_ALERT -> Known.SERVICE_HEALTH_ALERT
                else -> throw OpenAIInvalidDataException("Unknown Object: $value")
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
        fun validate(): Object = apply {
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

            return other is Object && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    class Type @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val TRIGGERED = of("triggered")

            @JvmField val RESOLVED = of("resolved")

            @JvmStatic fun of(value: String) = Type(JsonField.of(value))
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            TRIGGERED,
            RESOLVED,
        }

        /**
         * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Type] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            TRIGGERED,
            RESOLVED,
            /** An enum member indicating that [Type] was instantiated with an unknown value. */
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
                TRIGGERED -> Value.TRIGGERED
                RESOLVED -> Value.RESOLVED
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
                TRIGGERED -> Known.TRIGGERED
                RESOLVED -> Known.RESOLVED
                else -> throw OpenAIInvalidDataException("Unknown Type: $value")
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
        fun validate(): Type = apply {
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

            return other is Type && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    class Window
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val endedAt: JsonField<Long>,
        private val startedAt: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("ended_at") @ExcludeMissing endedAt: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("started_at")
            @ExcludeMissing
            startedAt: JsonField<Long> = JsonMissing.of(),
        ) : this(endedAt, startedAt, mutableMapOf())

        /**
         * Exclusive window end, in Unix seconds. The schema requires this property. Returns empty
         * if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun endedAt(): java.util.Optional<Long> = endedAt.getOptional("ended_at")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun endedAtOrThrow(): Long = endedAt.getRequired("ended_at")

        /**
         * Inclusive window start, in Unix seconds. The schema requires this property. Returns empty
         * if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun startedAt(): java.util.Optional<Long> = startedAt.getOptional("started_at")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun startedAtOrThrow(): Long = startedAt.getRequired("started_at")

        /**
         * Returns the raw JSON value of [endedAt].
         *
         * Unlike [endedAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("ended_at") @ExcludeMissing fun _endedAt(): JsonField<Long> = endedAt

        /**
         * Returns the raw JSON value of [startedAt].
         *
         * Unlike [startedAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("started_at") @ExcludeMissing fun _startedAt(): JsonField<Long> = startedAt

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
                "ended_at" to this.endedAt,
                "started_at" to this.startedAt,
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
             * Returns a mutable builder for constructing an instance of [Window].
             *
             * The following fields are required:
             * ```java
             * .endedAt()
             * .startedAt()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Window]. */
        class Builder internal constructor() {

            private var endedAt: JsonField<Long>? = null
            private var startedAt: JsonField<Long>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(window: Window) = apply {
                endedAt = window.endedAt
                startedAt = window.startedAt
                additionalProperties = window.additionalProperties.toMutableMap()
            }

            /** Exclusive window end, in Unix seconds. */
            fun endedAt(endedAt: Long) = endedAt(JsonField.of(endedAt))

            /**
             * Sets [Builder.endedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.endedAt] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun endedAt(endedAt: JsonField<Long>) = apply { this.endedAt = endedAt }

            /** Inclusive window start, in Unix seconds. */
            fun startedAt(startedAt: Long) = startedAt(JsonField.of(startedAt))

            /**
             * Sets [Builder.startedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.startedAt] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun startedAt(startedAt: JsonField<Long>) = apply { this.startedAt = startedAt }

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
             * Returns an immutable instance of [Window].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .endedAt()
             * .startedAt()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Window =
                Window(
                    checkRequired("endedAt", endedAt),
                    checkRequired("startedAt", startedAt),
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
        fun validate(): Window = apply {
            if (validated) {
                return@apply
            }

            endedAtOrThrow()
            startedAtOrThrow()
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
            (if (endedAt.asKnown().isPresent) 1 else 0) +
                (if (startedAt.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Window &&
                endedAt == other.endedAt &&
                startedAt == other.startedAt &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(endedAt, startedAt, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Window{endedAt=$endedAt, startedAt=$startedAt, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is HealthAlert &&
            id == other.id &&
            alertRuleId == other.alertRuleId &&
            createdAt == other.createdAt &&
            dimensions == other.dimensions &&
            measurement == other.measurement &&
            object_ == other.object_ &&
            occurredAt == other.occurredAt &&
            type == other.type &&
            window == other.window &&
            groupBy == other.groupBy &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            alertRuleId,
            createdAt,
            dimensions,
            measurement,
            object_,
            occurredAt,
            type,
            window,
            groupBy,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "HealthAlert{id=$id, alertRuleId=$alertRuleId, createdAt=$createdAt, dimensions=$dimensions, measurement=$measurement, object_=$object_, occurredAt=$occurredAt, type=$type, window=$window, groupBy=$groupBy, additionalProperties=$additionalProperties}"
}
