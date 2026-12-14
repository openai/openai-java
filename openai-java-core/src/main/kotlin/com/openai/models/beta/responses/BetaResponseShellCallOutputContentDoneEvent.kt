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

/** A streaming event that indicated shell call output was completed. */
class BetaResponseShellCallOutputContentDoneEvent
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val commandIndex: JsonField<Long>,
    private val itemId: JsonField<String>,
    private val output: JsonField<List<Output>>,
    private val outputIndex: JsonField<Long>,
    private val sequenceNumber: JsonField<Long>,
    private val type: JsonValue,
    private val agent: JsonField<Agent>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("command_index")
        @ExcludeMissing
        commandIndex: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("item_id") @ExcludeMissing itemId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("output") @ExcludeMissing output: JsonField<List<Output>> = JsonMissing.of(),
        @JsonProperty("output_index")
        @ExcludeMissing
        outputIndex: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("sequence_number")
        @ExcludeMissing
        sequenceNumber: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("agent") @ExcludeMissing agent: JsonField<Agent> = JsonMissing.of(),
    ) : this(
        commandIndex,
        itemId,
        output.map { it.toImmutable() },
        outputIndex,
        sequenceNumber,
        type,
        agent,
        mutableMapOf(),
    )

    /**
     * The index of the shell command that produced output. The schema requires this property.
     * Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun commandIndex(): java.util.Optional<Long> = commandIndex.getOptional("command_index")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun commandIndexOrThrow(): Long = commandIndex.getRequired("command_index")

    /**
     * The ID of the output item that was updated. The schema requires this property. Returns empty
     * if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun itemId(): java.util.Optional<String> = itemId.getOptional("item_id")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun itemIdOrThrow(): String = itemId.getRequired("item_id")

    /**
     * The output contents emitted for the shell command. The schema requires this property. Returns
     * empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun output(): java.util.Optional<List<Output>> = output.getOptional("output")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun outputOrThrow(): List<Output> = output.getRequired("output")

    /**
     * The index of the output item that was updated. The schema requires this property. Returns
     * empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun outputIndex(): java.util.Optional<Long> = outputIndex.getOptional("output_index")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun outputIndexOrThrow(): Long = outputIndex.getRequired("output_index")

    /**
     * The sequence number of the event that was emitted. The schema requires this property. Returns
     * empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun sequenceNumber(): java.util.Optional<Long> = sequenceNumber.getOptional("sequence_number")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun sequenceNumberOrThrow(): Long = sequenceNumber.getRequired("sequence_number")

    /**
     * The type of the event, always `response.shell_call_output_content.done`. The schema requires
     * this property. Returns empty if the JSON property is missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun type(): java.util.Optional<JsonValue> {
        val raw = type
        return when {
            raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
            !(raw == JsonValue.from("response.shell_call_output_content.done")) ->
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
     * The agent that owns this multi-agent streaming event. Returns empty if the JSON property is
     * missing or null.
     *
     * @throws OpenAIInvalidDataException if the value has an unexpected type.
     */
    fun agent(): java.util.Optional<Agent> = agent.getOptional("agent")

    /**
     * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or invalid.
     */
    fun agentOrThrow(): Agent = agent.getRequired("agent")

    /**
     * Returns the raw JSON value of [commandIndex].
     *
     * Unlike [commandIndex], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("command_index")
    @ExcludeMissing
    fun _commandIndex(): JsonField<Long> = commandIndex

    /**
     * Returns the raw JSON value of [itemId].
     *
     * Unlike [itemId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("item_id") @ExcludeMissing fun _itemId(): JsonField<String> = itemId

    /**
     * Returns the raw JSON value of [output].
     *
     * Unlike [output], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("output") @ExcludeMissing fun _output(): JsonField<List<Output>> = output

    /**
     * Returns the raw JSON value of [outputIndex].
     *
     * Unlike [outputIndex], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("output_index") @ExcludeMissing fun _outputIndex(): JsonField<Long> = outputIndex

    /**
     * Returns the raw JSON value of [sequenceNumber].
     *
     * Unlike [sequenceNumber], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sequence_number")
    @ExcludeMissing
    fun _sequenceNumber(): JsonField<Long> = sequenceNumber

    /**
     * Returns the raw JSON value of [agent].
     *
     * Unlike [agent], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("agent") @ExcludeMissing fun _agent(): JsonField<Agent> = agent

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
            "command_index" to this.commandIndex,
            "item_id" to this.itemId,
            "output" to this.output,
            "output_index" to this.outputIndex,
            "sequence_number" to this.sequenceNumber,
            "type" to this.type,
            "agent" to this.agent,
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
         * [BetaResponseShellCallOutputContentDoneEvent].
         *
         * The following fields are required:
         * ```java
         * .commandIndex()
         * .itemId()
         * .output()
         * .outputIndex()
         * .sequenceNumber()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaResponseShellCallOutputContentDoneEvent]. */
    class Builder internal constructor() {

        private var commandIndex: JsonField<Long>? = null
        private var itemId: JsonField<String>? = null
        private var output: JsonField<MutableList<Output>>? = null
        private var outputIndex: JsonField<Long>? = null
        private var sequenceNumber: JsonField<Long>? = null
        private var type: JsonValue = JsonValue.from("response.shell_call_output_content.done")
        private var agent: JsonField<Agent> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaResponseShellCallOutputContentDoneEvent: BetaResponseShellCallOutputContentDoneEvent
        ) = apply {
            commandIndex = betaResponseShellCallOutputContentDoneEvent.commandIndex
            itemId = betaResponseShellCallOutputContentDoneEvent.itemId
            output = betaResponseShellCallOutputContentDoneEvent.output.map { it.toMutableList() }
            outputIndex = betaResponseShellCallOutputContentDoneEvent.outputIndex
            sequenceNumber = betaResponseShellCallOutputContentDoneEvent.sequenceNumber
            type = betaResponseShellCallOutputContentDoneEvent.type
            agent = betaResponseShellCallOutputContentDoneEvent.agent
            additionalProperties =
                betaResponseShellCallOutputContentDoneEvent.additionalProperties.toMutableMap()
        }

        /** The index of the shell command that produced output. */
        fun commandIndex(commandIndex: Long) = commandIndex(JsonField.of(commandIndex))

        /**
         * Sets [Builder.commandIndex] to an arbitrary JSON value.
         *
         * You should usually call [Builder.commandIndex] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun commandIndex(commandIndex: JsonField<Long>) = apply { this.commandIndex = commandIndex }

        /** The ID of the output item that was updated. */
        fun itemId(itemId: String) = itemId(JsonField.of(itemId))

        /**
         * Sets [Builder.itemId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.itemId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun itemId(itemId: JsonField<String>) = apply { this.itemId = itemId }

        /** The output contents emitted for the shell command. */
        fun output(output: List<Output>) = output(JsonField.of(output))

        /**
         * Sets [Builder.output] to an arbitrary JSON value.
         *
         * You should usually call [Builder.output] with a well-typed `List<Output>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun output(output: JsonField<List<Output>>) = apply {
            this.output = output.map { it.toMutableList() }
        }

        /**
         * Adds a single [Output] to [Builder.output].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addOutput(output: Output) = apply {
            this.output =
                (this.output ?: JsonField.of(mutableListOf())).also {
                    checkKnown("output", it).add(output)
                }
        }

        /** The index of the output item that was updated. */
        fun outputIndex(outputIndex: Long) = outputIndex(JsonField.of(outputIndex))

        /**
         * Sets [Builder.outputIndex] to an arbitrary JSON value.
         *
         * You should usually call [Builder.outputIndex] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun outputIndex(outputIndex: JsonField<Long>) = apply { this.outputIndex = outputIndex }

        /** The sequence number of the event that was emitted. */
        fun sequenceNumber(sequenceNumber: Long) = sequenceNumber(JsonField.of(sequenceNumber))

        /**
         * Sets [Builder.sequenceNumber] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sequenceNumber] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun sequenceNumber(sequenceNumber: JsonField<Long>) = apply {
            this.sequenceNumber = sequenceNumber
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("response.shell_call_output_content.done")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** The agent that owns this multi-agent streaming event. */
        fun agent(agent: Agent) = agent(JsonField.of(agent))

        /**
         * Sets [Builder.agent] to an arbitrary JSON value.
         *
         * You should usually call [Builder.agent] with a well-typed [Agent] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun agent(agent: JsonField<Agent>) = apply { this.agent = agent }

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
         * Returns an immutable instance of [BetaResponseShellCallOutputContentDoneEvent].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .commandIndex()
         * .itemId()
         * .output()
         * .outputIndex()
         * .sequenceNumber()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaResponseShellCallOutputContentDoneEvent =
            BetaResponseShellCallOutputContentDoneEvent(
                checkRequired("commandIndex", commandIndex),
                checkRequired("itemId", itemId),
                checkRequired("output", output).map { it.toImmutable() },
                checkRequired("outputIndex", outputIndex),
                checkRequired("sequenceNumber", sequenceNumber),
                type,
                agent,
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
    fun validate(): BetaResponseShellCallOutputContentDoneEvent = apply {
        if (validated) {
            return@apply
        }

        commandIndexOrThrow()
        itemIdOrThrow()
        outputOrThrow().forEach { it.validate() }
        outputIndexOrThrow()
        sequenceNumberOrThrow()
        typeOrThrow()
        agent().ifPresent { it.validate() }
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
        (if (commandIndex.asKnown().isPresent) 1 else 0) +
            (if (itemId.asKnown().isPresent) 1 else 0) +
            (output.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (outputIndex.asKnown().isPresent) 1 else 0) +
            (if (sequenceNumber.asKnown().isPresent) 1 else 0) +
            type.let {
                if (it == JsonValue.from("response.shell_call_output_content.done")) 1 else 0
            } +
            (agent.asKnown().getOrNull()?.validity() ?: 0)

    /** The content of a shell tool call output that was emitted. */
    class Output
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val outcome: JsonField<Outcome>,
        private val stderr: JsonField<String>,
        private val stdout: JsonField<String>,
        private val createdBy: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("outcome") @ExcludeMissing outcome: JsonField<Outcome> = JsonMissing.of(),
            @JsonProperty("stderr") @ExcludeMissing stderr: JsonField<String> = JsonMissing.of(),
            @JsonProperty("stdout") @ExcludeMissing stdout: JsonField<String> = JsonMissing.of(),
            @JsonProperty("created_by")
            @ExcludeMissing
            createdBy: JsonField<String> = JsonMissing.of(),
        ) : this(outcome, stderr, stdout, createdBy, mutableMapOf())

        /**
         * Represents either an exit outcome (with an exit code) or a timeout outcome for a shell
         * call output chunk. The schema requires this property. Returns empty if the JSON property
         * is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun outcome(): java.util.Optional<Outcome> = outcome.getOptional("outcome")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun outcomeOrThrow(): Outcome = outcome.getRequired("outcome")

        /**
         * The standard error output that was captured. The schema requires this property. Returns
         * empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun stderr(): java.util.Optional<String> = stderr.getOptional("stderr")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun stderrOrThrow(): String = stderr.getRequired("stderr")

        /**
         * The standard output that was captured. The schema requires this property. Returns empty
         * if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun stdout(): java.util.Optional<String> = stdout.getOptional("stdout")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun stdoutOrThrow(): String = stdout.getRequired("stdout")

        /**
         * The identifier of the actor that created the item. Returns empty if the JSON property is
         * missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun createdBy(): java.util.Optional<String> = createdBy.getOptional("created_by")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun createdByOrThrow(): String = createdBy.getRequired("created_by")

        /**
         * Returns the raw JSON value of [outcome].
         *
         * Unlike [outcome], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("outcome") @ExcludeMissing fun _outcome(): JsonField<Outcome> = outcome

        /**
         * Returns the raw JSON value of [stderr].
         *
         * Unlike [stderr], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("stderr") @ExcludeMissing fun _stderr(): JsonField<String> = stderr

        /**
         * Returns the raw JSON value of [stdout].
         *
         * Unlike [stdout], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("stdout") @ExcludeMissing fun _stdout(): JsonField<String> = stdout

        /**
         * Returns the raw JSON value of [createdBy].
         *
         * Unlike [createdBy], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("created_by") @ExcludeMissing fun _createdBy(): JsonField<String> = createdBy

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
                "outcome" to this.outcome,
                "stderr" to this.stderr,
                "stdout" to this.stdout,
                "created_by" to this.createdBy,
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
             * Returns a mutable builder for constructing an instance of [Output].
             *
             * The following fields are required:
             * ```java
             * .outcome()
             * .stderr()
             * .stdout()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Output]. */
        class Builder internal constructor() {

            private var outcome: JsonField<Outcome>? = null
            private var stderr: JsonField<String>? = null
            private var stdout: JsonField<String>? = null
            private var createdBy: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(output: Output) = apply {
                outcome = output.outcome
                stderr = output.stderr
                stdout = output.stdout
                createdBy = output.createdBy
                additionalProperties = output.additionalProperties.toMutableMap()
            }

            /**
             * Represents either an exit outcome (with an exit code) or a timeout outcome for a
             * shell call output chunk.
             */
            fun outcome(outcome: Outcome) = outcome(JsonField.of(outcome))

            /**
             * Sets [Builder.outcome] to an arbitrary JSON value.
             *
             * You should usually call [Builder.outcome] with a well-typed [Outcome] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun outcome(outcome: JsonField<Outcome>) = apply { this.outcome = outcome }

            /** Alias for calling [outcome] with `Outcome.ofTimeout()`. */
            fun outcomeTimeout() = outcome(Outcome.ofTimeout())

            /** Alias for calling [outcome] with `Outcome.ofExit(exit)`. */
            fun outcome(exit: Outcome.Exit) = outcome(Outcome.ofExit(exit))

            /**
             * Alias for calling [outcome] with the following:
             * ```java
             * Outcome.Exit.builder()
             *     .exitCode(exitCode)
             *     .build()
             * ```
             */
            fun exitOutcome(exitCode: Long) =
                outcome(Outcome.Exit.builder().exitCode(exitCode).build())

            /** The standard error output that was captured. */
            fun stderr(stderr: String) = stderr(JsonField.of(stderr))

            /**
             * Sets [Builder.stderr] to an arbitrary JSON value.
             *
             * You should usually call [Builder.stderr] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun stderr(stderr: JsonField<String>) = apply { this.stderr = stderr }

            /** The standard output that was captured. */
            fun stdout(stdout: String) = stdout(JsonField.of(stdout))

            /**
             * Sets [Builder.stdout] to an arbitrary JSON value.
             *
             * You should usually call [Builder.stdout] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun stdout(stdout: JsonField<String>) = apply { this.stdout = stdout }

            /** The identifier of the actor that created the item. */
            fun createdBy(createdBy: String) = createdBy(JsonField.of(createdBy))

            /**
             * Sets [Builder.createdBy] to an arbitrary JSON value.
             *
             * You should usually call [Builder.createdBy] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun createdBy(createdBy: JsonField<String>) = apply { this.createdBy = createdBy }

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
             * Returns an immutable instance of [Output].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .outcome()
             * .stderr()
             * .stdout()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Output =
                Output(
                    checkRequired("outcome", outcome),
                    checkRequired("stderr", stderr),
                    checkRequired("stdout", stdout),
                    createdBy,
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
        fun validate(): Output = apply {
            if (validated) {
                return@apply
            }

            outcomeOrThrow().validate()
            stderrOrThrow()
            stdoutOrThrow()
            createdBy()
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
            (outcome.asKnown().getOrNull()?.validity() ?: 0) +
                (if (stderr.asKnown().isPresent) 1 else 0) +
                (if (stdout.asKnown().isPresent) 1 else 0) +
                (if (createdBy.asKnown().isPresent) 1 else 0)

        /**
         * Represents either an exit outcome (with an exit code) or a timeout outcome for a shell
         * call output chunk.
         */
        @JsonDeserialize(using = Outcome.Deserializer::class)
        @JsonSerialize(using = Outcome.Serializer::class)
        class Outcome
        private constructor(
            private val timeout: JsonValue? = null,
            private val exit: Exit? = null,
            private val _json: JsonValue? = null,
        ) {

            /** Indicates that the shell call exceeded its configured time limit. */
            fun timeout(): Optional<JsonValue> = Optional.ofNullable(timeout)

            /** Indicates that the shell commands finished and returned an exit code. */
            fun exit(): Optional<Exit> = Optional.ofNullable(exit)

            fun isTimeout(): Boolean = timeout != null

            fun isExit(): Boolean = exit != null

            /** Indicates that the shell call exceeded its configured time limit. */
            fun asTimeout(): JsonValue = timeout.getOrThrow("timeout")

            /** Indicates that the shell commands finished and returned an exit code. */
            fun asExit(): Exit = exit.getOrThrow("exit")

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
             * Optional<String> result = outcome.accept(new Outcome.Visitor<Optional<String>>() {
             *     @Override
             *     public Optional<String> visitTimeout(JsonValue timeout) {
             *         return Optional.of(timeout.toString());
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
                    timeout != null -> visitor.visitTimeout(timeout)
                    exit != null -> visitor.visitExit(exit)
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
            fun validate(): Outcome = apply {
                if (validated) {
                    return@apply
                }

                accept(
                    object : Visitor<Unit> {
                        override fun visitTimeout(timeout: JsonValue) {
                            timeout.let {
                                if (it != JsonValue.from(mapOf("type" to "timeout"))) {
                                    throw OpenAIInvalidDataException(
                                        "'timeout' is invalid, received $it"
                                    )
                                }
                            }
                        }

                        override fun visitExit(exit: Exit) {
                            exit.validate()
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
                        override fun visitTimeout(timeout: JsonValue) =
                            timeout.let {
                                if (it == JsonValue.from(mapOf("type" to "timeout"))) 1 else 0
                            }

                        override fun visitExit(exit: Exit) = exit.validity()

                        override fun unknown(json: JsonValue?) = 0
                    }
                )

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Outcome &&
                    timeout == other.timeout &&
                    exit == other.exit &&
                    (timeout != null || exit != null || _json == other._json)
            }

            override fun hashCode(): Int =
                if (timeout == null && exit == null) Objects.hash(_json)
                else Objects.hash(timeout, exit)

            override fun toString(): String =
                when {
                    timeout != null -> "Outcome{timeout=$timeout}"
                    exit != null -> "Outcome{exit=$exit}"
                    _json != null -> "Outcome{_unknown=$_json}"
                    else -> throw IllegalStateException("Invalid Outcome")
                }

            companion object {

                /** Indicates that the shell call exceeded its configured time limit. */
                @JvmStatic
                fun ofTimeout() = Outcome(timeout = JsonValue.from(mapOf("type" to "timeout")))

                /** Indicates that the shell commands finished and returned an exit code. */
                @JvmStatic fun ofExit(exit: Exit) = Outcome(exit = exit)
            }

            /**
             * An interface that defines how to map each variant of [Outcome] to a value of type
             * [T].
             */
            interface Visitor<out T> {

                /** Indicates that the shell call exceeded its configured time limit. */
                fun visitTimeout(timeout: JsonValue): T = unknown(JsonValue.from(timeout))

                /** Indicates that the shell commands finished and returned an exit code. */
                fun visitExit(exit: Exit): T = unknown(JsonValue.from(exit))

                /**
                 * Maps an unknown variant of [Outcome] to a value of type [T].
                 *
                 * An instance of [Outcome] can contain an unknown variant if it was deserialized
                 * from data that doesn't match any known variant. For example, if the SDK is on an
                 * older version than the API, then the API may respond with new variants that the
                 * SDK is unaware of.
                 *
                 * Unhandled known JSON variants reach this method as JSON values.
                 *
                 * @throws OpenAIInvalidDataException in the default implementation.
                 */
                fun unknown(json: JsonValue?): T {
                    throw OpenAIInvalidDataException("Unknown Outcome")
                }
            }

            internal class Deserializer : BaseDeserializer<Outcome>(Outcome::class) {

                override fun ObjectCodec.deserialize(node: JsonNode): Outcome {
                    val json = JsonValue.fromJsonNode(node)
                    val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                    when (type) {
                        "timeout" -> {
                            return tryDeserialize(node, jacksonTypeRef<JsonValue>())
                                ?.let { Outcome(timeout = it, _json = json) }
                                ?.takeIf { it.isValid() } ?: Outcome(_json = json)
                        }
                        "exit" -> {
                            return tryDeserialize(node, jacksonTypeRef<Exit>())?.let {
                                Outcome(exit = it, _json = json)
                            } ?: Outcome(_json = json)
                        }
                    }

                    return Outcome(_json = json)
                }
            }

            internal class Serializer : BaseSerializer<Outcome>(Outcome::class) {

                override fun serialize(
                    value: Outcome,
                    generator: JsonGenerator,
                    provider: SerializerProvider,
                ) {
                    when {
                        value.timeout != null -> generator.writeObject(value.timeout)
                        value.exit != null -> generator.writeObject(value.exit)
                        value._json != null -> generator.writeObject(value._json)
                        else -> throw IllegalStateException("Invalid Outcome")
                    }
                }
            }

            /** Indicates that the shell commands finished and returned an exit code. */
            class Exit
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val exitCode: JsonField<Long>,
                private val type: JsonValue,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("exit_code")
                    @ExcludeMissing
                    exitCode: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
                ) : this(exitCode, type, mutableMapOf())

                /**
                 * Exit code from the shell process. The schema requires this property. Returns
                 * empty if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun exitCode(): java.util.Optional<Long> = exitCode.getOptional("exit_code")

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun exitCodeOrThrow(): Long = exitCode.getRequired("exit_code")

                /**
                 * The outcome type. Always `exit`. The schema requires this property. Returns empty
                 * if the JSON property is missing or null.
                 *
                 * @throws OpenAIInvalidDataException if the value has an unexpected type.
                 */
                fun type(): java.util.Optional<JsonValue> {
                    val raw = type
                    return when {
                        raw.isMissing() || raw.isNull() -> java.util.Optional.empty()
                        !(raw == JsonValue.from("exit")) ->
                            throw OpenAIInvalidDataException("`type` is invalid")
                        else -> java.util.Optional.of(raw)
                    }
                }

                /**
                 * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null,
                 * or invalid.
                 */
                fun typeOrThrow(): JsonValue = type().orElseGet { type.getRequired("type") }

                @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<JsonValue> = type

                /**
                 * Returns the raw JSON value of [exitCode].
                 *
                 * Unlike [exitCode], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("exit_code")
                @ExcludeMissing
                fun _exitCode(): JsonField<Long> = exitCode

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
                        "exit_code" to this.exitCode,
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
                     * Returns a mutable builder for constructing an instance of [Exit].
                     *
                     * The following fields are required:
                     * ```java
                     * .exitCode()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Exit]. */
                class Builder internal constructor() {

                    private var exitCode: JsonField<Long>? = null
                    private var type: JsonValue = JsonValue.from("exit")
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(exit: Exit) = apply {
                        exitCode = exit.exitCode
                        type = exit.type
                        additionalProperties = exit.additionalProperties.toMutableMap()
                    }

                    /** Exit code from the shell process. */
                    fun exitCode(exitCode: Long) = exitCode(JsonField.of(exitCode))

                    /**
                     * Sets [Builder.exitCode] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.exitCode] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun exitCode(exitCode: JsonField<Long>) = apply { this.exitCode = exitCode }

                    /**
                     * Sets the field to an arbitrary JSON value.
                     *
                     * It is usually unnecessary to call this method because the field defaults to
                     * the following:
                     * ```java
                     * JsonValue.from("exit")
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
                     * Returns an immutable instance of [Exit].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .exitCode()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Exit =
                        Exit(
                            checkRequired("exitCode", exitCode),
                            type,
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
                fun validate(): Exit = apply {
                    if (validated) {
                        return@apply
                    }

                    exitCodeOrThrow()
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
                    (if (exitCode.asKnown().isPresent) 1 else 0) +
                        type.let { if (it == JsonValue.from("exit")) 1 else 0 }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Exit &&
                        exitCode == other.exitCode &&
                        type == other.type &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(exitCode, type, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Exit{exitCode=$exitCode, type=$type, additionalProperties=$additionalProperties}"
            }
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Output &&
                outcome == other.outcome &&
                stderr == other.stderr &&
                stdout == other.stdout &&
                createdBy == other.createdBy &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(outcome, stderr, stdout, createdBy, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Output{outcome=$outcome, stderr=$stderr, stdout=$stdout, createdBy=$createdBy, additionalProperties=$additionalProperties}"
    }

    /** The agent that owns this multi-agent streaming event. */
    class Agent
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val agentName: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("agent_name")
            @ExcludeMissing
            agentName: JsonField<String> = JsonMissing.of()
        ) : this(agentName, mutableMapOf())

        /**
         * The canonical name of the agent that produced this item. The schema requires this
         * property. Returns empty if the JSON property is missing or null.
         *
         * @throws OpenAIInvalidDataException if the value has an unexpected type.
         */
        fun agentName(): java.util.Optional<String> = agentName.getOptional("agent_name")

        /**
         * Returns the value or throws [OpenAIInvalidDataException] if it is missing, null, or
         * invalid.
         */
        fun agentNameOrThrow(): String = agentName.getRequired("agent_name")

        /**
         * Returns the raw JSON value of [agentName].
         *
         * Unlike [agentName], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("agent_name") @ExcludeMissing fun _agentName(): JsonField<String> = agentName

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
            collectAllProperties(additionalProperties, "agent_name" to this.agentName)

        @JvmSynthetic
        internal fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        @JsonAnyGetter
        @ExcludeMissing
        private fun additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [Agent].
             *
             * The following fields are required:
             * ```java
             * .agentName()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Agent]. */
        class Builder internal constructor() {

            private var agentName: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(agent: Agent) = apply {
                agentName = agent.agentName
                additionalProperties = agent.additionalProperties.toMutableMap()
            }

            /** The canonical name of the agent that produced this item. */
            fun agentName(agentName: String) = agentName(JsonField.of(agentName))

            /**
             * Sets [Builder.agentName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.agentName] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun agentName(agentName: JsonField<String>) = apply { this.agentName = agentName }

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
             * Returns an immutable instance of [Agent].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .agentName()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Agent =
                Agent(checkRequired("agentName", agentName), additionalProperties.toMutableMap())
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
        fun validate(): Agent = apply {
            if (validated) {
                return@apply
            }

            agentNameOrThrow()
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
        @JvmSynthetic internal fun validity(): Int = (if (agentName.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Agent &&
                agentName == other.agentName &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(agentName, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Agent{agentName=$agentName, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaResponseShellCallOutputContentDoneEvent &&
            commandIndex == other.commandIndex &&
            itemId == other.itemId &&
            output == other.output &&
            outputIndex == other.outputIndex &&
            sequenceNumber == other.sequenceNumber &&
            type == other.type &&
            agent == other.agent &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            commandIndex,
            itemId,
            output,
            outputIndex,
            sequenceNumber,
            type,
            agent,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaResponseShellCallOutputContentDoneEvent{commandIndex=$commandIndex, itemId=$itemId, output=$output, outputIndex=$outputIndex, sequenceNumber=$sequenceNumber, type=$type, agent=$agent, additionalProperties=$additionalProperties}"
}
