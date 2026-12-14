// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin.organization.projects

import com.openai.TestServerExtension
import com.openai.client.okhttp.OpenAIOkHttpClientAsync
import com.openai.models.admin.organization.projects.textwatermarking.TextWatermarkingUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class TextWatermarkingServiceAsyncTest {

    @Test
    fun retrieve() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val textWatermarkingServiceAsync =
            client.admin().organization().projects().textWatermarking()

        val projectTextWatermarkingFuture = textWatermarkingServiceAsync.retrieve("proj_123")

        val projectTextWatermarking = projectTextWatermarkingFuture.get()
        projectTextWatermarking.validate()
    }

    @Test
    fun update() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val textWatermarkingServiceAsync =
            client.admin().organization().projects().textWatermarking()

        val projectTextWatermarkingFuture =
            textWatermarkingServiceAsync.update(
                TextWatermarkingUpdateParams.builder()
                    .projectId("proj_123")
                    .addEnabledModelId("model-id")
                    .source(TextWatermarkingUpdateParams.Source.PROJECT_OVERRIDE)
                    .build()
            )

        val projectTextWatermarking = projectTextWatermarkingFuture.get()
        projectTextWatermarking.validate()
    }
}
