// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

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
import com.openai.core.JsonValue
import com.openai.core.checkKnown
import com.openai.core.collectAllProperties
import com.openai.core.getOrThrow
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class BetaContainerAuto
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val type: JsonValue,
    private val fileIds: JsonField<List<String>>,
    private val memoryLimit: JsonField<MemoryLimit>,
    private val networkPolicy: JsonField<NetworkPolicy>,
    private val skills: JsonField<List<Skill>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("file_ids")
        @ExcludeMissing
        fileIds: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("memory_limit")
        @ExcludeMissing
        memoryLimit: JsonField<MemoryLimit> = JsonMissing.of(),
        @JsonProperty("network_policy")
        @ExcludeMissing
        networkPolicy: JsonField<NetworkPolicy> = JsonMissing.of(),
        @JsonProperty("skills") @ExcludeMissing skills: JsonField<List<Skill>> = JsonMissing.of(),
    ) : this(
        type,
        fileIds.map { it.toImmutable() },
        memoryLimit,
        networkPolicy,
        skills.map { it.toImmutable() },
        mutableMapOf(),
    )

    /**
     * Automatically creates a container for this request The schema requires this property. Returns
     * empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun type(): java.util.Optional<JsonValue> {
        val raw = type
        return when {
            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
            !(raw == JsonValue.from("container_auto")) ->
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
     * An optional list of uploaded files to make available to your code. Returns empty if the JSON
     * property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun fileIds(): java.util.Optional<List<String>> = fileIds.getOptional("file_ids")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun fileIdsOrThrow(): List<String> = fileIds.getRequired("file_ids")

    /**
     * The memory limit for the container. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun memoryLimit(): java.util.Optional<MemoryLimit> = memoryLimit.getOptional("memory_limit")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun memoryLimitOrThrow(): MemoryLimit = memoryLimit.getRequired("memory_limit")

    /**
     * Network access policy for the container. Returns empty if the JSON property is missing or
     * null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun networkPolicy(): java.util.Optional<NetworkPolicy> =
        if (
            networkPolicy.asUnknown().isPresent &&
                !networkPolicy.isMissing() &&
                !networkPolicy.isNull()
        )
            throw OpenAIInvalidDataException("`network_policy` is invalid, received [REDACTED]")
        else networkPolicy.getOptional("network_policy")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun networkPolicyOrThrow(): NetworkPolicy =
        networkPolicy().orElseGet { networkPolicy.getRequired("network_policy") }

    /**
     * An optional list of skills referenced by id or inline data. Across all inline skills in this
     * list, decoded ZIP data must total at most 50 MiB and Base64 text must total at most
     * 70,254,592 characters, including line breaks. Skill references do not count toward these
     * limits. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun skills(): java.util.Optional<List<Skill>> =
        if (skills.asUnknown().isPresent && !skills.isMissing() && !skills.isNull())
            throw OpenAIInvalidDataException("`skills` is invalid, received [REDACTED]")
        else skills.getOptional("skills")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun skillsOrThrow(): List<Skill> = skills().orElseGet { skills.getRequired("skills") }

    /**
     * Returns the raw JSON value of [fileIds].
     *
     * Unlike [fileIds], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("file_ids") @ExcludeMissing fun _fileIds(): JsonField<List<String>> = fileIds

    /**
     * Returns the raw JSON value of [memoryLimit].
     *
     * Unlike [memoryLimit], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("memory_limit")
    @ExcludeMissing
    fun _memoryLimit(): JsonField<MemoryLimit> = memoryLimit

    /**
     * Returns the raw JSON value of [networkPolicy].
     *
     * Unlike [networkPolicy], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("network_policy")
    @ExcludeMissing
    fun _networkPolicy(): JsonField<NetworkPolicy> = networkPolicy

    /**
     * Returns the raw JSON value of [skills].
     *
     * Unlike [skills], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("skills") @ExcludeMissing fun _skills(): JsonField<List<Skill>> = skills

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
            "type" to this.type,
            "file_ids" to this.fileIds,
            "memory_limit" to this.memoryLimit,
            "network_policy" to this.networkPolicy,
            "skills" to this.skills,
        )

    @JvmSynthetic
    internal fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    @JsonAnyGetter
    @ExcludeMissing
    private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

    fun toBuilder() = Builder().from(this)

    companion object {

        /** Returns a mutable builder for constructing an instance of [BetaContainerAuto]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaContainerAuto]. */
    class Builder internal constructor() {

        private var type: JsonValue = JsonValue.from("container_auto")
        private var fileIds: JsonField<MutableList<String>>? = null
        private var memoryLimit: JsonField<MemoryLimit> = JsonMissing.of()
        private var networkPolicy: JsonField<NetworkPolicy> = JsonMissing.of()
        private var skills: JsonField<MutableList<Skill>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaContainerAuto: BetaContainerAuto) = apply {
            type = betaContainerAuto.type
            fileIds = betaContainerAuto.fileIds.map { it.toMutableList() }
            memoryLimit = betaContainerAuto.memoryLimit
            networkPolicy = betaContainerAuto.networkPolicy
            skills = betaContainerAuto.skills.map { it.toMutableList() }
            additionalProperties = betaContainerAuto.additionalProperties.toMutableMap()
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("container_auto")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** An optional list of uploaded files to make available to your code. */
        fun fileIds(fileIds: List<String>) = fileIds(JsonField.of(fileIds))

        /**
         * Sets [Builder.fileIds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fileIds] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun fileIds(fileIds: JsonField<List<String>>) = apply {
            this.fileIds = fileIds.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [fileIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addFileId(fileId: String) = apply {
            fileIds =
                (fileIds?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf())).also {
                    checkKnown("fileIds", it).add(fileId)
                }
        }

        /** The memory limit for the container. */
        fun memoryLimit(memoryLimit: MemoryLimit?) = memoryLimit(JsonField.ofNullable(memoryLimit))

        /** Alias for calling [Builder.memoryLimit] with `memoryLimit.orElse(null)`. */
        fun memoryLimit(memoryLimit: Optional<MemoryLimit>) = memoryLimit(memoryLimit.getOrNull())

        /**
         * Sets [Builder.memoryLimit] to an arbitrary JSON value.
         *
         * You should usually call [Builder.memoryLimit] with a well-typed [MemoryLimit] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun memoryLimit(memoryLimit: JsonField<MemoryLimit>) = apply {
            this.memoryLimit = memoryLimit
        }

        /** Network access policy for the container. */
        fun networkPolicy(networkPolicy: NetworkPolicy) = networkPolicy(JsonField.of(networkPolicy))

        /**
         * Sets [Builder.networkPolicy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.networkPolicy] with a well-typed [NetworkPolicy] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun networkPolicy(networkPolicy: JsonField<NetworkPolicy>) = apply {
            this.networkPolicy = networkPolicy
        }

        /** Alias for calling [networkPolicy] with `NetworkPolicy.ofDisabled(disabled)`. */
        fun networkPolicy(disabled: BetaContainerNetworkPolicyDisabled) =
            networkPolicy(NetworkPolicy.ofDisabled(disabled))

        /** Alias for calling [networkPolicy] with `NetworkPolicy.ofAllowlist(allowlist)`. */
        fun networkPolicy(allowlist: BetaContainerNetworkPolicyAllowlist) =
            networkPolicy(NetworkPolicy.ofAllowlist(allowlist))

        /**
         * Alias for calling [networkPolicy] with the following:
         * ```java
         * BetaContainerNetworkPolicyAllowlist.builder()
         *     .allowedDomains(allowedDomains)
         *     .build()
         * ```
         */
        fun allowlistNetworkPolicy(allowedDomains: List<String>) =
            networkPolicy(
                BetaContainerNetworkPolicyAllowlist.builder().allowedDomains(allowedDomains).build()
            )

        /**
         * An optional list of skills referenced by id or inline data. Across all inline skills in
         * this list, decoded ZIP data must total at most 50 MiB and Base64 text must total at most
         * 70,254,592 characters, including line breaks. Skill references do not count toward these
         * limits.
         */
        fun skills(skills: List<Skill>) = skills(JsonField.of(skills))

        /**
         * Sets [Builder.skills] to an arbitrary JSON value.
         *
         * You should usually call [Builder.skills] with a well-typed `List<Skill>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun skills(skills: JsonField<List<Skill>>) = apply {
            this.skills = skills.map { it.toMutableList() }
        }

        /**
         * Adds a single [Skill] to [skills].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSkill(skill: Skill) = apply {
            skills =
                (skills?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf())).also {
                    checkKnown("skills", it).add(skill)
                }
        }

        /** Alias for calling [addSkill] with `Skill.ofReference(reference)`. */
        fun addSkill(reference: BetaSkillReference) = addSkill(Skill.ofReference(reference))

        /**
         * Alias for calling [addSkill] with the following:
         * ```java
         * BetaSkillReference.builder()
         *     .skillId(skillId)
         *     .build()
         * ```
         */
        fun addReferenceSkill(skillId: String) =
            addSkill(BetaSkillReference.builder().skillId(skillId).build())

        /** Alias for calling [addSkill] with `Skill.ofInline(inline)`. */
        fun addSkill(inline: BetaInlineSkill) = addSkill(Skill.ofInline(inline))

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
         * Returns an immutable instance of [BetaContainerAuto].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): BetaContainerAuto =
            BetaContainerAuto(
                type,
                (fileIds ?: JsonMissing.of()).map { it.toImmutable() },
                memoryLimit,
                networkPolicy,
                (skills ?: JsonMissing.of()).map { it.toImmutable() },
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
    fun validate(): BetaContainerAuto = apply {
        if (validated) {
            return@apply
        }

        typeOrThrow()
        fileIds().ifPresent {
            it.forEach { item: String? ->
                if (item == null)
                    throw OpenAIInvalidDataException("'fileIds' contains a null element")
            }
        }
        memoryLimit().ifPresent { it.validate() }
        networkPolicy().ifPresent { it.validate() }
        skills().ifPresent {
            it.forEachIndexed { index, item: Skill? ->
                if (item == null)
                    throw OpenAIInvalidDataException("'skills' contains a null element")
                if (!item.isValid())
                    throw OpenAIInvalidDataException(
                        "'skills' contains an invalid element at index $index"
                    )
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
        type.let { if (it == JsonValue.from("container_auto")) 1 else 0 } +
            (fileIds.asKnown().getOrNull()?.count { item: String? -> item != null } ?: 0) +
            (memoryLimit.asKnown().getOrNull()?.validity() ?: 0) +
            (networkPolicy.asKnown().getOrNull()?.validity() ?: 0) +
            (skills.asKnown().getOrNull()?.sumOf { item: Skill? -> (item?.validity() ?: 0).toInt() }
                ?: 0)

    /** The memory limit for the container. */
    class MemoryLimit @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val _1G = of("1g")

            @JvmField val _4G = of("4g")

            @JvmField val _16G = of("16g")

            @JvmField val _64G = of("64g")

            @JvmStatic fun of(value: String) = MemoryLimit(JsonField.of(value))
        }

        /** An enum containing [MemoryLimit]'s known values. */
        enum class Known {
            _1G,
            _4G,
            _16G,
            _64G,
        }

        /**
         * An enum containing [MemoryLimit]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [MemoryLimit] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            _1G,
            _4G,
            _16G,
            _64G,
            /**
             * An enum member indicating that [MemoryLimit] was instantiated with an unknown value.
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
                _1G -> Value._1G
                _4G -> Value._4G
                _16G -> Value._16G
                _64G -> Value._64G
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
                _1G -> Known._1G
                _4G -> Known._4G
                _16G -> Known._16G
                _64G -> Known._64G
                else -> throw OpenAIInvalidDataException("Unknown MemoryLimit: $value")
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
        fun validate(): MemoryLimit = apply {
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

            return other is MemoryLimit && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Network access policy for the container. */
    @JsonDeserialize(using = NetworkPolicy.Deserializer::class)
    @JsonSerialize(using = NetworkPolicy.Serializer::class)
    class NetworkPolicy
    private constructor(
        private val disabled: BetaContainerNetworkPolicyDisabled? = null,
        private val allowlist: BetaContainerNetworkPolicyAllowlist? = null,
        private val _json: JsonValue? = null,
    ) {

        fun disabled(): Optional<BetaContainerNetworkPolicyDisabled> = Optional.ofNullable(disabled)

        fun allowlist(): Optional<BetaContainerNetworkPolicyAllowlist> =
            Optional.ofNullable(allowlist)

        fun isDisabled(): Boolean = disabled != null

        fun isAllowlist(): Boolean = allowlist != null

        fun asDisabled(): BetaContainerNetworkPolicyDisabled = disabled.getOrThrow("disabled")

        fun asAllowlist(): BetaContainerNetworkPolicyAllowlist = allowlist.getOrThrow("allowlist")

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
         * Optional<String> result = networkPolicy.accept(new NetworkPolicy.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitDisabled(BetaContainerNetworkPolicyDisabled disabled) {
         *         return Optional.of(disabled.toString());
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
                disabled != null -> visitor.visitDisabled(disabled)
                allowlist != null -> visitor.visitAllowlist(allowlist)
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
        fun validate(): NetworkPolicy = apply {
            if (validated) {
                return@apply
            }

            when {
                disabled != null -> disabled.validate()
                allowlist != null -> allowlist.validate()
                else -> throw OpenAIInvalidDataException("Unknown NetworkPolicy")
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
                disabled != null -> disabled.validity()
                allowlist != null -> allowlist.validity()
                else -> 0
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is NetworkPolicy &&
                disabled == other.disabled &&
                allowlist == other.allowlist &&
                (disabled != null || allowlist != null || _json == other._json)
        }

        override fun hashCode(): Int =
            if (disabled == null && allowlist == null) Objects.hash(_json)
            else Objects.hash(disabled, allowlist)

        override fun toString(): String =
            when {
                disabled != null -> "NetworkPolicy{disabled=$disabled}"
                allowlist != null -> "NetworkPolicy{allowlist=$allowlist}"
                _json != null -> "NetworkPolicy{_unknown=<redacted>}"
                else -> throw IllegalStateException("Invalid NetworkPolicy")
            }

        companion object {

            @JvmStatic
            fun ofDisabled(disabled: BetaContainerNetworkPolicyDisabled) =
                NetworkPolicy(disabled = disabled)

            @JvmStatic
            fun ofAllowlist(allowlist: BetaContainerNetworkPolicyAllowlist) =
                NetworkPolicy(allowlist = allowlist)
        }

        /**
         * An interface that defines how to map each variant of [NetworkPolicy] to a value of type
         * [T].
         */
        interface Visitor<out T> {

            fun visitDisabled(disabled: BetaContainerNetworkPolicyDisabled): T =
                unknown(JsonValue.from(disabled))

            fun visitAllowlist(allowlist: BetaContainerNetworkPolicyAllowlist): T =
                unknown(JsonValue.from(allowlist))

            /**
             * Maps an unknown variant of [NetworkPolicy] to a value of type [T].
             *
             * An instance of [NetworkPolicy] can contain an unknown variant if it was deserialized
             * from data that doesn't match any known variant. For example, if the SDK is on an
             * older version than the API, then the API may respond with new variants that the SDK
             * is unaware of.
             *
             * Unhandled known JSON variants reach this method as JSON values.
             *
             * @throws OpenAIInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw OpenAIInvalidDataException("Unknown NetworkPolicy")
            }
        }

        internal class Deserializer : BaseDeserializer<NetworkPolicy>(NetworkPolicy::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): NetworkPolicy {
                val json = JsonValue.fromJsonNode(node)
                val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                when (type) {
                    "disabled" -> {
                        return tryDeserialize(
                                node,
                                BetaContainerNetworkPolicyDisabled::class.javaObjectType,
                            )
                            ?.let { NetworkPolicy(disabled = it, _json = json) }
                            ?: NetworkPolicy(_json = json)
                    }
                    "allowlist" -> {
                        return tryDeserialize(
                                node,
                                BetaContainerNetworkPolicyAllowlist::class.javaObjectType,
                            )
                            ?.let { NetworkPolicy(allowlist = it, _json = json) }
                            ?: NetworkPolicy(_json = json)
                    }
                }

                return NetworkPolicy(_json = json)
            }
        }

        internal class Serializer : BaseSerializer<NetworkPolicy>(NetworkPolicy::class) {

            override fun serialize(
                value: NetworkPolicy,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.disabled != null -> generator.writeObject(value.disabled)
                    value.allowlist != null -> generator.writeObject(value.allowlist)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid NetworkPolicy")
                }
            }
        }
    }

    @JsonDeserialize(using = Skill.Deserializer::class)
    @JsonSerialize(using = Skill.Serializer::class)
    class Skill
    private constructor(
        private val reference: BetaSkillReference? = null,
        private val inline: BetaInlineSkill? = null,
        private val _json: JsonValue? = null,
    ) {

        fun reference(): Optional<BetaSkillReference> = Optional.ofNullable(reference)

        fun inline(): Optional<BetaInlineSkill> = Optional.ofNullable(inline)

        fun isReference(): Boolean = reference != null

        fun isInline(): Boolean = inline != null

        fun asReference(): BetaSkillReference = reference.getOrThrow("reference")

        fun asInline(): BetaInlineSkill = inline.getOrThrow("inline")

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
         * Optional<String> result = skill.accept(new Skill.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitReference(BetaSkillReference reference) {
         *         return Optional.of(reference.toString());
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
                reference != null -> visitor.visitReference(reference)
                inline != null -> visitor.visitInline(inline)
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
        fun validate(): Skill = apply {
            if (validated) {
                return@apply
            }

            when {
                reference != null -> reference.validate()
                inline != null -> inline.validate()
                else -> throw OpenAIInvalidDataException("Unknown Skill")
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
                reference != null -> reference.validity()
                inline != null -> inline.validity()
                else -> 0
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Skill &&
                reference == other.reference &&
                inline == other.inline &&
                (reference != null || inline != null || _json == other._json)
        }

        override fun hashCode(): Int =
            if (reference == null && inline == null) Objects.hash(_json)
            else Objects.hash(reference, inline)

        override fun toString(): String =
            when {
                reference != null -> "Skill{reference=$reference}"
                inline != null -> "Skill{inline=$inline}"
                _json != null -> "Skill{_unknown=<redacted>}"
                else -> throw IllegalStateException("Invalid Skill")
            }

        companion object {

            @JvmStatic fun ofReference(reference: BetaSkillReference) = Skill(reference = reference)

            @JvmStatic fun ofInline(inline: BetaInlineSkill) = Skill(inline = inline)
        }

        /** An interface that defines how to map each variant of [Skill] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitReference(reference: BetaSkillReference): T =
                unknown(JsonValue.from(reference))

            fun visitInline(inline: BetaInlineSkill): T = unknown(JsonValue.from(inline))

            /**
             * Maps an unknown variant of [Skill] to a value of type [T].
             *
             * An instance of [Skill] can contain an unknown variant if it was deserialized from
             * data that doesn't match any known variant. For example, if the SDK is on an older
             * version than the API, then the API may respond with new variants that the SDK is
             * unaware of.
             *
             * Unhandled known JSON variants reach this method as JSON values.
             *
             * @throws OpenAIInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw OpenAIInvalidDataException("Unknown Skill")
            }
        }

        internal class Deserializer : BaseDeserializer<Skill>(Skill::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Skill {
                val json = JsonValue.fromJsonNode(node)
                val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                when (type) {
                    "skill_reference" -> {
                        return tryDeserialize(node, BetaSkillReference::class.javaObjectType)?.let {
                            Skill(reference = it, _json = json)
                        } ?: Skill(_json = json)
                    }
                    "inline" -> {
                        return tryDeserialize(node, BetaInlineSkill::class.javaObjectType)?.let {
                            Skill(inline = it, _json = json)
                        } ?: Skill(_json = json)
                    }
                }

                return Skill(_json = json)
            }
        }

        internal class Serializer : BaseSerializer<Skill>(Skill::class) {

            override fun serialize(
                value: Skill,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.reference != null -> generator.writeObject(value.reference)
                    value.inline != null -> generator.writeObject(value.inline)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Skill")
                }
            }
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaContainerAuto &&
            type == other.type &&
            fileIds == other.fileIds &&
            memoryLimit == other.memoryLimit &&
            networkPolicy == other.networkPolicy &&
            skills == other.skills &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(type, fileIds, memoryLimit, networkPolicy, skills, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString(): String {

        val networkPolicyDiagnostic =
            if (networkPolicy is JsonValue) "[REDACTED]" else networkPolicy.toString()
        val diagnosticProperties =
            additionalProperties.mapValues { (key, value) ->
                if (key == "network_policy" || key == "skills") JsonValue.from("[REDACTED]")
                else value
            }
        return "BetaContainerAuto{type=$type, fileIds=$fileIds, memoryLimit=$memoryLimit, networkPolicy=$networkPolicyDiagnostic, skills=[REDACTED], additionalProperties=$diagnosticProperties}"
    }
}
