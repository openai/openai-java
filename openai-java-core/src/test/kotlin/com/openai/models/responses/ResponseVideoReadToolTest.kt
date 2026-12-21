// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ResponseVideoReadToolTest {

    @Test
    fun createAndRoundtrip() {
        val responseVideoReadTool =
            ResponseVideoReadTool.builder()
                .execution(ResponseVideoReadTool.Execution.CLIENT)
                .build()

        assertThat(responseVideoReadTool.execution())
            .contains(ResponseVideoReadTool.Execution.CLIENT)

        val jsonMapper = jsonMapper()

        val roundtrippedResponseVideoReadTool =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseVideoReadTool),
                jacksonTypeRef<ResponseVideoReadTool>(),
            )

        assertThat(roundtrippedResponseVideoReadTool).isEqualTo(responseVideoReadTool)
    }
}
