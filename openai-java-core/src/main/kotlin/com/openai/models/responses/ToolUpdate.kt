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

@JsonDeserialize(using = ToolUpdate.Deserializer::class)
@JsonSerialize(using = ToolUpdate.Serializer::class)
class ToolUpdate
private constructor(
    private val replace: ReplaceToolUpdate? = null,
    private val incremental: IncrementalToolUpdate? = null,
    private val _json: JsonValue? = null,
) {

    fun replace(): Optional<ReplaceToolUpdate> = Optional.ofNullable(replace)

    fun incremental(): Optional<IncrementalToolUpdate> = Optional.ofNullable(incremental)

    fun isReplace(): Boolean = replace != null

    fun isIncremental(): Boolean = incremental != null

    fun asReplace(): ReplaceToolUpdate = replace.getOrThrow("replace")

    fun asIncremental(): IncrementalToolUpdate = incremental.getOrThrow("incremental")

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
     * Optional<String> result = toolUpdate.accept(new ToolUpdate.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitReplace(ReplaceToolUpdate replace) {
     *         return Optional.of(replace.toString());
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
            replace != null -> visitor.visitReplace(replace)
            incremental != null -> visitor.visitIncremental(incremental)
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
    fun validate(): ToolUpdate = apply {
        if (validated) {
            return@apply
        }

        when {
            replace != null -> replace.validate()
            incremental != null -> incremental.validate()
            else -> throw OpenAIInvalidDataException("Unknown ToolUpdate")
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
            replace != null -> replace.validity()
            incremental != null -> incremental.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ToolUpdate &&
            replace == other.replace &&
            incremental == other.incremental &&
            (replace != null || incremental != null || _json == other._json)
    }

    override fun hashCode(): Int =
        if (replace == null && incremental == null) Objects.hash(_json)
        else Objects.hash(replace, incremental)

    override fun toString(): String =
        when {
            replace != null -> "ToolUpdate{replace=$replace}"
            incremental != null -> "ToolUpdate{incremental=$incremental}"
            _json != null -> "ToolUpdate{_unknown=<redacted>}"
            else -> throw IllegalStateException("Invalid ToolUpdate")
        }

    companion object {

        @JvmStatic
        fun ofReplace(replace: ReplaceToolUpdate): ToolUpdate {
            val extra: Map<String, JsonValue?> = replace._additionalProperties()
            // Treat missing entries as absent and preserve explicit Java nulls on the wire.
            val value =
                if (extra.values.any { it == null || it.isMissing() }) {
                    replace
                        .toBuilder()
                        .additionalProperties(
                            extra
                                .filterValues { it?.isMissing() != true }
                                .mapValues { JsonValue.from(it.value) }
                        )
                        .build()
                } else replace
            val present = value._additionalProperties()
            if (present.containsKey("add") || present.containsKey("remove")) {
                return ToolUpdate(_json = JsonValue.from(value))
            }
            return ToolUpdate(replace = value)
        }

        @JvmStatic
        fun ofIncremental(incremental: IncrementalToolUpdate): ToolUpdate {
            val extra: Map<String, JsonValue?> = incremental._additionalProperties()
            // Treat missing entries as absent and preserve explicit Java nulls on the wire.
            val value =
                if (extra.values.any { it == null || it.isMissing() }) {
                    incremental
                        .toBuilder()
                        .additionalProperties(
                            extra
                                .filterValues { it?.isMissing() != true }
                                .mapValues { JsonValue.from(it.value) }
                        )
                        .build()
                } else incremental
            val present = value._additionalProperties()
            if (present.containsKey("replace")) {
                return ToolUpdate(_json = JsonValue.from(value))
            }
            if (
                present.isNotEmpty() &&
                    value._add().isMissing() &&
                    !present.containsKey("add") &&
                    value._remove().isMissing() &&
                    !present.containsKey("remove")
            ) {
                return ToolUpdate(_json = JsonValue.from(present))
            }
            if (present.containsKey("add") || present.containsKey("remove")) {
                // Decode copied operations once so visitors and validation see the wire values.
                val json = JsonValue.from(value._allProperties())
                return json.convert(ToolUpdate::class.java) ?: ToolUpdate(_json = json)
            }
            return ToolUpdate(incremental = value)
        }
    }

    /** An interface that defines how to map each variant of [ToolUpdate] to a value of type [T]. */
    interface Visitor<out T> {

        fun visitReplace(replace: ReplaceToolUpdate): T = unknown(JsonValue.from(replace))

        fun visitIncremental(incremental: IncrementalToolUpdate): T =
            unknown(JsonValue.from(incremental))

        /**
         * Maps an unknown variant of [ToolUpdate] to a value of type [T].
         *
         * An instance of [ToolUpdate] can contain an unknown variant if it was deserialized from
         * data that doesn't match any known variant. For example, if the SDK is on an older version
         * than the API, then the API may respond with new variants that the SDK is unaware of.
         *
         * Unhandled known JSON variants reach this method as JSON values.
         *
         * @throws OpenAIInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw OpenAIInvalidDataException("Unknown ToolUpdate")
        }
    }

    internal class Deserializer : BaseDeserializer<ToolUpdate>(ToolUpdate::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): ToolUpdate {
            val json = JsonValue.fromJsonNode(node)
            if (
                node.size() > 0 && !node.has("replace") && !node.has("add") && !node.has("remove")
            ) {
                return ToolUpdate(_json = json)
            }
            if (node.has("replace") && (node.has("add") || node.has("remove"))) {
                return ToolUpdate(_json = json)
            }
            return if (node.has("replace")) {
                tryDeserialize(node, ReplaceToolUpdate::class.javaObjectType)?.let {
                    ToolUpdate(replace = it, _json = json)
                } ?: ToolUpdate(_json = json)
            } else {
                tryDeserialize(node, IncrementalToolUpdate::class.javaObjectType)?.let {
                    ToolUpdate(incremental = it, _json = json)
                } ?: ToolUpdate(_json = json)
            }
        }
    }

    internal class Serializer : BaseSerializer<ToolUpdate>(ToolUpdate::class) {

        override fun serialize(
            value: ToolUpdate,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.replace != null -> generator.writeObject(value.replace)
                value.incremental != null -> generator.writeObject(value.incremental)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid ToolUpdate")
            }
        }
    }
}
