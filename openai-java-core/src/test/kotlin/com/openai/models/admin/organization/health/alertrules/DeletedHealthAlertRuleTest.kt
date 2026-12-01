// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.admin.organization.health.alertrules

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DeletedHealthAlertRuleTest {

    @Test
    fun createAndRoundtrip() {
        val deletedHealthAlertRule = DeletedHealthAlertRule.builder().id("id").deleted(true).build()

        assertThat(deletedHealthAlertRule.id()).isEqualTo("id")
        assertThat(deletedHealthAlertRule.deleted()).isEqualTo(true)

        val jsonMapper = jsonMapper()

        val roundtrippedDeletedHealthAlertRule =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(deletedHealthAlertRule),
                jacksonTypeRef<DeletedHealthAlertRule>(),
            )

        assertThat(roundtrippedDeletedHealthAlertRule).isEqualTo(deletedHealthAlertRule)
    }
}
