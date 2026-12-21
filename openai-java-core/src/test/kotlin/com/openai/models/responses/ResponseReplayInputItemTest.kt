// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import com.openai.errors.OpenAIInvalidDataException
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class ResponseReplayInputItemTest {

    @Test
    fun ofReasoningDeadlineParam() {
        val reasoningDeadlineParam =
            ResponseReasoningDeadlineParam.builder()
                .id("rd_123")
                .deadline("+00:00")
                .reason(ResponseReasoningDeadlineParam.Reason.ACTIVATED)
                .build()

        val responseReplayInputItem =
            ResponseReplayInputItem.ofReasoningDeadlineParam(reasoningDeadlineParam)

        assertThat(responseReplayInputItem.reasoningDeadlineParam())
            .contains(reasoningDeadlineParam)
        assertThat(responseReplayInputItem.currentTimeReminderParam()).isEmpty
        assertThat(responseReplayInputItem.clockCallParam()).isEmpty
        assertThat(responseReplayInputItem.clockCallOutputParam()).isEmpty
    }

    @Test
    fun ofReasoningDeadlineParamRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseReplayInputItem =
            ResponseReplayInputItem.ofReasoningDeadlineParam(
                ResponseReasoningDeadlineParam.builder()
                    .id("rd_123")
                    .deadline("+00:00")
                    .reason(ResponseReasoningDeadlineParam.Reason.ACTIVATED)
                    .build()
            )

        val roundtrippedResponseReplayInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseReplayInputItem),
                jacksonTypeRef<ResponseReplayInputItem>(),
            )

        assertThat(roundtrippedResponseReplayInputItem).isEqualTo(responseReplayInputItem)
    }

    @Test
    fun ofCurrentTimeReminderParam() {
        val currentTimeReminderParam =
            ResponseCurrentTimeReminderParam.builder().id("ctr_123").currentTime("+00:00").build()

        val responseReplayInputItem =
            ResponseReplayInputItem.ofCurrentTimeReminderParam(currentTimeReminderParam)

        assertThat(responseReplayInputItem.reasoningDeadlineParam()).isEmpty
        assertThat(responseReplayInputItem.currentTimeReminderParam())
            .contains(currentTimeReminderParam)
        assertThat(responseReplayInputItem.clockCallParam()).isEmpty
        assertThat(responseReplayInputItem.clockCallOutputParam()).isEmpty
    }

    @Test
    fun ofCurrentTimeReminderParamRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseReplayInputItem =
            ResponseReplayInputItem.ofCurrentTimeReminderParam(
                ResponseCurrentTimeReminderParam.builder()
                    .id("ctr_123")
                    .currentTime("+00:00")
                    .build()
            )

        val roundtrippedResponseReplayInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseReplayInputItem),
                jacksonTypeRef<ResponseReplayInputItem>(),
            )

        assertThat(roundtrippedResponseReplayInputItem).isEqualTo(responseReplayInputItem)
    }

    @Test
    fun ofClockCallParam() {
        val clockCallParam = ResponseClockCallParam.builder().id("cc_123").callId("call_id").build()

        val responseReplayInputItem = ResponseReplayInputItem.ofClockCallParam(clockCallParam)

        assertThat(responseReplayInputItem.reasoningDeadlineParam()).isEmpty
        assertThat(responseReplayInputItem.currentTimeReminderParam()).isEmpty
        assertThat(responseReplayInputItem.clockCallParam()).contains(clockCallParam)
        assertThat(responseReplayInputItem.clockCallOutputParam()).isEmpty
    }

    @Test
    fun ofClockCallParamRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseReplayInputItem =
            ResponseReplayInputItem.ofClockCallParam(
                ResponseClockCallParam.builder().id("cc_123").callId("call_id").build()
            )

        val roundtrippedResponseReplayInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseReplayInputItem),
                jacksonTypeRef<ResponseReplayInputItem>(),
            )

        assertThat(roundtrippedResponseReplayInputItem).isEqualTo(responseReplayInputItem)
    }

    @Test
    fun ofClockCallOutputParam() {
        val clockCallOutputParam =
            ResponseClockCallOutputParam.builder()
                .id("cco_123")
                .callId("call_id")
                .output("+00:00")
                .build()

        val responseReplayInputItem =
            ResponseReplayInputItem.ofClockCallOutputParam(clockCallOutputParam)

        assertThat(responseReplayInputItem.reasoningDeadlineParam()).isEmpty
        assertThat(responseReplayInputItem.currentTimeReminderParam()).isEmpty
        assertThat(responseReplayInputItem.clockCallParam()).isEmpty
        assertThat(responseReplayInputItem.clockCallOutputParam()).contains(clockCallOutputParam)
    }

    @Test
    fun ofClockCallOutputParamRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseReplayInputItem =
            ResponseReplayInputItem.ofClockCallOutputParam(
                ResponseClockCallOutputParam.builder()
                    .id("cco_123")
                    .callId("call_id")
                    .output("+00:00")
                    .build()
            )

        val roundtrippedResponseReplayInputItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseReplayInputItem),
                jacksonTypeRef<ResponseReplayInputItem>(),
            )

        assertThat(roundtrippedResponseReplayInputItem).isEqualTo(responseReplayInputItem)
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val responseReplayInputItem =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<ResponseReplayInputItem>())

        val e = assertThrows<OpenAIInvalidDataException> { responseReplayInputItem.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
