// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async

import com.openai.TestServerExtension
import com.openai.client.okhttp.OpenAIOkHttpClientAsync
import com.openai.models.images.ImageEditParams
import com.openai.models.images.ImageGenerateParams
import com.openai.models.images.ImageModel
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class ImageServiceAsyncStreamingServerContractTest {

    @Test
    fun editStreaming() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val imageServiceAsync = client.images()

        val imagesResponseStreamResponse =
            imageServiceAsync.editStreaming(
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
            )

        val received = java.util.concurrent.atomic.AtomicInteger()
        val onCompleteFuture =
            imagesResponseStreamResponse
                .subscribe { event ->
                    event.validate()
                    received.incrementAndGet()
                }
                .onCompleteFuture()
        onCompleteFuture.get()
        check(received.get() > 0) { "Expected at least one streaming event" }
    }

    @Test
    fun generateStreaming() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val imageServiceAsync = client.images()

        val imagesResponseStreamResponse =
            imageServiceAsync.generateStreaming(
                ImageGenerateParams.builder()
                    .prompt("A cute baby sea otter")
                    .background(ImageGenerateParams.Background.TRANSPARENT)
                    .complexity(ImageGenerateParams.Complexity.LOW)
                    .frameCount(2L)
                    .frameDurationMs(20L)
                    .model(ImageModel.GPT_IMAGE_2_6_FLARE)
                    .moderation(ImageGenerateParams.Moderation.LOW)
                    .n(1L)
                    .outputCompression(100L)
                    .outputFormat(ImageGenerateParams.OutputFormat.PNG)
                    .partialImages(1L)
                    .quality(ImageGenerateParams.Quality.MEDIUM)
                    .responseFormat(ImageGenerateParams.ResponseFormat.URL)
                    .safetyIdentifier("user-1234")
                    .size(ImageGenerateParams.Size._1024X1024)
                    .style(ImageGenerateParams.Style.VIVID)
                    .svg(
                        ImageGenerateParams.Svg.builder()
                            .model("x")
                            .reasoning(
                                ImageGenerateParams.Svg.Reasoning.builder()
                                    .effort(ImageGenerateParams.Svg.Reasoning.Effort.NONE)
                                    .build()
                            )
                            .build()
                    )
                    .user("user-1234")
                    .build()
            )

        val received = java.util.concurrent.atomic.AtomicInteger()
        val onCompleteFuture =
            imagesResponseStreamResponse
                .subscribe { event ->
                    event.validate()
                    received.incrementAndGet()
                }
                .onCompleteFuture()
        onCompleteFuture.get()
        check(received.get() > 0) { "Expected at least one streaming event" }
    }
}
