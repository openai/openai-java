// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models

import com.fasterxml.jackson.annotation.JsonCreator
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
import com.openai.core.JsonField
import com.openai.core.JsonValue
import com.openai.core.allMaxBy
import com.openai.core.getOrThrow
import com.openai.errors.OpenAIInvalidDataException
import java.util.Objects
import java.util.Optional

@JsonDeserialize(using = AllModels.Deserializer::class)
@JsonSerialize(using = AllModels.Serializer::class)
class AllModels
private constructor(
    private val string: String? = null,
    private val chatModel: ChatModel? = null,
    private val responsesOnlyModel: ResponsesOnlyModel? = null,
    private val _json: JsonValue? = null,
) {

    fun string(): Optional<String> = Optional.ofNullable(string)

    fun chatModel(): Optional<ChatModel> = Optional.ofNullable(chatModel)

    fun responsesOnlyModel(): Optional<ResponsesOnlyModel> = Optional.ofNullable(responsesOnlyModel)

    fun isString(): Boolean = string != null

    fun isChatModel(): Boolean = chatModel != null

    fun isResponsesOnlyModel(): Boolean = responsesOnlyModel != null

    fun asString(): String = string.getOrThrow("string")

    fun asChatModel(): ChatModel = chatModel.getOrThrow("chatModel")

    fun asResponsesOnlyModel(): ResponsesOnlyModel =
        responsesOnlyModel.getOrThrow("responsesOnlyModel")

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
     * Optional<String> result = allModels.accept(new AllModels.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitString(String string) {
     *         return Optional.of(string.toString());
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
            string != null -> visitor.visitString(string)
            chatModel != null -> visitor.visitChatModel(chatModel)
            responsesOnlyModel != null -> visitor.visitResponsesOnlyModel(responsesOnlyModel)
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
    fun validate(): AllModels = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitString(string: String) {}

                override fun visitChatModel(chatModel: ChatModel) {
                    chatModel.validate()
                }

                override fun visitResponsesOnlyModel(responsesOnlyModel: ResponsesOnlyModel) {
                    responsesOnlyModel.validate()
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
                override fun visitString(string: String) = 1

                override fun visitChatModel(chatModel: ChatModel) = chatModel.validity()

                override fun visitResponsesOnlyModel(responsesOnlyModel: ResponsesOnlyModel) =
                    responsesOnlyModel.validity()

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AllModels &&
            string == other.string &&
            chatModel == other.chatModel &&
            responsesOnlyModel == other.responsesOnlyModel &&
            (string != null ||
                chatModel != null ||
                responsesOnlyModel != null ||
                _json == other._json)
    }

    override fun hashCode(): Int =
        if (string == null && chatModel == null && responsesOnlyModel == null) Objects.hash(_json)
        else Objects.hash(string, chatModel, responsesOnlyModel)

    override fun toString(): String =
        when {
            string != null -> "AllModels{string=$string}"
            chatModel != null -> "AllModels{chatModel=$chatModel}"
            responsesOnlyModel != null -> "AllModels{responsesOnlyModel=$responsesOnlyModel}"
            _json != null -> "AllModels{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid AllModels")
        }

    companion object {

        @JvmStatic fun ofString(string: String) = AllModels(string = string)

        @JvmStatic fun ofChatModel(chatModel: ChatModel) = AllModels(chatModel = chatModel)

        @JvmStatic
        fun ofResponsesOnlyModel(responsesOnlyModel: ResponsesOnlyModel) =
            AllModels(responsesOnlyModel = responsesOnlyModel)
    }

    /** An interface that defines how to map each variant of [AllModels] to a value of type [T]. */
    interface Visitor<out T> {

        fun visitString(string: String): T = unknown(JsonValue.from(string))

        fun visitChatModel(chatModel: ChatModel): T = unknown(JsonValue.from(chatModel))

        fun visitResponsesOnlyModel(responsesOnlyModel: ResponsesOnlyModel): T =
            unknown(JsonValue.from(responsesOnlyModel))

        /**
         * Maps an unknown variant of [AllModels] to a value of type [T].
         *
         * An instance of [AllModels] can contain an unknown variant if it was deserialized from
         * data that doesn't match any known variant. For example, if the SDK is on an older version
         * than the API, then the API may respond with new variants that the SDK is unaware of.
         *
         * Unhandled known JSON variants reach this method as JSON values.
         *
         * @throws OpenAIInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw OpenAIInvalidDataException("Unknown AllModels")
        }
    }

    internal class Deserializer : BaseDeserializer<AllModels>(AllModels::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): AllModels {
            val json = JsonValue.fromJsonNode(node)

            val bestMatches =
                sequenceOf(
                        tryDeserialize(node, jacksonTypeRef<ChatModel>())?.let {
                            AllModels(chatModel = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<ResponsesOnlyModel>())?.let {
                            AllModels(responsesOnlyModel = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<String>())?.let {
                            AllModels(string = it, _json = json)
                        },
                    )
                    .filterNotNull()
                    .allMaxBy { it.validity() }
                    .toList()
            return when (bestMatches.size) {
                // This can happen if what we're deserializing is completely incompatible with all
                // the possible variants (e.g. deserializing from boolean).
                0 -> AllModels(_json = json)
                1 -> bestMatches.single()
                // If there's more than one match with the highest validity, then use the first
                // completely valid match, or simply the first match if none are completely valid.
                else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
            }
        }
    }

    internal class Serializer : BaseSerializer<AllModels>(AllModels::class) {

        override fun serialize(
            value: AllModels,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.string != null -> generator.writeObject(value.string)
                value.chatModel != null -> generator.writeObject(value.chatModel)
                value.responsesOnlyModel != null -> generator.writeObject(value.responsesOnlyModel)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid AllModels")
            }
        }
    }

    class ResponsesOnlyModel
    @JsonCreator
    private constructor(private val value: JsonField<String>) : Enum {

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

            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O1_PRO = of("o1-pro")

            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O1_PRO_2025_03_19 = of("o1-pro-2025-03-19")

            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O3_PRO = of("o3-pro")

            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O3_PRO_2025_06_10 = of("o3-pro-2025-06-10")

            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O3_DEEP_RESEARCH = of("o3-deep-research")

            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O3_DEEP_RESEARCH_2025_06_26 = of("o3-deep-research-2025-06-26")

            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O4_MINI_DEEP_RESEARCH = of("o4-mini-deep-research")

            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val O4_MINI_DEEP_RESEARCH_2025_06_26 = of("o4-mini-deep-research-2025-06-26")

            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val COMPUTER_USE_PREVIEW = of("computer-use-preview")

            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val COMPUTER_USE_PREVIEW_2025_03_11 = of("computer-use-preview-2025-03-11")

            @JvmField val GPT_5_5_PRO = of("gpt-5.5-pro")

            @JvmField val GPT_5_5_PRO_2026_04_23 = of("gpt-5.5-pro-2026-04-23")

            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_5_CODEX = of("gpt-5-codex")

            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_5_PRO = of("gpt-5-pro")

            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_5_PRO_2025_10_06 = of("gpt-5-pro-2025-10-06")

            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            @JvmField
            val GPT_5_1_CODEX_MAX = of("gpt-5.1-codex-max")

            @Deprecated(
                "The gpt-daybreak-blue-latest and gpt-daybreak-red-latest aliases are deprecated. For organizations with an approved exception, retirement is scheduled for 2026-12-14. Use a supported explicit model ID available to your project. For response creation requests, choose an access_programs.cyber value compatible with the model and your approved access. See https://developers.openai.com/api/docs/guides/daybreak."
            )
            @JvmField
            val GPT_DAYBREAK_BLUE_LATEST = of("gpt-daybreak-blue-latest")

            @Deprecated(
                "The gpt-daybreak-blue-latest and gpt-daybreak-red-latest aliases are deprecated. For organizations with an approved exception, retirement is scheduled for 2026-12-14. Use a supported explicit model ID available to your project. For response creation requests, choose an access_programs.cyber value compatible with the model and your approved access. See https://developers.openai.com/api/docs/guides/daybreak."
            )
            @JvmField
            val GPT_DAYBREAK_RED_LATEST = of("gpt-daybreak-red-latest")

            @JvmField val GPT_5_6_CYBER = of("gpt-5.6-cyber")

            @JvmField val GPT_6_CYBER = of("gpt-6-cyber")

            @JvmField val GPT_ROSALIND_RESEARCH = of("gpt-rosalind-research")

            @JvmField val GPT_6_ROSALIND = of("gpt-6-rosalind")

            @JvmField val GPT_6_2_ASTRA_LAW = of("gpt-6.2-astra-law")

            @JvmField val GPT_6_3_ASTRA_LAW = of("gpt-6.3-astra-law")

            @JvmField val GPT_6_ASTRA_HEALTHCARE = of("gpt-6-astra-healthcare")

            @JvmField val GPT_6_1_SOL_HEALTHCARE = of("gpt-6.1-sol-healthcare")

            @JvmField val GPT_6_2_ASTRA_HEALTHCARE = of("gpt-6.2-astra-healthcare")

            @JvmField val GPT_6_2_SOL_HEALTHCARE = of("gpt-6.2-sol-healthcare")

            @JvmField val GPT_6_3_ASTRA_HEALTHCARE = of("gpt-6.3-astra-healthcare")

            @JvmField val GPT_6_1_TERRA_HEALTHCARE = of("gpt-6.1-terra-healthcare")

            @JvmField val GPT_6_LUNA_HEALTHCARE = of("gpt-6-luna-healthcare")

            @JvmStatic fun of(value: String) = ResponsesOnlyModel(JsonField.of(value))
        }

        /** An enum containing [ResponsesOnlyModel]'s known values. */
        enum class Known {
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O1_PRO,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O1_PRO_2025_03_19,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O3_PRO,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O3_PRO_2025_06_10,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O3_DEEP_RESEARCH,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O3_DEEP_RESEARCH_2025_06_26,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O4_MINI_DEEP_RESEARCH,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O4_MINI_DEEP_RESEARCH_2025_06_26,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            COMPUTER_USE_PREVIEW,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            COMPUTER_USE_PREVIEW_2025_03_11,
            GPT_5_5_PRO,
            GPT_5_5_PRO_2026_04_23,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_CODEX,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_PRO,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_PRO_2025_10_06,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_1_CODEX_MAX,
            @Deprecated(
                "The gpt-daybreak-blue-latest and gpt-daybreak-red-latest aliases are deprecated. For organizations with an approved exception, retirement is scheduled for 2026-12-14. Use a supported explicit model ID available to your project. For response creation requests, choose an access_programs.cyber value compatible with the model and your approved access. See https://developers.openai.com/api/docs/guides/daybreak."
            )
            GPT_DAYBREAK_BLUE_LATEST,
            @Deprecated(
                "The gpt-daybreak-blue-latest and gpt-daybreak-red-latest aliases are deprecated. For organizations with an approved exception, retirement is scheduled for 2026-12-14. Use a supported explicit model ID available to your project. For response creation requests, choose an access_programs.cyber value compatible with the model and your approved access. See https://developers.openai.com/api/docs/guides/daybreak."
            )
            GPT_DAYBREAK_RED_LATEST,
            GPT_5_6_CYBER,
            GPT_6_CYBER,
            GPT_ROSALIND_RESEARCH,
            GPT_6_ROSALIND,
            GPT_6_2_ASTRA_LAW,
            GPT_6_3_ASTRA_LAW,
            GPT_6_ASTRA_HEALTHCARE,
            GPT_6_1_SOL_HEALTHCARE,
            GPT_6_2_ASTRA_HEALTHCARE,
            GPT_6_2_SOL_HEALTHCARE,
            GPT_6_3_ASTRA_HEALTHCARE,
            GPT_6_1_TERRA_HEALTHCARE,
            GPT_6_LUNA_HEALTHCARE,
        }

        /**
         * An enum containing [ResponsesOnlyModel]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [ResponsesOnlyModel] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O1_PRO,
            @Deprecated(
                "Announced shutdown date: 2026-10-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O1_PRO_2025_03_19,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O3_PRO,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O3_PRO_2025_06_10,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O3_DEEP_RESEARCH,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O3_DEEP_RESEARCH_2025_06_26,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O4_MINI_DEEP_RESEARCH,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            O4_MINI_DEEP_RESEARCH_2025_06_26,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            COMPUTER_USE_PREVIEW,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            COMPUTER_USE_PREVIEW_2025_03_11,
            GPT_5_5_PRO,
            GPT_5_5_PRO_2026_04_23,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_CODEX,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_PRO,
            @Deprecated(
                "Announced shutdown date: 2026-12-11. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_PRO_2025_10_06,
            @Deprecated(
                "Announced shutdown date: 2026-07-23. See https://developers.openai.com/api/docs/deprecations for details and recommended replacements."
            )
            GPT_5_1_CODEX_MAX,
            @Deprecated(
                "The gpt-daybreak-blue-latest and gpt-daybreak-red-latest aliases are deprecated. For organizations with an approved exception, retirement is scheduled for 2026-12-14. Use a supported explicit model ID available to your project. For response creation requests, choose an access_programs.cyber value compatible with the model and your approved access. See https://developers.openai.com/api/docs/guides/daybreak."
            )
            GPT_DAYBREAK_BLUE_LATEST,
            @Deprecated(
                "The gpt-daybreak-blue-latest and gpt-daybreak-red-latest aliases are deprecated. For organizations with an approved exception, retirement is scheduled for 2026-12-14. Use a supported explicit model ID available to your project. For response creation requests, choose an access_programs.cyber value compatible with the model and your approved access. See https://developers.openai.com/api/docs/guides/daybreak."
            )
            GPT_DAYBREAK_RED_LATEST,
            GPT_5_6_CYBER,
            GPT_6_CYBER,
            GPT_ROSALIND_RESEARCH,
            GPT_6_ROSALIND,
            GPT_6_2_ASTRA_LAW,
            GPT_6_3_ASTRA_LAW,
            GPT_6_ASTRA_HEALTHCARE,
            GPT_6_1_SOL_HEALTHCARE,
            GPT_6_2_ASTRA_HEALTHCARE,
            GPT_6_2_SOL_HEALTHCARE,
            GPT_6_3_ASTRA_HEALTHCARE,
            GPT_6_1_TERRA_HEALTHCARE,
            GPT_6_LUNA_HEALTHCARE,
            /**
             * An enum member indicating that [ResponsesOnlyModel] was instantiated with an unknown
             * value.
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
                O1_PRO -> Value.O1_PRO
                O1_PRO_2025_03_19 -> Value.O1_PRO_2025_03_19
                O3_PRO -> Value.O3_PRO
                O3_PRO_2025_06_10 -> Value.O3_PRO_2025_06_10
                O3_DEEP_RESEARCH -> Value.O3_DEEP_RESEARCH
                O3_DEEP_RESEARCH_2025_06_26 -> Value.O3_DEEP_RESEARCH_2025_06_26
                O4_MINI_DEEP_RESEARCH -> Value.O4_MINI_DEEP_RESEARCH
                O4_MINI_DEEP_RESEARCH_2025_06_26 -> Value.O4_MINI_DEEP_RESEARCH_2025_06_26
                COMPUTER_USE_PREVIEW -> Value.COMPUTER_USE_PREVIEW
                COMPUTER_USE_PREVIEW_2025_03_11 -> Value.COMPUTER_USE_PREVIEW_2025_03_11
                GPT_5_5_PRO -> Value.GPT_5_5_PRO
                GPT_5_5_PRO_2026_04_23 -> Value.GPT_5_5_PRO_2026_04_23
                GPT_5_CODEX -> Value.GPT_5_CODEX
                GPT_5_PRO -> Value.GPT_5_PRO
                GPT_5_PRO_2025_10_06 -> Value.GPT_5_PRO_2025_10_06
                GPT_5_1_CODEX_MAX -> Value.GPT_5_1_CODEX_MAX
                GPT_DAYBREAK_BLUE_LATEST -> Value.GPT_DAYBREAK_BLUE_LATEST
                GPT_DAYBREAK_RED_LATEST -> Value.GPT_DAYBREAK_RED_LATEST
                GPT_5_6_CYBER -> Value.GPT_5_6_CYBER
                GPT_6_CYBER -> Value.GPT_6_CYBER
                GPT_ROSALIND_RESEARCH -> Value.GPT_ROSALIND_RESEARCH
                GPT_6_ROSALIND -> Value.GPT_6_ROSALIND
                GPT_6_2_ASTRA_LAW -> Value.GPT_6_2_ASTRA_LAW
                GPT_6_3_ASTRA_LAW -> Value.GPT_6_3_ASTRA_LAW
                GPT_6_ASTRA_HEALTHCARE -> Value.GPT_6_ASTRA_HEALTHCARE
                GPT_6_1_SOL_HEALTHCARE -> Value.GPT_6_1_SOL_HEALTHCARE
                GPT_6_2_ASTRA_HEALTHCARE -> Value.GPT_6_2_ASTRA_HEALTHCARE
                GPT_6_2_SOL_HEALTHCARE -> Value.GPT_6_2_SOL_HEALTHCARE
                GPT_6_3_ASTRA_HEALTHCARE -> Value.GPT_6_3_ASTRA_HEALTHCARE
                GPT_6_1_TERRA_HEALTHCARE -> Value.GPT_6_1_TERRA_HEALTHCARE
                GPT_6_LUNA_HEALTHCARE -> Value.GPT_6_LUNA_HEALTHCARE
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
                O1_PRO -> Known.O1_PRO
                O1_PRO_2025_03_19 -> Known.O1_PRO_2025_03_19
                O3_PRO -> Known.O3_PRO
                O3_PRO_2025_06_10 -> Known.O3_PRO_2025_06_10
                O3_DEEP_RESEARCH -> Known.O3_DEEP_RESEARCH
                O3_DEEP_RESEARCH_2025_06_26 -> Known.O3_DEEP_RESEARCH_2025_06_26
                O4_MINI_DEEP_RESEARCH -> Known.O4_MINI_DEEP_RESEARCH
                O4_MINI_DEEP_RESEARCH_2025_06_26 -> Known.O4_MINI_DEEP_RESEARCH_2025_06_26
                COMPUTER_USE_PREVIEW -> Known.COMPUTER_USE_PREVIEW
                COMPUTER_USE_PREVIEW_2025_03_11 -> Known.COMPUTER_USE_PREVIEW_2025_03_11
                GPT_5_5_PRO -> Known.GPT_5_5_PRO
                GPT_5_5_PRO_2026_04_23 -> Known.GPT_5_5_PRO_2026_04_23
                GPT_5_CODEX -> Known.GPT_5_CODEX
                GPT_5_PRO -> Known.GPT_5_PRO
                GPT_5_PRO_2025_10_06 -> Known.GPT_5_PRO_2025_10_06
                GPT_5_1_CODEX_MAX -> Known.GPT_5_1_CODEX_MAX
                GPT_DAYBREAK_BLUE_LATEST -> Known.GPT_DAYBREAK_BLUE_LATEST
                GPT_DAYBREAK_RED_LATEST -> Known.GPT_DAYBREAK_RED_LATEST
                GPT_5_6_CYBER -> Known.GPT_5_6_CYBER
                GPT_6_CYBER -> Known.GPT_6_CYBER
                GPT_ROSALIND_RESEARCH -> Known.GPT_ROSALIND_RESEARCH
                GPT_6_ROSALIND -> Known.GPT_6_ROSALIND
                GPT_6_2_ASTRA_LAW -> Known.GPT_6_2_ASTRA_LAW
                GPT_6_3_ASTRA_LAW -> Known.GPT_6_3_ASTRA_LAW
                GPT_6_ASTRA_HEALTHCARE -> Known.GPT_6_ASTRA_HEALTHCARE
                GPT_6_1_SOL_HEALTHCARE -> Known.GPT_6_1_SOL_HEALTHCARE
                GPT_6_2_ASTRA_HEALTHCARE -> Known.GPT_6_2_ASTRA_HEALTHCARE
                GPT_6_2_SOL_HEALTHCARE -> Known.GPT_6_2_SOL_HEALTHCARE
                GPT_6_3_ASTRA_HEALTHCARE -> Known.GPT_6_3_ASTRA_HEALTHCARE
                GPT_6_1_TERRA_HEALTHCARE -> Known.GPT_6_1_TERRA_HEALTHCARE
                GPT_6_LUNA_HEALTHCARE -> Known.GPT_6_LUNA_HEALTHCARE
                else -> throw OpenAIInvalidDataException("Unknown ResponsesOnlyModel: $value")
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
        fun validate(): ResponsesOnlyModel = apply {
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

            return other is ResponsesOnlyModel && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }
}
