// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ClockToolTest {

    @Test
    fun createAndRoundtrip() {
        val clockTool = ClockTool.builder().build()

        val jsonMapper = jsonMapper()

        val roundtrippedClockTool =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(clockTool),
                jacksonTypeRef<ClockTool>(),
            )

        assertThat(roundtrippedClockTool).isEqualTo(clockTool)
    }
}
