// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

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

@JsonDeserialize(using = ToolUpdateEntry.Deserializer::class)
@JsonSerialize(using = ToolUpdateEntry.Serializer::class)
class ToolUpdateEntry
private constructor(
    private val definition: ToolDefinitionEntry? = null,
    private val reference: ToolReferenceEntry? = null,
    private val _json: JsonValue? = null,
) {

    fun definition(): Optional<ToolDefinitionEntry> = Optional.ofNullable(definition)

    fun reference(): Optional<ToolReferenceEntry> = Optional.ofNullable(reference)

    fun isDefinition(): Boolean = definition != null

    fun isReference(): Boolean = reference != null

    fun asDefinition(): ToolDefinitionEntry = definition.getOrThrow("definition")

    fun asReference(): ToolReferenceEntry = reference.getOrThrow("reference")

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
     * Optional<String> result = toolUpdateEntry.accept(new ToolUpdateEntry.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitDefinition(ToolDefinitionEntry definition) {
     *         return Optional.of(definition.toString());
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
            definition != null -> visitor.visitDefinition(definition)
            reference != null -> visitor.visitReference(reference)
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
    fun validate(): ToolUpdateEntry = apply {
        if (validated) {
            return@apply
        }

        when {
            definition != null -> definition.validate()
            reference != null -> reference.validate()
            else -> throw OpenAIInvalidDataException("Unknown ToolUpdateEntry")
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
            definition != null -> definition.validity()
            reference != null -> reference.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ToolUpdateEntry &&
            definition == other.definition &&
            reference == other.reference &&
            (definition != null || reference != null || _json == other._json)
    }

    override fun hashCode(): Int =
        if (definition == null && reference == null) Objects.hash(_json)
        else Objects.hash(definition, reference)

    override fun toString(): String =
        when {
            definition != null -> "ToolUpdateEntry{definition=$definition}"
            reference != null -> "ToolUpdateEntry{reference=$reference}"
            _json != null -> "ToolUpdateEntry{_unknown=<redacted>}"
            else -> throw IllegalStateException("Invalid ToolUpdateEntry")
        }

    companion object {

        @JvmStatic
        fun ofDefinition(definition: ToolDefinitionEntry): ToolUpdateEntry {
            val extra: Map<String, JsonValue?> = definition._additionalProperties()
            // Treat missing entries as absent and preserve explicit Java nulls on the wire.
            val value =
                if (extra.values.any { it == null || it.isMissing() }) {
                    definition
                        .toBuilder()
                        .additionalProperties(
                            extra
                                .filterValues { it?.isMissing() != true }
                                .mapValues { JsonValue.from(it.value) }
                        )
                        .build()
                } else definition
            val present = value._additionalProperties()
            if (present.containsKey("reference")) {
                return ToolUpdateEntry(_json = JsonValue.from(value))
            }
            return ToolUpdateEntry(definition = value)
        }

        @JvmStatic
        fun ofReference(reference: ToolReferenceEntry): ToolUpdateEntry {
            val extra: Map<String, JsonValue?> = reference._additionalProperties()
            // Treat missing entries as absent and preserve explicit Java nulls on the wire.
            val value =
                if (extra.values.any { it == null || it.isMissing() }) {
                    reference
                        .toBuilder()
                        .additionalProperties(
                            extra
                                .filterValues { it?.isMissing() != true }
                                .mapValues { JsonValue.from(it.value) }
                        )
                        .build()
                } else reference
            val present = value._additionalProperties()
            if (present.containsKey("definition")) {
                return ToolUpdateEntry(_json = JsonValue.from(value))
            }
            return ToolUpdateEntry(reference = value)
        }
    }

    /**
     * An interface that defines how to map each variant of [ToolUpdateEntry] to a value of type
     * [T].
     */
    interface Visitor<out T> {

        fun visitDefinition(definition: ToolDefinitionEntry): T =
            unknown(JsonValue.from(definition))

        fun visitReference(reference: ToolReferenceEntry): T = unknown(JsonValue.from(reference))

        /**
         * Maps an unknown variant of [ToolUpdateEntry] to a value of type [T].
         *
         * An instance of [ToolUpdateEntry] can contain an unknown variant if it was deserialized
         * from data that doesn't match any known variant. For example, if the SDK is on an older
         * version than the API, then the API may respond with new variants that the SDK is unaware
         * of.
         *
         * Unhandled known JSON variants reach this method as JSON values.
         *
         * @throws OpenAIInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw OpenAIInvalidDataException("Unknown ToolUpdateEntry")
        }
    }

    internal class Deserializer : BaseDeserializer<ToolUpdateEntry>(ToolUpdateEntry::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): ToolUpdateEntry {
            val json = JsonValue.fromJsonNode(node)
            if (node.has("definition") == node.has("reference")) {
                return ToolUpdateEntry(_json = json)
            }
            return if (node.has("definition")) {
                tryDeserialize(node, ToolDefinitionEntry::class.javaObjectType)?.let {
                    ToolUpdateEntry(definition = it, _json = json)
                } ?: ToolUpdateEntry(_json = json)
            } else {
                tryDeserialize(node, ToolReferenceEntry::class.javaObjectType)?.let {
                    ToolUpdateEntry(reference = it, _json = json)
                } ?: ToolUpdateEntry(_json = json)
            }
        }
    }

    internal class Serializer : BaseSerializer<ToolUpdateEntry>(ToolUpdateEntry::class) {

        override fun serialize(
            value: ToolUpdateEntry,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.definition != null -> generator.writeObject(value.definition)
                value.reference != null -> generator.writeObject(value.reference)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid ToolUpdateEntry")
            }
        }
    }
}
