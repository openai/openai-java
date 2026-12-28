// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.images

import com.openai.core.MultipartField
import java.io.InputStream
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ImageEditParamsTest {

    @Test
    fun create() {
        ImageEditParams.builder()
            .image("Example data".byteInputStream())
            .prompt("A cute baby sea otter wearing a beret")
            .background(ImageEditParams.Background.TRANSPARENT)
            .complexity(ImageEditParams.Complexity.LOW)
            .encryptedEditState("encrypted_edit_state")
            .frameCount(2L)
            .frameDurationMs(20L)
            .inputFidelity(ImageEditParams.InputFidelity.HIGH)
            .markup("Example data".byteInputStream())
            .mask("Example data".byteInputStream())
            .model(ImageModel.GPT_IMAGE_2_6_FLARE)
            .moderation(ImageEditParams.Moderation.AUTO)
            .n(1L)
            .outputCompression(100L)
            .outputFormat(ImageEditParams.OutputFormat.PNG)
            .partialImages(1L)
            .quality(ImageEditParams.Quality.HIGH)
            .responseFormat(ImageEditParams.ResponseFormat.URL)
            .safetyIdentifier("user-1234")
            .size(ImageEditParams.Size._1024X1024)
            .svg(
                ImageEditParams.Svg.builder()
                    .model("x")
                    .reasoning(
                        ImageEditParams.Svg.Reasoning.builder()
                            .effort(ImageEditParams.Svg.Reasoning.ReasoningEffortEnum.NONE)
                            .build()
                    )
                    .build()
            )
            .user("user-1234")
            .build()
    }

    @Test
    fun body() {
        val params =
            ImageEditParams.builder()
                .image("Example data".byteInputStream())
                .prompt("A cute baby sea otter wearing a beret")
                .background(ImageEditParams.Background.TRANSPARENT)
                .complexity(ImageEditParams.Complexity.LOW)
                .encryptedEditState("encrypted_edit_state")
                .frameCount(2L)
                .frameDurationMs(20L)
                .inputFidelity(ImageEditParams.InputFidelity.HIGH)
                .markup("Example data".byteInputStream())
                .mask("Example data".byteInputStream())
                .model(ImageModel.GPT_IMAGE_2_6_FLARE)
                .moderation(ImageEditParams.Moderation.AUTO)
                .n(1L)
                .outputCompression(100L)
                .outputFormat(ImageEditParams.OutputFormat.PNG)
                .partialImages(1L)
                .quality(ImageEditParams.Quality.HIGH)
                .responseFormat(ImageEditParams.ResponseFormat.URL)
                .safetyIdentifier("user-1234")
                .size(ImageEditParams.Size._1024X1024)
                .svg(
                    ImageEditParams.Svg.builder()
                        .model("x")
                        .reasoning(
                            ImageEditParams.Svg.Reasoning.builder()
                                .effort(ImageEditParams.Svg.Reasoning.ReasoningEffortEnum.NONE)
                                .build()
                        )
                        .build()
                )
                .user("user-1234")
                .build()

        val body = params._body()

        assertThat(body.filterValues { !it.value.isNull() })
            .usingRecursiveComparison()
            // TODO(AssertJ): Replace this and the `mapValues` below with:
            // https://github.com/assertj/assertj/issues/3165
            .withEqualsForType(
                { a, b -> a.readBytes() contentEquals b.readBytes() },
                InputStream::class.java,
            )
            .isEqualTo(
                mapOf(
                        "image" to
                            MultipartField.builder<ImageEditParams.Image>()
                                .value(
                                    ImageEditParams.Image.ofInputStream(
                                        "Example data".byteInputStream()
                                    )
                                )
                                .contentType("application/octet-stream")
                                .build(),
                        "prompt" to MultipartField.of("A cute baby sea otter wearing a beret"),
                        "background" to MultipartField.of(ImageEditParams.Background.TRANSPARENT),
                        "complexity" to MultipartField.of(ImageEditParams.Complexity.LOW),
                        "encrypted_edit_state" to MultipartField.of("encrypted_edit_state"),
                        "frame_count" to MultipartField.of(2L),
                        "frame_duration_ms" to MultipartField.of(20L),
                        "input_fidelity" to MultipartField.of(ImageEditParams.InputFidelity.HIGH),
                        "markup" to MultipartField.of("Example data".byteInputStream()),
                        "mask" to MultipartField.of("Example data".byteInputStream()),
                        "model" to MultipartField.of(ImageModel.GPT_IMAGE_2_6_FLARE),
                        "moderation" to MultipartField.of(ImageEditParams.Moderation.AUTO),
                        "n" to MultipartField.of(1L),
                        "output_compression" to MultipartField.of(100L),
                        "output_format" to MultipartField.of(ImageEditParams.OutputFormat.PNG),
                        "partial_images" to MultipartField.of(1L),
                        "quality" to MultipartField.of(ImageEditParams.Quality.HIGH),
                        "response_format" to MultipartField.of(ImageEditParams.ResponseFormat.URL),
                        "safety_identifier" to MultipartField.of("user-1234"),
                        "size" to MultipartField.of(ImageEditParams.Size._1024X1024),
                        "svg" to
                            MultipartField.of(
                                ImageEditParams.Svg.builder()
                                    .model("x")
                                    .reasoning(
                                        ImageEditParams.Svg.Reasoning.builder()
                                            .effort(
                                                ImageEditParams.Svg.Reasoning.ReasoningEffortEnum
                                                    .NONE
                                            )
                                            .build()
                                    )
                                    .build()
                            ),
                        "user" to MultipartField.of("user-1234"),
                    )
                    .mapValues { (_, field) ->
                        field.map { (it as? ByteArray)?.inputStream() ?: it }
                    }
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            ImageEditParams.builder()
                .image("Example data".byteInputStream())
                .prompt("A cute baby sea otter wearing a beret")
                .build()

        val body = params._body()

        assertThat(body.filterValues { !it.value.isNull() })
            .usingRecursiveComparison()
            // TODO(AssertJ): Replace this and the `mapValues` below with:
            // https://github.com/assertj/assertj/issues/3165
            .withEqualsForType(
                { a, b -> a.readBytes() contentEquals b.readBytes() },
                InputStream::class.java,
            )
            .isEqualTo(
                mapOf(
                        "image" to
                            MultipartField.builder<ImageEditParams.Image>()
                                .value(
                                    ImageEditParams.Image.ofInputStream(
                                        "Example data".byteInputStream()
                                    )
                                )
                                .contentType("application/octet-stream")
                                .build(),
                        "prompt" to MultipartField.of("A cute baby sea otter wearing a beret"),
                    )
                    .mapValues { (_, field) ->
                        field.map { (it as? ByteArray)?.inputStream() ?: it }
                    }
            )
    }
}
