// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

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
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class BetaContainerNetworkPolicyAllowlist
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val allowedDomains: JsonField<List<String>>,
    private val type: JsonValue,
    private val domainSecrets: JsonField<List<BetaContainerNetworkPolicyDomainSecret>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("allowed_domains")
        @ExcludeMissing
        allowedDomains: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("domain_secrets")
        @ExcludeMissing
        domainSecrets: JsonField<List<BetaContainerNetworkPolicyDomainSecret>> = JsonMissing.of(),
    ) : this(
        allowedDomains.map { it.toImmutable() },
        type,
        domainSecrets.map { it.toImmutable() },
        mutableMapOf(),
    )

    /**
     * A list of allowed domains when type is `allowlist`. The schema requires this property.
     * Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun allowedDomains(): java.util.Optional<List<String>> =
        allowedDomains.getOptional("allowed_domains")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun allowedDomainsOrThrow(): List<String> = allowedDomains.getRequired("allowed_domains")

    /**
     * Allow outbound network access only to specified domains. Always `allowlist`. The schema
     * requires this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun type(): java.util.Optional<JsonValue> {
        val raw = type
        return when {
            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
            !(raw == JsonValue.from("allowlist")) ->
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
     * Optional domain-scoped secrets for allowlisted domains. Returns empty if the JSON property is
     * missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun domainSecrets(): java.util.Optional<List<BetaContainerNetworkPolicyDomainSecret>> =
        if (
            domainSecrets.asUnknown().isPresent &&
                !domainSecrets.isMissing() &&
                !domainSecrets.isNull()
        )
            throw OpenAIInvalidDataException("`domain_secrets` is invalid, received [REDACTED]")
        else domainSecrets.getOptional("domain_secrets")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun domainSecretsOrThrow(): List<BetaContainerNetworkPolicyDomainSecret> =
        domainSecrets().orElseGet { domainSecrets.getRequired("domain_secrets") }

    /**
     * Returns the raw JSON value of [allowedDomains].
     *
     * Unlike [allowedDomains], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("allowed_domains")
    @ExcludeMissing
    fun _allowedDomains(): JsonField<List<String>> = allowedDomains

    /**
     * Returns the raw JSON value of [domainSecrets].
     *
     * Unlike [domainSecrets], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("domain_secrets")
    @ExcludeMissing
    fun _domainSecrets(): JsonField<List<BetaContainerNetworkPolicyDomainSecret>> = domainSecrets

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
            "allowed_domains" to this.allowedDomains,
            "type" to this.type,
            "domain_secrets" to this.domainSecrets,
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
         * [BetaContainerNetworkPolicyAllowlist].
         *
         * The following fields are required:
         * ```java
         * .allowedDomains()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaContainerNetworkPolicyAllowlist]. */
    class Builder internal constructor() {

        private var allowedDomains: JsonField<MutableList<String>>? = null
        private var type: JsonValue = JsonValue.from("allowlist")
        private var domainSecrets: JsonField<MutableList<BetaContainerNetworkPolicyDomainSecret>>? =
            null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaContainerNetworkPolicyAllowlist: BetaContainerNetworkPolicyAllowlist
        ) = apply {
            allowedDomains =
                betaContainerNetworkPolicyAllowlist.allowedDomains.map { it.toMutableList() }
            type = betaContainerNetworkPolicyAllowlist.type
            domainSecrets =
                betaContainerNetworkPolicyAllowlist.domainSecrets.map { it.toMutableList() }
            additionalProperties =
                betaContainerNetworkPolicyAllowlist.additionalProperties.toMutableMap()
        }

        /** A list of allowed domains when type is `allowlist`. */
        fun allowedDomains(allowedDomains: List<String>) =
            allowedDomains(JsonField.of(allowedDomains))

        /**
         * Sets [Builder.allowedDomains] to an arbitrary JSON value.
         *
         * You should usually call [Builder.allowedDomains] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun allowedDomains(allowedDomains: JsonField<List<String>>) = apply {
            this.allowedDomains = allowedDomains.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [allowedDomains].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addAllowedDomain(allowedDomain: String) = apply {
            allowedDomains =
                (allowedDomains ?: JsonField.of(mutableListOf())).also {
                    checkKnown("allowedDomains", it).add(allowedDomain)
                }
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("allowlist")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** Optional domain-scoped secrets for allowlisted domains. */
        fun domainSecrets(domainSecrets: List<BetaContainerNetworkPolicyDomainSecret>) =
            domainSecrets(JsonField.of(domainSecrets))

        /**
         * Sets [Builder.domainSecrets] to an arbitrary JSON value.
         *
         * You should usually call [Builder.domainSecrets] with a well-typed
         * `List<BetaContainerNetworkPolicyDomainSecret>` value instead. This method is primarily
         * for setting the field to an undocumented or not yet supported value.
         */
        fun domainSecrets(domainSecrets: JsonField<List<BetaContainerNetworkPolicyDomainSecret>>) =
            apply {
                this.domainSecrets = domainSecrets.map { it.toMutableList() }
            }

        /**
         * Adds a single [BetaContainerNetworkPolicyDomainSecret] to [domainSecrets].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addDomainSecret(domainSecret: BetaContainerNetworkPolicyDomainSecret) = apply {
            domainSecrets =
                (domainSecrets?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf()))
                    .also { checkKnown("domainSecrets", it).add(domainSecret) }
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
         * Returns an immutable instance of [BetaContainerNetworkPolicyAllowlist].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .allowedDomains()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaContainerNetworkPolicyAllowlist =
            BetaContainerNetworkPolicyAllowlist(
                checkRequired("allowedDomains", allowedDomains).map { it.toImmutable() },
                type,
                (domainSecrets ?: JsonMissing.of()).map { it.toImmutable() },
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
    fun validate(): BetaContainerNetworkPolicyAllowlist = apply {
        if (validated) {
            return@apply
        }

        allowedDomainsOrThrow().forEach { item: String? ->
            if (item == null)
                throw OpenAIInvalidDataException("'allowedDomains' contains a null element")
        }
        typeOrThrow()
        domainSecrets().ifPresent {
            it.forEach { item: BetaContainerNetworkPolicyDomainSecret? ->
                if (item == null)
                    throw OpenAIInvalidDataException("'domainSecrets' contains a null element")
                item.validate()
            }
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (allowedDomains.asKnown().getOrNull()?.count { item: String? -> item != null } ?: 0) +
            type.let { if (it == JsonValue.from("allowlist")) 1 else 0 } +
            (domainSecrets.asKnown().getOrNull()?.sumOf {
                item: BetaContainerNetworkPolicyDomainSecret? ->
                (item?.validity() ?: 0).toInt()
            } ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaContainerNetworkPolicyAllowlist &&
            allowedDomains == other.allowedDomains &&
            type == other.type &&
            domainSecrets == other.domainSecrets &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(allowedDomains, type, domainSecrets, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString(): String {

        val domainSecretsDiagnostic =
            if (domainSecrets is JsonValue) "[REDACTED]" else domainSecrets.toString()
        val diagnosticProperties =
            additionalProperties.mapValues { (key, value) ->
                if (key == "domain_secrets") JsonValue.from("[REDACTED]") else value
            }
        return "BetaContainerNetworkPolicyAllowlist{allowedDomains=$allowedDomains, type=$type, domainSecrets=$domainSecretsDiagnostic, additionalProperties=$diagnosticProperties}"
    }
}
