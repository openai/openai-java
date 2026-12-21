// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.environments

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.openai.core.Enum
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
import com.openai.core.JsonValue
import com.openai.core.Params
import com.openai.core.checkKnown
import com.openai.core.checkRequired
import com.openai.core.collectAllProperties
import com.openai.core.http.Headers
import com.openai.core.http.QueryParams
import com.openai.core.toImmutable
import com.openai.errors.OpenAIInvalidDataException
import com.openai.models.beta.agents.HostedEnvironmentFileParam
import com.openai.models.beta.agents.HostedPluginParam
import com.openai.models.beta.agents.HostedSkillParam
import com.openai.models.beta.agents.SetupCommandParam
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Creates an OpenAI-hosted environment before creating a session. Requires access to the prewarming
 * beta.
 */
class EnvironmentCreateParams
private constructor(
    private val idempotencyKey: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun idempotencyKey(): Optional<String> = Optional.ofNullable(idempotencyKey)

    /** @see Body.environment */
    fun environment(): java.util.Optional<Environment> = body.environment()

    /** @see Body.environmentOrThrow */
    fun environmentOrThrow(): Environment = body.environmentOrThrow()

    /** @see Body.vaultIds */
    fun vaultIds(): java.util.Optional<List<String>> = body.vaultIds()

    /** @see Body.vaultIdsOrThrow */
    fun vaultIdsOrThrow(): List<String> = body.vaultIdsOrThrow()

    /**
     * Returns the raw JSON value of [environment].
     *
     * Unlike [environment], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _environment(): JsonField<Environment> = body._environment()

    /**
     * Returns the raw JSON value of [vaultIds].
     *
     * Unlike [vaultIds], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _vaultIds(): JsonField<List<String>> = body._vaultIds()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [EnvironmentCreateParams].
         *
         * The following fields are required:
         * ```java
         * .environment()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [EnvironmentCreateParams]. */
    class Builder internal constructor() {

        private var idempotencyKey: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(environmentCreateParams: EnvironmentCreateParams) = apply {
            idempotencyKey = environmentCreateParams.idempotencyKey
            body = environmentCreateParams.body.toBuilder()
            additionalHeaders = environmentCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = environmentCreateParams.additionalQueryParams.toBuilder()
        }

        fun idempotencyKey(idempotencyKey: String?) = apply { this.idempotencyKey = idempotencyKey }

        /** Alias for calling [Builder.idempotencyKey] with `idempotencyKey.orElse(null)`. */
        fun idempotencyKey(idempotencyKey: Optional<String>) =
            idempotencyKey(idempotencyKey.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [environment]
         * - [vaultIds]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** The required hosting type and its configuration. */
        fun environment(environment: Environment) = apply { body.environment(environment) }

        /**
         * Sets [Builder.environment] to an arbitrary JSON value.
         *
         * You should usually call [Builder.environment] with a well-typed [Environment] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun environment(environment: JsonField<Environment>) = apply {
            body.environment(environment)
        }

        /** The IDs of up to 10 vaults made available to an OpenAI-hosted environment. */
        fun vaultIds(vaultIds: List<String>?) = apply { body.vaultIds(vaultIds) }

        /** Alias for calling [Builder.vaultIds] with `vaultIds.orElse(null)`. */
        fun vaultIds(vaultIds: Optional<List<String>>) = vaultIds(vaultIds.getOrNull())

        /**
         * Sets [Builder.vaultIds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.vaultIds] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun vaultIds(vaultIds: JsonField<List<String>>) = apply { body.vaultIds(vaultIds) }

        /**
         * Adds a single [String] to [vaultIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addVaultId(vaultId: String) = apply { body.addVaultId(vaultId) }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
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
         * Returns an immutable instance of [EnvironmentCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .environment()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): EnvironmentCreateParams =
            EnvironmentCreateParams(
                idempotencyKey,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers =
        Headers.builder()
            .apply {
                idempotencyKey?.let { put("Idempotency-Key", it) }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams = additionalQueryParams

    /** Parameters for creating an execution environment before its sessions. */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val environment: JsonField<Environment>,
        private val vaultIds: JsonField<List<String>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("environment")
            @ExcludeMissing
            environment: JsonField<Environment> = JsonMissing.of(),
            @JsonProperty("vault_ids")
            @ExcludeMissing
            vaultIds: JsonField<List<String>> = JsonMissing.of(),
        ) : this(environment, vaultIds, mutableMapOf())

        /**
         * The required hosting type and its configuration. The schema requires this property.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun environment(): java.util.Optional<Environment> = environment.getOptional("environment")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun environmentOrThrow(): Environment = environment.getRequired("environment")

        /**
         * The IDs of up to 10 vaults made available to an OpenAI-hosted environment. Returns empty
         * if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun vaultIds(): java.util.Optional<List<String>> = vaultIds.getOptional("vault_ids")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun vaultIdsOrThrow(): List<String> = vaultIds.getRequired("vault_ids")

        /**
         * Returns the raw JSON value of [environment].
         *
         * Unlike [environment], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("environment")
        @ExcludeMissing
        fun _environment(): JsonField<Environment> = environment

        /**
         * Returns the raw JSON value of [vaultIds].
         *
         * Unlike [vaultIds], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("vault_ids")
        @ExcludeMissing
        fun _vaultIds(): JsonField<List<String>> = vaultIds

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
                "environment" to this.environment,
                "vault_ids" to this.vaultIds,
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
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .environment()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var environment: JsonField<Environment>? = null
            private var vaultIds: JsonField<MutableList<String>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                environment = body.environment
                vaultIds = body.vaultIds.map { it.toMutableList() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** The required hosting type and its configuration. */
            fun environment(environment: Environment) = environment(JsonField.of(environment))

            /**
             * Sets [Builder.environment] to an arbitrary JSON value.
             *
             * You should usually call [Builder.environment] with a well-typed [Environment] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun environment(environment: JsonField<Environment>) = apply {
                this.environment = environment
            }

            /** The IDs of up to 10 vaults made available to an OpenAI-hosted environment. */
            fun vaultIds(vaultIds: List<String>?) = vaultIds(JsonField.ofNullable(vaultIds))

            /** Alias for calling [Builder.vaultIds] with `vaultIds.orElse(null)`. */
            fun vaultIds(vaultIds: Optional<List<String>>) = vaultIds(vaultIds.getOrNull())

            /**
             * Sets [Builder.vaultIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.vaultIds] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun vaultIds(vaultIds: JsonField<List<String>>) = apply {
                this.vaultIds = vaultIds.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [vaultIds].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addVaultId(vaultId: String) = apply {
                vaultIds =
                    (vaultIds?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf()))
                        .also { checkKnown("vaultIds", it).add(vaultId) }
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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .environment()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("environment", environment),
                    (vaultIds ?: JsonMissing.of()).map { it.toImmutable() },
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
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            environmentOrThrow().validate()
            vaultIds()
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
            (environment.asKnown().getOrNull()?.validity() ?: 0) +
                (vaultIds.asKnown().getOrNull()?.size ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                environment == other.environment &&
                vaultIds == other.vaultIds &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(environment, vaultIds, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Body{<redacted>}"
    }

    /** The required hosting type and its configuration. */
    class Environment
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val type: JsonValue,
        private val capabilityDirectories: JsonField<List<String>>,
        private val desktop: JsonField<Desktop>,
        private val env: JsonField<Env>,
        private val environmentTemplateId: JsonField<String>,
        private val files: JsonField<List<HostedEnvironmentFileParam>>,
        private val network: JsonField<Network>,
        private val packages: JsonField<Packages>,
        private val plugins: JsonField<List<HostedPluginParam>>,
        private val setupCommands: JsonField<List<SetupCommandParam>>,
        private val skills: JsonField<List<HostedSkillParam>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            @JsonProperty("capability_directories")
            @ExcludeMissing
            capabilityDirectories: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("desktop") @ExcludeMissing desktop: JsonField<Desktop> = JsonMissing.of(),
            @JsonProperty("env") @ExcludeMissing env: JsonField<Env> = JsonMissing.of(),
            @JsonProperty("environment_template_id")
            @ExcludeMissing
            environmentTemplateId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("files")
            @ExcludeMissing
            files: JsonField<List<HostedEnvironmentFileParam>> = JsonMissing.of(),
            @JsonProperty("network") @ExcludeMissing network: JsonField<Network> = JsonMissing.of(),
            @JsonProperty("packages")
            @ExcludeMissing
            packages: JsonField<Packages> = JsonMissing.of(),
            @JsonProperty("plugins")
            @ExcludeMissing
            plugins: JsonField<List<HostedPluginParam>> = JsonMissing.of(),
            @JsonProperty("setup_commands")
            @ExcludeMissing
            setupCommands: JsonField<List<SetupCommandParam>> = JsonMissing.of(),
            @JsonProperty("skills")
            @ExcludeMissing
            skills: JsonField<List<HostedSkillParam>> = JsonMissing.of(),
        ) : this(
            type,
            capabilityDirectories.map { it.toImmutable() },
            desktop,
            env,
            environmentTemplateId,
            files.map { it.toImmutable() },
            network,
            packages,
            plugins.map { it.toImmutable() },
            setupCommands.map { it.toImmutable() },
            skills.map { it.toImmutable() },
            mutableMapOf(),
        )

        /**
         * The type of the object. Always `openai_hosted`. The schema requires this property.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("openai_hosted")) ->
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
         * Directories that contain capabilities exposed to the agent. Defaults to an empty list.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun capabilityDirectories(): java.util.Optional<List<String>> =
            capabilityDirectories.getOptional("capability_directories")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun capabilityDirectoriesOrThrow(): List<String> =
            capabilityDirectories.getRequired("capability_directories")

        /**
         * Desktop provisioning. Omission or null inherits the template setting, or defaults to
         * disabled. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun desktop(): java.util.Optional<Desktop> = desktop.getOptional("desktop")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun desktopOrThrow(): Desktop = desktop.getRequired("desktop")

        /**
         * Environment variables made available to the agent. Returns empty if the JSON property is
         * missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun env(): java.util.Optional<Env> = env.getOptional("env")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun envOrThrow(): Env = env.getRequired("env")

        /**
         * A reusable hosted template applied before inline configuration. Omitted fields inherit
         * the template; network overrides cannot broaden its policy. Returns empty if the JSON
         * property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun environmentTemplateId(): java.util.Optional<String> =
            environmentTemplateId.getOptional("environment_template_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun environmentTemplateIdOrThrow(): String =
            environmentTemplateId.getRequired("environment_template_id")

        /**
         * Files available before the agent starts. Defaults to an empty list. Returns empty if the
         * JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun files(): java.util.Optional<List<HostedEnvironmentFileParam>> =
            files.getOptional("files")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun filesOrThrow(): List<HostedEnvironmentFileParam> = files.getRequired("files")

        /**
         * Network access policy for the environment. If omitted, the API version determines whether
         * network access is enabled or disabled. Returns empty if the JSON property is missing or
         * null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun network(): java.util.Optional<Network> = network.getOptional("network")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun networkOrThrow(): Network = network.getRequired("network")

        /**
         * Packages to install in the environment. Defaults to empty package lists. Returns empty if
         * the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun packages(): java.util.Optional<Packages> = packages.getOptional("packages")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun packagesOrThrow(): Packages = packages.getRequired("packages")

        /**
         * Plugins provided as inline ZIP archives. Defaults to an empty list. Returns empty if the
         * JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun plugins(): java.util.Optional<List<HostedPluginParam>> = plugins.getOptional("plugins")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun pluginsOrThrow(): List<HostedPluginParam> = plugins.getRequired("plugins")

        /**
         * Ordered, confidential setup commands. Command bodies are never returned. Returns empty if
         * the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun setupCommands(): java.util.Optional<List<SetupCommandParam>> =
            setupCommands.getOptional("setup_commands")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun setupCommandsOrThrow(): List<SetupCommandParam> =
            setupCommands.getRequired("setup_commands")

        /**
         * Skills referenced by ID or provided as inline ZIP archives. Defaults to an empty list.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun skills(): java.util.Optional<List<HostedSkillParam>> = skills.getOptional("skills")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun skillsOrThrow(): List<HostedSkillParam> = skills.getRequired("skills")

        /**
         * Returns the raw JSON value of [capabilityDirectories].
         *
         * Unlike [capabilityDirectories], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("capability_directories")
        @ExcludeMissing
        fun _capabilityDirectories(): JsonField<List<String>> = capabilityDirectories

        /**
         * Returns the raw JSON value of [desktop].
         *
         * Unlike [desktop], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("desktop") @ExcludeMissing fun _desktop(): JsonField<Desktop> = desktop

        /**
         * Returns the raw JSON value of [env].
         *
         * Unlike [env], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("env") @ExcludeMissing fun _env(): JsonField<Env> = env

        /**
         * Returns the raw JSON value of [environmentTemplateId].
         *
         * Unlike [environmentTemplateId], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("environment_template_id")
        @ExcludeMissing
        fun _environmentTemplateId(): JsonField<String> = environmentTemplateId

        /**
         * Returns the raw JSON value of [files].
         *
         * Unlike [files], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("files")
        @ExcludeMissing
        fun _files(): JsonField<List<HostedEnvironmentFileParam>> = files

        /**
         * Returns the raw JSON value of [network].
         *
         * Unlike [network], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("network") @ExcludeMissing fun _network(): JsonField<Network> = network

        /**
         * Returns the raw JSON value of [packages].
         *
         * Unlike [packages], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("packages") @ExcludeMissing fun _packages(): JsonField<Packages> = packages

        /**
         * Returns the raw JSON value of [plugins].
         *
         * Unlike [plugins], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("plugins")
        @ExcludeMissing
        fun _plugins(): JsonField<List<HostedPluginParam>> = plugins

        /**
         * Returns the raw JSON value of [setupCommands].
         *
         * Unlike [setupCommands], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("setup_commands")
        @ExcludeMissing
        fun _setupCommands(): JsonField<List<SetupCommandParam>> = setupCommands

        /**
         * Returns the raw JSON value of [skills].
         *
         * Unlike [skills], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("skills")
        @ExcludeMissing
        fun _skills(): JsonField<List<HostedSkillParam>> = skills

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
                "capability_directories" to this.capabilityDirectories,
                "desktop" to this.desktop,
                "env" to this.env,
                "environment_template_id" to this.environmentTemplateId,
                "files" to this.files,
                "network" to this.network,
                "packages" to this.packages,
                "plugins" to this.plugins,
                "setup_commands" to this.setupCommands,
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

            /** Returns a mutable builder for constructing an instance of [Environment]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Environment]. */
        class Builder internal constructor() {

            private var type: JsonValue = JsonValue.from("openai_hosted")
            private var capabilityDirectories: JsonField<MutableList<String>>? = null
            private var desktop: JsonField<Desktop> = JsonMissing.of()
            private var env: JsonField<Env> = JsonMissing.of()
            private var environmentTemplateId: JsonField<String> = JsonMissing.of()
            private var files: JsonField<MutableList<HostedEnvironmentFileParam>>? = null
            private var network: JsonField<Network> = JsonMissing.of()
            private var packages: JsonField<Packages> = JsonMissing.of()
            private var plugins: JsonField<MutableList<HostedPluginParam>>? = null
            private var setupCommands: JsonField<MutableList<SetupCommandParam>>? = null
            private var skills: JsonField<MutableList<HostedSkillParam>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(environment: Environment) = apply {
                type = environment.type
                capabilityDirectories = environment.capabilityDirectories.map { it.toMutableList() }
                desktop = environment.desktop
                env = environment.env
                environmentTemplateId = environment.environmentTemplateId
                files = environment.files.map { it.toMutableList() }
                network = environment.network
                packages = environment.packages
                plugins = environment.plugins.map { it.toMutableList() }
                setupCommands = environment.setupCommands.map { it.toMutableList() }
                skills = environment.skills.map { it.toMutableList() }
                additionalProperties = environment.additionalProperties.toMutableMap()
            }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("openai_hosted")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

            /**
             * Directories that contain capabilities exposed to the agent. Defaults to an empty
             * list.
             */
            fun capabilityDirectories(capabilityDirectories: List<String>?) =
                capabilityDirectories(JsonField.ofNullable(capabilityDirectories))

            /**
             * Alias for calling [Builder.capabilityDirectories] with
             * `capabilityDirectories.orElse(null)`.
             */
            fun capabilityDirectories(capabilityDirectories: Optional<List<String>>) =
                capabilityDirectories(capabilityDirectories.getOrNull())

            /**
             * Sets [Builder.capabilityDirectories] to an arbitrary JSON value.
             *
             * You should usually call [Builder.capabilityDirectories] with a well-typed
             * `List<String>` value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun capabilityDirectories(capabilityDirectories: JsonField<List<String>>) = apply {
                this.capabilityDirectories = capabilityDirectories.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [capabilityDirectories].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addCapabilityDirectory(capabilityDirectory: String) = apply {
                capabilityDirectories =
                    (capabilityDirectories?.takeUnless { it.isMissing() }
                            ?: JsonField.of(mutableListOf()))
                        .also { checkKnown("capabilityDirectories", it).add(capabilityDirectory) }
            }

            /**
             * Desktop provisioning. Omission or null inherits the template setting, or defaults to
             * disabled.
             */
            fun desktop(desktop: Desktop?) = desktop(JsonField.ofNullable(desktop))

            /** Alias for calling [Builder.desktop] with `desktop.orElse(null)`. */
            fun desktop(desktop: Optional<Desktop>) = desktop(desktop.getOrNull())

            /**
             * Sets [Builder.desktop] to an arbitrary JSON value.
             *
             * You should usually call [Builder.desktop] with a well-typed [Desktop] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun desktop(desktop: JsonField<Desktop>) = apply { this.desktop = desktop }

            /** Environment variables made available to the agent. */
            fun env(env: Env?) = env(JsonField.ofNullable(env))

            /** Alias for calling [Builder.env] with `env.orElse(null)`. */
            fun env(env: Optional<Env>) = env(env.getOrNull())

            /**
             * Sets [Builder.env] to an arbitrary JSON value.
             *
             * You should usually call [Builder.env] with a well-typed [Env] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun env(env: JsonField<Env>) = apply { this.env = env }

            /**
             * A reusable hosted template applied before inline configuration. Omitted fields
             * inherit the template; network overrides cannot broaden its policy.
             */
            fun environmentTemplateId(environmentTemplateId: String) =
                environmentTemplateId(JsonField.of(environmentTemplateId))

            /**
             * Sets [Builder.environmentTemplateId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.environmentTemplateId] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun environmentTemplateId(environmentTemplateId: JsonField<String>) = apply {
                this.environmentTemplateId = environmentTemplateId
            }

            /** Files available before the agent starts. Defaults to an empty list. */
            fun files(files: List<HostedEnvironmentFileParam>?) = files(JsonField.ofNullable(files))

            /** Alias for calling [Builder.files] with `files.orElse(null)`. */
            fun files(files: Optional<List<HostedEnvironmentFileParam>>) = files(files.getOrNull())

            /**
             * Sets [Builder.files] to an arbitrary JSON value.
             *
             * You should usually call [Builder.files] with a well-typed
             * `List<HostedEnvironmentFileParam>` value instead. This method is primarily for
             * setting the field to an undocumented or not yet supported value.
             */
            fun files(files: JsonField<List<HostedEnvironmentFileParam>>) = apply {
                this.files = files.map { it.toMutableList() }
            }

            /**
             * Adds a single [HostedEnvironmentFileParam] to [files].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addFile(file: HostedEnvironmentFileParam) = apply {
                files =
                    (files?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf())).also {
                        checkKnown("files", it).add(file)
                    }
            }

            /** Alias for calling [addFile] with `HostedEnvironmentFileParam.ofFileId(fileId)`. */
            fun addFile(fileId: HostedEnvironmentFileParam.FileId) =
                addFile(HostedEnvironmentFileParam.ofFileId(fileId))

            /** Alias for calling [addFile] with `HostedEnvironmentFileParam.ofInline(inline)`. */
            fun addFile(inline: HostedEnvironmentFileParam.Inline) =
                addFile(HostedEnvironmentFileParam.ofInline(inline))

            /**
             * Network access policy for the environment. If omitted, the API version determines
             * whether network access is enabled or disabled.
             */
            fun network(network: Network?) = network(JsonField.ofNullable(network))

            /** Alias for calling [Builder.network] with `network.orElse(null)`. */
            fun network(network: Optional<Network>) = network(network.getOrNull())

            /**
             * Sets [Builder.network] to an arbitrary JSON value.
             *
             * You should usually call [Builder.network] with a well-typed [Network] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun network(network: JsonField<Network>) = apply { this.network = network }

            /** Packages to install in the environment. Defaults to empty package lists. */
            fun packages(packages: Packages?) = packages(JsonField.ofNullable(packages))

            /** Alias for calling [Builder.packages] with `packages.orElse(null)`. */
            fun packages(packages: Optional<Packages>) = packages(packages.getOrNull())

            /**
             * Sets [Builder.packages] to an arbitrary JSON value.
             *
             * You should usually call [Builder.packages] with a well-typed [Packages] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun packages(packages: JsonField<Packages>) = apply { this.packages = packages }

            /** Plugins provided as inline ZIP archives. Defaults to an empty list. */
            fun plugins(plugins: List<HostedPluginParam>?) = plugins(JsonField.ofNullable(plugins))

            /** Alias for calling [Builder.plugins] with `plugins.orElse(null)`. */
            fun plugins(plugins: Optional<List<HostedPluginParam>>) = plugins(plugins.getOrNull())

            /**
             * Sets [Builder.plugins] to an arbitrary JSON value.
             *
             * You should usually call [Builder.plugins] with a well-typed `List<HostedPluginParam>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun plugins(plugins: JsonField<List<HostedPluginParam>>) = apply {
                this.plugins = plugins.map { it.toMutableList() }
            }

            /**
             * Adds a single [HostedPluginParam] to [plugins].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addPlugin(plugin: HostedPluginParam) = apply {
                plugins =
                    (plugins?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf())).also {
                        checkKnown("plugins", it).add(plugin)
                    }
            }

            /** Ordered, confidential setup commands. Command bodies are never returned. */
            fun setupCommands(setupCommands: List<SetupCommandParam>?) =
                setupCommands(JsonField.ofNullable(setupCommands))

            /** Alias for calling [Builder.setupCommands] with `setupCommands.orElse(null)`. */
            fun setupCommands(setupCommands: Optional<List<SetupCommandParam>>) =
                setupCommands(setupCommands.getOrNull())

            /**
             * Sets [Builder.setupCommands] to an arbitrary JSON value.
             *
             * You should usually call [Builder.setupCommands] with a well-typed
             * `List<SetupCommandParam>` value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun setupCommands(setupCommands: JsonField<List<SetupCommandParam>>) = apply {
                this.setupCommands = setupCommands.map { it.toMutableList() }
            }

            /**
             * Adds a single [SetupCommandParam] to [setupCommands].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addSetupCommand(setupCommand: SetupCommandParam) = apply {
                setupCommands =
                    (setupCommands?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf()))
                        .also { checkKnown("setupCommands", it).add(setupCommand) }
            }

            /**
             * Skills referenced by ID or provided as inline ZIP archives. Defaults to an empty
             * list.
             */
            fun skills(skills: List<HostedSkillParam>?) = skills(JsonField.ofNullable(skills))

            /** Alias for calling [Builder.skills] with `skills.orElse(null)`. */
            fun skills(skills: Optional<List<HostedSkillParam>>) = skills(skills.getOrNull())

            /**
             * Sets [Builder.skills] to an arbitrary JSON value.
             *
             * You should usually call [Builder.skills] with a well-typed `List<HostedSkillParam>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun skills(skills: JsonField<List<HostedSkillParam>>) = apply {
                this.skills = skills.map { it.toMutableList() }
            }

            /**
             * Adds a single [HostedSkillParam] to [skills].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addSkill(skill: HostedSkillParam) = apply {
                skills =
                    (skills?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf())).also {
                        checkKnown("skills", it).add(skill)
                    }
            }

            /**
             * Alias for calling [addSkill] with
             * `HostedSkillParam.ofSkillReference(skillReference)`.
             */
            fun addSkill(skillReference: HostedSkillParam.SkillReference) =
                addSkill(HostedSkillParam.ofSkillReference(skillReference))

            /**
             * Alias for calling [addSkill] with the following:
             * ```java
             * HostedSkillParam.SkillReference.builder()
             *     .skillId(skillId)
             *     .build()
             * ```
             */
            fun addSkillReferenceSkill(skillId: String) =
                addSkill(HostedSkillParam.SkillReference.builder().skillId(skillId).build())

            /** Alias for calling [addSkill] with `HostedSkillParam.ofInline(inline)`. */
            fun addSkill(inline: HostedSkillParam.Inline) =
                addSkill(HostedSkillParam.ofInline(inline))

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
             * Returns an immutable instance of [Environment].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Environment =
                Environment(
                    type,
                    (capabilityDirectories ?: JsonMissing.of()).map { it.toImmutable() },
                    desktop,
                    env,
                    environmentTemplateId,
                    (files ?: JsonMissing.of()).map { it.toImmutable() },
                    network,
                    packages,
                    (plugins ?: JsonMissing.of()).map { it.toImmutable() },
                    (setupCommands ?: JsonMissing.of()).map { it.toImmutable() },
                    (skills ?: JsonMissing.of()).map { it.toImmutable() },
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
        fun validate(): Environment = apply {
            if (validated) {
                return@apply
            }

            typeOrThrow()
            capabilityDirectories()
            desktop().ifPresent { it.validate() }
            env().ifPresent { it.validate() }
            environmentTemplateId()
            files().ifPresent { it.forEach { it.validate() } }
            network().ifPresent { it.validate() }
            packages().ifPresent { it.validate() }
            plugins().ifPresent { it.forEach { it.validate() } }
            setupCommands().ifPresent { it.forEach { it.validate() } }
            skills().ifPresent { it.forEach { it.validate() } }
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
            type.let { if (it == JsonValue.from("openai_hosted")) 1 else 0 } +
                (capabilityDirectories.asKnown().getOrNull()?.size ?: 0) +
                (desktop.asKnown().getOrNull()?.validity() ?: 0) +
                (env.asKnown().getOrNull()?.validity() ?: 0) +
                (if (environmentTemplateId.asKnown().isPresent) 1 else 0) +
                (files.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (network.asKnown().getOrNull()?.validity() ?: 0) +
                (packages.asKnown().getOrNull()?.validity() ?: 0) +
                (plugins.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (setupCommands.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (skills.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        /**
         * Desktop provisioning. Omission or null inherits the template setting, or defaults to
         * disabled.
         */
        class Desktop
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val enabled: JsonField<Boolean>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("enabled")
                @ExcludeMissing
                enabled: JsonField<Boolean> = JsonMissing.of()
            ) : this(enabled, mutableMapOf())

            /**
             * Whether to provision the desktop and its browser proxy. The schema requires this
             * property. Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun enabled(): java.util.Optional<Boolean> = enabled.getOptional("enabled")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun enabledOrThrow(): Boolean = enabled.getRequired("enabled")

            /**
             * Returns the raw JSON value of [enabled].
             *
             * Unlike [enabled], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("enabled") @ExcludeMissing fun _enabled(): JsonField<Boolean> = enabled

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
                collectAllProperties(additionalProperties, "enabled" to this.enabled)

            @JvmSynthetic
            internal fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            @JsonAnyGetter
            @ExcludeMissing
            private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

            fun toBuilder() = Builder().from(this)

            companion object {

                /**
                 * Returns a mutable builder for constructing an instance of [Desktop].
                 *
                 * The following fields are required:
                 * ```java
                 * .enabled()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Desktop]. */
            class Builder internal constructor() {

                private var enabled: JsonField<Boolean>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(desktop: Desktop) = apply {
                    enabled = desktop.enabled
                    additionalProperties = desktop.additionalProperties.toMutableMap()
                }

                /** Whether to provision the desktop and its browser proxy. */
                fun enabled(enabled: Boolean) = enabled(JsonField.of(enabled))

                /**
                 * Sets [Builder.enabled] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.enabled] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun enabled(enabled: JsonField<Boolean>) = apply { this.enabled = enabled }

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
                 * Returns an immutable instance of [Desktop].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .enabled()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Desktop =
                    Desktop(checkRequired("enabled", enabled), additionalProperties.toMutableMap())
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
            fun validate(): Desktop = apply {
                if (validated) {
                    return@apply
                }

                enabledOrThrow()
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
            @JvmSynthetic internal fun validity(): Int = (if (enabled.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Desktop &&
                    enabled == other.enabled &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(enabled, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Desktop{enabled=$enabled, additionalProperties=$additionalProperties}"
        }

        /** Environment variables made available to the agent. */
        class Env
        @JsonCreator
        private constructor(
            @com.fasterxml.jackson.annotation.JsonValue
            private val additionalProperties: Map<String, JsonValue>
        ) {

            /**
             * Returns an immutable snapshot of all present JSON properties, including declared and
             * additional properties.
             *
             * Keys use their JSON names. Declared properties take precedence over additional
             * properties with the same name. Missing properties are omitted, while explicit nulls
             * and unrecognized values are preserved.
             */
            fun _allProperties(): Map<String, JsonValue> =
                collectAllProperties(additionalProperties)

            @JvmSynthetic
            internal fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

            @JsonAnyGetter
            @ExcludeMissing
            private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

            fun toBuilder() = Builder().from(this)

            companion object {

                /** Returns a mutable builder for constructing an instance of [Env]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Env]. */
            class Builder internal constructor() {

                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(env: Env) = apply {
                    additionalProperties = env.additionalProperties.toMutableMap()
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                /** Adds a string-valued property. */
                fun putProperty(key: String, value: String) = apply {
                    putAdditionalProperty(key, JsonValue.from(value))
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
                 * Returns an immutable instance of [Env].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Env = Env(additionalProperties.toImmutable())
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
            fun validate(): Env = apply {
                if (validated) {
                    return@apply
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
                additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Env && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "Env{<redacted>}"
        }

        /**
         * Network access policy for the environment. If omitted, the API version determines whether
         * network access is enabled or disabled.
         */
        class Network
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val access: JsonField<Access>,
            private val allowedDomains: JsonField<List<String>>,
            private val blockedDomains: JsonField<List<String>>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("access")
                @ExcludeMissing
                access: JsonField<Access> = JsonMissing.of(),
                @JsonProperty("allowed_domains")
                @ExcludeMissing
                allowedDomains: JsonField<List<String>> = JsonMissing.of(),
                @JsonProperty("blocked_domains")
                @ExcludeMissing
                blockedDomains: JsonField<List<String>> = JsonMissing.of(),
            ) : this(
                access,
                allowedDomains.map { it.toImmutable() },
                blockedDomains.map { it.toImmutable() },
                mutableMapOf(),
            )

            /**
             * The environment's network access mode. The schema requires this property. Returns
             * empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun access(): java.util.Optional<Access> = access.getOptional("access")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun accessOrThrow(): Access = access.getRequired("access")

            /**
             * Domains the environment may access when network access is restricted. Returns empty
             * if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun allowedDomains(): java.util.Optional<List<String>> =
                allowedDomains.getOptional("allowed_domains")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun allowedDomainsOrThrow(): List<String> =
                allowedDomains.getRequired("allowed_domains")

            /**
             * Domains blocked for both executor and browser when access is restricted. A nonempty
             * list requires `access: restricted` and cannot be combined with nonempty
             * `allowed_domains`. Wildcard domains are not supported. Returns empty if the JSON
             * property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun blockedDomains(): java.util.Optional<List<String>> =
                blockedDomains.getOptional("blocked_domains")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun blockedDomainsOrThrow(): List<String> =
                blockedDomains.getRequired("blocked_domains")

            /**
             * Returns the raw JSON value of [access].
             *
             * Unlike [access], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("access") @ExcludeMissing fun _access(): JsonField<Access> = access

            /**
             * Returns the raw JSON value of [allowedDomains].
             *
             * Unlike [allowedDomains], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("allowed_domains")
            @ExcludeMissing
            fun _allowedDomains(): JsonField<List<String>> = allowedDomains

            /**
             * Returns the raw JSON value of [blockedDomains].
             *
             * Unlike [blockedDomains], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("blocked_domains")
            @ExcludeMissing
            fun _blockedDomains(): JsonField<List<String>> = blockedDomains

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
                    "access" to this.access,
                    "allowed_domains" to this.allowedDomains,
                    "blocked_domains" to this.blockedDomains,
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
                 * Returns a mutable builder for constructing an instance of [Network].
                 *
                 * The following fields are required:
                 * ```java
                 * .access()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Network]. */
            class Builder internal constructor() {

                private var access: JsonField<Access>? = null
                private var allowedDomains: JsonField<MutableList<String>>? = null
                private var blockedDomains: JsonField<MutableList<String>>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(network: Network) = apply {
                    access = network.access
                    allowedDomains = network.allowedDomains.map { it.toMutableList() }
                    blockedDomains = network.blockedDomains.map { it.toMutableList() }
                    additionalProperties = network.additionalProperties.toMutableMap()
                }

                /** The environment's network access mode. */
                fun access(access: Access) = access(JsonField.of(access))

                /**
                 * Sets [Builder.access] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.access] with a well-typed [Access] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun access(access: JsonField<Access>) = apply { this.access = access }

                /** Domains the environment may access when network access is restricted. */
                fun allowedDomains(allowedDomains: List<String>?) =
                    allowedDomains(JsonField.ofNullable(allowedDomains))

                /**
                 * Alias for calling [Builder.allowedDomains] with `allowedDomains.orElse(null)`.
                 */
                fun allowedDomains(allowedDomains: Optional<List<String>>) =
                    allowedDomains(allowedDomains.getOrNull())

                /**
                 * Sets [Builder.allowedDomains] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.allowedDomains] with a well-typed `List<String>`
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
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
                        (allowedDomains?.takeUnless { it.isMissing() }
                                ?: JsonField.of(mutableListOf()))
                            .also { checkKnown("allowedDomains", it).add(allowedDomain) }
                }

                /**
                 * Domains blocked for both executor and browser when access is restricted. A
                 * nonempty list requires `access: restricted` and cannot be combined with nonempty
                 * `allowed_domains`. Wildcard domains are not supported.
                 */
                fun blockedDomains(blockedDomains: List<String>?) =
                    blockedDomains(JsonField.ofNullable(blockedDomains))

                /**
                 * Alias for calling [Builder.blockedDomains] with `blockedDomains.orElse(null)`.
                 */
                fun blockedDomains(blockedDomains: Optional<List<String>>) =
                    blockedDomains(blockedDomains.getOrNull())

                /**
                 * Sets [Builder.blockedDomains] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.blockedDomains] with a well-typed `List<String>`
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun blockedDomains(blockedDomains: JsonField<List<String>>) = apply {
                    this.blockedDomains = blockedDomains.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [blockedDomains].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addBlockedDomain(blockedDomain: String) = apply {
                    blockedDomains =
                        (blockedDomains?.takeUnless { it.isMissing() }
                                ?: JsonField.of(mutableListOf()))
                            .also { checkKnown("blockedDomains", it).add(blockedDomain) }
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
                 * Returns an immutable instance of [Network].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .access()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Network =
                    Network(
                        checkRequired("access", access),
                        (allowedDomains ?: JsonMissing.of()).map { it.toImmutable() },
                        (blockedDomains ?: JsonMissing.of()).map { it.toImmutable() },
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
            fun validate(): Network = apply {
                if (validated) {
                    return@apply
                }

                accessOrThrow().validate()
                allowedDomains()
                blockedDomains()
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
                (access.asKnown().getOrNull()?.validity() ?: 0) +
                    (allowedDomains.asKnown().getOrNull()?.size ?: 0) +
                    (blockedDomains.asKnown().getOrNull()?.size ?: 0)

            /** The environment's network access mode. */
            class Access @JsonCreator private constructor(private val value: JsonField<String>) :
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

                    /** Allows unrestricted network access. */
                    @JvmField val ENABLED = of("enabled")

                    /** Disables network access. */
                    @JvmField val DISABLED = of("disabled")

                    /** Applies the configured domain restrictions. */
                    @JvmField val RESTRICTED = of("restricted")

                    @JvmStatic fun of(value: String) = Access(JsonField.of(value))
                }

                /** An enum containing [Access]'s known values. */
                enum class Known {
                    /** Allows unrestricted network access. */
                    ENABLED,
                    /** Disables network access. */
                    DISABLED,
                    /** Applies the configured domain restrictions. */
                    RESTRICTED,
                }

                /**
                 * An enum containing [Access]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Access] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    /** Allows unrestricted network access. */
                    ENABLED,
                    /** Disables network access. */
                    DISABLED,
                    /** Applies the configured domain restrictions. */
                    RESTRICTED,
                    /**
                     * An enum member indicating that [Access] was instantiated with an unknown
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
                        ENABLED -> Value.ENABLED
                        DISABLED -> Value.DISABLED
                        RESTRICTED -> Value.RESTRICTED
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
                        ENABLED -> Known.ENABLED
                        DISABLED -> Known.DISABLED
                        RESTRICTED -> Known.RESTRICTED
                        else -> throw OpenAIInvalidDataException("Unknown Access: $value")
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
                fun validate(): Access = apply {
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

                    return other is Access && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Network &&
                    access == other.access &&
                    allowedDomains == other.allowedDomains &&
                    blockedDomains == other.blockedDomains &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(access, allowedDomains, blockedDomains, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Network{access=$access, allowedDomains=$allowedDomains, blockedDomains=$blockedDomains, additionalProperties=$additionalProperties}"
        }

        /** Packages to install in the environment. Defaults to empty package lists. */
        class Packages
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val npm: JsonField<List<String>>,
            private val python: JsonField<List<String>>,
            private val system: JsonField<List<String>>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("npm")
                @ExcludeMissing
                npm: JsonField<List<String>> = JsonMissing.of(),
                @JsonProperty("python")
                @ExcludeMissing
                python: JsonField<List<String>> = JsonMissing.of(),
                @JsonProperty("system")
                @ExcludeMissing
                system: JsonField<List<String>> = JsonMissing.of(),
            ) : this(
                npm.map { it.toImmutable() },
                python.map { it.toImmutable() },
                system.map { it.toImmutable() },
                mutableMapOf(),
            )

            /**
             * npm packages to install globally. Defaults to an empty list. Returns empty if the
             * JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun npm(): java.util.Optional<List<String>> = npm.getOptional("npm")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun npmOrThrow(): List<String> = npm.getRequired("npm")

            /**
             * Python packages to install. Defaults to an empty list. Returns empty if the JSON
             * property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun python(): java.util.Optional<List<String>> = python.getOptional("python")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun pythonOrThrow(): List<String> = python.getRequired("python")

            /**
             * System packages to install. Defaults to an empty list. Returns empty if the JSON
             * property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun system(): java.util.Optional<List<String>> = system.getOptional("system")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun systemOrThrow(): List<String> = system.getRequired("system")

            /**
             * Returns the raw JSON value of [npm].
             *
             * Unlike [npm], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("npm") @ExcludeMissing fun _npm(): JsonField<List<String>> = npm

            /**
             * Returns the raw JSON value of [python].
             *
             * Unlike [python], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("python") @ExcludeMissing fun _python(): JsonField<List<String>> = python

            /**
             * Returns the raw JSON value of [system].
             *
             * Unlike [system], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("system") @ExcludeMissing fun _system(): JsonField<List<String>> = system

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
                    "npm" to this.npm,
                    "python" to this.python,
                    "system" to this.system,
                )

            @JvmSynthetic
            internal fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            @JsonAnyGetter
            @ExcludeMissing
            private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

            fun toBuilder() = Builder().from(this)

            companion object {

                /** Returns a mutable builder for constructing an instance of [Packages]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Packages]. */
            class Builder internal constructor() {

                private var npm: JsonField<MutableList<String>>? = null
                private var python: JsonField<MutableList<String>>? = null
                private var system: JsonField<MutableList<String>>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(packages: Packages) = apply {
                    npm = packages.npm.map { it.toMutableList() }
                    python = packages.python.map { it.toMutableList() }
                    system = packages.system.map { it.toMutableList() }
                    additionalProperties = packages.additionalProperties.toMutableMap()
                }

                /** npm packages to install globally. Defaults to an empty list. */
                fun npm(npm: List<String>?) = npm(JsonField.ofNullable(npm))

                /** Alias for calling [Builder.npm] with `npm.orElse(null)`. */
                fun npm(npm: Optional<List<String>>) = npm(npm.getOrNull())

                /**
                 * Sets [Builder.npm] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.npm] with a well-typed `List<String>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun npm(npm: JsonField<List<String>>) = apply {
                    this.npm = npm.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [Builder.npm].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addNpm(npm: String) = apply {
                    this.npm =
                        (this.npm?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf()))
                            .also { checkKnown("npm", it).add(npm) }
                }

                /** Python packages to install. Defaults to an empty list. */
                fun python(python: List<String>?) = python(JsonField.ofNullable(python))

                /** Alias for calling [Builder.python] with `python.orElse(null)`. */
                fun python(python: Optional<List<String>>) = python(python.getOrNull())

                /**
                 * Sets [Builder.python] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.python] with a well-typed `List<String>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun python(python: JsonField<List<String>>) = apply {
                    this.python = python.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [Builder.python].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addPython(python: String) = apply {
                    this.python =
                        (this.python?.takeUnless { it.isMissing() }
                                ?: JsonField.of(mutableListOf()))
                            .also { checkKnown("python", it).add(python) }
                }

                /** System packages to install. Defaults to an empty list. */
                fun system(system: List<String>?) = system(JsonField.ofNullable(system))

                /** Alias for calling [Builder.system] with `system.orElse(null)`. */
                fun system(system: Optional<List<String>>) = system(system.getOrNull())

                /**
                 * Sets [Builder.system] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.system] with a well-typed `List<String>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun system(system: JsonField<List<String>>) = apply {
                    this.system = system.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [Builder.system].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addSystem(system: String) = apply {
                    this.system =
                        (this.system?.takeUnless { it.isMissing() }
                                ?: JsonField.of(mutableListOf()))
                            .also { checkKnown("system", it).add(system) }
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
                 * Returns an immutable instance of [Packages].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Packages =
                    Packages(
                        (npm ?: JsonMissing.of()).map { it.toImmutable() },
                        (python ?: JsonMissing.of()).map { it.toImmutable() },
                        (system ?: JsonMissing.of()).map { it.toImmutable() },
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
            fun validate(): Packages = apply {
                if (validated) {
                    return@apply
                }

                npm()
                python()
                system()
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
                (npm.asKnown().getOrNull()?.size ?: 0) +
                    (python.asKnown().getOrNull()?.size ?: 0) +
                    (system.asKnown().getOrNull()?.size ?: 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Packages &&
                    npm == other.npm &&
                    python == other.python &&
                    system == other.system &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(npm, python, system, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Packages{npm=$npm, python=$python, system=$system, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Environment &&
                type == other.type &&
                capabilityDirectories == other.capabilityDirectories &&
                desktop == other.desktop &&
                env == other.env &&
                environmentTemplateId == other.environmentTemplateId &&
                files == other.files &&
                network == other.network &&
                packages == other.packages &&
                plugins == other.plugins &&
                setupCommands == other.setupCommands &&
                skills == other.skills &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                type,
                capabilityDirectories,
                desktop,
                env,
                environmentTemplateId,
                files,
                network,
                packages,
                plugins,
                setupCommands,
                skills,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Environment{<redacted>}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is EnvironmentCreateParams &&
            idempotencyKey == other.idempotencyKey &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(idempotencyKey, body, additionalHeaders, additionalQueryParams)

    override fun toString() = "EnvironmentCreateParams{<redacted>}"
}
