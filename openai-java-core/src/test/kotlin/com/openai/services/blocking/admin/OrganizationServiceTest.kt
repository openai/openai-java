// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.admin

import com.openai.TestServerExtension
import com.openai.client.okhttp.OpenAIOkHttpClient
import com.openai.models.admin.organization.OrganizationUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class OrganizationServiceTest {

    @Test
    fun retrieve() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val organizationService = client.admin().organization()

        val organizationProfile = organizationService.retrieve()

        organizationProfile.validate()
    }

    @Test
    fun update() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val organizationService = client.admin().organization()

        val organizationProfile =
            organizationService.update(
                OrganizationUpdateParams.Body.ofTitleUpdate(
                    OrganizationUpdateParams.Body.TitleUpdate.builder()
                        .title("x")
                        .description("description")
                        .build()
                )
            )

        organizationProfile.validate()
    }
}
