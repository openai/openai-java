// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.webhooks

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OrganizationWebhookEventTypeListTest {

    @Test
    fun createAndRoundtrip() {
        val organizationWebhookEventTypeList =
            OrganizationWebhookEventTypeList.builder().addData("string").build()

        assertThat(organizationWebhookEventTypeList.data().getOrNull()).containsExactly("string")

        val jsonMapper = jsonMapper()

        val roundtrippedOrganizationWebhookEventTypeList =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(organizationWebhookEventTypeList),
                jacksonTypeRef<OrganizationWebhookEventTypeList>(),
            )

        assertThat(roundtrippedOrganizationWebhookEventTypeList)
            .isEqualTo(organizationWebhookEventTypeList)
    }
}
