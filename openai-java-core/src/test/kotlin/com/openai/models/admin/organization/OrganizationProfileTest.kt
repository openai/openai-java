// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OrganizationProfileTest {

    @Test
    fun createAndRoundtrip() {
        val organizationProfile =
            OrganizationProfile.builder()
                .id("id")
                .createdAt(0L)
                .description("description")
                .name("name")
                .personal(true)
                .title("title")
                .build()

        assertThat(organizationProfile.id()).isEqualTo("id")
        assertThat(organizationProfile.createdAt()).isEqualTo(0L)
        assertThat(organizationProfile.description()).contains("description")
        assertThat(organizationProfile.name()).contains("name")
        assertThat(organizationProfile.personal()).isEqualTo(true)
        assertThat(organizationProfile.title()).contains("title")

        val jsonMapper = jsonMapper()

        val roundtrippedOrganizationProfile =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(organizationProfile),
                jacksonTypeRef<OrganizationProfile>(),
            )

        assertThat(roundtrippedOrganizationProfile).isEqualTo(organizationProfile)
    }
}
