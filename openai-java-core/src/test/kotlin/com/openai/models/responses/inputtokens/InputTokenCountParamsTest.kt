// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses.inputtokens

import com.openai.core.JsonValue
import com.openai.models.Reasoning
import com.openai.models.ReasoningEffort
import com.openai.models.ResponseFormatText
import com.openai.models.responses.FunctionTool
import com.openai.models.responses.Tool
import com.openai.models.responses.ToolChoiceOptions
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class InputTokenCountParamsTest {

    @Test
    fun create() {
        InputTokenCountParams.builder()
            .accessPrograms(
                InputTokenCountParams.AccessPrograms.builder()
                    .cyber(InputTokenCountParams.AccessPrograms.Cyber.STANDARD)
                    .build()
            )
            .conversation("string")
            .input("string")
            .instructions("instructions")
            .model("model")
            .parallelToolCalls(true)
            .personality(InputTokenCountParams.Personality.FRIENDLY)
            .previousResponseId("resp_123")
            .reasoning(
                Reasoning.builder()
                    .context(Reasoning.Context.AUTO)
                    .effort(ReasoningEffort.NONE)
                    .experimental(
                        Reasoning.Experimental.builder()
                            .persistent(
                                Reasoning.Experimental.Persistent.builder()
                                    .deadline(Reasoning.Experimental.Persistent.Deadline._24H)
                                    .build()
                            )
                            .build()
                    )
                    .generateSummary(Reasoning.GenerateSummary.AUTO)
                    .mode(Reasoning.Mode.STANDARD)
                    .summary(Reasoning.Summary.AUTO)
                    .build()
            )
            .text(
                InputTokenCountParams.Text.builder()
                    .format(ResponseFormatText.builder().build())
                    .verbosity(InputTokenCountParams.Text.Verbosity.LOW)
                    .build()
            )
            .toolChoice(ToolChoiceOptions.NONE)
            .addTool(
                FunctionTool.builder()
                    .name("name")
                    .parameters(
                        FunctionTool.Parameters.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .strict(true)
                    .addAllowedCaller(FunctionTool.AllowedCaller.DIRECT)
                    .async(true)
                    .deferLoading(true)
                    .description("description")
                    .outputSchema(
                        FunctionTool.OutputSchema.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .build()
            )
            .truncation(InputTokenCountParams.Truncation.AUTO)
            .build()
    }

    @Test
    fun body() {
        val params =
            InputTokenCountParams.builder()
                .accessPrograms(
                    InputTokenCountParams.AccessPrograms.builder()
                        .cyber(InputTokenCountParams.AccessPrograms.Cyber.STANDARD)
                        .build()
                )
                .conversation("string")
                .input("string")
                .instructions("instructions")
                .model("model")
                .parallelToolCalls(true)
                .personality(InputTokenCountParams.Personality.FRIENDLY)
                .previousResponseId("resp_123")
                .reasoning(
                    Reasoning.builder()
                        .context(Reasoning.Context.AUTO)
                        .effort(ReasoningEffort.NONE)
                        .experimental(
                            Reasoning.Experimental.builder()
                                .persistent(
                                    Reasoning.Experimental.Persistent.builder()
                                        .deadline(Reasoning.Experimental.Persistent.Deadline._24H)
                                        .build()
                                )
                                .build()
                        )
                        .generateSummary(Reasoning.GenerateSummary.AUTO)
                        .mode(Reasoning.Mode.STANDARD)
                        .summary(Reasoning.Summary.AUTO)
                        .build()
                )
                .text(
                    InputTokenCountParams.Text.builder()
                        .format(ResponseFormatText.builder().build())
                        .verbosity(InputTokenCountParams.Text.Verbosity.LOW)
                        .build()
                )
                .toolChoice(ToolChoiceOptions.NONE)
                .addTool(
                    FunctionTool.builder()
                        .name("name")
                        .parameters(
                            FunctionTool.Parameters.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .strict(true)
                        .addAllowedCaller(FunctionTool.AllowedCaller.DIRECT)
                        .async(true)
                        .deferLoading(true)
                        .description("description")
                        .outputSchema(
                            FunctionTool.OutputSchema.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .build()
                )
                .truncation(InputTokenCountParams.Truncation.AUTO)
                .build()

        val body = params._body()

        assertThat(body.accessPrograms())
            .contains(
                InputTokenCountParams.AccessPrograms.builder()
                    .cyber(InputTokenCountParams.AccessPrograms.Cyber.STANDARD)
                    .build()
            )
        assertThat(body.conversation()).contains(InputTokenCountParams.Conversation.ofId("string"))
        assertThat(body.input()).contains(InputTokenCountParams.Input.ofString("string"))
        assertThat(body.instructions()).contains("instructions")
        assertThat(body.model()).contains("model")
        assertThat(body.parallelToolCalls()).contains(true)
        assertThat(body.personality()).contains(InputTokenCountParams.Personality.FRIENDLY)
        assertThat(body.previousResponseId()).contains("resp_123")
        assertThat(body.reasoning())
            .contains(
                Reasoning.builder()
                    .context(Reasoning.Context.AUTO)
                    .effort(ReasoningEffort.NONE)
                    .experimental(
                        Reasoning.Experimental.builder()
                            .persistent(
                                Reasoning.Experimental.Persistent.builder()
                                    .deadline(Reasoning.Experimental.Persistent.Deadline._24H)
                                    .build()
                            )
                            .build()
                    )
                    .generateSummary(Reasoning.GenerateSummary.AUTO)
                    .mode(Reasoning.Mode.STANDARD)
                    .summary(Reasoning.Summary.AUTO)
                    .build()
            )
        assertThat(body.text())
            .contains(
                InputTokenCountParams.Text.builder()
                    .format(ResponseFormatText.builder().build())
                    .verbosity(InputTokenCountParams.Text.Verbosity.LOW)
                    .build()
            )
        assertThat(body.toolChoice())
            .contains(InputTokenCountParams.ToolChoice.ofOptions(ToolChoiceOptions.NONE))
        assertThat(body.tools().getOrNull())
            .containsExactly(
                Tool.ofFunction(
                    FunctionTool.builder()
                        .name("name")
                        .parameters(
                            FunctionTool.Parameters.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .strict(true)
                        .addAllowedCaller(FunctionTool.AllowedCaller.DIRECT)
                        .async(true)
                        .deferLoading(true)
                        .description("description")
                        .outputSchema(
                            FunctionTool.OutputSchema.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .build()
                )
            )
        assertThat(body.truncation()).contains(InputTokenCountParams.Truncation.AUTO)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = InputTokenCountParams.builder().build()

        val body = params._body()
    }
}
