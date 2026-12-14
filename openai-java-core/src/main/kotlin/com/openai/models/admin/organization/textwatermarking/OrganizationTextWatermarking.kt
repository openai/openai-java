// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.textwatermarking

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
import com.openai.core.JsonValue
import com.openai.core.checkKnown
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

class OrganizationTextWatermarking
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val enabledModelIds: JsonField<List<String>>,
    private val object_: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("enabled_model_ids")
        @ExcludeMissing
        enabledModelIds: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("object") @ExcludeMissing object_: JsonValue = JsonMissing.of(),
    ) : this(enabledModelIds.map { it.toImmutable() }, object_, mutableMapOf())

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun enabledModelIds(): java.util.Optional<List<String>> =
        enabledModelIds.getOptional("enabled_model_ids")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun enabledModelIdsOrThrow(): List<String> = enabledModelIds.getRequired("enabled_model_ids")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun object_(): java.util.Optional<JsonValue> {
        val raw = object_
        return when {
            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
            !(raw == JsonValue.from("organization.text_watermarking")) ->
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
     * Returns the raw JSON value of [enabledModelIds].
     *
     * Unlike [enabledModelIds], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("enabled_model_ids")
    @ExcludeMissing
    fun _enabledModelIds(): JsonField<List<String>> = enabledModelIds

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
            "enabled_model_ids" to this.enabledModelIds,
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
         * Returns a mutable builder for constructing an instance of [OrganizationTextWatermarking].
         *
         * The following fields are required:
         * ```java
         * .enabledModelIds()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [OrganizationTextWatermarking]. */
    class Builder internal constructor() {

        private var enabledModelIds: JsonField<MutableList<String>>? = null
        private var object_: JsonValue = JsonValue.from("organization.text_watermarking")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(organizationTextWatermarking: OrganizationTextWatermarking) = apply {
            enabledModelIds =
                organizationTextWatermarking.enabledModelIds.map { it.toMutableList() }
            object_ = organizationTextWatermarking.object_
            additionalProperties = organizationTextWatermarking.additionalProperties.toMutableMap()
        }

        fun enabledModelIds(enabledModelIds: List<String>) =
            enabledModelIds(JsonField.of(enabledModelIds))

        /**
         * Sets [Builder.enabledModelIds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.enabledModelIds] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun enabledModelIds(enabledModelIds: JsonField<List<String>>) = apply {
            this.enabledModelIds = enabledModelIds.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [enabledModelIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addEnabledModelId(enabledModelId: String) = apply {
            enabledModelIds =
                (enabledModelIds ?: JsonField.of(mutableListOf())).also {
                    checkKnown("enabledModelIds", it).add(enabledModelId)
                }
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("organization.text_watermarking")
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
         * Returns an immutable instance of [OrganizationTextWatermarking].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .enabledModelIds()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): OrganizationTextWatermarking =
            OrganizationTextWatermarking(
                checkRequired("enabledModelIds", enabledModelIds).map { it.toImmutable() },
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
    fun validate(): OrganizationTextWatermarking = apply {
        if (validated) {
            return@apply
        }

        enabledModelIdsOrThrow()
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
        (enabledModelIds.asKnown().getOrNull()?.size ?: 0) +
            object_.let { if (it == JsonValue.from("organization.text_watermarking")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is OrganizationTextWatermarking &&
            enabledModelIds == other.enabledModelIds &&
            object_ == other.object_ &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(enabledModelIds, object_, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "OrganizationTextWatermarking{enabledModelIds=$enabledModelIds, object_=$object_, additionalProperties=$additionalProperties}"
}
