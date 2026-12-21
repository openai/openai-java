// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.images

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ImagesResponseTest {

    @Test
    fun createAndRoundtrip() {
        val imagesResponse =
            ImagesResponse.builder()
                .created(0L)
                .background(ImagesResponse.Background.TRANSPARENT)
                .addData(
                    Image.builder()
                        .b64Json("b64_json")
                        .encryptedEditState("encrypted_edit_state")
                        .revisedPrompt("revised_prompt")
                        .url("https://example.com")
                        .build()
                )
                .model("string")
                .outputFormat(ImagesResponse.OutputFormat.PNG)
                .quality(ImagesResponse.Quality.LOW)
                .safetyIdentifier("safety_identifier")
                .size(ImagesResponse.Size._1024X1024)
                .svgUsage(
                    ImagesResponse.SvgUsage.builder()
                        .inputTokens(0L)
                        .model("model")
                        .outputTokens(0L)
                        .reasoningTokens(0L)
                        .totalTokens(0L)
                        .build()
                )
                .usage(
                    ImagesResponse.Usage.builder()
                        .inputTokens(0L)
                        .inputTokensDetails(
                            ImagesResponse.Usage.InputTokensDetails.builder()
                                .imageTokens(0L)
                                .textTokens(0L)
                                .build()
                        )
                        .outputTokens(0L)
                        .totalTokens(0L)
                        .outputTokensDetails(
                            ImagesResponse.Usage.OutputTokensDetails.builder()
                                .imageTokens(0L)
                                .textTokens(0L)
                                .build()
                        )
                        .build()
                )
                .build()

        assertThat(imagesResponse.created()).contains(0L)
        assertThat(imagesResponse.background()).contains(ImagesResponse.Background.TRANSPARENT)
        assertThat(imagesResponse.data().getOrNull())
            .containsExactly(
                Image.builder()
                    .b64Json("b64_json")
                    .encryptedEditState("encrypted_edit_state")
                    .revisedPrompt("revised_prompt")
                    .url("https://example.com")
                    .build()
            )
        assertThat(imagesResponse.model()).contains("string")
        assertThat(imagesResponse.outputFormat()).contains(ImagesResponse.OutputFormat.PNG)
        assertThat(imagesResponse.quality()).contains(ImagesResponse.Quality.LOW)
        assertThat(imagesResponse.safetyIdentifier()).contains("safety_identifier")
        assertThat(imagesResponse.size()).contains(ImagesResponse.Size._1024X1024)
        assertThat(imagesResponse.svgUsage())
            .contains(
                ImagesResponse.SvgUsage.builder()
                    .inputTokens(0L)
                    .model("model")
                    .outputTokens(0L)
                    .reasoningTokens(0L)
                    .totalTokens(0L)
                    .build()
            )
        assertThat(imagesResponse.usage())
            .contains(
                ImagesResponse.Usage.builder()
                    .inputTokens(0L)
                    .inputTokensDetails(
                        ImagesResponse.Usage.InputTokensDetails.builder()
                            .imageTokens(0L)
                            .textTokens(0L)
                            .build()
                    )
                    .outputTokens(0L)
                    .totalTokens(0L)
                    .outputTokensDetails(
                        ImagesResponse.Usage.OutputTokensDetails.builder()
                            .imageTokens(0L)
                            .textTokens(0L)
                            .build()
                    )
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedImagesResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(imagesResponse),
                jacksonTypeRef<ImagesResponse>(),
            )

        assertThat(roundtrippedImagesResponse).isEqualTo(imagesResponse)
    }
}
