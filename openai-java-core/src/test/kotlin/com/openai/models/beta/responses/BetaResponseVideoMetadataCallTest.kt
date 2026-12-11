// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResponseVideoMetadataCallTest {

    @Test
    fun createAndRoundtrip() {
        val betaResponseVideoMetadataCall =
            BetaResponseVideoMetadataCall.builder()
                .id("id")
                .callId("call_id")
                .execution(BetaResponseVideoMetadataCall.Execution.CLIENT)
                .agent(
                    BetaResponseVideoMetadataCall.Agent.builder().agentName("agent_name").build()
                )
                .fileId("file_id")
                .videoId("video_id")
                .build()

        assertThat(betaResponseVideoMetadataCall.id()).contains("id")
        assertThat(betaResponseVideoMetadataCall.callId()).contains("call_id")
        assertThat(betaResponseVideoMetadataCall.execution())
            .contains(BetaResponseVideoMetadataCall.Execution.CLIENT)
        assertThat(betaResponseVideoMetadataCall.agent())
            .contains(BetaResponseVideoMetadataCall.Agent.builder().agentName("agent_name").build())
        assertThat(betaResponseVideoMetadataCall.fileId()).contains("file_id")
        assertThat(betaResponseVideoMetadataCall.videoId()).contains("video_id")

        val jsonMapper = jsonMapper()

        val roundtrippedBetaResponseVideoMetadataCall =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseVideoMetadataCall),
                jacksonTypeRef<BetaResponseVideoMetadataCall>(),
            )

        assertThat(roundtrippedBetaResponseVideoMetadataCall)
            .isEqualTo(betaResponseVideoMetadataCall)
    }
}
