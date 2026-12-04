// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin

import com.openai.TestServerExtension
import com.openai.client.okhttp.OpenAIOkHttpClientAsync
import com.openai.models.admin.organization.OrganizationUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class OrganizationServiceAsyncTest {

    @Test
    fun retrieve() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val organizationServiceAsync = client.admin().organization()

        val organizationProfileFuture = organizationServiceAsync.retrieve()

        val organizationProfile = organizationProfileFuture.get()
        organizationProfile.validate()
    }

    @Test
    fun update() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val organizationServiceAsync = client.admin().organization()

        val organizationProfileFuture =
            organizationServiceAsync.update(
                OrganizationUpdateParams.Body.ofTitleUpdate(
                    OrganizationUpdateParams.Body.TitleUpdate.builder()
                        .title("x")
                        .description("description")
                        .build()
                )
            )

        val organizationProfile = organizationProfileFuture.get()
        organizationProfile.validate()
    }
}
