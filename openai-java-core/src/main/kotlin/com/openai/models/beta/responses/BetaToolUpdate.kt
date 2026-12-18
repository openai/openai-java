// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.openai.core.BaseDeserializer
import com.openai.core.BaseSerializer
import com.openai.core.JsonValue
import com.openai.core.getOrThrow
import com.openai.errors.OpenAIInvalidDataException
import java.util.Objects
import java.util.Optional

@JsonDeserialize(using = BetaToolUpdate.Deserializer::class)
@JsonSerialize(using = BetaToolUpdate.Serializer::class)
class BetaToolUpdate
private constructor(
    private val replaceTool: BetaReplaceToolUpdate? = null,
    private val incrementalTool: BetaIncrementalToolUpdate? = null,
    private val _json: JsonValue? = null,
) {

    fun replaceTool(): Optional<BetaReplaceToolUpdate> = Optional.ofNullable(replaceTool)

    fun incrementalTool(): Optional<BetaIncrementalToolUpdate> =
        Optional.ofNullable(incrementalTool)

    fun isReplaceTool(): Boolean = replaceTool != null

    fun isIncrementalTool(): Boolean = incrementalTool != null

    fun asReplaceTool(): BetaReplaceToolUpdate = replaceTool.getOrThrow("replaceTool")

    fun asIncrementalTool(): BetaIncrementalToolUpdate =
        incrementalTool.getOrThrow("incrementalTool")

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
     * Optional<String> result = betaToolUpdate.accept(new BetaToolUpdate.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitReplaceTool(BetaReplaceToolUpdate replaceTool) {
     *         return Optional.of(replaceTool.toString());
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
            replaceTool != null -> visitor.visitReplaceTool(replaceTool)
            incrementalTool != null -> visitor.visitIncrementalTool(incrementalTool)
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
    fun validate(): BetaToolUpdate = apply {
        if (validated) {
            return@apply
        }

        when {
            replaceTool != null -> replaceTool.validate()
            incrementalTool != null -> incrementalTool.validate()
            else -> throw OpenAIInvalidDataException("Unknown BetaToolUpdate")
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
        when {
            replaceTool != null -> replaceTool.validity()
            incrementalTool != null -> incrementalTool.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaToolUpdate &&
            replaceTool == other.replaceTool &&
            incrementalTool == other.incrementalTool &&
            (replaceTool != null || incrementalTool != null || _json == other._json)
    }

    override fun hashCode(): Int =
        if (replaceTool == null && incrementalTool == null) Objects.hash(_json)
        else Objects.hash(replaceTool, incrementalTool)

    override fun toString(): String =
        when {
            replaceTool != null -> "BetaToolUpdate{replaceTool=$replaceTool}"
            incrementalTool != null -> "BetaToolUpdate{incrementalTool=$incrementalTool}"
            _json != null -> "BetaToolUpdate{_unknown=<redacted>}"
            else -> throw IllegalStateException("Invalid BetaToolUpdate")
        }

    companion object {

        @JvmStatic
        fun ofReplaceTool(replaceTool: BetaReplaceToolUpdate): BetaToolUpdate {
            val extra: Map<String, JsonValue?> = replaceTool._additionalProperties()
            // Treat missing entries as absent and preserve explicit Java nulls on the wire.
            val value =
                if (extra.values.any { it == null || it.isMissing() }) {
                    replaceTool
                        .toBuilder()
                        .additionalProperties(
                            extra
                                .filterValues { it?.isMissing() != true }
                                .mapValues { JsonValue.from(it.value) }
                        )
                        .build()
                } else replaceTool
            val present = value._additionalProperties()
            if (present.containsKey("add") || present.containsKey("remove")) {
                return BetaToolUpdate(_json = JsonValue.from(value))
            }
            return BetaToolUpdate(replaceTool = value)
        }

        @JvmStatic
        fun ofIncrementalTool(incrementalTool: BetaIncrementalToolUpdate): BetaToolUpdate {
            val extra: Map<String, JsonValue?> = incrementalTool._additionalProperties()
            // Treat missing entries as absent and preserve explicit Java nulls on the wire.
            val value =
                if (extra.values.any { it == null || it.isMissing() }) {
                    incrementalTool
                        .toBuilder()
                        .additionalProperties(
                            extra
                                .filterValues { it?.isMissing() != true }
                                .mapValues { JsonValue.from(it.value) }
                        )
                        .build()
                } else incrementalTool
            val present = value._additionalProperties()
            if (present.containsKey("replace")) {
                return BetaToolUpdate(_json = JsonValue.from(value))
            }
            if (
                present.isNotEmpty() &&
                    value._add().isMissing() &&
                    !present.containsKey("add") &&
                    value._remove().isMissing() &&
                    !present.containsKey("remove")
            ) {
                return BetaToolUpdate(_json = JsonValue.from(present))
            }
            if (present.containsKey("add") || present.containsKey("remove")) {
                // Decode copied operations once so visitors and validation see the wire values.
                val json = JsonValue.from(value._allProperties())
                return json.convert(BetaToolUpdate::class.java) ?: BetaToolUpdate(_json = json)
            }
            return BetaToolUpdate(incrementalTool = value)
        }
    }

    /**
     * An interface that defines how to map each variant of [BetaToolUpdate] to a value of type [T].
     */
    interface Visitor<out T> {

        fun visitReplaceTool(replaceTool: BetaReplaceToolUpdate): T =
            unknown(JsonValue.from(replaceTool))

        fun visitIncrementalTool(incrementalTool: BetaIncrementalToolUpdate): T =
            unknown(JsonValue.from(incrementalTool))

        /**
         * Maps an unknown variant of [BetaToolUpdate] to a value of type [T].
         *
         * An instance of [BetaToolUpdate] can contain an unknown variant if it was deserialized
         * from data that doesn't match any known variant. For example, if the SDK is on an older
         * version than the API, then the API may respond with new variants that the SDK is unaware
         * of.
         *
         * Unhandled known JSON variants reach this method as JSON values.
         *
         * @throws OpenAIInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw OpenAIInvalidDataException("Unknown BetaToolUpdate")
        }
    }

    internal class Deserializer : BaseDeserializer<BetaToolUpdate>(BetaToolUpdate::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaToolUpdate {
            val json = JsonValue.fromJsonNode(node)
            if (
                node.size() > 0 && !node.has("replace") && !node.has("add") && !node.has("remove")
            ) {
                return BetaToolUpdate(_json = json)
            }
            if (node.has("replace") && (node.has("add") || node.has("remove"))) {
                return BetaToolUpdate(_json = json)
            }
            return if (node.has("replace")) {
                tryDeserialize(node, BetaReplaceToolUpdate::class.javaObjectType)?.let {
                    BetaToolUpdate(replaceTool = it, _json = json)
                } ?: BetaToolUpdate(_json = json)
            } else {
                tryDeserialize(node, BetaIncrementalToolUpdate::class.javaObjectType)?.let {
                    BetaToolUpdate(incrementalTool = it, _json = json)
                } ?: BetaToolUpdate(_json = json)
            }
        }
    }

    internal class Serializer : BaseSerializer<BetaToolUpdate>(BetaToolUpdate::class) {

        override fun serialize(
            value: BetaToolUpdate,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.replaceTool != null -> generator.writeObject(value.replaceTool)
                value.incrementalTool != null -> generator.writeObject(value.incrementalTool)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaToolUpdate")
            }
        }
    }
}
