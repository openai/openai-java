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

/** A credential-free tool available to a reusable agent. */
@JsonDeserialize(using = PersistedAgentTool.Deserializer::class)
@JsonSerialize(using = PersistedAgentTool.Serializer::class)
class PersistedAgentTool
private constructor(
    private val function: Function? = null,
    private val toolSearch: JsonValue? = null,
    private val programmaticToolCalling: ProgrammaticToolCalling? = null,
    private val mcp: Mcp? = null,
    private val webSearch: WebSearch? = null,
    private val computerUse: ComputerUse? = null,
    private val automations: JsonValue? = null,
    private val memory: Memory? = null,
    private val history: History? = null,
    private val _json: JsonValue? = null,
) {

    /** A function defined by the application. */
    fun function(): Optional<Function> = Optional.ofNullable(function)

    /** Discovers deferred function tools and loads them into the model context. */
    fun toolSearch(): Optional<JsonValue> = Optional.ofNullable(toolSearch)

    /** Enables calling tools from model-generated code. */
    fun programmaticToolCalling(): Optional<ProgrammaticToolCalling> =
        Optional.ofNullable(programmaticToolCalling)

    /** Tools provided by a remote MCP server without stored credentials. */
    fun mcp(): Optional<Mcp> = Optional.ofNullable(mcp)

    /** Web search. */
    fun webSearch(): Optional<WebSearch> = Optional.ofNullable(webSearch)

    /** Browser use in an OpenAI-hosted session. */
    fun computerUse(): Optional<ComputerUse> = Optional.ofNullable(computerUse)

    /** Lets the agent manage its own scheduled wakeups. */
    fun automations(): Optional<JsonValue> = Optional.ofNullable(automations)

    /** Enables notes in a project-owned memory store. */
    fun memory(): Optional<Memory> = Optional.ofNullable(memory)

    /** Search, list, and read indexed session history. */
    fun history(): Optional<History> = Optional.ofNullable(history)

    fun isFunction(): Boolean = function != null

    fun isToolSearch(): Boolean = toolSearch != null

    fun isProgrammaticToolCalling(): Boolean = programmaticToolCalling != null

    fun isMcp(): Boolean = mcp != null

    fun isWebSearch(): Boolean = webSearch != null

    fun isComputerUse(): Boolean = computerUse != null

    fun isAutomations(): Boolean = automations != null

    fun isMemory(): Boolean = memory != null

    fun isHistory(): Boolean = history != null

    /** A function defined by the application. */
    fun asFunction(): Function = function.getOrThrow("function")

    /** Discovers deferred function tools and loads them into the model context. */
    fun asToolSearch(): JsonValue = toolSearch.getOrThrow("toolSearch")

    /** Enables calling tools from model-generated code. */
    fun asProgrammaticToolCalling(): ProgrammaticToolCalling =
        programmaticToolCalling.getOrThrow("programmaticToolCalling")

    /** Tools provided by a remote MCP server without stored credentials. */
    fun asMcp(): Mcp = mcp.getOrThrow("mcp")

    /** Web search. */
    fun asWebSearch(): WebSearch = webSearch.getOrThrow("webSearch")

    /** Browser use in an OpenAI-hosted session. */
    fun asComputerUse(): ComputerUse = computerUse.getOrThrow("computerUse")

    /** Lets the agent manage its own scheduled wakeups. */
    fun asAutomations(): JsonValue = automations.getOrThrow("automations")

    /** Enables notes in a project-owned memory store. */
    fun asMemory(): Memory = memory.getOrThrow("memory")

    /** Search, list, and read indexed session history. */
    fun asHistory(): History = history.getOrThrow("history")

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
     * Optional<String> result = persistedAgentTool.accept(new PersistedAgentTool.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitFunction(Function function) {
     *         return Optional.of(function.toString());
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
            function != null -> visitor.visitFunction(function)
            toolSearch != null -> visitor.visitToolSearch(toolSearch)
            programmaticToolCalling != null ->
                visitor.visitProgrammaticToolCalling(programmaticToolCalling)
            mcp != null -> visitor.visitMcp(mcp)
            webSearch != null -> visitor.visitWebSearch(webSearch)
            computerUse != null -> visitor.visitComputerUse(computerUse)
            automations != null -> visitor.visitAutomations(automations)
            memory != null -> visitor.visitMemory(memory)
            history != null -> visitor.visitHistory(history)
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
    fun validate(): PersistedAgentTool = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitFunction(function: Function) {
                    function.validate()
                }

                override fun visitToolSearch(toolSearch: JsonValue) {
                    toolSearch.let {
                        if (it != JsonValue.from(mapOf("type" to "tool_search"))) {
                            throw OpenAIInvalidDataException(
                                "'toolSearch' is invalid, received $it"
                            )
                        }
                    }
                }

                override fun visitProgrammaticToolCalling(
                    programmaticToolCalling: ProgrammaticToolCalling
                ) {
                    programmaticToolCalling.validate()
                }

                override fun visitMcp(mcp: Mcp) {
                    mcp.validate()
                }

                override fun visitWebSearch(webSearch: WebSearch) {
                    webSearch.validate()
                }

                override fun visitComputerUse(computerUse: ComputerUse) {
                    computerUse.validate()
                }

                override fun visitAutomations(automations: JsonValue) {
                    automations.let {
                        if (it != JsonValue.from(mapOf("type" to "automations"))) {
                            throw OpenAIInvalidDataException(
                                "'automations' is invalid, received $it"
                            )
                        }
                    }
                }

                override fun visitMemory(memory: Memory) {
                    memory.validate()
                }

                override fun visitHistory(history: History) {
                    history.validate()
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
                override fun visitFunction(function: Function) = function.validity()

                override fun visitToolSearch(toolSearch: JsonValue) =
                    toolSearch.let {
                        if (it == JsonValue.from(mapOf("type" to "tool_search"))) 1 else 0
                    }

                override fun visitProgrammaticToolCalling(
                    programmaticToolCalling: ProgrammaticToolCalling
                ) = programmaticToolCalling.validity()

                override fun visitMcp(mcp: Mcp) = mcp.validity()

                override fun visitWebSearch(webSearch: WebSearch) = webSearch.validity()

                override fun visitComputerUse(computerUse: ComputerUse) = computerUse.validity()

                override fun visitAutomations(automations: JsonValue) =
                    automations.let {
                        if (it == JsonValue.from(mapOf("type" to "automations"))) 1 else 0
                    }

                override fun visitMemory(memory: Memory) = memory.validity()

                override fun visitHistory(history: History) = history.validity()

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is PersistedAgentTool &&
            function == other.function &&
            toolSearch == other.toolSearch &&
            programmaticToolCalling == other.programmaticToolCalling &&
            mcp == other.mcp &&
            webSearch == other.webSearch &&
            computerUse == other.computerUse &&
            automations == other.automations &&
            memory == other.memory &&
            history == other.history &&
            (function != null ||
                toolSearch != null ||
                programmaticToolCalling != null ||
                mcp != null ||
                webSearch != null ||
                computerUse != null ||
                automations != null ||
                memory != null ||
                history != null ||
                _json == other._json)
    }

    override fun hashCode(): Int =
        if (
            function == null &&
                toolSearch == null &&
                programmaticToolCalling == null &&
                mcp == null &&
                webSearch == null &&
                computerUse == null &&
                automations == null &&
                memory == null &&
                history == null
        )
            Objects.hash(_json)
        else
            Objects.hash(
                function,
                toolSearch,
                programmaticToolCalling,
                mcp,
                webSearch,
                computerUse,
                automations,
                memory,
                history,
            )

    override fun toString(): String =
        when {
            function != null -> "PersistedAgentTool{function=$function}"
            toolSearch != null -> "PersistedAgentTool{toolSearch=$toolSearch}"
            programmaticToolCalling != null ->
                "PersistedAgentTool{programmaticToolCalling=$programmaticToolCalling}"
            mcp != null -> "PersistedAgentTool{mcp=$mcp}"
            webSearch != null -> "PersistedAgentTool{webSearch=$webSearch}"
            computerUse != null -> "PersistedAgentTool{computerUse=$computerUse}"
            automations != null -> "PersistedAgentTool{automations=$automations}"
            memory != null -> "PersistedAgentTool{memory=$memory}"
            history != null -> "PersistedAgentTool{history=$history}"
            _json != null -> "PersistedAgentTool{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid PersistedAgentTool")
        }

    companion object {

        /** A function defined by the application. */
        @JvmStatic fun ofFunction(function: Function) = PersistedAgentTool(function = function)

        /** Discovers deferred function tools and loads them into the model context. */
        @JvmStatic
        fun ofToolSearch() =
            PersistedAgentTool(toolSearch = JsonValue.from(mapOf("type" to "tool_search")))

        /** Enables calling tools from model-generated code. */
        @JvmStatic
        fun ofProgrammaticToolCalling(programmaticToolCalling: ProgrammaticToolCalling) =
            PersistedAgentTool(programmaticToolCalling = programmaticToolCalling)

        /** Tools provided by a remote MCP server without stored credentials. */
        @JvmStatic fun ofMcp(mcp: Mcp) = PersistedAgentTool(mcp = mcp)

        /** Web search. */
        @JvmStatic fun ofWebSearch(webSearch: WebSearch) = PersistedAgentTool(webSearch = webSearch)

        /** Browser use in an OpenAI-hosted session. */
        @JvmStatic
        fun ofComputerUse(computerUse: ComputerUse) = PersistedAgentTool(computerUse = computerUse)

        /** Lets the agent manage its own scheduled wakeups. */
        @JvmStatic
        fun ofAutomations() =
            PersistedAgentTool(automations = JsonValue.from(mapOf("type" to "automations")))

        /** Enables notes in a project-owned memory store. */
        @JvmStatic fun ofMemory(memory: Memory) = PersistedAgentTool(memory = memory)

        /** Search, list, and read indexed session history. */
        @JvmStatic fun ofHistory(history: History) = PersistedAgentTool(history = history)
    }

    /**
     * An interface that defines how to map each variant of [PersistedAgentTool] to a value of type
     * [T].
     */
    interface Visitor<out T> {

        /** A function defined by the application. */
        fun visitFunction(function: Function): T = unknown(JsonValue.from(function))

        /** Discovers deferred function tools and loads them into the model context. */
        fun visitToolSearch(toolSearch: JsonValue): T = unknown(JsonValue.from(toolSearch))

        /** Enables calling tools from model-generated code. */
        fun visitProgrammaticToolCalling(programmaticToolCalling: ProgrammaticToolCalling): T =
            unknown(JsonValue.from(programmaticToolCalling))

        /** Tools provided by a remote MCP server without stored credentials. */
        fun visitMcp(mcp: Mcp): T = unknown(JsonValue.from(mcp))

        /** Web search. */
        fun visitWebSearch(webSearch: WebSearch): T = unknown(JsonValue.from(webSearch))

        /** Browser use in an OpenAI-hosted session. */
        fun visitComputerUse(computerUse: ComputerUse): T = unknown(JsonValue.from(computerUse))

        /** Lets the agent manage its own scheduled wakeups. */
        fun visitAutomations(automations: JsonValue): T = unknown(JsonValue.from(automations))

        /** Enables notes in a project-owned memory store. */
        fun visitMemory(memory: Memory): T = unknown(JsonValue.from(memory))

        /** Search, list, and read indexed session history. */
        fun visitHistory(history: History): T = unknown(JsonValue.from(history))

        /**
         * Maps an unknown variant of [PersistedAgentTool] to a value of type [T].
         *
         * An instance of [PersistedAgentTool] can contain an unknown variant if it was deserialized
         * from data that doesn't match any known variant. For example, if the SDK is on an older
         * version than the API, then the API may respond with new variants that the SDK is unaware
         * of.
         *
         * Unhandled known JSON variants reach this method as JSON values.
         *
         * @throws OpenAIInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw OpenAIInvalidDataException("Unknown PersistedAgentTool")
        }
    }

    internal class Deserializer : BaseDeserializer<PersistedAgentTool>(PersistedAgentTool::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): PersistedAgentTool {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "function" -> {
                    return tryDeserialize(node, jacksonTypeRef<Function>())?.let {
                        PersistedAgentTool(function = it, _json = json)
                    } ?: PersistedAgentTool(_json = json)
                }
                "tool_search" -> {
                    return tryDeserialize(node, jacksonTypeRef<JsonValue>())
                        ?.let { PersistedAgentTool(toolSearch = it, _json = json) }
                        ?.takeIf { it.isValid() } ?: PersistedAgentTool(_json = json)
                }
                "programmatic_tool_calling" -> {
                    return tryDeserialize(node, jacksonTypeRef<ProgrammaticToolCalling>())?.let {
                        PersistedAgentTool(programmaticToolCalling = it, _json = json)
                    } ?: PersistedAgentTool(_json = json)
                }
                "mcp" -> {
                    return tryDeserialize(node, jacksonTypeRef<Mcp>())?.let {
                        PersistedAgentTool(mcp = it, _json = json)
                    } ?: PersistedAgentTool(_json = json)
                }
                "web_search" -> {
                    return tryDeserialize(node, jacksonTypeRef<WebSearch>())?.let {
                        PersistedAgentTool(webSearch = it, _json = json)
                    } ?: PersistedAgentTool(_json = json)
                }
                "computer_use" -> {
                    return tryDeserialize(node, jacksonTypeRef<ComputerUse>())?.let {
                        PersistedAgentTool(computerUse = it, _json = json)
                    } ?: PersistedAgentTool(_json = json)
                }
                "automations" -> {
                    return tryDeserialize(node, jacksonTypeRef<JsonValue>())
                        ?.let { PersistedAgentTool(automations = it, _json = json) }
                        ?.takeIf { it.isValid() } ?: PersistedAgentTool(_json = json)
                }
                "memory" -> {
                    return tryDeserialize(node, jacksonTypeRef<Memory>())?.let {
                        PersistedAgentTool(memory = it, _json = json)
                    } ?: PersistedAgentTool(_json = json)
                }
                "history" -> {
                    return tryDeserialize(node, jacksonTypeRef<History>())?.let {
                        PersistedAgentTool(history = it, _json = json)
                    } ?: PersistedAgentTool(_json = json)
                }
            }

            return PersistedAgentTool(_json = json)
        }
    }

    internal class Serializer : BaseSerializer<PersistedAgentTool>(PersistedAgentTool::class) {

        override fun serialize(
            value: PersistedAgentTool,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.function != null -> generator.writeObject(value.function)
                value.toolSearch != null -> generator.writeObject(value.toolSearch)
                value.programmaticToolCalling != null ->
                    generator.writeObject(value.programmaticToolCalling)
                value.mcp != null -> generator.writeObject(value.mcp)
                value.webSearch != null -> generator.writeObject(value.webSearch)
                value.computerUse != null -> generator.writeObject(value.computerUse)
                value.automations != null -> generator.writeObject(value.automations)
                value.memory != null -> generator.writeObject(value.memory)
                value.history != null -> generator.writeObject(value.history)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid PersistedAgentTool")
            }
        }
    }

    /** A function defined by the application. */
    class Function
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val deferLoading: JsonField<Boolean>,
        private val description: JsonField<String>,
        private val name: JsonField<String>,
        private val parameters: JsonField<Parameters>,
        private val type: JsonValue,
        private val async: JsonField<Boolean>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("defer_loading")
            @ExcludeMissing
            deferLoading: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("description")
            @ExcludeMissing
            description: JsonField<String> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("parameters")
            @ExcludeMissing
            parameters: JsonField<Parameters> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            @JsonProperty("async") @ExcludeMissing async: JsonField<Boolean> = JsonMissing.of(),
        ) : this(deferLoading, description, name, parameters, type, async, mutableMapOf())

        /**
         * Whether the function is deferred and discovered through tool search. The schema requires
         * this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun deferLoading(): java.util.Optional<Boolean> = deferLoading.getOptional("defer_loading")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun deferLoadingOrThrow(): Boolean = deferLoading.getRequired("defer_loading")

        /**
         * A description of what the function does. The schema requires this property. Returns empty
         * if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun description(): java.util.Optional<String> = description.getOptional("description")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun descriptionOrThrow(): String = description.getRequired("description")

        /**
         * The name of the function. The schema requires this property. Returns empty if the JSON
         * property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun name(): java.util.Optional<String> = name.getOptional("name")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun nameOrThrow(): String = name.getRequired("name")

        /**
         * A JSON Schema object describing the function's arguments. The schema requires this
         * property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun parameters(): java.util.Optional<Parameters> = parameters.getOptional("parameters")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun parametersOrThrow(): Parameters = parameters.getRequired("parameters")

        /**
         * The type of the object. Always `function`. The schema requires this property. Returns
         * empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("function")) ->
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
         * Whether the agent continues without waiting for the function result. Returns empty if the
         * JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun async(): java.util.Optional<Boolean> = async.getOptional("async")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun asyncOrThrow(): Boolean = async.getRequired("async")

        /**
         * Returns the raw JSON value of [deferLoading].
         *
         * Unlike [deferLoading], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("defer_loading")
        @ExcludeMissing
        fun _deferLoading(): JsonField<Boolean> = deferLoading

        /**
         * Returns the raw JSON value of [description].
         *
         * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("description")
        @ExcludeMissing
        fun _description(): JsonField<String> = description

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

        /**
         * Returns the raw JSON value of [parameters].
         *
         * Unlike [parameters], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("parameters")
        @ExcludeMissing
        fun _parameters(): JsonField<Parameters> = parameters

        /**
         * Returns the raw JSON value of [async].
         *
         * Unlike [async], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("async") @ExcludeMissing fun _async(): JsonField<Boolean> = async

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
                "defer_loading" to this.deferLoading,
                "description" to this.description,
                "name" to this.name,
                "parameters" to this.parameters,
                "type" to this.type,
                "async" to this.async,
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
             * Returns a mutable builder for constructing an instance of [Function].
             *
             * The following fields are required:
             * ```java
             * .deferLoading()
             * .description()
             * .name()
             * .parameters()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Function]. */
        class Builder internal constructor() {

            private var deferLoading: JsonField<Boolean>? = null
            private var description: JsonField<String>? = null
            private var name: JsonField<String>? = null
            private var parameters: JsonField<Parameters>? = null
            private var type: JsonValue = JsonValue.from("function")
            private var async: JsonField<Boolean> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(function: Function) = apply {
                deferLoading = function.deferLoading
                description = function.description
                name = function.name
                parameters = function.parameters
                type = function.type
                async = function.async
                additionalProperties = function.additionalProperties.toMutableMap()
            }

            /** Whether the function is deferred and discovered through tool search. */
            fun deferLoading(deferLoading: Boolean) = deferLoading(JsonField.of(deferLoading))

            /**
             * Sets [Builder.deferLoading] to an arbitrary JSON value.
             *
             * You should usually call [Builder.deferLoading] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun deferLoading(deferLoading: JsonField<Boolean>) = apply {
                this.deferLoading = deferLoading
            }

            /** A description of what the function does. */
            fun description(description: String) = description(JsonField.of(description))

            /**
             * Sets [Builder.description] to an arbitrary JSON value.
             *
             * You should usually call [Builder.description] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun description(description: JsonField<String>) = apply {
                this.description = description
            }

            /** The name of the function. */
            fun name(name: String) = name(JsonField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            /** A JSON Schema object describing the function's arguments. */
            fun parameters(parameters: Parameters) = parameters(JsonField.of(parameters))

            /**
             * Sets [Builder.parameters] to an arbitrary JSON value.
             *
             * You should usually call [Builder.parameters] with a well-typed [Parameters] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun parameters(parameters: JsonField<Parameters>) = apply {
                this.parameters = parameters
            }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("function")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

            /** Whether the agent continues without waiting for the function result. */
            fun async(async: Boolean) = async(JsonField.of(async))

            /**
             * Sets [Builder.async] to an arbitrary JSON value.
             *
             * You should usually call [Builder.async] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun async(async: JsonField<Boolean>) = apply { this.async = async }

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
             * Returns an immutable instance of [Function].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .deferLoading()
             * .description()
             * .name()
             * .parameters()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Function =
                Function(
                    checkRequired("deferLoading", deferLoading),
                    checkRequired("description", description),
                    checkRequired("name", name),
                    checkRequired("parameters", parameters),
                    type,
                    async,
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
        fun validate(): Function = apply {
            if (validated) {
                return@apply
            }

            deferLoadingOrThrow()
            descriptionOrThrow()
            nameOrThrow()
            parametersOrThrow().validate()
            typeOrThrow()
            async()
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
            (if (deferLoading.asKnown().isPresent) 1 else 0) +
                (if (description.asKnown().isPresent) 1 else 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (parameters.asKnown().getOrNull()?.validity() ?: 0) +
                type.let { if (it == JsonValue.from("function")) 1 else 0 } +
                (if (async.asKnown().isPresent) 1 else 0)

        /** A JSON Schema object describing the function's arguments. */
        class Parameters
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

                /** Returns a mutable builder for constructing an instance of [Parameters]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Parameters]. */
            class Builder internal constructor() {

                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(parameters: Parameters) = apply {
                    additionalProperties = parameters.additionalProperties.toMutableMap()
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
                 * Returns an immutable instance of [Parameters].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Parameters = Parameters(additionalProperties.toImmutable())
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
            fun validate(): Parameters = apply {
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

                return other is Parameters && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "Parameters{additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Function &&
                deferLoading == other.deferLoading &&
                description == other.description &&
                name == other.name &&
                parameters == other.parameters &&
                type == other.type &&
                async == other.async &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                deferLoading,
                description,
                name,
                parameters,
                type,
                async,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Function{deferLoading=$deferLoading, description=$description, name=$name, parameters=$parameters, type=$type, async=$async, additionalProperties=$additionalProperties}"
    }

    /** Enables calling tools from model-generated code. */
    class ProgrammaticToolCalling
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val enabled: JsonField<Boolean>,
        private val type: JsonValue,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("enabled") @ExcludeMissing enabled: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        ) : this(enabled, type, mutableMapOf())

        /**
         * Whether tools can be called from model-generated code. The schema requires this property.
         * Returns empty if the JSON property is missing or null.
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
         * The type of the object. Always `programmatic_tool_calling`. The schema requires this
         * property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("programmatic_tool_calling")) ->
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
         * Keys use their JSON names. Declared properties take precedence over additional properties
         * with the same name. Missing properties are omitted, while explicit nulls and unrecognized
         * values are preserved.
         */
        fun _allProperties(): Map<String, JsonValue> =
            collectAllProperties(
                additionalProperties,
                "enabled" to this.enabled,
                "type" to this.type,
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
             * Returns a mutable builder for constructing an instance of [ProgrammaticToolCalling].
             *
             * The following fields are required:
             * ```java
             * .enabled()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [ProgrammaticToolCalling]. */
        class Builder internal constructor() {

            private var enabled: JsonField<Boolean>? = null
            private var type: JsonValue = JsonValue.from("programmatic_tool_calling")
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(programmaticToolCalling: ProgrammaticToolCalling) = apply {
                enabled = programmaticToolCalling.enabled
                type = programmaticToolCalling.type
                additionalProperties = programmaticToolCalling.additionalProperties.toMutableMap()
            }

            /** Whether tools can be called from model-generated code. */
            fun enabled(enabled: Boolean) = enabled(JsonField.of(enabled))

            /**
             * Sets [Builder.enabled] to an arbitrary JSON value.
             *
             * You should usually call [Builder.enabled] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun enabled(enabled: JsonField<Boolean>) = apply { this.enabled = enabled }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("programmatic_tool_calling")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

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
             * Returns an immutable instance of [ProgrammaticToolCalling].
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
            fun build(): ProgrammaticToolCalling =
                ProgrammaticToolCalling(
                    checkRequired("enabled", enabled),
                    type,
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
        fun validate(): ProgrammaticToolCalling = apply {
            if (validated) {
                return@apply
            }

            enabledOrThrow()
            typeOrThrow()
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
            (if (enabled.asKnown().isPresent) 1 else 0) +
                type.let { if (it == JsonValue.from("programmatic_tool_calling")) 1 else 0 }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ProgrammaticToolCalling &&
                enabled == other.enabled &&
                type == other.type &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(enabled, type, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "ProgrammaticToolCalling{enabled=$enabled, type=$type, additionalProperties=$additionalProperties}"
    }

    /** Tools provided by a remote MCP server without stored credentials. */
    class Mcp
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val allowedTools: JsonField<List<String>>,
        private val connectionOrigin: JsonField<ConnectionOrigin>,
        private val credentialId: JsonField<String>,
        private val requestMetadata: JsonField<RequestMetadata>,
        private val required: JsonField<Boolean>,
        private val serverLabel: JsonField<String>,
        private val transport: JsonField<PersistedMcpTransport>,
        private val type: JsonValue,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("allowed_tools")
            @ExcludeMissing
            allowedTools: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("connection_origin")
            @ExcludeMissing
            connectionOrigin: JsonField<ConnectionOrigin> = JsonMissing.of(),
            @JsonProperty("credential_id")
            @ExcludeMissing
            credentialId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("request_metadata")
            @ExcludeMissing
            requestMetadata: JsonField<RequestMetadata> = JsonMissing.of(),
            @JsonProperty("required")
            @ExcludeMissing
            required: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("server_label")
            @ExcludeMissing
            serverLabel: JsonField<String> = JsonMissing.of(),
            @JsonProperty("transport")
            @ExcludeMissing
            transport: JsonField<PersistedMcpTransport> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        ) : this(
            allowedTools.map { it.toImmutable() },
            connectionOrigin,
            credentialId,
            requestMetadata,
            required,
            serverLabel,
            transport,
            type,
            mutableMapOf(),
        )

        /**
         * The MCP tools the agent may call, or null when all server tools are allowed. The schema
         * requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun allowedTools(): java.util.Optional<List<String>> =
            allowedTools.getOptional("allowed_tools")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun allowedToolsOrThrow(): List<String> = allowedTools.getRequired("allowed_tools")

        /**
         * Where outbound MCP HTTP connections originate. The schema requires this property. Returns
         * empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun connectionOrigin(): java.util.Optional<ConnectionOrigin> =
            connectionOrigin.getOptional("connection_origin")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun connectionOriginOrThrow(): ConnectionOrigin =
            connectionOrigin.getRequired("connection_origin")

        /**
         * The vault credential selected for this MCP server, if any. The schema requires this
         * property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun credentialId(): java.util.Optional<String> = credentialId.getOptional("credential_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun credentialIdOrThrow(): String = credentialId.getRequired("credential_id")

        /**
         * Metadata included with requests to this MCP server. The schema requires this property.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun requestMetadata(): java.util.Optional<RequestMetadata> =
            requestMetadata.getOptional("request_metadata")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun requestMetadataOrThrow(): RequestMetadata =
            requestMetadata.getRequired("request_metadata")

        /**
         * Whether this MCP server must initialize before the first turn. The schema requires this
         * property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun required(): java.util.Optional<Boolean> = required.getOptional("required")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun requiredOrThrow(): Boolean = required.getRequired("required")

        /**
         * A label used to identify the MCP server in tool calls. The schema requires this property.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun serverLabel(): java.util.Optional<String> = serverLabel.getOptional("server_label")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun serverLabelOrThrow(): String = serverLabel.getRequired("server_label")

        /**
         * The credential-free transport used to connect to the MCP server. The schema requires this
         * property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun transport(): java.util.Optional<PersistedMcpTransport> =
            transport.getOptional("transport")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun transportOrThrow(): PersistedMcpTransport = transport.getRequired("transport")

        /**
         * The type of the object. Always `mcp`. The schema requires this property. Returns empty if
         * the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("mcp")) ->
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
         * Returns the raw JSON value of [allowedTools].
         *
         * Unlike [allowedTools], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("allowed_tools")
        @ExcludeMissing
        fun _allowedTools(): JsonField<List<String>> = allowedTools

        /**
         * Returns the raw JSON value of [connectionOrigin].
         *
         * Unlike [connectionOrigin], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("connection_origin")
        @ExcludeMissing
        fun _connectionOrigin(): JsonField<ConnectionOrigin> = connectionOrigin

        /**
         * Returns the raw JSON value of [credentialId].
         *
         * Unlike [credentialId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("credential_id")
        @ExcludeMissing
        fun _credentialId(): JsonField<String> = credentialId

        /**
         * Returns the raw JSON value of [requestMetadata].
         *
         * Unlike [requestMetadata], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("request_metadata")
        @ExcludeMissing
        fun _requestMetadata(): JsonField<RequestMetadata> = requestMetadata

        /**
         * Returns the raw JSON value of [required].
         *
         * Unlike [required], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("required") @ExcludeMissing fun _required(): JsonField<Boolean> = required

        /**
         * Returns the raw JSON value of [serverLabel].
         *
         * Unlike [serverLabel], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("server_label")
        @ExcludeMissing
        fun _serverLabel(): JsonField<String> = serverLabel

        /**
         * Returns the raw JSON value of [transport].
         *
         * Unlike [transport], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("transport")
        @ExcludeMissing
        fun _transport(): JsonField<PersistedMcpTransport> = transport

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
                "allowed_tools" to this.allowedTools,
                "connection_origin" to this.connectionOrigin,
                "credential_id" to this.credentialId,
                "request_metadata" to this.requestMetadata,
                "required" to this.required,
                "server_label" to this.serverLabel,
                "transport" to this.transport,
                "type" to this.type,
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
             * Returns a mutable builder for constructing an instance of [Mcp].
             *
             * The following fields are required:
             * ```java
             * .connectionOrigin()
             * .requestMetadata()
             * .required()
             * .serverLabel()
             * .transport()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Mcp]. */
        class Builder internal constructor() {

            private var allowedTools: JsonField<MutableList<String>>? = null
            private var connectionOrigin: JsonField<ConnectionOrigin>? = null
            private var credentialId: JsonField<String>? = JsonNull.of()
            private var requestMetadata: JsonField<RequestMetadata>? = null
            private var required: JsonField<Boolean>? = null
            private var serverLabel: JsonField<String>? = null
            private var transport: JsonField<PersistedMcpTransport>? = null
            private var type: JsonValue = JsonValue.from("mcp")
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(mcp: Mcp) = apply {
                allowedTools = mcp.allowedTools.map { it.toMutableList() }
                connectionOrigin = mcp.connectionOrigin
                credentialId = mcp.credentialId
                requestMetadata = mcp.requestMetadata
                required = mcp.required
                serverLabel = mcp.serverLabel
                transport = mcp.transport
                type = mcp.type
                additionalProperties = mcp.additionalProperties.toMutableMap()
            }

            /** The MCP tools the agent may call, or null when all server tools are allowed. */
            fun allowedTools(allowedTools: List<String>?) =
                allowedTools(JsonField.ofNullable(allowedTools))

            /** Alias for calling [Builder.allowedTools] with `allowedTools.orElse(null)`. */
            fun allowedTools(allowedTools: Optional<List<String>>) =
                allowedTools(allowedTools.getOrNull())

            /**
             * Sets [Builder.allowedTools] to an arbitrary JSON value.
             *
             * You should usually call [Builder.allowedTools] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun allowedTools(allowedTools: JsonField<List<String>>) = apply {
                this.allowedTools = allowedTools.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [allowedTools].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addAllowedTool(allowedTool: String) = apply {
                allowedTools =
                    (allowedTools ?: JsonField.of(mutableListOf())).also {
                        checkKnown("allowedTools", it).add(allowedTool)
                    }
            }

            /** Where outbound MCP HTTP connections originate. */
            fun connectionOrigin(connectionOrigin: ConnectionOrigin) =
                connectionOrigin(JsonField.of(connectionOrigin))

            /**
             * Sets [Builder.connectionOrigin] to an arbitrary JSON value.
             *
             * You should usually call [Builder.connectionOrigin] with a well-typed
             * [ConnectionOrigin] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun connectionOrigin(connectionOrigin: JsonField<ConnectionOrigin>) = apply {
                this.connectionOrigin = connectionOrigin
            }

            /** The vault credential selected for this MCP server, if any. */
            fun credentialId(credentialId: String?) =
                credentialId(JsonField.ofNullable(credentialId))

            /** Alias for calling [Builder.credentialId] with `credentialId.orElse(null)`. */
            fun credentialId(credentialId: Optional<String>) =
                credentialId(credentialId.getOrNull())

            /**
             * Sets [Builder.credentialId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.credentialId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun credentialId(credentialId: JsonField<String>) = apply {
                this.credentialId = credentialId
            }

            /** Metadata included with requests to this MCP server. */
            fun requestMetadata(requestMetadata: RequestMetadata) =
                requestMetadata(JsonField.of(requestMetadata))

            /**
             * Sets [Builder.requestMetadata] to an arbitrary JSON value.
             *
             * You should usually call [Builder.requestMetadata] with a well-typed [RequestMetadata]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun requestMetadata(requestMetadata: JsonField<RequestMetadata>) = apply {
                this.requestMetadata = requestMetadata
            }

            /** Whether this MCP server must initialize before the first turn. */
            fun required(required: Boolean) = required(JsonField.of(required))

            /**
             * Sets [Builder.required] to an arbitrary JSON value.
             *
             * You should usually call [Builder.required] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun required(required: JsonField<Boolean>) = apply { this.required = required }

            /** A label used to identify the MCP server in tool calls. */
            fun serverLabel(serverLabel: String) = serverLabel(JsonField.of(serverLabel))

            /**
             * Sets [Builder.serverLabel] to an arbitrary JSON value.
             *
             * You should usually call [Builder.serverLabel] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun serverLabel(serverLabel: JsonField<String>) = apply {
                this.serverLabel = serverLabel
            }

            /** The credential-free transport used to connect to the MCP server. */
            fun transport(transport: PersistedMcpTransport) = transport(JsonField.of(transport))

            /**
             * Sets [Builder.transport] to an arbitrary JSON value.
             *
             * You should usually call [Builder.transport] with a well-typed [PersistedMcpTransport]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun transport(transport: JsonField<PersistedMcpTransport>) = apply {
                this.transport = transport
            }

            /** Alias for calling [transport] with `PersistedMcpTransport.ofHttp(http)`. */
            fun transport(http: PersistedMcpTransport.Http) =
                transport(PersistedMcpTransport.ofHttp(http))

            /** Alias for calling [transport] with `PersistedMcpTransport.ofStdio(stdio)`. */
            fun transport(stdio: PersistedMcpTransport.Stdio) =
                transport(PersistedMcpTransport.ofStdio(stdio))

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("mcp")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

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
             * Returns an immutable instance of [Mcp].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .connectionOrigin()
             * .requestMetadata()
             * .required()
             * .serverLabel()
             * .transport()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Mcp =
                Mcp(
                    checkRequired("allowedTools", allowedTools ?: JsonNull.of()).map {
                        it.toImmutable()
                    },
                    checkRequired("connectionOrigin", connectionOrigin),
                    checkRequired("credentialId", credentialId),
                    checkRequired("requestMetadata", requestMetadata),
                    checkRequired("required", required),
                    checkRequired("serverLabel", serverLabel),
                    checkRequired("transport", transport),
                    type,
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
        fun validate(): Mcp = apply {
            if (validated) {
                return@apply
            }

            allowedTools()
            connectionOriginOrThrow().validate()
            credentialId()
            requestMetadataOrThrow().validate()
            requiredOrThrow()
            serverLabelOrThrow()
            transportOrThrow().validate()
            typeOrThrow()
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
            (allowedTools.asKnown().getOrNull()?.size ?: 0) +
                (connectionOrigin.asKnown().getOrNull()?.validity() ?: 0) +
                (if (credentialId.asKnown().isPresent) 1 else 0) +
                (requestMetadata.asKnown().getOrNull()?.validity() ?: 0) +
                (if (required.asKnown().isPresent) 1 else 0) +
                (if (serverLabel.asKnown().isPresent) 1 else 0) +
                (transport.asKnown().getOrNull()?.validity() ?: 0) +
                type.let { if (it == JsonValue.from("mcp")) 1 else 0 }

        /** Where outbound MCP HTTP connections originate. */
        class ConnectionOrigin
        @JsonCreator
        private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val SERVICE = of("service")

                @JvmField val ENVIRONMENT = of("environment")

                @JvmStatic fun of(value: String) = ConnectionOrigin(JsonField.of(value))
            }

            /** An enum containing [ConnectionOrigin]'s known values. */
            enum class Known {
                SERVICE,
                ENVIRONMENT,
            }

            /**
             * An enum containing [ConnectionOrigin]'s known values, as well as an [_UNKNOWN]
             * member.
             *
             * An instance of [ConnectionOrigin] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                SERVICE,
                ENVIRONMENT,
                /**
                 * An enum member indicating that [ConnectionOrigin] was instantiated with an
                 * unknown value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    SERVICE -> Value.SERVICE
                    ENVIRONMENT -> Value.ENVIRONMENT
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws OpenAIInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    SERVICE -> Known.SERVICE
                    ENVIRONMENT -> Known.ENVIRONMENT
                    else -> throw OpenAIInvalidDataException("Unknown ConnectionOrigin: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws OpenAIInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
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
             * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): ConnectionOrigin = apply {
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

                return other is ConnectionOrigin && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /** Metadata included with requests to this MCP server. */
        class RequestMetadata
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

                /** Returns a mutable builder for constructing an instance of [RequestMetadata]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [RequestMetadata]. */
            class Builder internal constructor() {

                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(requestMetadata: RequestMetadata) = apply {
                    additionalProperties = requestMetadata.additionalProperties.toMutableMap()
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
                 * Returns an immutable instance of [RequestMetadata].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): RequestMetadata = RequestMetadata(additionalProperties.toImmutable())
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
            fun validate(): RequestMetadata = apply {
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

                return other is RequestMetadata &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "RequestMetadata{additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Mcp &&
                allowedTools == other.allowedTools &&
                connectionOrigin == other.connectionOrigin &&
                credentialId == other.credentialId &&
                requestMetadata == other.requestMetadata &&
                required == other.required &&
                serverLabel == other.serverLabel &&
                transport == other.transport &&
                type == other.type &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                allowedTools,
                connectionOrigin,
                credentialId,
                requestMetadata,
                required,
                serverLabel,
                transport,
                type,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Mcp{allowedTools=$allowedTools, connectionOrigin=$connectionOrigin, credentialId=$credentialId, requestMetadata=$requestMetadata, required=$required, serverLabel=$serverLabel, transport=$transport, type=$type, additionalProperties=$additionalProperties}"
    }

    /** Web search. */
    class WebSearch
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val allowedDomains: JsonField<List<String>>,
        private val contextSize: JsonField<ContextSize>,
        private val location: JsonField<Location>,
        private val mode: JsonField<Mode>,
        private val type: JsonValue,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("allowed_domains")
            @ExcludeMissing
            allowedDomains: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("context_size")
            @ExcludeMissing
            contextSize: JsonField<ContextSize> = JsonMissing.of(),
            @JsonProperty("location")
            @ExcludeMissing
            location: JsonField<Location> = JsonMissing.of(),
            @JsonProperty("mode") @ExcludeMissing mode: JsonField<Mode> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        ) : this(
            allowedDomains.map { it.toImmutable() },
            contextSize,
            location,
            mode,
            type,
            mutableMapOf(),
        )

        /**
         * Allowed search domains, or `null` when the search is unrestricted. The schema requires
         * this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun allowedDomains(): java.util.Optional<List<String>> =
            allowedDomains.getOptional("allowed_domains")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun allowedDomainsOrThrow(): List<String> = allowedDomains.getRequired("allowed_domains")

        /**
         * The amount of search context made available to the model. Defaults to `medium`. The
         * schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun contextSize(): java.util.Optional<ContextSize> = contextSize.getOptional("context_size")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun contextSizeOrThrow(): ContextSize = contextSize.getRequired("context_size")

        /**
         * Approximate location used to localize search results, if provided. The schema requires
         * this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun location(): java.util.Optional<Location> = location.getOptional("location")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun locationOrThrow(): Location = location.getRequired("location")

        /**
         * The source used for web search results. The schema requires this property. Returns empty
         * if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun mode(): java.util.Optional<Mode> = mode.getOptional("mode")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun modeOrThrow(): Mode = mode.getRequired("mode")

        /**
         * The type of the object. Always `web_search`. The schema requires this property. Returns
         * empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("web_search")) ->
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
         * Returns the raw JSON value of [allowedDomains].
         *
         * Unlike [allowedDomains], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("allowed_domains")
        @ExcludeMissing
        fun _allowedDomains(): JsonField<List<String>> = allowedDomains

        /**
         * Returns the raw JSON value of [contextSize].
         *
         * Unlike [contextSize], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("context_size")
        @ExcludeMissing
        fun _contextSize(): JsonField<ContextSize> = contextSize

        /**
         * Returns the raw JSON value of [location].
         *
         * Unlike [location], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("location") @ExcludeMissing fun _location(): JsonField<Location> = location

        /**
         * Returns the raw JSON value of [mode].
         *
         * Unlike [mode], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("mode") @ExcludeMissing fun _mode(): JsonField<Mode> = mode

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
                "context_size" to this.contextSize,
                "location" to this.location,
                "mode" to this.mode,
                "type" to this.type,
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
             * Returns a mutable builder for constructing an instance of [WebSearch].
             *
             * The following fields are required:
             * ```java
             * .contextSize()
             * .mode()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [WebSearch]. */
        class Builder internal constructor() {

            private var allowedDomains: JsonField<MutableList<String>>? = null
            private var contextSize: JsonField<ContextSize>? = null
            private var location: JsonField<Location>? = JsonNull.of()
            private var mode: JsonField<Mode>? = null
            private var type: JsonValue = JsonValue.from("web_search")
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(webSearch: WebSearch) = apply {
                allowedDomains = webSearch.allowedDomains.map { it.toMutableList() }
                contextSize = webSearch.contextSize
                location = webSearch.location
                mode = webSearch.mode
                type = webSearch.type
                additionalProperties = webSearch.additionalProperties.toMutableMap()
            }

            /** Allowed search domains, or `null` when the search is unrestricted. */
            fun allowedDomains(allowedDomains: List<String>?) =
                allowedDomains(JsonField.ofNullable(allowedDomains))

            /** Alias for calling [Builder.allowedDomains] with `allowedDomains.orElse(null)`. */
            fun allowedDomains(allowedDomains: Optional<List<String>>) =
                allowedDomains(allowedDomains.getOrNull())

            /**
             * Sets [Builder.allowedDomains] to an arbitrary JSON value.
             *
             * You should usually call [Builder.allowedDomains] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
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

            /** The amount of search context made available to the model. Defaults to `medium`. */
            fun contextSize(contextSize: ContextSize) = contextSize(JsonField.of(contextSize))

            /**
             * Sets [Builder.contextSize] to an arbitrary JSON value.
             *
             * You should usually call [Builder.contextSize] with a well-typed [ContextSize] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun contextSize(contextSize: JsonField<ContextSize>) = apply {
                this.contextSize = contextSize
            }

            /** Approximate location used to localize search results, if provided. */
            fun location(location: Location?) = location(JsonField.ofNullable(location))

            /** Alias for calling [Builder.location] with `location.orElse(null)`. */
            fun location(location: Optional<Location>) = location(location.getOrNull())

            /**
             * Sets [Builder.location] to an arbitrary JSON value.
             *
             * You should usually call [Builder.location] with a well-typed [Location] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun location(location: JsonField<Location>) = apply { this.location = location }

            /** The source used for web search results. */
            fun mode(mode: Mode) = mode(JsonField.of(mode))

            /**
             * Sets [Builder.mode] to an arbitrary JSON value.
             *
             * You should usually call [Builder.mode] with a well-typed [Mode] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun mode(mode: JsonField<Mode>) = apply { this.mode = mode }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("web_search")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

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
             * Returns an immutable instance of [WebSearch].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .contextSize()
             * .mode()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): WebSearch =
                WebSearch(
                    checkRequired("allowedDomains", allowedDomains ?: JsonNull.of()).map {
                        it.toImmutable()
                    },
                    checkRequired("contextSize", contextSize),
                    checkRequired("location", location),
                    checkRequired("mode", mode),
                    type,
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
        fun validate(): WebSearch = apply {
            if (validated) {
                return@apply
            }

            allowedDomains()
            contextSizeOrThrow().validate()
            location().ifPresent { it.validate() }
            modeOrThrow().validate()
            typeOrThrow()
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
            (allowedDomains.asKnown().getOrNull()?.size ?: 0) +
                (contextSize.asKnown().getOrNull()?.validity() ?: 0) +
                (location.asKnown().getOrNull()?.validity() ?: 0) +
                (mode.asKnown().getOrNull()?.validity() ?: 0) +
                type.let { if (it == JsonValue.from("web_search")) 1 else 0 }

        /** The amount of search context made available to the model. Defaults to `medium`. */
        class ContextSize @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val LOW = of("low")

                @JvmField val MEDIUM = of("medium")

                @JvmField val HIGH = of("high")

                @JvmStatic fun of(value: String) = ContextSize(JsonField.of(value))
            }

            /** An enum containing [ContextSize]'s known values. */
            enum class Known {
                LOW,
                MEDIUM,
                HIGH,
            }

            /**
             * An enum containing [ContextSize]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [ContextSize] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                LOW,
                MEDIUM,
                HIGH,
                /**
                 * An enum member indicating that [ContextSize] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    LOW -> Value.LOW
                    MEDIUM -> Value.MEDIUM
                    HIGH -> Value.HIGH
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws OpenAIInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    LOW -> Known.LOW
                    MEDIUM -> Known.MEDIUM
                    HIGH -> Known.HIGH
                    else -> throw OpenAIInvalidDataException("Unknown ContextSize: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws OpenAIInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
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
             * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): ContextSize = apply {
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

                return other is ContextSize && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /** Approximate location used to localize search results, if provided. */
        class Location
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val city: JsonField<String>,
            private val country: JsonField<String>,
            private val region: JsonField<String>,
            private val timezone: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("city") @ExcludeMissing city: JsonField<String> = JsonMissing.of(),
                @JsonProperty("country")
                @ExcludeMissing
                country: JsonField<String> = JsonMissing.of(),
                @JsonProperty("region")
                @ExcludeMissing
                region: JsonField<String> = JsonMissing.of(),
                @JsonProperty("timezone")
                @ExcludeMissing
                timezone: JsonField<String> = JsonMissing.of(),
            ) : this(city, country, region, timezone, mutableMapOf())

            /**
             * The city name. The schema requires this property. Returns empty if the JSON property
             * is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun city(): java.util.Optional<String> = city.getOptional("city")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun cityOrThrow(): String = city.getRequired("city")

            /**
             * The two-letter ISO country code, such as `US`. The schema requires this property.
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun country(): java.util.Optional<String> = country.getOptional("country")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun countryOrThrow(): String = country.getRequired("country")

            /**
             * The region or state name. The schema requires this property. Returns empty if the
             * JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun region(): java.util.Optional<String> = region.getOptional("region")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun regionOrThrow(): String = region.getRequired("region")

            /**
             * The IANA timezone, such as `America/Los_Angeles`. The schema requires this property.
             * Returns empty if the JSON property is missing or null.
             *
             * @throws OpenAIInvalidDataException if the value has an unexpected type.
             */
            fun timezone(): java.util.Optional<String> = timezone.getOptional("timezone")

            /**
             * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
             * invalid.
             */
            fun timezoneOrThrow(): String = timezone.getRequired("timezone")

            /**
             * Returns the raw JSON value of [city].
             *
             * Unlike [city], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("city") @ExcludeMissing fun _city(): JsonField<String> = city

            /**
             * Returns the raw JSON value of [country].
             *
             * Unlike [country], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("country") @ExcludeMissing fun _country(): JsonField<String> = country

            /**
             * Returns the raw JSON value of [region].
             *
             * Unlike [region], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("region") @ExcludeMissing fun _region(): JsonField<String> = region

            /**
             * Returns the raw JSON value of [timezone].
             *
             * Unlike [timezone], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("timezone") @ExcludeMissing fun _timezone(): JsonField<String> = timezone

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
                    "city" to this.city,
                    "country" to this.country,
                    "region" to this.region,
                    "timezone" to this.timezone,
                )

            @JvmSynthetic
            internal fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            @JsonAnyGetter
            @ExcludeMissing
            private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

            fun toBuilder() = Builder().from(this)

            companion object {

                /** Returns a mutable builder for constructing an instance of [Location]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Location]. */
            class Builder internal constructor() {

                private var city: JsonField<String>? = JsonNull.of()
                private var country: JsonField<String>? = JsonNull.of()
                private var region: JsonField<String>? = JsonNull.of()
                private var timezone: JsonField<String>? = JsonNull.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(location: Location) = apply {
                    city = location.city
                    country = location.country
                    region = location.region
                    timezone = location.timezone
                    additionalProperties = location.additionalProperties.toMutableMap()
                }

                /** The city name. */
                fun city(city: String?) = city(JsonField.ofNullable(city))

                /** Alias for calling [Builder.city] with `city.orElse(null)`. */
                fun city(city: Optional<String>) = city(city.getOrNull())

                /**
                 * Sets [Builder.city] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.city] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun city(city: JsonField<String>) = apply { this.city = city }

                /** The two-letter ISO country code, such as `US`. */
                fun country(country: String?) = country(JsonField.ofNullable(country))

                /** Alias for calling [Builder.country] with `country.orElse(null)`. */
                fun country(country: Optional<String>) = country(country.getOrNull())

                /**
                 * Sets [Builder.country] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.country] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun country(country: JsonField<String>) = apply { this.country = country }

                /** The region or state name. */
                fun region(region: String?) = region(JsonField.ofNullable(region))

                /** Alias for calling [Builder.region] with `region.orElse(null)`. */
                fun region(region: Optional<String>) = region(region.getOrNull())

                /**
                 * Sets [Builder.region] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.region] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun region(region: JsonField<String>) = apply { this.region = region }

                /** The IANA timezone, such as `America/Los_Angeles`. */
                fun timezone(timezone: String?) = timezone(JsonField.ofNullable(timezone))

                /** Alias for calling [Builder.timezone] with `timezone.orElse(null)`. */
                fun timezone(timezone: Optional<String>) = timezone(timezone.getOrNull())

                /**
                 * Sets [Builder.timezone] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.timezone] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun timezone(timezone: JsonField<String>) = apply { this.timezone = timezone }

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
                 * Returns an immutable instance of [Location].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Location =
                    Location(
                        checkRequired("city", city),
                        checkRequired("country", country),
                        checkRequired("region", region),
                        checkRequired("timezone", timezone),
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
            fun validate(): Location = apply {
                if (validated) {
                    return@apply
                }

                city()
                country()
                region()
                timezone()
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
                (if (city.asKnown().isPresent) 1 else 0) +
                    (if (country.asKnown().isPresent) 1 else 0) +
                    (if (region.asKnown().isPresent) 1 else 0) +
                    (if (timezone.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Location &&
                    city == other.city &&
                    country == other.country &&
                    region == other.region &&
                    timezone == other.timezone &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(city, country, region, timezone, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Location{city=$city, country=$country, region=$region, timezone=$timezone, additionalProperties=$additionalProperties}"
        }

        /** The source used for web search results. */
        class Mode @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val DISABLED = of("disabled")

                @JvmField val CACHED = of("cached")

                @JvmField val LIVE = of("live")

                @JvmStatic fun of(value: String) = Mode(JsonField.of(value))
            }

            /** An enum containing [Mode]'s known values. */
            enum class Known {
                DISABLED,
                CACHED,
                LIVE,
            }

            /**
             * An enum containing [Mode]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Mode] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                DISABLED,
                CACHED,
                LIVE,
                /** An enum member indicating that [Mode] was instantiated with an unknown value. */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    DISABLED -> Value.DISABLED
                    CACHED -> Value.CACHED
                    LIVE -> Value.LIVE
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws OpenAIInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    DISABLED -> Known.DISABLED
                    CACHED -> Known.CACHED
                    LIVE -> Known.LIVE
                    else -> throw OpenAIInvalidDataException("Unknown Mode: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws OpenAIInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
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
             * @throws OpenAIInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Mode = apply {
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

                return other is Mode && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is WebSearch &&
                allowedDomains == other.allowedDomains &&
                contextSize == other.contextSize &&
                location == other.location &&
                mode == other.mode &&
                type == other.type &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(allowedDomains, contextSize, location, mode, type, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "WebSearch{allowedDomains=$allowedDomains, contextSize=$contextSize, location=$location, mode=$mode, type=$type, additionalProperties=$additionalProperties}"
    }

    /** Browser use in an OpenAI-hosted session. */
    class ComputerUse
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val includeScreenshots: JsonField<Boolean>,
        private val type: JsonValue,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("include_screenshots")
            @ExcludeMissing
            includeScreenshots: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        ) : this(includeScreenshots, type, mutableMapOf())

        /**
         * Whether computer tool outputs include screenshots. The schema requires this property.
         * Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun includeScreenshots(): java.util.Optional<Boolean> =
            includeScreenshots.getOptional("include_screenshots")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun includeScreenshotsOrThrow(): Boolean =
            includeScreenshots.getRequired("include_screenshots")

        /**
         * The type of the object. Always `computer_use`. The schema requires this property. Returns
         * empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("computer_use")) ->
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
         * Returns the raw JSON value of [includeScreenshots].
         *
         * Unlike [includeScreenshots], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("include_screenshots")
        @ExcludeMissing
        fun _includeScreenshots(): JsonField<Boolean> = includeScreenshots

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
                "include_screenshots" to this.includeScreenshots,
                "type" to this.type,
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
             * Returns a mutable builder for constructing an instance of [ComputerUse].
             *
             * The following fields are required:
             * ```java
             * .includeScreenshots()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [ComputerUse]. */
        class Builder internal constructor() {

            private var includeScreenshots: JsonField<Boolean>? = null
            private var type: JsonValue = JsonValue.from("computer_use")
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(computerUse: ComputerUse) = apply {
                includeScreenshots = computerUse.includeScreenshots
                type = computerUse.type
                additionalProperties = computerUse.additionalProperties.toMutableMap()
            }

            /** Whether computer tool outputs include screenshots. */
            fun includeScreenshots(includeScreenshots: Boolean) =
                includeScreenshots(JsonField.of(includeScreenshots))

            /**
             * Sets [Builder.includeScreenshots] to an arbitrary JSON value.
             *
             * You should usually call [Builder.includeScreenshots] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun includeScreenshots(includeScreenshots: JsonField<Boolean>) = apply {
                this.includeScreenshots = includeScreenshots
            }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("computer_use")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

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
             * Returns an immutable instance of [ComputerUse].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .includeScreenshots()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): ComputerUse =
                ComputerUse(
                    checkRequired("includeScreenshots", includeScreenshots),
                    type,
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
        fun validate(): ComputerUse = apply {
            if (validated) {
                return@apply
            }

            includeScreenshotsOrThrow()
            typeOrThrow()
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
            (if (includeScreenshots.asKnown().isPresent) 1 else 0) +
                type.let { if (it == JsonValue.from("computer_use")) 1 else 0 }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ComputerUse &&
                includeScreenshots == other.includeScreenshots &&
                type == other.type &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(includeScreenshots, type, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "ComputerUse{includeScreenshots=$includeScreenshots, type=$type, additionalProperties=$additionalProperties}"
    }

    /** Enables notes in a project-owned memory store. */
    class Memory
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val instructions: JsonField<String>,
        private val storeId: JsonField<String>,
        private val type: JsonValue,
        private val memoryStoreId: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("instructions")
            @ExcludeMissing
            instructions: JsonField<String> = JsonMissing.of(),
            @JsonProperty("store_id") @ExcludeMissing storeId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            @JsonProperty("memory_store_id")
            @ExcludeMissing
            memoryStoreId: JsonField<String> = JsonMissing.of(),
        ) : this(instructions, storeId, type, memoryStoreId, mutableMapOf())

        /**
         * Additional instructions for this memory store. The schema requires this property. Returns
         * empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun instructions(): java.util.Optional<String> = instructions.getOptional("instructions")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun instructionsOrThrow(): String = instructions.getRequired("instructions")

        /**
         * Share an existing store in this project, or omit to create a store for the session. The
         * schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun storeId(): java.util.Optional<String> = storeId.getOptional("store_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun storeIdOrThrow(): String = storeId.getRequired("store_id")

        /**
         * The type of the object. Always `memory`. The schema requires this property. Returns empty
         * if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("memory")) ->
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
         * Deprecated response alias for `store_id`. Returns empty if the JSON property is missing
         * or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        @Deprecated("deprecated")
        fun memoryStoreId(): java.util.Optional<String> =
            memoryStoreId.getOptional("memory_store_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        @Deprecated("deprecated")
        fun memoryStoreIdOrThrow(): String = memoryStoreId.getRequired("memory_store_id")

        /**
         * Returns the raw JSON value of [instructions].
         *
         * Unlike [instructions], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("instructions")
        @ExcludeMissing
        fun _instructions(): JsonField<String> = instructions

        /**
         * Returns the raw JSON value of [storeId].
         *
         * Unlike [storeId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("store_id") @ExcludeMissing fun _storeId(): JsonField<String> = storeId

        /**
         * Returns the raw JSON value of [memoryStoreId].
         *
         * Unlike [memoryStoreId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @Deprecated("deprecated")
        @JsonProperty("memory_store_id")
        @ExcludeMissing
        fun _memoryStoreId(): JsonField<String> = memoryStoreId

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
                "instructions" to this.instructions,
                "store_id" to this.storeId,
                "type" to this.type,
                "memory_store_id" to this.memoryStoreId,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Memory]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Memory]. */
        class Builder internal constructor() {

            private var instructions: JsonField<String>? = JsonNull.of()
            private var storeId: JsonField<String>? = JsonNull.of()
            private var type: JsonValue = JsonValue.from("memory")
            private var memoryStoreId: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(memory: Memory) = apply {
                instructions = memory.instructions
                storeId = memory.storeId
                type = memory.type
                memoryStoreId = memory.memoryStoreId
                additionalProperties = memory.additionalProperties.toMutableMap()
            }

            /** Additional instructions for this memory store. */
            fun instructions(instructions: String?) =
                instructions(JsonField.ofNullable(instructions))

            /** Alias for calling [Builder.instructions] with `instructions.orElse(null)`. */
            fun instructions(instructions: Optional<String>) =
                instructions(instructions.getOrNull())

            /**
             * Sets [Builder.instructions] to an arbitrary JSON value.
             *
             * You should usually call [Builder.instructions] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun instructions(instructions: JsonField<String>) = apply {
                this.instructions = instructions
            }

            /**
             * Share an existing store in this project, or omit to create a store for the session.
             */
            fun storeId(storeId: String?) = storeId(JsonField.ofNullable(storeId))

            /** Alias for calling [Builder.storeId] with `storeId.orElse(null)`. */
            fun storeId(storeId: Optional<String>) = storeId(storeId.getOrNull())

            /**
             * Sets [Builder.storeId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.storeId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun storeId(storeId: JsonField<String>) = apply { this.storeId = storeId }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("memory")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

            /** Deprecated response alias for `store_id`. */
            @Deprecated("deprecated")
            fun memoryStoreId(memoryStoreId: String?) =
                memoryStoreId(JsonField.ofNullable(memoryStoreId))

            /** Alias for calling [Builder.memoryStoreId] with `memoryStoreId.orElse(null)`. */
            @Deprecated("deprecated")
            fun memoryStoreId(memoryStoreId: Optional<String>) =
                memoryStoreId(memoryStoreId.getOrNull())

            /**
             * Sets [Builder.memoryStoreId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.memoryStoreId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            @Deprecated("deprecated")
            fun memoryStoreId(memoryStoreId: JsonField<String>) = apply {
                this.memoryStoreId = memoryStoreId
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
             * Returns an immutable instance of [Memory].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Memory =
                Memory(
                    checkRequired("instructions", instructions),
                    checkRequired("storeId", storeId),
                    type,
                    memoryStoreId,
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
        fun validate(): Memory = apply {
            if (validated) {
                return@apply
            }

            instructions()
            storeId()
            typeOrThrow()
            memoryStoreId()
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
            (if (instructions.asKnown().isPresent) 1 else 0) +
                (if (storeId.asKnown().isPresent) 1 else 0) +
                type.let { if (it == JsonValue.from("memory")) 1 else 0 } +
                (if (memoryStoreId.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Memory &&
                instructions == other.instructions &&
                storeId == other.storeId &&
                type == other.type &&
                memoryStoreId == other.memoryStoreId &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(instructions, storeId, type, memoryStoreId, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Memory{instructions=$instructions, storeId=$storeId, type=$type, memoryStoreId=$memoryStoreId, additionalProperties=$additionalProperties}"
    }

    /** Search, list, and read indexed session history. */
    class History
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val storeId: JsonField<String>,
        private val type: JsonValue,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("store_id") @ExcludeMissing storeId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        ) : this(storeId, type, mutableMapOf())

        /**
         * The schema requires this property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun storeId(): java.util.Optional<String> = storeId.getOptional("store_id")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun storeIdOrThrow(): String = storeId.getRequired("store_id")

        /**
         * The type of the object. Always `history`. The schema requires this property. Returns
         * empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun type(): java.util.Optional<JsonValue> {
            val raw = type
            return when {
                raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                !(raw == JsonValue.from("history")) ->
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
         * Returns the raw JSON value of [storeId].
         *
         * Unlike [storeId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("store_id") @ExcludeMissing fun _storeId(): JsonField<String> = storeId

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
                "store_id" to this.storeId,
                "type" to this.type,
            )

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [History]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [History]. */
        class Builder internal constructor() {

            private var storeId: JsonField<String>? = JsonNull.of()
            private var type: JsonValue = JsonValue.from("history")
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(history: History) = apply {
                storeId = history.storeId
                type = history.type
                additionalProperties = history.additionalProperties.toMutableMap()
            }

            fun storeId(storeId: String?) = storeId(JsonField.ofNullable(storeId))

            /** Alias for calling [Builder.storeId] with `storeId.orElse(null)`. */
            fun storeId(storeId: Optional<String>) = storeId(storeId.getOrNull())

            /**
             * Sets [Builder.storeId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.storeId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun storeId(storeId: JsonField<String>) = apply { this.storeId = storeId }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("history")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonValue) = apply { this.type = type }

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
             * Returns an immutable instance of [History].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): History =
                History(
                    checkRequired("storeId", storeId),
                    type,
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
        fun validate(): History = apply {
            if (validated) {
                return@apply
            }

            storeId()
            typeOrThrow()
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
            (if (storeId.asKnown().isPresent) 1 else 0) +
                type.let { if (it == JsonValue.from("history")) 1 else 0 }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is History &&
                storeId == other.storeId &&
                type == other.type &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(storeId, type, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "History{storeId=$storeId, type=$type, additionalProperties=$additionalProperties}"
    }
}
