// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.blocking.admin.organization

import com.openai.TestServerExtension
import com.openai.client.okhttp.OpenAIOkHttpClient
import com.openai.models.admin.organization.apikeysettings.ApiKeySettingUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class ApiKeySettingServiceTest {

    @Test
    fun retrieve() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val apiKeySettingService = client.admin().organization().apiKeySettings()

        val organizationApiKeySettings = apiKeySettingService.retrieve()

        organizationApiKeySettings.validate()
    }

    @Test
    fun update() {
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val apiKeySettingService = client.admin().organization().apiKeySettings()

        val organizationApiKeySettings =
            apiKeySettingService.update(
                ApiKeySettingUpdateParams.builder()
                    .creation(
                        ApiKeySettingUpdateParams.Creation.builder()
                            .serviceAccountKeys(
                                ApiKeySettingUpdateParams.Creation.ServiceAccountKeys.builder()
                                    .allowed(true)
                                    .build()
                            )
                            .userOwnedProjectKeys(
                                ApiKeySettingUpdateParams.Creation.UserOwnedProjectKeys.builder()
                                    .allowed(true)
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )

        organizationApiKeySettings.validate()
    }
}
