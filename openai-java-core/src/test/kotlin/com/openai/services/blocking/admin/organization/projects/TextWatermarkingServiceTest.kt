// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.admin.organization.projects

import com.openai.TestServerExtension
import com.openai.client.okhttp.OpenAIOkHttpClient
import com.openai.models.admin.organization.projects.textwatermarking.TextWatermarkingUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class TextWatermarkingServiceTest {

    @Test
    fun retrieve() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val textWatermarkingService = client.admin().organization().projects().textWatermarking()

        val projectTextWatermarking = textWatermarkingService.retrieve("proj_123")

        projectTextWatermarking.validate()
    }

    @Test
    fun update() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val textWatermarkingService = client.admin().organization().projects().textWatermarking()

        val projectTextWatermarking =
            textWatermarkingService.update(
                TextWatermarkingUpdateParams.builder()
                    .projectId("proj_123")
                    .addEnabledModelId("model-id")
                    .source(TextWatermarkingUpdateParams.Source.PROJECT_OVERRIDE)
                    .build()
            )

        projectTextWatermarking.validate()
    }
}
