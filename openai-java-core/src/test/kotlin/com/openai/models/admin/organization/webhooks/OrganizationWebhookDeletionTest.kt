// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.webhooks

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OrganizationWebhookDeletionTest {

    @Test
    fun createAndRoundtrip() {
        val organizationWebhookDeletion = OrganizationWebhookDeletion.builder().id("id").build()

        assertThat(organizationWebhookDeletion.id()).contains("id")

        val jsonMapper = jsonMapper()

        val roundtrippedOrganizationWebhookDeletion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(organizationWebhookDeletion),
                jacksonTypeRef<OrganizationWebhookDeletion>(),
            )

        assertThat(roundtrippedOrganizationWebhookDeletion).isEqualTo(organizationWebhookDeletion)
    }
}
