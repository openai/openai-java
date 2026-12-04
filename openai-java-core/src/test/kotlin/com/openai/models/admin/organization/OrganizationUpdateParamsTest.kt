// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OrganizationUpdateParamsTest {

    @Test
    fun create() {
        OrganizationUpdateParams.builder()
            .body(
                OrganizationUpdateParams.Body.TitleUpdate.builder()
                    .title("x")
                    .description("description")
                    .build()
            )
            .build()
    }

    @Test
    fun body() {
        val params =
            OrganizationUpdateParams.builder()
                .body(
                    OrganizationUpdateParams.Body.TitleUpdate.builder()
                        .title("x")
                        .description("description")
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body)
            .isEqualTo(
                OrganizationUpdateParams.Body.ofTitleUpdate(
                    OrganizationUpdateParams.Body.TitleUpdate.builder()
                        .title("x")
                        .description("description")
                        .build()
                )
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            OrganizationUpdateParams.builder()
                .body(OrganizationUpdateParams.Body.TitleUpdate.builder().title("x").build())
                .build()

        val body = params._body()

        assertThat(body)
            .isEqualTo(
                OrganizationUpdateParams.Body.ofTitleUpdate(
                    OrganizationUpdateParams.Body.TitleUpdate.builder().title("x").build()
                )
            )
    }
}
