// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.externalstorage

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
import com.openai.core.JsonValue
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional

class CustomEndpointProvider
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val endpointUrl: JsonField<String>,
    private val signingSecretHint: JsonField<String>,
    private val type: JsonValue,
    private val signingSecret: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("endpoint_url")
        @ExcludeMissing
        endpointUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("signing_secret_hint")
        @ExcludeMissing
        signingSecretHint: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("signing_secret")
        @ExcludeMissing
        signingSecret: JsonField<String> = JsonMissing.of(),
    ) : this(endpointUrl, signingSecretHint, type, signingSecret, mutableMapOf())

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun endpointUrl(): java.util.Optional<String> = endpointUrl.getOptional("endpoint_url")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun endpointUrlOrThrow(): String = endpointUrl.getRequired("endpoint_url")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun signingSecretHint(): java.util.Optional<String> =
        signingSecretHint.getOptional("signing_secret_hint")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun signingSecretHintOrThrow(): String = signingSecretHint.getRequired("signing_secret_hint")

    /**
     * The schema requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun type(): java.util.Optional<JsonValue> {
        val raw = type
        return when {
            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
            !(raw == JsonValue.from("custom_endpoint")) ->
                throw OpenAIInvalidDataException("`type` is invalid")
            else -> java.util.Optional.of(raw)
        }
    }

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

    /**
     * Returned only when creating a custom endpoint. Save it when you create the endpoint. Returns
     * empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun signingSecret(): java.util.Optional<String> = signingSecret.getOptional("signing_secret")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun signingSecretOrThrow(): String = signingSecret.getRequired("signing_secret")

    /**
     * Returns the raw JSON value of [endpointUrl].
     *
     * Unlike [endpointUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("endpoint_url")
    @ExcludeMissing
    fun _endpointUrl(): JsonField<String> = endpointUrl

    /**
     * Returns the raw JSON value of [signingSecretHint].
     *
     * Unlike [signingSecretHint], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("signing_secret_hint")
    @ExcludeMissing
    fun _signingSecretHint(): JsonField<String> = signingSecretHint

    /**
     * Returns the raw JSON value of [signingSecret].
     *
     * Unlike [signingSecret], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("signing_secret")
    @ExcludeMissing
    fun _signingSecret(): JsonField<String> = signingSecret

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
            "endpoint_url" to this.endpointUrl,
            "signing_secret_hint" to this.signingSecretHint,
            "type" to this.type,
            "signing_secret" to this.signingSecret,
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
         * Returns a mutable builder for constructing an instance of [CustomEndpointProvider].
         *
         * The following fields are required:
         * ```java
         * .endpointUrl()
         * .signingSecretHint()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CustomEndpointProvider]. */
    class Builder internal constructor() {

        private var endpointUrl: JsonField<String>? = null
        private var signingSecretHint: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("custom_endpoint")
        private var signingSecret: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(customEndpointProvider: CustomEndpointProvider) = apply {
            endpointUrl = customEndpointProvider.endpointUrl
            signingSecretHint = customEndpointProvider.signingSecretHint
            type = customEndpointProvider.type
            signingSecret = customEndpointProvider.signingSecret
            additionalProperties = customEndpointProvider.additionalProperties.toMutableMap()
        }

        fun endpointUrl(endpointUrl: String) = endpointUrl(JsonField.of(endpointUrl))

        /**
         * Sets [Builder.endpointUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.endpointUrl] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun endpointUrl(endpointUrl: JsonField<String>) = apply { this.endpointUrl = endpointUrl }

        fun signingSecretHint(signingSecretHint: String) =
            signingSecretHint(JsonField.of(signingSecretHint))

        /**
         * Sets [Builder.signingSecretHint] to an arbitrary JSON value.
         *
         * You should usually call [Builder.signingSecretHint] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun signingSecretHint(signingSecretHint: JsonField<String>) = apply {
            this.signingSecretHint = signingSecretHint
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("custom_endpoint")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** Returned only when creating a custom endpoint. Save it when you create the endpoint. */
        fun signingSecret(signingSecret: String) = signingSecret(JsonField.of(signingSecret))

        /**
         * Sets [Builder.signingSecret] to an arbitrary JSON value.
         *
         * You should usually call [Builder.signingSecret] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun signingSecret(signingSecret: JsonField<String>) = apply {
            this.signingSecret = signingSecret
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
         * Returns an immutable instance of [CustomEndpointProvider].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .endpointUrl()
         * .signingSecretHint()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): CustomEndpointProvider =
            CustomEndpointProvider(
                checkRequired("endpointUrl", endpointUrl),
                checkRequired("signingSecretHint", signingSecretHint),
                type,
                signingSecret,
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
    fun validate(): CustomEndpointProvider = apply {
        if (validated) {
            return@apply
        }

        endpointUrlOrThrow()
        signingSecretHintOrThrow()
        typeOrThrow()
        signingSecret()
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
        (if (endpointUrl.asKnown().isPresent) 1 else 0) +
            (if (signingSecretHint.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("custom_endpoint")) 1 else 0 } +
            (if (signingSecret.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CustomEndpointProvider &&
            endpointUrl == other.endpointUrl &&
            signingSecretHint == other.signingSecretHint &&
            type == other.type &&
            signingSecret == other.signingSecret &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(endpointUrl, signingSecretHint, type, signingSecret, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "CustomEndpointProvider{endpointUrl=$endpointUrl, signingSecretHint=$signingSecretHint, type=$type, signingSecret=[REDACTED], additionalProperties=$additionalProperties}"
}
