// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents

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
import com.openai.core.ExcludeMissing
import com.openai.core.JsonField
import com.openai.core.JsonMissing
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

/** The transport used to connect to an MCP server. */
@JsonDeserialize(using = McpTransportParam.Deserializer::class)
@JsonSerialize(using = McpTransportParam.Serializer::class)
class McpTransportParam
private constructor(
    private val http: Http? = null,
    private val stdio: Stdio? = null,
    private val _json: JsonValue? = null,
) {

    /** Connects to an MCP server over HTTP. */
    fun http(): Optional<Http> = Optional.ofNullable(http)

    /** Starts an MCP server as a local process. */
    fun stdio(): Optional<Stdio> = Optional.ofNullable(stdio)

    fun isHttp(): Boolean = http != null

    fun isStdio(): Boolean = stdio != null

    /** Connects to an MCP server over HTTP. */
    fun asHttp(): Http = http.getOrThrow("http")

    /** Starts an MCP server as a local process. */
    fun asStdio(): Stdio = stdio.getOrThrow("stdio")

    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

    /**
     * Maps this instance's current variant to a value of type [T] using the given [visitor].
     *
     * Note that this method is _not_ forwards compatible with new variants from the API, unless
     * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the
     * SDK gracefully, consider overriding [Visitor.unknown]:
     * ```java
     * import com.openai.core.JsonValue;
     * import java.util.Optional;
     *
     * Optional<String> result = mcpTransportParam.accept(new McpTransportParam.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitHttp(Http http) {
     *         return Optional.of(http.toString());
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
     * @throws OpenAIInvalidDataException if [Visitor.unknown] is not overridden in [visitor] and
     *   the current variant is unknown.
     */
    fun <T> accept(visitor: Visitor<T>): T =
        when {
            http != null -> visitor.visitHttp(http)
            stdio != null -> visitor.visitStdio(stdio)
            else -> visitor.unknown(_json)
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
    fun validate(): McpTransportParam = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitHttp(http: Http) {
                    http.validate()
                }

                override fun visitStdio(stdio: Stdio) {
                    stdio.validate()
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        accept(
            object : Visitor<Int> {
                override fun visitHttp(http: Http) = http.validity()

                override fun visitStdio(stdio: Stdio) = stdio.validity()

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is McpTransportParam &&
            http == other.http &&
            stdio == other.stdio &&
            (http != null || stdio != null || _json == other._json)
    }

    override fun hashCode(): Int =
        if (http == null && stdio == null) Objects.hash(_json) else Objects.hash(http, stdio)

    override fun toString(): String =
        when {
            http != null -> "McpTransportParam{http=$http}"
            stdio != null -> "McpTransportParam{stdio=$stdio}"
            _json != null -> "McpTransportParam{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid McpTransportParam")
        }

    companion object {

        /** Connects to an MCP server over HTTP. */
        @JvmStatic fun ofHttp(http: Http) = McpTransportParam(http = http)

        /** Starts an MCP server as a local process. */
        @JvmStatic fun ofStdio(stdio: Stdio) = McpTransportParam(stdio = stdio)
    }

    /**
     * An interface that defines how to map each variant of [McpTransportParam] to a value of type
     * [T].
     */
    interface Visitor<out T> {

        /** Connects to an MCP server over HTTP. */
        fun visitHttp(http: Http): T = unknown(JsonValue.from(http))

        /** Starts an MCP server as a local process. */
        fun visitStdio(stdio: Stdio): T = unknown(JsonValue.from(stdio))

        /**
         * Maps an unknown variant of [McpTransportParam] to a value of type [T].
         *
         * An instance of [McpTransportParam] can contain an unknown variant if it was deserialized
         * from data that doesn't match any known variant. For example, if the SDK is on an older
         * version than the API, then the API may respond with new variants that the SDK is unaware
         * of.
         *
         * Unhandled known JSON variants reach this method as JSON values.
         *
         * @throws OpenAIInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw OpenAIInvalidDataException("Unknown McpTransportParam")
        }
    }

    internal class Deserializer : BaseDeserializer<McpTransportParam>(McpTransportParam::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): McpTransportParam {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "http" -> {
                    return tryDeserialize(node, jacksonTypeRef<Http>())?.let {
                        McpTransportParam(http = it, _json = json)
                    } ?: McpTransportParam(_json = json)
                }
                "stdio" -> {
                    return tryDeserialize(node, jacksonTypeRef<Stdio>())?.let {
                        McpTransportParam(stdio = it, _json = json)
                    } ?: McpTransportParam(_json = json)
                }
            }

            return McpTransportParam(_json = json)
        }
    }

    internal class Serializer : BaseSerializer<McpTransportParam>(McpTransportParam::class) {

        override fun serialize(
            value: McpTransportParam,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.http != null -> generator.writeObject(value.http)
                value.stdio != null -> generator.writeObject(value.stdio)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid McpTransportParam")
            }
        }
    }

    /** Connects to an MCP server over HTTP. */
    class Http
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val serverUrl: JsonField<String>,
        private val type: JsonValue,
        private val authorization: JsonField<String>,
        private val headers: JsonField<Headers>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("server_url")
            @ExcludeMissing
            serverUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            @JsonProperty("authorization")
            @ExcludeMissing
            authorization: JsonField<String> = JsonMissing.of(),
            @JsonProperty("headers") @ExcludeMissing headers: JsonField<Headers> = JsonMissing.of(),
        ) : this(serverUrl, type, authorization, headers, mutableMapOf())

        /**
         * The URL of the MCP server. The schema requires this property. Returns empty if the JSON
         * property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun serverUrl(): java.util.Optional<String> = serverUrl.getOptional("server_url")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun serverUrlOrThrow(): String = serverUrl.getRequired("server_url")

        /**
         * The type of the object. Always `http`. The schema requires this property. Returns empty
         * if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("http")) ->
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
         * The authorization value sent to the MCP server, if any. Returns empty if the JSON
         * property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun authorization(): java.util.Optional<String> = authorization.getOptional("authorization")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun authorizationOrThrow(): String = authorization.getRequired("authorization")

        /**
         * Additional HTTP headers sent to the MCP server. Returns empty if the JSON property is
         * missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun headers(): java.util.Optional<Headers> = headers.getOptional("headers")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun headersOrThrow(): Headers = headers.getRequired("headers")

        /**
         * Returns the raw JSON value of [serverUrl].
         *
         * Unlike [serverUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("server_url") @ExcludeMissing fun _serverUrl(): JsonField<String> = serverUrl

        /**
         * Returns the raw JSON value of [authorization].
         *
         * Unlike [authorization], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("authorization")
        @ExcludeMissing
        fun _authorization(): JsonField<String> = authorization

        /**
         * Returns the raw JSON value of [headers].
         *
         * Unlike [headers], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("headers") @ExcludeMissing fun _headers(): JsonField<Headers> = headers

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
                "server_url" to this.serverUrl,
                "type" to this.type,
                "authorization" to this.authorization,
                "headers" to this.headers,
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
             * Returns a mutable builder for constructing an instance of [Http].
             *
             * The following fields are required:
             * ```java
             * .serverUrl()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Http]. */
        class Builder internal constructor() {

            private var serverUrl: JsonField<String>? = null
            private var type: JsonValue = JsonValue.from("http")
            private var authorization: JsonField<String> = JsonMissing.of()
            private var headers: JsonField<Headers> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(http: Http) = apply {
                serverUrl = http.serverUrl
                type = http.type
                authorization = http.authorization
                headers = http.headers
                additionalProperties = http.additionalProperties.toMutableMap()
            }

            /** The URL of the MCP server. */
            fun serverUrl(serverUrl: String) = serverUrl(JsonField.of(serverUrl))

            /**
             * Sets [Builder.serverUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.serverUrl] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun serverUrl(serverUrl: JsonField<String>) = apply { this.serverUrl = serverUrl }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("http")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

            /** The authorization value sent to the MCP server, if any. */
            fun authorization(authorization: String?) =
                authorization(JsonField.ofNullable(authorization))

            /** Alias for calling [Builder.authorization] with `authorization.orElse(null)`. */
            fun authorization(authorization: Optional<String>) =
                authorization(authorization.getOrNull())

            /**
             * Sets [Builder.authorization] to an arbitrary JSON value.
             *
             * You should usually call [Builder.authorization] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun authorization(authorization: JsonField<String>) = apply {
                this.authorization = authorization
            }

            /** Additional HTTP headers sent to the MCP server. */
            fun headers(headers: Headers?) = headers(JsonField.ofNullable(headers))

            /** Alias for calling [Builder.headers] with `headers.orElse(null)`. */
            fun headers(headers: Optional<Headers>) = headers(headers.getOrNull())

            /**
             * Sets [Builder.headers] to an arbitrary JSON value.
             *
             * You should usually call [Builder.headers] with a well-typed [Headers] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun headers(headers: JsonField<Headers>) = apply { this.headers = headers }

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
             * Returns an immutable instance of [Http].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .serverUrl()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Http =
                Http(
                    checkRequired("serverUrl", serverUrl),
                    type,
                    authorization,
                    headers,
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
        fun validate(): Http = apply {
            if (validated) {
                return@apply
            }

            serverUrlOrThrow()
            typeOrThrow()
            authorization()
            headers().ifPresent { it.validate() }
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
            (if (serverUrl.asKnown().isPresent) 1 else 0) +
                type.let { if (it == JsonValue.from("http")) 1 else 0 } +
                (if (authorization.asKnown().isPresent) 1 else 0) +
                (headers.asKnown().getOrNull()?.validity() ?: 0)

        /** Additional HTTP headers sent to the MCP server. */
        class Headers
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

                /** Returns a mutable builder for constructing an instance of [Headers]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Headers]. */
            class Builder internal constructor() {

                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(headers: Headers) = apply {
                    additionalProperties = headers.additionalProperties.toMutableMap()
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
                 * Returns an immutable instance of [Headers].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Headers = Headers(additionalProperties.toImmutable())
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
            fun validate(): Headers = apply {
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

                return other is Headers && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "Headers{additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Http &&
                serverUrl == other.serverUrl &&
                type == other.type &&
                authorization == other.authorization &&
                headers == other.headers &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(serverUrl, type, authorization, headers, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Http{serverUrl=$serverUrl, type=$type, authorization=$authorization, headers=$headers, additionalProperties=$additionalProperties}"
    }

    /** Starts an MCP server as a local process. */
    class Stdio
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val command: JsonField<String>,
        private val cwd: JsonField<String>,
        private val type: JsonValue,
        private val args: JsonField<List<String>>,
        private val env: JsonField<Env>,
        private val envVars: JsonField<List<String>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("command") @ExcludeMissing command: JsonField<String> = JsonMissing.of(),
            @JsonProperty("cwd") @ExcludeMissing cwd: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            @JsonProperty("args") @ExcludeMissing args: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("env") @ExcludeMissing env: JsonField<Env> = JsonMissing.of(),
            @JsonProperty("env_vars")
            @ExcludeMissing
            envVars: JsonField<List<String>> = JsonMissing.of(),
        ) : this(
            command,
            cwd,
            type,
            args.map { it.toImmutable() },
            env,
            envVars.map { it.toImmutable() },
            mutableMapOf(),
        )

        /**
         * The command used to start the MCP server. The schema requires this property. Returns
         * empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun command(): java.util.Optional<String> = command.getOptional("command")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun commandOrThrow(): String = command.getRequired("command")

        /**
         * The working directory used to start the MCP server. The schema requires this property.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun cwd(): java.util.Optional<String> = cwd.getOptional("cwd")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun cwdOrThrow(): String = cwd.getRequired("cwd")

        /**
         * The type of the object. Always `stdio`. The schema requires this property. Returns empty
         * if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("stdio")) ->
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
         * Arguments passed to the MCP server command. Returns empty if the JSON property is missing
         * or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun args(): java.util.Optional<List<String>> = args.getOptional("args")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun argsOrThrow(): List<String> = args.getRequired("args")

        /**
         * Environment variables set for the MCP server process. Returns empty if the JSON property
         * is missing or null.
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
         * Environment variable names to inherit from the selected execution environment. Returns
         * empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun envVars(): java.util.Optional<List<String>> = envVars.getOptional("env_vars")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun envVarsOrThrow(): List<String> = envVars.getRequired("env_vars")

        /**
         * Returns the raw JSON value of [command].
         *
         * Unlike [command], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("command") @ExcludeMissing fun _command(): JsonField<String> = command

        /**
         * Returns the raw JSON value of [cwd].
         *
         * Unlike [cwd], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("cwd") @ExcludeMissing fun _cwd(): JsonField<String> = cwd

        /**
         * Returns the raw JSON value of [args].
         *
         * Unlike [args], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("args") @ExcludeMissing fun _args(): JsonField<List<String>> = args

        /**
         * Returns the raw JSON value of [env].
         *
         * Unlike [env], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("env") @ExcludeMissing fun _env(): JsonField<Env> = env

        /**
         * Returns the raw JSON value of [envVars].
         *
         * Unlike [envVars], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("env_vars") @ExcludeMissing fun _envVars(): JsonField<List<String>> = envVars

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
                "command" to this.command,
                "cwd" to this.cwd,
                "type" to this.type,
                "args" to this.args,
                "env" to this.env,
                "env_vars" to this.envVars,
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
             * Returns a mutable builder for constructing an instance of [Stdio].
             *
             * The following fields are required:
             * ```java
             * .command()
             * .cwd()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Stdio]. */
        class Builder internal constructor() {

            private var command: JsonField<String>? = null
            private var cwd: JsonField<String>? = null
            private var type: JsonValue = JsonValue.from("stdio")
            private var args: JsonField<MutableList<String>>? = null
            private var env: JsonField<Env> = JsonMissing.of()
            private var envVars: JsonField<MutableList<String>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(stdio: Stdio) = apply {
                command = stdio.command
                cwd = stdio.cwd
                type = stdio.type
                args = stdio.args.map { it.toMutableList() }
                env = stdio.env
                envVars = stdio.envVars.map { it.toMutableList() }
                additionalProperties = stdio.additionalProperties.toMutableMap()
            }

            /** The command used to start the MCP server. */
            fun command(command: String) = command(JsonField.of(command))

            /**
             * Sets [Builder.command] to an arbitrary JSON value.
             *
             * You should usually call [Builder.command] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun command(command: JsonField<String>) = apply { this.command = command }

            /** The working directory used to start the MCP server. */
            fun cwd(cwd: String) = cwd(JsonField.of(cwd))

            /**
             * Sets [Builder.cwd] to an arbitrary JSON value.
             *
             * You should usually call [Builder.cwd] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun cwd(cwd: JsonField<String>) = apply { this.cwd = cwd }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("stdio")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

            /** Arguments passed to the MCP server command. */
            fun args(args: List<String>?) = args(JsonField.ofNullable(args))

            /** Alias for calling [Builder.args] with `args.orElse(null)`. */
            fun args(args: Optional<List<String>>) = args(args.getOrNull())

            /**
             * Sets [Builder.args] to an arbitrary JSON value.
             *
             * You should usually call [Builder.args] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun args(args: JsonField<List<String>>) = apply {
                this.args = args.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [args].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addArg(arg: String) = apply {
                args =
                    (args?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf())).also {
                        checkKnown("args", it).add(arg)
                    }
            }

            /** Environment variables set for the MCP server process. */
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

            /** Environment variable names to inherit from the selected execution environment. */
            fun envVars(envVars: List<String>?) = envVars(JsonField.ofNullable(envVars))

            /** Alias for calling [Builder.envVars] with `envVars.orElse(null)`. */
            fun envVars(envVars: Optional<List<String>>) = envVars(envVars.getOrNull())

            /**
             * Sets [Builder.envVars] to an arbitrary JSON value.
             *
             * You should usually call [Builder.envVars] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun envVars(envVars: JsonField<List<String>>) = apply {
                this.envVars = envVars.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [envVars].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addEnvVar(envVar: String) = apply {
                envVars =
                    (envVars?.takeUnless { it.isMissing() } ?: JsonField.of(mutableListOf())).also {
                        checkKnown("envVars", it).add(envVar)
                    }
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
             * Returns an immutable instance of [Stdio].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .command()
             * .cwd()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Stdio =
                Stdio(
                    checkRequired("command", command),
                    checkRequired("cwd", cwd),
                    type,
                    (args ?: JsonMissing.of()).map { it.toImmutable() },
                    env,
                    (envVars ?: JsonMissing.of()).map { it.toImmutable() },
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
        fun validate(): Stdio = apply {
            if (validated) {
                return@apply
            }

            commandOrThrow()
            cwdOrThrow()
            typeOrThrow()
            args()
            env().ifPresent { it.validate() }
            envVars()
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
            (if (command.asKnown().isPresent) 1 else 0) +
                (if (cwd.asKnown().isPresent) 1 else 0) +
                type.let { if (it == JsonValue.from("stdio")) 1 else 0 } +
                (args.asKnown().getOrNull()?.size ?: 0) +
                (env.asKnown().getOrNull()?.validity() ?: 0) +
                (envVars.asKnown().getOrNull()?.size ?: 0)

        /** Environment variables set for the MCP server process. */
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

            override fun toString() = "Env{additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Stdio &&
                command == other.command &&
                cwd == other.cwd &&
                type == other.type &&
                args == other.args &&
                env == other.env &&
                envVars == other.envVars &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(command, cwd, type, args, env, envVars, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Stdio{command=$command, cwd=$cwd, type=$type, args=$args, env=$env, envVars=$envVars, additionalProperties=$additionalProperties}"
    }
}
