// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseVideoReadToolTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseVideoReadTool =
            BetaResponseVideoReadTool.builder()
                .execution(BetaResponseVideoReadTool.Execution.CLIENT)
                .build()

        assertThat(betaResponseVideoReadTool.execution())
            .contains(BetaResponseVideoReadTool.Execution.CLIENT)

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseVideoReadTool =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseVideoReadTool),
                jacksonTypeRef<BetaResponseVideoReadTool>(),
            )

        assertThat(roundtrippedBetaResponseVideoReadTool).isEqualTo(betaResponseVideoReadTool)
    }
}
