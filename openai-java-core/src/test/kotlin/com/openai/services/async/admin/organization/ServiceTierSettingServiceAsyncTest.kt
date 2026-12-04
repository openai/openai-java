// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin.organization

import com.openai.TestServerExtension
import com.openai.client.okhttp.OpenAIOkHttpClientAsync
import com.openai.models.admin.organization.servicetiersettings.ServiceTierSettingUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class ServiceTierSettingServiceAsyncTest {

    @Test
    fun retrieve() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val serviceTierSettingServiceAsync = client.admin().organization().serviceTierSettings()

        val organizationServiceTierSettingsFuture = serviceTierSettingServiceAsync.retrieve()

        val organizationServiceTierSettings = organizationServiceTierSettingsFuture.get()
        organizationServiceTierSettings.validate()
    }

    @Test
    fun update() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val serviceTierSettingServiceAsync = client.admin().organization().serviceTierSettings()

        val organizationServiceTierSettingsFuture =
            serviceTierSettingServiceAsync.update(
                ServiceTierSettingUpdateParams.builder().enabledTiersAll().build()
            )

        val organizationServiceTierSettings = organizationServiceTierSettingsFuture.get()
        organizationServiceTierSettings.validate()
    }
}
