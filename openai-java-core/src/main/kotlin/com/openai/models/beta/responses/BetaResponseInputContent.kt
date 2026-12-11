// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.BaseDeserializer
import com.openai.core.BaseSerializer
import com.openai.core.JsonValue
import com.openai.core.getOrThrow
import com.openai.errors.OpenAIInvalidDataException
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** A text input to the model. */
@JsonDeserialize(using = BetaResponseInputContent.Deserializer::class)
@JsonSerialize(using = BetaResponseInputContent.Serializer::class)
class BetaResponseInputContent
private constructor(
    private val inputText: BetaResponseInputText? = null,
    private val inputImage: BetaResponseInputImage? = null,
    private val inputFile: BetaResponseInputFile? = null,
    private val returnedInputAudio: BetaResponseReturnedInputAudio? = null,
    private val inputVideoReference: BetaResponseReturnedVideoReference? = null,
    private val _json: JsonValue? = null,
) {

    /** A text input to the model. */
    fun inputText(): Optional<BetaResponseInputText> = Optional.ofNullable(inputText)

    /**
     * An image input to the model. Learn about
     * [image inputs](https://developers.openai.com/api/docs/guides/images-vision).
     */
    fun inputImage(): Optional<BetaResponseInputImage> = Optional.ofNullable(inputImage)

    /** A file input to the model. */
    fun inputFile(): Optional<BetaResponseInputFile> = Optional.ofNullable(inputFile)

    /** An audio input to the model. */
    fun returnedInputAudio(): Optional<BetaResponseReturnedInputAudio> =
        Optional.ofNullable(returnedInputAudio)

    /** A stored video reference with its resolved execution mode and source ID. */
    fun inputVideoReference(): Optional<BetaResponseReturnedVideoReference> =
        Optional.ofNullable(inputVideoReference)

    fun isInputText(): Boolean = inputText != null

    fun isInputImage(): Boolean = inputImage != null

    fun isInputFile(): Boolean = inputFile != null

    fun isReturnedInputAudio(): Boolean = returnedInputAudio != null

    fun isInputVideoReference(): Boolean = inputVideoReference != null

    /** A text input to the model. */
    fun asInputText(): BetaResponseInputText = inputText.getOrThrow("inputText")

    /**
     * An image input to the model. Learn about
     * [image inputs](https://developers.openai.com/api/docs/guides/images-vision).
     */
    fun asInputImage(): BetaResponseInputImage = inputImage.getOrThrow("inputImage")

    /** A file input to the model. */
    fun asInputFile(): BetaResponseInputFile = inputFile.getOrThrow("inputFile")

    /** An audio input to the model. */
    fun asReturnedInputAudio(): BetaResponseReturnedInputAudio =
        returnedInputAudio.getOrThrow("returnedInputAudio")

    /** A stored video reference with its resolved execution mode and source ID. */
    fun asInputVideoReference(): BetaResponseReturnedVideoReference =
        inputVideoReference.getOrThrow("inputVideoReference")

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
     * Optional<String> result = betaResponseInputContent.accept(new BetaResponseInputContent.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitInputText(BetaResponseInputText inputText) {
     *         return Optional.of(inputText.toString());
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
            inputText != null -> visitor.visitInputText(inputText)
            inputImage != null -> visitor.visitInputImage(inputImage)
            inputFile != null -> visitor.visitInputFile(inputFile)
            returnedInputAudio != null -> visitor.visitReturnedInputAudio(returnedInputAudio)
            inputVideoReference != null -> visitor.visitInputVideoReference(inputVideoReference)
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
    fun validate(): BetaResponseInputContent = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitInputText(inputText: BetaResponseInputText) {
                    inputText.validate()
                }

                override fun visitInputImage(inputImage: BetaResponseInputImage) {
                    inputImage.validate()
                }

                override fun visitInputFile(inputFile: BetaResponseInputFile) {
                    inputFile.validate()
                }

                override fun visitReturnedInputAudio(
                    returnedInputAudio: BetaResponseReturnedInputAudio
                ) {
                    returnedInputAudio.validate()
                }

                override fun visitInputVideoReference(
                    inputVideoReference: BetaResponseReturnedVideoReference
                ) {
                    inputVideoReference.validate()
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
                override fun visitInputText(inputText: BetaResponseInputText) = inputText.validity()

                override fun visitInputImage(inputImage: BetaResponseInputImage) =
                    inputImage.validity()

                override fun visitInputFile(inputFile: BetaResponseInputFile) = inputFile.validity()

                override fun visitReturnedInputAudio(
                    returnedInputAudio: BetaResponseReturnedInputAudio
                ) = returnedInputAudio.validity()

                override fun visitInputVideoReference(
                    inputVideoReference: BetaResponseReturnedVideoReference
                ) = inputVideoReference.validity()

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaResponseInputContent &&
            inputText == other.inputText &&
            inputImage == other.inputImage &&
            inputFile == other.inputFile &&
            returnedInputAudio == other.returnedInputAudio &&
            inputVideoReference == other.inputVideoReference &&
            (inputText != null ||
                inputImage != null ||
                inputFile != null ||
                returnedInputAudio != null ||
                inputVideoReference != null ||
                _json == other._json)
    }

    override fun hashCode(): Int =
        if (
            inputText == null &&
                inputImage == null &&
                inputFile == null &&
                returnedInputAudio == null &&
                inputVideoReference == null
        )
            Objects.hash(_json)
        else Objects.hash(inputText, inputImage, inputFile, returnedInputAudio, inputVideoReference)

    override fun toString(): String =
        when {
            inputText != null -> "BetaResponseInputContent{inputText=$inputText}"
            inputImage != null -> "BetaResponseInputContent{inputImage=$inputImage}"
            inputFile != null -> "BetaResponseInputContent{inputFile=$inputFile}"
            returnedInputAudio != null ->
                "BetaResponseInputContent{returnedInputAudio=$returnedInputAudio}"
            inputVideoReference != null ->
                "BetaResponseInputContent{inputVideoReference=$inputVideoReference}"
            _json != null -> "BetaResponseInputContent{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaResponseInputContent")
        }

    companion object {

        /** A text input to the model. */
        @JvmStatic
        fun ofInputText(inputText: BetaResponseInputText) =
            BetaResponseInputContent(inputText = inputText)

        /**
         * An image input to the model. Learn about
         * [image inputs](https://developers.openai.com/api/docs/guides/images-vision).
         */
        @JvmStatic
        fun ofInputImage(inputImage: BetaResponseInputImage) =
            BetaResponseInputContent(inputImage = inputImage)

        /** A file input to the model. */
        @JvmStatic
        fun ofInputFile(inputFile: BetaResponseInputFile) =
            BetaResponseInputContent(inputFile = inputFile)

        /** An audio input to the model. */
        @JvmStatic
        fun ofReturnedInputAudio(returnedInputAudio: BetaResponseReturnedInputAudio) =
            BetaResponseInputContent(returnedInputAudio = returnedInputAudio)

        /** A stored video reference with its resolved execution mode and source ID. */
        @JvmStatic
        fun ofInputVideoReference(inputVideoReference: BetaResponseReturnedVideoReference) =
            BetaResponseInputContent(inputVideoReference = inputVideoReference)
    }

    /**
     * An interface that defines how to map each variant of [BetaResponseInputContent] to a value of
     * type [T].
     */
    interface Visitor<out T> {

        /** A text input to the model. */
        fun visitInputText(inputText: BetaResponseInputText): T = unknown(JsonValue.from(inputText))

        /**
         * An image input to the model. Learn about
         * [image inputs](https://developers.openai.com/api/docs/guides/images-vision).
         */
        fun visitInputImage(inputImage: BetaResponseInputImage): T =
            unknown(JsonValue.from(inputImage))

        /** A file input to the model. */
        fun visitInputFile(inputFile: BetaResponseInputFile): T = unknown(JsonValue.from(inputFile))

        /** An audio input to the model. */
        fun visitReturnedInputAudio(returnedInputAudio: BetaResponseReturnedInputAudio): T =
            unknown(JsonValue.from(returnedInputAudio))

        /** A stored video reference with its resolved execution mode and source ID. */
        fun visitInputVideoReference(inputVideoReference: BetaResponseReturnedVideoReference): T =
            unknown(JsonValue.from(inputVideoReference))

        /**
         * Maps an unknown variant of [BetaResponseInputContent] to a value of type [T].
         *
         * An instance of [BetaResponseInputContent] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * Unhandled known JSON variants reach this method as JSON values.
         *
         * @throws OpenAIInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw OpenAIInvalidDataException("Unknown BetaResponseInputContent")
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaResponseInputContent>(BetaResponseInputContent::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaResponseInputContent {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "input_text" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseInputText>())?.let {
                        BetaResponseInputContent(inputText = it, _json = json)
                    } ?: BetaResponseInputContent(_json = json)
                }
                "input_image" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseInputImage>())?.let {
                        BetaResponseInputContent(inputImage = it, _json = json)
                    } ?: BetaResponseInputContent(_json = json)
                }
                "input_file" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseInputFile>())?.let {
                        BetaResponseInputContent(inputFile = it, _json = json)
                    } ?: BetaResponseInputContent(_json = json)
                }
                "input_audio" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResponseReturnedInputAudio>())
                        ?.let { BetaResponseInputContent(returnedInputAudio = it, _json = json) }
                        ?: BetaResponseInputContent(_json = json)
                }
                "input_video_reference" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaResponseReturnedVideoReference>(),
                        )
                        ?.let { BetaResponseInputContent(inputVideoReference = it, _json = json) }
                        ?: BetaResponseInputContent(_json = json)
                }
            }

            return BetaResponseInputContent(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaResponseInputContent>(BetaResponseInputContent::class) {

        override fun serialize(
            value: BetaResponseInputContent,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.inputText != null -> generator.writeObject(value.inputText)
                value.inputImage != null -> generator.writeObject(value.inputImage)
                value.inputFile != null -> generator.writeObject(value.inputFile)
                value.returnedInputAudio != null -> generator.writeObject(value.returnedInputAudio)
                value.inputVideoReference != null ->
                    generator.writeObject(value.inputVideoReference)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaResponseInputContent")
            }
        }
    }
}
