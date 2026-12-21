// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.apikeysettings

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OrganizationApiKeySettingsTest {

    @Test
    fun createAndRoundtrip() {
        val organizationApiKeySettings =
            OrganizationApiKeySettings.builder()
                .creation(
                    OrganizationApiKeySettings.Creation.builder()
                        .serviceAccountKeys(
                            OrganizationApiKeySettings.Creation.ServiceAccountKeys.builder()
                                .allowed(true)
                                .build()
                        )
                        .userOwnedProjectKeys(
                            OrganizationApiKeySettings.Creation.UserOwnedProjectKeys.builder()
                                .allowed(true)
                                .build()
                        )
                        .build()
                )
                .build()

        assertThat(organizationApiKeySettings.creation())
            .contains(
                OrganizationApiKeySettings.Creation.builder()
                    .serviceAccountKeys(
                        OrganizationApiKeySettings.Creation.ServiceAccountKeys.builder()
                            .allowed(true)
                            .build()
                    )
                    .userOwnedProjectKeys(
                        OrganizationApiKeySettings.Creation.UserOwnedProjectKeys.builder()
                            .allowed(true)
                            .build()
                    )
                    .build()
            )

        val jsonMapper = jsonMapper()

        val roundtrippedOrganizationApiKeySettings =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(organizationApiKeySettings),
                jacksonTypeRef<OrganizationApiKeySettings>(),
            )

        assertThat(roundtrippedOrganizationApiKeySettings).isEqualTo(organizationApiKeySettings)
    }
}
