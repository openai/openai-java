// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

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
@JsonDeserialize(using = ResponseInputContent.Deserializer::class)
@JsonSerialize(using = ResponseInputContent.Serializer::class)
class ResponseInputContent
private constructor(
    private val inputText: ResponseInputText? = null,
    private val inputImage: ResponseInputImage? = null,
    private val inputFile: ResponseInputFile? = null,
    private val returnedInputAudio: ResponseReturnedInputAudio? = null,
    private val inputVideoReference: ResponseReturnedVideoReference? = null,
    private val _json: JsonValue? = null,
) {

    /** A text input to the model. */
    fun inputText(): Optional<ResponseInputText> = Optional.ofNullable(inputText)

    /**
     * An image input to the model. Learn about
     * [image inputs](https://developers.openai.com/api/docs/guides/images-vision).
     */
    fun inputImage(): Optional<ResponseInputImage> = Optional.ofNullable(inputImage)

    /** A file input to the model. */
    fun inputFile(): Optional<ResponseInputFile> = Optional.ofNullable(inputFile)

    /** An audio input to the model. */
    fun returnedInputAudio(): Optional<ResponseReturnedInputAudio> =
        Optional.ofNullable(returnedInputAudio)

    /** A stored video reference with its resolved execution mode and source ID. */
    fun inputVideoReference(): Optional<ResponseReturnedVideoReference> =
        Optional.ofNullable(inputVideoReference)

    fun isInputText(): Boolean = inputText != null

    fun isInputImage(): Boolean = inputImage != null

    fun isInputFile(): Boolean = inputFile != null

    fun isReturnedInputAudio(): Boolean = returnedInputAudio != null

    fun isInputVideoReference(): Boolean = inputVideoReference != null

    /** A text input to the model. */
    fun asInputText(): ResponseInputText = inputText.getOrThrow("inputText")

    /**
     * An image input to the model. Learn about
     * [image inputs](https://developers.openai.com/api/docs/guides/images-vision).
     */
    fun asInputImage(): ResponseInputImage = inputImage.getOrThrow("inputImage")

    /** A file input to the model. */
    fun asInputFile(): ResponseInputFile = inputFile.getOrThrow("inputFile")

    /** An audio input to the model. */
    fun asReturnedInputAudio(): ResponseReturnedInputAudio =
        returnedInputAudio.getOrThrow("returnedInputAudio")

    /** A stored video reference with its resolved execution mode and source ID. */
    fun asInputVideoReference(): ResponseReturnedVideoReference =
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
     * Optional<String> result = responseInputContent.accept(new ResponseInputContent.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitInputText(ResponseInputText inputText) {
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
    fun validate(): ResponseInputContent = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitInputText(inputText: ResponseInputText) {
                    inputText.validate()
                }

                override fun visitInputImage(inputImage: ResponseInputImage) {
                    inputImage.validate()
                }

                override fun visitInputFile(inputFile: ResponseInputFile) {
                    inputFile.validate()
                }

                override fun visitReturnedInputAudio(
                    returnedInputAudio: ResponseReturnedInputAudio
                ) {
                    returnedInputAudio.validate()
                }

                override fun visitInputVideoReference(
                    inputVideoReference: ResponseReturnedVideoReference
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
                override fun visitInputText(inputText: ResponseInputText) = inputText.validity()

                override fun visitInputImage(inputImage: ResponseInputImage) = inputImage.validity()

                override fun visitInputFile(inputFile: ResponseInputFile) = inputFile.validity()

                override fun visitReturnedInputAudio(
                    returnedInputAudio: ResponseReturnedInputAudio
                ) = returnedInputAudio.validity()

                override fun visitInputVideoReference(
                    inputVideoReference: ResponseReturnedVideoReference
                ) = inputVideoReference.validity()

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ResponseInputContent &&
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
            inputText != null -> "ResponseInputContent{inputText=$inputText}"
            inputImage != null -> "ResponseInputContent{inputImage=$inputImage}"
            inputFile != null -> "ResponseInputContent{inputFile=$inputFile}"
            returnedInputAudio != null ->
                "ResponseInputContent{returnedInputAudio=$returnedInputAudio}"
            inputVideoReference != null ->
                "ResponseInputContent{inputVideoReference=$inputVideoReference}"
            _json != null -> "ResponseInputContent{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid ResponseInputContent")
        }

    companion object {

        /** A text input to the model. */
        @JvmStatic
        fun ofInputText(inputText: ResponseInputText) = ResponseInputContent(inputText = inputText)

        /**
         * An image input to the model. Learn about
         * [image inputs](https://developers.openai.com/api/docs/guides/images-vision).
         */
        @JvmStatic
        fun ofInputImage(inputImage: ResponseInputImage) =
            ResponseInputContent(inputImage = inputImage)

        /** A file input to the model. */
        @JvmStatic
        fun ofInputFile(inputFile: ResponseInputFile) = ResponseInputContent(inputFile = inputFile)

        /** An audio input to the model. */
        @JvmStatic
        fun ofReturnedInputAudio(returnedInputAudio: ResponseReturnedInputAudio) =
            ResponseInputContent(returnedInputAudio = returnedInputAudio)

        /** A stored video reference with its resolved execution mode and source ID. */
        @JvmStatic
        fun ofInputVideoReference(inputVideoReference: ResponseReturnedVideoReference) =
            ResponseInputContent(inputVideoReference = inputVideoReference)
    }

    /**
     * An interface that defines how to map each variant of [ResponseInputContent] to a value of
     * type [T].
     */
    interface Visitor<out T> {

        /** A text input to the model. */
        fun visitInputText(inputText: ResponseInputText): T = unknown(JsonValue.from(inputText))

        /**
         * An image input to the model. Learn about
         * [image inputs](https://developers.openai.com/api/docs/guides/images-vision).
         */
        fun visitInputImage(inputImage: ResponseInputImage): T = unknown(JsonValue.from(inputImage))

        /** A file input to the model. */
        fun visitInputFile(inputFile: ResponseInputFile): T = unknown(JsonValue.from(inputFile))

        /** An audio input to the model. */
        fun visitReturnedInputAudio(returnedInputAudio: ResponseReturnedInputAudio): T =
            unknown(JsonValue.from(returnedInputAudio))

        /** A stored video reference with its resolved execution mode and source ID. */
        fun visitInputVideoReference(inputVideoReference: ResponseReturnedVideoReference): T =
            unknown(JsonValue.from(inputVideoReference))

        /**
         * Maps an unknown variant of [ResponseInputContent] to a value of type [T].
         *
         * An instance of [ResponseInputContent] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * Unhandled known JSON variants reach this method as JSON values.
         *
         * @throws OpenAIInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw OpenAIInvalidDataException("Unknown ResponseInputContent")
        }
    }

    internal class Deserializer :
        BaseDeserializer<ResponseInputContent>(ResponseInputContent::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): ResponseInputContent {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "input_text" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseInputText>())?.let {
                        ResponseInputContent(inputText = it, _json = json)
                    } ?: ResponseInputContent(_json = json)
                }
                "input_image" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseInputImage>())?.let {
                        ResponseInputContent(inputImage = it, _json = json)
                    } ?: ResponseInputContent(_json = json)
                }
                "input_file" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseInputFile>())?.let {
                        ResponseInputContent(inputFile = it, _json = json)
                    } ?: ResponseInputContent(_json = json)
                }
                "input_audio" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseReturnedInputAudio>())?.let {
                        ResponseInputContent(returnedInputAudio = it, _json = json)
                    } ?: ResponseInputContent(_json = json)
                }
                "input_video_reference" -> {
                    return tryDeserialize(node, jacksonTypeRef<ResponseReturnedVideoReference>())
                        ?.let { ResponseInputContent(inputVideoReference = it, _json = json) }
                        ?: ResponseInputContent(_json = json)
                }
            }

            return ResponseInputContent(_json = json)
        }
    }

    internal class Serializer : BaseSerializer<ResponseInputContent>(ResponseInputContent::class) {

        override fun serialize(
            value: ResponseInputContent,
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
                else -> throw IllegalStateException("Invalid ResponseInputContent")
            }
        }
    }
}
