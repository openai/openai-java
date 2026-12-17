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
import kotlin.jvm.optionals.getOrNull

/**
 * Tool output can mix text, images, files, and audio. Each audio part requires either an uploaded
 * file ID in `file_id` or a base64 data URL in `audio_url`, never both. Submit tool audio when
 * creating a response over HTTP or WebSocket (`response.create`), counting input tokens, or
 * compacting. `response.steer` and direct Conversations writes do not support tool audio.
 */
@JsonDeserialize(using = ResponseFunctionCallOutputItem.Deserializer::class)
@JsonSerialize(using = ResponseFunctionCallOutputItem.Serializer::class)
class ResponseFunctionCallOutputItem
private constructor(
    private val inputText: ResponseInputTextContent? = null,
    private val inputImage: ResponseInputImageContent? = null,
    private val inputFile: ResponseInputFileContent? = null,
    private val inputAudio: ResponseToolAudio? = null,
    private val _json: JsonValue? = null,
) {

    /** A text input to the model. */
    fun inputText(): Optional<ResponseInputTextContent> = Optional.ofNullable(inputText)

    /**
     * An image input to the model. Learn about
     * [image inputs](https://developers.openai.com/api/docs/guides/images-vision)
     */
    fun inputImage(): Optional<ResponseInputImageContent> = Optional.ofNullable(inputImage)

    /** A file input to the model. */
    fun inputFile(): Optional<ResponseInputFileContent> = Optional.ofNullable(inputFile)

    /**
     * Each recording has exactly one uploaded file ID or base64 data URL. Submit tool audio when
     * creating a response over HTTP or WebSocket (`response.create`), counting input tokens, or
     * compacting. `response.steer` and direct Conversations writes do not support tool audio.
     */
    fun inputAudio(): Optional<ResponseToolAudio> = Optional.ofNullable(inputAudio)

    fun isInputText(): Boolean = inputText != null

    fun isInputImage(): Boolean = inputImage != null

    fun isInputFile(): Boolean = inputFile != null

    fun isInputAudio(): Boolean = inputAudio != null

    /** A text input to the model. */
    fun asInputText(): ResponseInputTextContent = inputText.getOrThrow("inputText")

    /**
     * An image input to the model. Learn about
     * [image inputs](https://developers.openai.com/api/docs/guides/images-vision)
     */
    fun asInputImage(): ResponseInputImageContent = inputImage.getOrThrow("inputImage")

    /** A file input to the model. */
    fun asInputFile(): ResponseInputFileContent = inputFile.getOrThrow("inputFile")

    /**
     * Each recording has exactly one uploaded file ID or base64 data URL. Submit tool audio when
     * creating a response over HTTP or WebSocket (`response.create`), counting input tokens, or
     * compacting. `response.steer` and direct Conversations writes do not support tool audio.
     */
    fun asInputAudio(): ResponseToolAudio = inputAudio.getOrThrow("inputAudio")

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
     * Optional<String> result = responseFunctionCallOutputItem.accept(new ResponseFunctionCallOutputItem.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitInputText(ResponseInputTextContent inputText) {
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
            inputAudio != null -> visitor.visitInputAudio(inputAudio)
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
    fun validate(): ResponseFunctionCallOutputItem = apply {
        if (validated) {
            return@apply
        }

        when {
            inputText != null -> inputText.validate()
            inputImage != null -> inputImage.validate()
            inputFile != null -> inputFile.validate()
            inputAudio != null -> inputAudio.validate()
            else -> throw OpenAIInvalidDataException("Unknown ResponseFunctionCallOutputItem")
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
            inputText != null -> inputText.validity()
            inputImage != null -> inputImage.validity()
            inputFile != null -> inputFile.validity()
            inputAudio != null -> inputAudio.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ResponseFunctionCallOutputItem &&
            inputText == other.inputText &&
            inputImage == other.inputImage &&
            inputFile == other.inputFile &&
            inputAudio == other.inputAudio &&
            (inputText != null ||
                inputImage != null ||
                inputFile != null ||
                inputAudio != null ||
                _json == other._json)
    }

    override fun hashCode(): Int =
        if (inputText == null && inputImage == null && inputFile == null && inputAudio == null)
            Objects.hash(_json)
        else Objects.hash(inputText, inputImage, inputFile, inputAudio)

    override fun toString(): String =
        when {
            inputText != null -> "ResponseFunctionCallOutputItem{inputText=$inputText}"
            inputImage != null -> "ResponseFunctionCallOutputItem{inputImage=$inputImage}"
            inputFile != null -> "ResponseFunctionCallOutputItem{inputFile=$inputFile}"
            inputAudio != null -> "ResponseFunctionCallOutputItem{inputAudio=$inputAudio}"
            _json != null -> "ResponseFunctionCallOutputItem{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid ResponseFunctionCallOutputItem")
        }

    companion object {

        /** A text input to the model. */
        @JvmStatic
        fun ofInputText(inputText: ResponseInputTextContent) =
            ResponseFunctionCallOutputItem(inputText = inputText)

        /**
         * An image input to the model. Learn about
         * [image inputs](https://developers.openai.com/api/docs/guides/images-vision)
         */
        @JvmStatic
        fun ofInputImage(inputImage: ResponseInputImageContent) =
            ResponseFunctionCallOutputItem(inputImage = inputImage)

        /** A file input to the model. */
        @JvmStatic
        fun ofInputFile(inputFile: ResponseInputFileContent) =
            ResponseFunctionCallOutputItem(inputFile = inputFile)

        /**
         * Each recording has exactly one uploaded file ID or base64 data URL. Submit tool audio
         * when creating a response over HTTP or WebSocket (`response.create`), counting input
         * tokens, or compacting. `response.steer` and direct Conversations writes do not support
         * tool audio.
         */
        @JvmStatic
        fun ofInputAudio(inputAudio: ResponseToolAudio) =
            ResponseFunctionCallOutputItem(inputAudio = inputAudio)
    }

    /**
     * An interface that defines how to map each variant of [ResponseFunctionCallOutputItem] to a
     * value of type [T].
     */
    interface Visitor<out T> {

        /** A text input to the model. */
        fun visitInputText(inputText: ResponseInputTextContent): T =
            unknown(JsonValue.from(inputText))

        /**
         * An image input to the model. Learn about
         * [image inputs](https://developers.openai.com/api/docs/guides/images-vision)
         */
        fun visitInputImage(inputImage: ResponseInputImageContent): T =
            unknown(JsonValue.from(inputImage))

        /** A file input to the model. */
        fun visitInputFile(inputFile: ResponseInputFileContent): T =
            unknown(JsonValue.from(inputFile))

        /**
         * Each recording has exactly one uploaded file ID or base64 data URL. Submit tool audio
         * when creating a response over HTTP or WebSocket (`response.create`), counting input
         * tokens, or compacting. `response.steer` and direct Conversations writes do not support
         * tool audio.
         */
        fun visitInputAudio(inputAudio: ResponseToolAudio): T = unknown(JsonValue.from(inputAudio))

        /**
         * Maps an unknown variant of [ResponseFunctionCallOutputItem] to a value of type [T].
         *
         * An instance of [ResponseFunctionCallOutputItem] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * Unhandled known JSON variants reach this method as JSON values.
         *
         * @throws OpenAIInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw OpenAIInvalidDataException("Unknown ResponseFunctionCallOutputItem")
        }
    }

    internal class Deserializer :
        BaseDeserializer<ResponseFunctionCallOutputItem>(ResponseFunctionCallOutputItem::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): ResponseFunctionCallOutputItem {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "input_text" -> {
                    return tryDeserialize(node, ResponseInputTextContent::class.javaObjectType)
                        ?.let { ResponseFunctionCallOutputItem(inputText = it, _json = json) }
                        ?: ResponseFunctionCallOutputItem(_json = json)
                }
                "input_image" -> {
                    return tryDeserialize(node, ResponseInputImageContent::class.javaObjectType)
                        ?.let { ResponseFunctionCallOutputItem(inputImage = it, _json = json) }
                        ?: ResponseFunctionCallOutputItem(_json = json)
                }
                "input_file" -> {
                    return tryDeserialize(node, ResponseInputFileContent::class.javaObjectType)
                        ?.let { ResponseFunctionCallOutputItem(inputFile = it, _json = json) }
                        ?: ResponseFunctionCallOutputItem(_json = json)
                }
                "input_audio" -> {
                    return tryDeserialize(node, ResponseToolAudio::class.javaObjectType)?.let {
                        ResponseFunctionCallOutputItem(inputAudio = it, _json = json)
                    } ?: ResponseFunctionCallOutputItem(_json = json)
                }
            }

            return ResponseFunctionCallOutputItem(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<ResponseFunctionCallOutputItem>(ResponseFunctionCallOutputItem::class) {

        override fun serialize(
            value: ResponseFunctionCallOutputItem,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.inputText != null -> generator.writeObject(value.inputText)
                value.inputImage != null -> generator.writeObject(value.inputImage)
                value.inputFile != null -> generator.writeObject(value.inputFile)
                value.inputAudio != null -> generator.writeObject(value.inputAudio)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid ResponseFunctionCallOutputItem")
            }
        }
    }
}
