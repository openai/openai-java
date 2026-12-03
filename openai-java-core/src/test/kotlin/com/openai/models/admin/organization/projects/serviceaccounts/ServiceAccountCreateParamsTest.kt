// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.serviceaccounts

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ServiceAccountCreateParamsTest {

    @Test
    fun create() {
        ServiceAccountCreateParams.builder()
            .projectId("project_id")
            .name("name")
            .createServiceAccountOnly(true)
            .expiresInSeconds(1L)
            .spendLimit(ServiceAccountCreateParams.SpendLimit.builder().thresholdAmount(1L).build())
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            ServiceAccountCreateParams.builder().projectId("project_id").name("name").build()

        assertThat(params._pathParam(0)).isEqualTo("project_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            ServiceAccountCreateParams.builder()
                .projectId("project_id")
                .name("name")
                .createServiceAccountOnly(true)
                .expiresInSeconds(1L)
                .spendLimit(
                    ServiceAccountCreateParams.SpendLimit.builder().thresholdAmount(1L).build()
                )
                .build()

        val body = params._body()

        assertThat(body.nameOrThrow()).isEqualTo("name")
        assertThat(body.createServiceAccountOnly()).contains(true)
        assertThat(body.expiresInSeconds()).contains(1L)
        assertThat(body.spendLimit())
            .contains(ServiceAccountCreateParams.SpendLimit.builder().thresholdAmount(1L).build())
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            ServiceAccountCreateParams.builder().projectId("project_id").name("name").build()

        val body = params._body()

        assertThat(body.nameOrThrow()).isEqualTo("name")
    }
}
