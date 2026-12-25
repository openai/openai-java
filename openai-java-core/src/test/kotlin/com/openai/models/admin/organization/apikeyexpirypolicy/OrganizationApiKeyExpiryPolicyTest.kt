// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.apikeyexpirypolicy

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OrganizationApiKeyExpiryPolicyTest {

    @Test
    fun createAndRoundtrip() {
        val organizationApiKeyExpiryPolicy =
            OrganizationApiKeyExpiryPolicy.builder().maxExpirySeconds(1L).build()

        assertThat(organizationApiKeyExpiryPolicy.maxExpirySeconds()).contains(1L)

        val jsonMapper = jsonMapper()

        val roundtrippedOrganizationApiKeyExpiryPolicy =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(organizationApiKeyExpiryPolicy),
                jacksonTypeRef<OrganizationApiKeyExpiryPolicy>(),
            )

        assertThat(roundtrippedOrganizationApiKeyExpiryPolicy)
            .isEqualTo(organizationApiKeyExpiryPolicy)
    }
}
