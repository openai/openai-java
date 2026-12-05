// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.historystores

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class HistoryStoreDeletedTest {

    @Test
    fun createAndRoundtrip() {
        val historyStoreDeleted = HistoryStoreDeleted.builder().id("id").deleted(true).build()

        assertThat(historyStoreDeleted.id()).isEqualTo("id")
        assertThat(historyStoreDeleted.deleted()).isEqualTo(true)

        val jsonMapper = jsonMapper()

        val roundtrippedHistoryStoreDeleted =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(historyStoreDeleted),
                jacksonTypeRef<HistoryStoreDeleted>(),
            )

        assertThat(roundtrippedHistoryStoreDeleted).isEqualTo(historyStoreDeleted)
    }
}
