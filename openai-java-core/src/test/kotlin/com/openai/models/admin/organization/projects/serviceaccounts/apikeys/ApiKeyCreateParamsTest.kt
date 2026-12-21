// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.projects.serviceaccounts.apikeys

import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ApiKeyCreateParamsTest {

    @Test
    fun create() {
        ApiKeyCreateParams.builder()
            .projectId("project_id")
            .serviceAccountId("service_account_id")
            .expiresInSeconds(1L)
            .name("name")
            .addScope("string")
            .spendLimit(ApiKeyCreateParams.SpendLimit.builder().thresholdAmount(1L).build())
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            ApiKeyCreateParams.builder()
                .projectId("project_id")
                .serviceAccountId("service_account_id")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("project_id")
        assertThat(params._pathParam(1)).isEqualTo("service_account_id")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            ApiKeyCreateParams.builder()
                .projectId("project_id")
                .serviceAccountId("service_account_id")
                .expiresInSeconds(1L)
                .name("name")
                .addScope("string")
                .spendLimit(ApiKeyCreateParams.SpendLimit.builder().thresholdAmount(1L).build())
                .build()

        val body = params._body()

        assertThat(body.expiresInSeconds()).contains(1L)
        assertThat(body.name()).contains("name")
        assertThat(body.scopes().getOrNull()).containsExactly("string")
        assertThat(body.spendLimit())
            .contains(ApiKeyCreateParams.SpendLimit.builder().thresholdAmount(1L).build())
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            ApiKeyCreateParams.builder()
                .projectId("project_id")
                .serviceAccountId("service_account_id")
                .build()

        val body = params._body()
    }
}
