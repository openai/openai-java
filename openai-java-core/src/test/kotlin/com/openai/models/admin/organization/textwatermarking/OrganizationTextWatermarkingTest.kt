// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.textwatermarking

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OrganizationTextWatermarkingTest {

    @Test
    fun createAndRoundtrip() {
        val organizationTextWatermarking =
            OrganizationTextWatermarking.builder().addEnabledModelId("string").build()

        assertThat(organizationTextWatermarking.enabledModelIds().getOrNull())
            .containsExactly("string")

        val jsonMapper = jsonMapper()

        val roundtrippedOrganizationTextWatermarking =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(organizationTextWatermarking),
                jacksonTypeRef<OrganizationTextWatermarking>(),
            )

        assertThat(roundtrippedOrganizationTextWatermarking).isEqualTo(organizationTextWatermarking)
    }
}
