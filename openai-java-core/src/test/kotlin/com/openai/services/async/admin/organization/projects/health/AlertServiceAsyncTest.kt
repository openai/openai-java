// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.services.async.admin.organization.projects.health

import com.openai.TestServerExtension
import com.openai.client.okhttp.OpenAIOkHttpClientAsync
import com.openai.models.admin.organization.projects.health.alerts.AlertRetrieveParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class AlertServiceAsyncTest {

    @Test
    fun retrieve() {
        val client =
            OpenAIOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .adminApiKey("My Admin API Key")
                .build()
        val alertServiceAsync = client.admin().organization().projects().health().alerts()

        val healthAlertFuture =
            alertServiceAsync.retrieve(
                AlertRetrieveParams.builder().projectId("x").alertId("alert_id").build()
            )

        val healthAlert = healthAlertFuture.get()
        healthAlert.validate()
    }
}
