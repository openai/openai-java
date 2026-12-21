// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin.organization

import com.openai.TestServerExtension
import com.openai.client.okhttp.OpenAIOkHttpClientAsync
import com.openai.models.admin.organization.apikeysettings.ApiKeySettingUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class ApiKeySettingServiceAsyncTest {

    @Test
    fun retrieve() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val apiKeySettingServiceAsync = client.admin().organization().apiKeySettings()

        val organizationApiKeySettingsFuture = apiKeySettingServiceAsync.retrieve()

        val organizationApiKeySettings = organizationApiKeySettingsFuture.get()
        organizationApiKeySettings.validate()
    }

    @Test
    fun update() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val apiKeySettingServiceAsync = client.admin().organization().apiKeySettings()

        val organizationApiKeySettingsFuture =
            apiKeySettingServiceAsync.update(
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

        val organizationApiKeySettings = organizationApiKeySettingsFuture.get()
        organizationApiKeySettings.validate()
    }
}
