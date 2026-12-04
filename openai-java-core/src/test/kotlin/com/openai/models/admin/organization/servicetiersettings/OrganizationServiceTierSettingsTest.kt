// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.servicetiersettings

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OrganizationServiceTierSettingsTest {

    @Test
    fun createAndRoundtrip() {
        val organizationServiceTierSettings =
            OrganizationServiceTierSettings.builder().enabledTiersAll().build()

        assertThat(organizationServiceTierSettings.enabledTiers())
            .isEqualTo(OrganizationServiceTierSettings.EnabledTiers.ofAll())

        val jsonMapper = jsonMapper()

        val roundtrippedOrganizationServiceTierSettings =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(organizationServiceTierSettings),
                jacksonTypeRef<OrganizationServiceTierSettings>(),
            )

        assertThat(roundtrippedOrganizationServiceTierSettings)
            .isEqualTo(organizationServiceTierSettings)
    }
}
