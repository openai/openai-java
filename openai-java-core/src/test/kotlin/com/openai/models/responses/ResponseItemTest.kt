// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import com.openai.errors.OpenAIInvalidDataException
import com.openai.models.PromptCacheBreakpointTtl
import com.openai.models.ReasoningEffort
import com.openai.models.ResponseFormatText
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class ResponseItemTest {

    @Test
    fun ofResponseInputMessageItem() {
        val responseInputMessageItem =
            ResponseInputMessageItem.builder()
                .id("id")
                .addContent(
                    ResponseInputText.builder()
                        .text("text")
                        .promptCacheBreakpoint(
                            ResponseInputText.PromptCacheBreakpoint.builder()
                                .ttl(PromptCacheBreakpointTtl._30M)
                                .build()
                        )
                        .build()
                )
                .role(ResponseInputMessageItem.Role.USER)
                .status(ResponseInputMessageItem.Status.IN_PROGRESS)
                .build()

        val responseItem = ResponseItem.ofResponseInputMessageItem(responseInputMessageItem)

        assertThat(responseItem.responseInputMessageItem()).contains(responseInputMessageItem)
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofResponseInputMessageItemRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofResponseInputMessageItem(
                ResponseInputMessageItem.builder()
                    .id("id")
                    .addContent(
                        ResponseInputText.builder()
                            .text("text")
                            .promptCacheBreakpoint(
                                ResponseInputText.PromptCacheBreakpoint.builder()
                                    .ttl(PromptCacheBreakpointTtl._30M)
                                    .build()
                            )
                            .build()
                    )
                    .role(ResponseInputMessageItem.Role.USER)
                    .status(ResponseInputMessageItem.Status.IN_PROGRESS)
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofResponseOutputMessage() {
        val responseOutputMessage =
            ResponseOutputMessage.builder()
                .id("id")
                .addContent(
                    ResponseOutputText.builder()
                        .addAnnotation(
                            ResponseOutputText.Annotation.FileCitation.builder()
                                .fileId("file_id")
                                .filename("filename")
                                .index(0L)
                                .build()
                        )
                        .text("text")
                        .addLogprob(
                            ResponseOutputText.Logprob.builder()
                                .token("token")
                                .addByte(0L)
                                .logprob(0.0)
                                .addTopLogprob(
                                    ResponseOutputText.Logprob.TopLogprob.builder()
                                        .token("token")
                                        .addByte(0L)
                                        .logprob(0.0)
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
                .status(ResponseOutputMessage.Status.IN_PROGRESS)
                .phase(ResponseOutputMessage.Phase.COMMENTARY)
                .build()

        val responseItem = ResponseItem.ofResponseOutputMessage(responseOutputMessage)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).contains(responseOutputMessage)
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofResponseOutputMessageRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofResponseOutputMessage(
                ResponseOutputMessage.builder()
                    .id("id")
                    .addContent(
                        ResponseOutputText.builder()
                            .addAnnotation(
                                ResponseOutputText.Annotation.FileCitation.builder()
                                    .fileId("file_id")
                                    .filename("filename")
                                    .index(0L)
                                    .build()
                            )
                            .text("text")
                            .addLogprob(
                                ResponseOutputText.Logprob.builder()
                                    .token("token")
                                    .addByte(0L)
                                    .logprob(0.0)
                                    .addTopLogprob(
                                        ResponseOutputText.Logprob.TopLogprob.builder()
                                            .token("token")
                                            .addByte(0L)
                                            .logprob(0.0)
                                            .build()
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .status(ResponseOutputMessage.Status.IN_PROGRESS)
                    .phase(ResponseOutputMessage.Phase.COMMENTARY)
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofFileSearchCall() {
        val fileSearchCall =
            ResponseFileSearchToolCall.builder()
                .id("id")
                .addQuery("string")
                .status(ResponseFileSearchToolCall.Status.IN_PROGRESS)
                .addResult(
                    ResponseFileSearchToolCall.Result.builder()
                        .attributes(
                            ResponseFileSearchToolCall.Result.Attributes.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .fileId("file_id")
                        .filename("filename")
                        .score(0.0f)
                        .text("text")
                        .build()
                )
                .build()

        val responseItem = ResponseItem.ofFileSearchCall(fileSearchCall)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).contains(fileSearchCall)
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofFileSearchCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofFileSearchCall(
                ResponseFileSearchToolCall.builder()
                    .id("id")
                    .addQuery("string")
                    .status(ResponseFileSearchToolCall.Status.IN_PROGRESS)
                    .addResult(
                        ResponseFileSearchToolCall.Result.builder()
                            .attributes(
                                ResponseFileSearchToolCall.Result.Attributes.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("string"))
                                    .build()
                            )
                            .fileId("file_id")
                            .filename("filename")
                            .score(0.0f)
                            .text("text")
                            .build()
                    )
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofComputerCall() {
        val computerCall =
            ResponseComputerToolCall.builder()
                .id("id")
                .callId("call_id")
                .addPendingSafetyCheck(
                    ResponseComputerToolCall.PendingSafetyCheck.builder()
                        .id("id")
                        .code("code")
                        .message("message")
                        .build()
                )
                .status(ResponseComputerToolCall.Status.IN_PROGRESS)
                .type(ResponseComputerToolCall.Type.COMPUTER_CALL)
                .action(
                    ResponseComputerToolCall.Action.Click.builder()
                        .button(ResponseComputerToolCall.Action.Click.Button.LEFT)
                        .x(0L)
                        .y(0L)
                        .addKey("string")
                        .build()
                )
                .addAction(
                    ComputerAction.Click.builder()
                        .button(ComputerAction.Click.Button.LEFT)
                        .x(0L)
                        .y(0L)
                        .addKey("string")
                        .build()
                )
                .build()

        val responseItem = ResponseItem.ofComputerCall(computerCall)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).contains(computerCall)
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofComputerCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofComputerCall(
                ResponseComputerToolCall.builder()
                    .id("id")
                    .callId("call_id")
                    .addPendingSafetyCheck(
                        ResponseComputerToolCall.PendingSafetyCheck.builder()
                            .id("id")
                            .code("code")
                            .message("message")
                            .build()
                    )
                    .status(ResponseComputerToolCall.Status.IN_PROGRESS)
                    .type(ResponseComputerToolCall.Type.COMPUTER_CALL)
                    .action(
                        ResponseComputerToolCall.Action.Click.builder()
                            .button(ResponseComputerToolCall.Action.Click.Button.LEFT)
                            .x(0L)
                            .y(0L)
                            .addKey("string")
                            .build()
                    )
                    .addAction(
                        ComputerAction.Click.builder()
                            .button(ComputerAction.Click.Button.LEFT)
                            .x(0L)
                            .y(0L)
                            .addKey("string")
                            .build()
                    )
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofComputerCallOutput() {
        val computerCallOutput =
            ResponseComputerToolCallOutputItem.builder()
                .id("id")
                .callId("call_id")
                .output(
                    ResponseComputerToolCallOutputScreenshot.builder()
                        .fileId("file_id")
                        .imageUrl("https://example.com")
                        .build()
                )
                .status(ResponseComputerToolCallOutputItem.Status.COMPLETED)
                .addAcknowledgedSafetyCheck(
                    ResponseComputerToolCallOutputItem.AcknowledgedSafetyCheck.builder()
                        .id("id")
                        .code("code")
                        .message("message")
                        .build()
                )
                .createdBy("created_by")
                .build()

        val responseItem = ResponseItem.ofComputerCallOutput(computerCallOutput)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).contains(computerCallOutput)
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofComputerCallOutputRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofComputerCallOutput(
                ResponseComputerToolCallOutputItem.builder()
                    .id("id")
                    .callId("call_id")
                    .output(
                        ResponseComputerToolCallOutputScreenshot.builder()
                            .fileId("file_id")
                            .imageUrl("https://example.com")
                            .build()
                    )
                    .status(ResponseComputerToolCallOutputItem.Status.COMPLETED)
                    .addAcknowledgedSafetyCheck(
                        ResponseComputerToolCallOutputItem.AcknowledgedSafetyCheck.builder()
                            .id("id")
                            .code("code")
                            .message("message")
                            .build()
                    )
                    .createdBy("created_by")
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofWebSearchCall() {
        val webSearchCall =
            ResponseFunctionWebSearch.builder()
                .id("id")
                .status(ResponseFunctionWebSearch.Status.IN_PROGRESS)
                .action(
                    ResponseFunctionWebSearch.Action.Search.builder()
                        .addQuery("string")
                        .query("query")
                        .addSource(
                            ResponseFunctionWebSearch.Action.Search.Source.builder()
                                .url("https://example.com")
                                .build()
                        )
                        .build()
                )
                .addResult(
                    ResponseFunctionWebSearch.Result.TextResult.builder()
                        .snippet("snippet")
                        .title("title")
                        .url("https://example.com")
                        .build()
                )
                .build()

        val responseItem = ResponseItem.ofWebSearchCall(webSearchCall)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).contains(webSearchCall)
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofWebSearchCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofWebSearchCall(
                ResponseFunctionWebSearch.builder()
                    .id("id")
                    .status(ResponseFunctionWebSearch.Status.IN_PROGRESS)
                    .action(
                        ResponseFunctionWebSearch.Action.Search.builder()
                            .addQuery("string")
                            .query("query")
                            .addSource(
                                ResponseFunctionWebSearch.Action.Search.Source.builder()
                                    .url("https://example.com")
                                    .build()
                            )
                            .build()
                    )
                    .addResult(
                        ResponseFunctionWebSearch.Result.TextResult.builder()
                            .snippet("snippet")
                            .title("title")
                            .url("https://example.com")
                            .build()
                    )
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofFunctionCall() {
        val functionCall =
            ResponseFunctionToolCallItem.builder()
                .arguments("arguments")
                .callId("call_id")
                .name("name")
                .id("id")
                .async(true)
                .callerDirect()
                .namespace("namespace")
                .status(ResponseFunctionToolCall.Status.IN_PROGRESS)
                .createdBy("created_by")
                .build()

        val responseItem = ResponseItem.ofFunctionCall(functionCall)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).contains(functionCall)
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofFunctionCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofFunctionCall(
                ResponseFunctionToolCallItem.builder()
                    .arguments("arguments")
                    .callId("call_id")
                    .name("name")
                    .id("id")
                    .async(true)
                    .callerDirect()
                    .namespace("namespace")
                    .status(ResponseFunctionToolCall.Status.IN_PROGRESS)
                    .createdBy("created_by")
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofFunctionCallOutput() {
        val functionCallOutput =
            ResponseFunctionToolCallOutputItem.builder()
                .id("id")
                .output("string")
                .status(ResponseFunctionToolCallOutputItem.Status.IN_PROGRESS)
                .callId("call_id")
                .callerDirect()
                .createdBy("created_by")
                .name("name")
                .namespace("namespace")
                .build()

        val responseItem = ResponseItem.ofFunctionCallOutput(functionCallOutput)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).contains(functionCallOutput)
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofFunctionCallOutputRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofFunctionCallOutput(
                ResponseFunctionToolCallOutputItem.builder()
                    .id("id")
                    .output("string")
                    .status(ResponseFunctionToolCallOutputItem.Status.IN_PROGRESS)
                    .callId("call_id")
                    .callerDirect()
                    .createdBy("created_by")
                    .name("name")
                    .namespace("namespace")
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofToolSearchCall() {
        val toolSearchCall =
            ResponseToolSearchCall.builder()
                .id("id")
                .arguments(JsonValue.from(mapOf<String, Any>()))
                .callId("call_id")
                .execution(ResponseToolSearchCall.Execution.SERVER)
                .status(ResponseToolSearchCall.Status.IN_PROGRESS)
                .createdBy("created_by")
                .build()

        val responseItem = ResponseItem.ofToolSearchCall(toolSearchCall)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).contains(toolSearchCall)
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofToolSearchCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofToolSearchCall(
                ResponseToolSearchCall.builder()
                    .id("id")
                    .arguments(JsonValue.from(mapOf<String, Any>()))
                    .callId("call_id")
                    .execution(ResponseToolSearchCall.Execution.SERVER)
                    .status(ResponseToolSearchCall.Status.IN_PROGRESS)
                    .createdBy("created_by")
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofToolSearchOutput() {
        val toolSearchOutput =
            ResponseToolSearchOutputItem.builder()
                .id("id")
                .callId("call_id")
                .execution(ResponseToolSearchOutputItem.Execution.SERVER)
                .status(ResponseToolSearchOutputItem.Status.IN_PROGRESS)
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
                .createdBy("created_by")
                .build()

        val responseItem = ResponseItem.ofToolSearchOutput(toolSearchOutput)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).contains(toolSearchOutput)
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofToolSearchOutputRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofToolSearchOutput(
                ResponseToolSearchOutputItem.builder()
                    .id("id")
                    .callId("call_id")
                    .execution(ResponseToolSearchOutputItem.Execution.SERVER)
                    .status(ResponseToolSearchOutputItem.Status.IN_PROGRESS)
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
                    .createdBy("created_by")
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofAdditionalTools() {
        val additionalTools =
            ResponseItem.AdditionalTools.builder()
                .id("id")
                .role(ResponseItem.AdditionalTools.Role.UNKNOWN)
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
                .build()

        val responseItem = ResponseItem.ofAdditionalTools(additionalTools)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).contains(additionalTools)
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofAdditionalToolsRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofAdditionalTools(
                ResponseItem.AdditionalTools.builder()
                    .id("id")
                    .role(ResponseItem.AdditionalTools.Role.UNKNOWN)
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
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofConfigurationUpdate() {
        val configurationUpdate =
            ResponseConfigurationUpdateItem.builder()
                .id("cnfu_123")
                .reasoning(
                    ResponseConfigurationUpdateItem.Reasoning.builder()
                        .effort(ReasoningEffort.NONE)
                        .experimental(
                            ResponseConfigurationUpdateItem.Reasoning.Experimental.builder()
                                .persistent(
                                    ResponseConfigurationUpdateItem.Reasoning.Experimental
                                        .Persistent
                                        .builder()
                                        .deadline(
                                            ResponseConfigurationUpdateItem.Reasoning.Experimental
                                                .Persistent
                                                .Deadline
                                                ._24H
                                        )
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
                .text(
                    ResponseConfigurationUpdateItem.Text.builder()
                        .format(ResponseFormatText.builder().build())
                        .build()
                )
                .tools(
                    ReplaceToolUpdate.builder()
                        .addReplace(
                            ToolDefinitionEntry.builder()
                                .definition(
                                    ToolDefinition.Function.builder()
                                        .name("name")
                                        .addAllowedCaller(
                                            ToolDefinition.Function.AllowedCaller.DIRECT
                                        )
                                        .async(true)
                                        .deferLoading(true)
                                        .description("description")
                                        .outputSchema(
                                            ToolDefinition.Function.OutputSchema.builder()
                                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                                .build()
                                        )
                                        .parameters(JsonValue.from(mapOf<String, Any>()))
                                        .strict(true)
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
                .build()

        val responseItem = ResponseItem.ofConfigurationUpdate(configurationUpdate)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).contains(configurationUpdate)
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofConfigurationUpdateRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofConfigurationUpdate(
                ResponseConfigurationUpdateItem.builder()
                    .id("cnfu_123")
                    .reasoning(
                        ResponseConfigurationUpdateItem.Reasoning.builder()
                            .effort(ReasoningEffort.NONE)
                            .experimental(
                                ResponseConfigurationUpdateItem.Reasoning.Experimental.builder()
                                    .persistent(
                                        ResponseConfigurationUpdateItem.Reasoning.Experimental
                                            .Persistent
                                            .builder()
                                            .deadline(
                                                ResponseConfigurationUpdateItem.Reasoning
                                                    .Experimental
                                                    .Persistent
                                                    .Deadline
                                                    ._24H
                                            )
                                            .build()
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .text(
                        ResponseConfigurationUpdateItem.Text.builder()
                            .format(ResponseFormatText.builder().build())
                            .build()
                    )
                    .tools(
                        ReplaceToolUpdate.builder()
                            .addReplace(
                                ToolDefinitionEntry.builder()
                                    .definition(
                                        ToolDefinition.Function.builder()
                                            .name("name")
                                            .addAllowedCaller(
                                                ToolDefinition.Function.AllowedCaller.DIRECT
                                            )
                                            .async(true)
                                            .deferLoading(true)
                                            .description("description")
                                            .outputSchema(
                                                ToolDefinition.Function.OutputSchema.builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from("bar"),
                                                    )
                                                    .build()
                                            )
                                            .parameters(JsonValue.from(mapOf<String, Any>()))
                                            .strict(true)
                                            .build()
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofReasoning() {
        val reasoning =
            ResponseReasoningItem.builder()
                .id("id")
                .addSummary(ResponseReasoningItem.Summary.builder().text("text").build())
                .addContent(ResponseReasoningItem.Content.builder().text("text").build())
                .encryptedContent("encrypted_content")
                .status(ResponseReasoningItem.Status.IN_PROGRESS)
                .build()

        val responseItem = ResponseItem.ofReasoning(reasoning)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).contains(reasoning)
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofReasoningRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofReasoning(
                ResponseReasoningItem.builder()
                    .id("id")
                    .addSummary(ResponseReasoningItem.Summary.builder().text("text").build())
                    .addContent(ResponseReasoningItem.Content.builder().text("text").build())
                    .encryptedContent("encrypted_content")
                    .status(ResponseReasoningItem.Status.IN_PROGRESS)
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofReasoningDeadline() {
        val reasoningDeadline =
            ResponseReasoningDeadline.builder()
                .id("id")
                .deadline("Z")
                .reason(ResponseReasoningDeadline.Reason.ACTIVATED)
                .build()

        val responseItem = ResponseItem.ofReasoningDeadline(reasoningDeadline)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).contains(reasoningDeadline)
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofReasoningDeadlineRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofReasoningDeadline(
                ResponseReasoningDeadline.builder()
                    .id("id")
                    .deadline("Z")
                    .reason(ResponseReasoningDeadline.Reason.ACTIVATED)
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofCurrentTimeReminder() {
        val currentTimeReminder =
            ResponseCurrentTimeReminder.builder().id("id").currentTime("Z").build()

        val responseItem = ResponseItem.ofCurrentTimeReminder(currentTimeReminder)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).contains(currentTimeReminder)
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofCurrentTimeReminderRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofCurrentTimeReminder(
                ResponseCurrentTimeReminder.builder().id("id").currentTime("Z").build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofClockCall() {
        val clockCall = ResponseClockCall.builder().id("id").callId("call_id").build()

        val responseItem = ResponseItem.ofClockCall(clockCall)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).contains(clockCall)
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofClockCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofClockCall(ResponseClockCall.builder().id("id").callId("call_id").build())

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofClockCallOutput() {
        val clockCallOutput =
            ResponseClockCallOutput.builder().id("id").callId("call_id").output("Z").build()

        val responseItem = ResponseItem.ofClockCallOutput(clockCallOutput)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).contains(clockCallOutput)
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofClockCallOutputRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofClockCallOutput(
                ResponseClockCallOutput.builder().id("id").callId("call_id").output("Z").build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofProgram() {
        val program =
            ResponseItem.Program.builder()
                .id("id")
                .callId("call_id")
                .code("code")
                .fingerprint("fingerprint")
                .build()

        val responseItem = ResponseItem.ofProgram(program)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).contains(program)
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofProgramRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofProgram(
                ResponseItem.Program.builder()
                    .id("id")
                    .callId("call_id")
                    .code("code")
                    .fingerprint("fingerprint")
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofProgramOutput() {
        val programOutput =
            ResponseItem.ProgramOutput.builder()
                .id("id")
                .callId("call_id")
                .result("result")
                .status(ResponseItem.ProgramOutput.Status.COMPLETED)
                .build()

        val responseItem = ResponseItem.ofProgramOutput(programOutput)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).contains(programOutput)
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofProgramOutputRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofProgramOutput(
                ResponseItem.ProgramOutput.builder()
                    .id("id")
                    .callId("call_id")
                    .result("result")
                    .status(ResponseItem.ProgramOutput.Status.COMPLETED)
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofCompaction() {
        val compaction =
            ResponseCompactionItem.builder()
                .id("id")
                .encryptedContent("encrypted_content")
                .createdBy("created_by")
                .build()

        val responseItem = ResponseItem.ofCompaction(compaction)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).contains(compaction)
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofCompactionRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofCompaction(
                ResponseCompactionItem.builder()
                    .id("id")
                    .encryptedContent("encrypted_content")
                    .createdBy("created_by")
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofImageGenerationCall() {
        val imageGenerationCall =
            ResponseItem.ImageGenerationCall.builder()
                .id("id")
                .result("result")
                .status(ResponseItem.ImageGenerationCall.Status.IN_PROGRESS)
                .action(ResponseItem.ImageGenerationCall.Action.GENERATE)
                .background(ResponseItem.ImageGenerationCall.Background.TRANSPARENT)
                .error(
                    ResponseItem.ImageGenerationCall.Error.builder()
                        .code("code")
                        .message("message")
                        .param("param")
                        .type("type")
                        .moderationDetails(
                            ResponseItem.ImageGenerationCall.Error.ModerationDetails.builder()
                                .addCategory("string")
                                .moderationStage(
                                    ResponseItem.ImageGenerationCall.Error.ModerationDetails
                                        .ModerationStage
                                        .INPUT
                                )
                                .build()
                        )
                        .build()
                )
                .outputFormat(ResponseItem.ImageGenerationCall.OutputFormat.PNG)
                .quality(ResponseItem.ImageGenerationCall.Quality.LOW)
                .revisedPrompt("revised_prompt")
                .size(ResponseItem.ImageGenerationCall.Size._1024X1024)
                .svgUsage(
                    ResponseItem.ImageGenerationCall.SvgUsage.builder()
                        .inputTokens(0L)
                        .model("model")
                        .outputTokens(0L)
                        .reasoningTokens(0L)
                        .totalTokens(0L)
                        .build()
                )
                .build()

        val responseItem = ResponseItem.ofImageGenerationCall(imageGenerationCall)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).contains(imageGenerationCall)
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofImageGenerationCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofImageGenerationCall(
                ResponseItem.ImageGenerationCall.builder()
                    .id("id")
                    .result("result")
                    .status(ResponseItem.ImageGenerationCall.Status.IN_PROGRESS)
                    .action(ResponseItem.ImageGenerationCall.Action.GENERATE)
                    .background(ResponseItem.ImageGenerationCall.Background.TRANSPARENT)
                    .error(
                        ResponseItem.ImageGenerationCall.Error.builder()
                            .code("code")
                            .message("message")
                            .param("param")
                            .type("type")
                            .moderationDetails(
                                ResponseItem.ImageGenerationCall.Error.ModerationDetails.builder()
                                    .addCategory("string")
                                    .moderationStage(
                                        ResponseItem.ImageGenerationCall.Error.ModerationDetails
                                            .ModerationStage
                                            .INPUT
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .outputFormat(ResponseItem.ImageGenerationCall.OutputFormat.PNG)
                    .quality(ResponseItem.ImageGenerationCall.Quality.LOW)
                    .revisedPrompt("revised_prompt")
                    .size(ResponseItem.ImageGenerationCall.Size._1024X1024)
                    .svgUsage(
                        ResponseItem.ImageGenerationCall.SvgUsage.builder()
                            .inputTokens(0L)
                            .model("model")
                            .outputTokens(0L)
                            .reasoningTokens(0L)
                            .totalTokens(0L)
                            .build()
                    )
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofCodeInterpreterCall() {
        val codeInterpreterCall =
            ResponseCodeInterpreterToolCall.builder()
                .id("id")
                .code("code")
                .containerId("container_id")
                .addLogsOutput("logs")
                .status(ResponseCodeInterpreterToolCall.Status.IN_PROGRESS)
                .build()

        val responseItem = ResponseItem.ofCodeInterpreterCall(codeInterpreterCall)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).contains(codeInterpreterCall)
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofCodeInterpreterCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofCodeInterpreterCall(
                ResponseCodeInterpreterToolCall.builder()
                    .id("id")
                    .code("code")
                    .containerId("container_id")
                    .addLogsOutput("logs")
                    .status(ResponseCodeInterpreterToolCall.Status.IN_PROGRESS)
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofLocalShellCall() {
        val localShellCall =
            ResponseItem.LocalShellCall.builder()
                .id("id")
                .action(
                    ResponseItem.LocalShellCall.Action.builder()
                        .addCommand("string")
                        .env(
                            ResponseItem.LocalShellCall.Action.Env.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .timeoutMs(0L)
                        .user("user")
                        .workingDirectory("working_directory")
                        .build()
                )
                .callId("call_id")
                .status(ResponseItem.LocalShellCall.Status.IN_PROGRESS)
                .build()

        val responseItem = ResponseItem.ofLocalShellCall(localShellCall)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).contains(localShellCall)
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofLocalShellCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofLocalShellCall(
                ResponseItem.LocalShellCall.builder()
                    .id("id")
                    .action(
                        ResponseItem.LocalShellCall.Action.builder()
                            .addCommand("string")
                            .env(
                                ResponseItem.LocalShellCall.Action.Env.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("string"))
                                    .build()
                            )
                            .timeoutMs(0L)
                            .user("user")
                            .workingDirectory("working_directory")
                            .build()
                    )
                    .callId("call_id")
                    .status(ResponseItem.LocalShellCall.Status.IN_PROGRESS)
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofLocalShellCallOutput() {
        val localShellCallOutput =
            ResponseItem.LocalShellCallOutput.builder()
                .id("id")
                .callId("call_id")
                .output("output")
                .status(ResponseItem.LocalShellCallOutput.Status.IN_PROGRESS)
                .build()

        val responseItem = ResponseItem.ofLocalShellCallOutput(localShellCallOutput)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).contains(localShellCallOutput)
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofLocalShellCallOutputRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofLocalShellCallOutput(
                ResponseItem.LocalShellCallOutput.builder()
                    .id("id")
                    .callId("call_id")
                    .output("output")
                    .status(ResponseItem.LocalShellCallOutput.Status.IN_PROGRESS)
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofShellCall() {
        val shellCall =
            ResponseFunctionShellToolCall.builder()
                .id("id")
                .action(
                    ResponseFunctionShellToolCall.Action.builder()
                        .addCommand("string")
                        .maxOutputLength(0L)
                        .timeoutMs(0L)
                        .build()
                )
                .callId("call_id")
                .environment(ResponseLocalEnvironment.builder().build())
                .status(ResponseFunctionShellToolCall.Status.IN_PROGRESS)
                .callerDirect()
                .createdBy("created_by")
                .build()

        val responseItem = ResponseItem.ofShellCall(shellCall)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).contains(shellCall)
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofShellCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofShellCall(
                ResponseFunctionShellToolCall.builder()
                    .id("id")
                    .action(
                        ResponseFunctionShellToolCall.Action.builder()
                            .addCommand("string")
                            .maxOutputLength(0L)
                            .timeoutMs(0L)
                            .build()
                    )
                    .callId("call_id")
                    .environment(ResponseLocalEnvironment.builder().build())
                    .status(ResponseFunctionShellToolCall.Status.IN_PROGRESS)
                    .callerDirect()
                    .createdBy("created_by")
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofShellCallOutput() {
        val shellCallOutput =
            ResponseFunctionShellToolCallOutput.builder()
                .id("id")
                .callId("call_id")
                .maxOutputLength(0L)
                .addOutput(
                    ResponseFunctionShellToolCallOutput.Output.builder()
                        .outcomeTimeout()
                        .stderr("stderr")
                        .stdout("stdout")
                        .createdBy("created_by")
                        .build()
                )
                .status(ResponseFunctionShellToolCallOutput.Status.IN_PROGRESS)
                .callerDirect()
                .createdBy("created_by")
                .build()

        val responseItem = ResponseItem.ofShellCallOutput(shellCallOutput)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).contains(shellCallOutput)
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofShellCallOutputRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofShellCallOutput(
                ResponseFunctionShellToolCallOutput.builder()
                    .id("id")
                    .callId("call_id")
                    .maxOutputLength(0L)
                    .addOutput(
                        ResponseFunctionShellToolCallOutput.Output.builder()
                            .outcomeTimeout()
                            .stderr("stderr")
                            .stdout("stdout")
                            .createdBy("created_by")
                            .build()
                    )
                    .status(ResponseFunctionShellToolCallOutput.Status.IN_PROGRESS)
                    .callerDirect()
                    .createdBy("created_by")
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofApplyPatchCall() {
        val applyPatchCall =
            ResponseApplyPatchToolCall.builder()
                .id("id")
                .callId("call_id")
                .operation(
                    ResponseApplyPatchToolCall.Operation.CreateFile.builder()
                        .diff("diff")
                        .path("path")
                        .build()
                )
                .status(ResponseApplyPatchToolCall.Status.IN_PROGRESS)
                .callerDirect()
                .createdBy("created_by")
                .build()

        val responseItem = ResponseItem.ofApplyPatchCall(applyPatchCall)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).contains(applyPatchCall)
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofApplyPatchCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofApplyPatchCall(
                ResponseApplyPatchToolCall.builder()
                    .id("id")
                    .callId("call_id")
                    .operation(
                        ResponseApplyPatchToolCall.Operation.CreateFile.builder()
                            .diff("diff")
                            .path("path")
                            .build()
                    )
                    .status(ResponseApplyPatchToolCall.Status.IN_PROGRESS)
                    .callerDirect()
                    .createdBy("created_by")
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofApplyPatchCallOutput() {
        val applyPatchCallOutput =
            ResponseApplyPatchToolCallOutput.builder()
                .id("id")
                .callId("call_id")
                .status(ResponseApplyPatchToolCallOutput.Status.COMPLETED)
                .callerDirect()
                .createdBy("created_by")
                .output("output")
                .build()

        val responseItem = ResponseItem.ofApplyPatchCallOutput(applyPatchCallOutput)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).contains(applyPatchCallOutput)
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofApplyPatchCallOutputRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofApplyPatchCallOutput(
                ResponseApplyPatchToolCallOutput.builder()
                    .id("id")
                    .callId("call_id")
                    .status(ResponseApplyPatchToolCallOutput.Status.COMPLETED)
                    .callerDirect()
                    .createdBy("created_by")
                    .output("output")
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofMcpListTools() {
        val mcpListTools =
            ResponseItem.McpListTools.builder()
                .id("id")
                .serverLabel("server_label")
                .addTool(
                    ResponseItem.McpListTools.Tool.builder()
                        .inputSchema(JsonValue.from(mapOf<String, Any>()))
                        .name("name")
                        .annotations(JsonValue.from(mapOf<String, Any>()))
                        .description("description")
                        .build()
                )
                .error("error")
                .build()

        val responseItem = ResponseItem.ofMcpListTools(mcpListTools)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).contains(mcpListTools)
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofMcpListToolsRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofMcpListTools(
                ResponseItem.McpListTools.builder()
                    .id("id")
                    .serverLabel("server_label")
                    .addTool(
                        ResponseItem.McpListTools.Tool.builder()
                            .inputSchema(JsonValue.from(mapOf<String, Any>()))
                            .name("name")
                            .annotations(JsonValue.from(mapOf<String, Any>()))
                            .description("description")
                            .build()
                    )
                    .error("error")
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofMcpApprovalRequest() {
        val mcpApprovalRequest =
            ResponseItem.McpApprovalRequest.builder()
                .id("id")
                .arguments("arguments")
                .name("name")
                .serverLabel("server_label")
                .build()

        val responseItem = ResponseItem.ofMcpApprovalRequest(mcpApprovalRequest)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).contains(mcpApprovalRequest)
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofMcpApprovalRequestRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofMcpApprovalRequest(
                ResponseItem.McpApprovalRequest.builder()
                    .id("id")
                    .arguments("arguments")
                    .name("name")
                    .serverLabel("server_label")
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofMcpApprovalResponse() {
        val mcpApprovalResponse =
            ResponseItem.McpApprovalResponse.builder()
                .id("id")
                .approvalRequestId("approval_request_id")
                .approve(true)
                .reason("reason")
                .build()

        val responseItem = ResponseItem.ofMcpApprovalResponse(mcpApprovalResponse)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).contains(mcpApprovalResponse)
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofMcpApprovalResponseRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofMcpApprovalResponse(
                ResponseItem.McpApprovalResponse.builder()
                    .id("id")
                    .approvalRequestId("approval_request_id")
                    .approve(true)
                    .reason("reason")
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofMcpCall() {
        val mcpCall =
            ResponseItem.McpCall.builder()
                .id("id")
                .arguments("arguments")
                .name("name")
                .serverLabel("server_label")
                .approvalRequestId("approval_request_id")
                .error(
                    McpToolCallError.McpProtocolError.builder().code(0L).message("message").build()
                )
                .output("output")
                .status(ResponseItem.McpCall.Status.IN_PROGRESS)
                .build()

        val responseItem = ResponseItem.ofMcpCall(mcpCall)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).contains(mcpCall)
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofMcpCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofMcpCall(
                ResponseItem.McpCall.builder()
                    .id("id")
                    .arguments("arguments")
                    .name("name")
                    .serverLabel("server_label")
                    .approvalRequestId("approval_request_id")
                    .error(
                        McpToolCallError.McpProtocolError.builder()
                            .code(0L)
                            .message("message")
                            .build()
                    )
                    .output("output")
                    .status(ResponseItem.McpCall.Status.IN_PROGRESS)
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofCustomToolCall() {
        val customToolCall =
            ResponseCustomToolCallItem.builder()
                .callId("call_id")
                .input("input")
                .name("name")
                .id("id")
                .async(true)
                .callerDirect()
                .namespace("namespace")
                .status(ResponseCustomToolCallItem.Status.IN_PROGRESS)
                .createdBy("created_by")
                .build()

        val responseItem = ResponseItem.ofCustomToolCall(customToolCall)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).contains(customToolCall)
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofCustomToolCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofCustomToolCall(
                ResponseCustomToolCallItem.builder()
                    .callId("call_id")
                    .input("input")
                    .name("name")
                    .id("id")
                    .async(true)
                    .callerDirect()
                    .namespace("namespace")
                    .status(ResponseCustomToolCallItem.Status.IN_PROGRESS)
                    .createdBy("created_by")
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofCustomToolCallOutput() {
        val customToolCallOutput =
            ResponseCustomToolCallOutputItem.builder()
                .callId("call_id")
                .output("string")
                .id("id")
                .callerDirect()
                .status(ResponseCustomToolCallOutputItem.Status.IN_PROGRESS)
                .createdBy("created_by")
                .build()

        val responseItem = ResponseItem.ofCustomToolCallOutput(customToolCallOutput)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).contains(customToolCallOutput)
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofCustomToolCallOutputRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofCustomToolCallOutput(
                ResponseCustomToolCallOutputItem.builder()
                    .callId("call_id")
                    .output("string")
                    .id("id")
                    .callerDirect()
                    .status(ResponseCustomToolCallOutputItem.Status.IN_PROGRESS)
                    .createdBy("created_by")
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofVideoMetadataCall() {
        val videoMetadataCall =
            ResponseVideoMetadataCall.builder()
                .id("id")
                .callId("call_id")
                .execution(ResponseVideoMetadataCall.Execution.CLIENT)
                .fileId("file_id")
                .videoId("video_id")
                .build()

        val responseItem = ResponseItem.ofVideoMetadataCall(videoMetadataCall)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).contains(videoMetadataCall)
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofVideoMetadataCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofVideoMetadataCall(
                ResponseVideoMetadataCall.builder()
                    .id("id")
                    .callId("call_id")
                    .execution(ResponseVideoMetadataCall.Execution.CLIENT)
                    .fileId("file_id")
                    .videoId("video_id")
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofVideoReadCall() {
        val videoReadCall =
            ResponseVideoReadCall.builder()
                .id("id")
                .callId("call_id")
                .status(ResponseVideoReadCall.Status.IN_PROGRESS)
                .compression(0.0)
                .endSeconds(0.0)
                .execution(ResponseVideoReadCall.Execution.CLIENT)
                .fileId("file_id")
                .frames(
                    ResponseVideoFrameOptions.builder()
                        .fps(1.0)
                        .crop(
                            ResponseVideoFrameOptions.Crop.builder()
                                .height(1L)
                                .width(1L)
                                .x(0L)
                                .y(0L)
                                .build()
                        )
                        .size(ResponseVideoFrameOptions.Size.builder().height(1L).width(1L).build())
                        .build()
                )
                .addModality(ResponseVideoReadCall.Modality.FRAMES)
                .startSeconds(0.0)
                .videoId("video_id")
                .build()

        val responseItem = ResponseItem.ofVideoReadCall(videoReadCall)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).contains(videoReadCall)
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofVideoReadCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofVideoReadCall(
                ResponseVideoReadCall.builder()
                    .id("id")
                    .callId("call_id")
                    .status(ResponseVideoReadCall.Status.IN_PROGRESS)
                    .compression(0.0)
                    .endSeconds(0.0)
                    .execution(ResponseVideoReadCall.Execution.CLIENT)
                    .fileId("file_id")
                    .frames(
                        ResponseVideoFrameOptions.builder()
                            .fps(1.0)
                            .crop(
                                ResponseVideoFrameOptions.Crop.builder()
                                    .height(1L)
                                    .width(1L)
                                    .x(0L)
                                    .y(0L)
                                    .build()
                            )
                            .size(
                                ResponseVideoFrameOptions.Size.builder()
                                    .height(1L)
                                    .width(1L)
                                    .build()
                            )
                            .build()
                    )
                    .addModality(ResponseVideoReadCall.Modality.FRAMES)
                    .startSeconds(0.0)
                    .videoId("video_id")
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofVideoMetadataCallOutput() {
        val videoMetadataCallOutput =
            ResponseVideoMetadataCallOutput.builder()
                .id("id")
                .callId("call_id")
                .execution(ResponseVideoMetadataCallOutput.Execution.CLIENT)
                .output(
                    ResponseVideoMetadata.builder()
                        .durationSeconds(0.0)
                        .hasAudio(true)
                        .height(0L)
                        .width(0L)
                        .sourceFps(0.0)
                        .build()
                )
                .build()

        val responseItem = ResponseItem.ofVideoMetadataCallOutput(videoMetadataCallOutput)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).contains(videoMetadataCallOutput)
        assertThat(responseItem.videoReadCallOutput()).isEmpty
    }

    @Test
    fun ofVideoMetadataCallOutputRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofVideoMetadataCallOutput(
                ResponseVideoMetadataCallOutput.builder()
                    .id("id")
                    .callId("call_id")
                    .execution(ResponseVideoMetadataCallOutput.Execution.CLIENT)
                    .output(
                        ResponseVideoMetadata.builder()
                            .durationSeconds(0.0)
                            .hasAudio(true)
                            .height(0L)
                            .width(0L)
                            .sourceFps(0.0)
                            .build()
                    )
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
    }

    @Test
    fun ofVideoReadCallOutput() {
        val videoReadCallOutput =
            ResponseVideoReadCallOutput.builder()
                .id("id")
                .callId("call_id")
                .execution(ResponseVideoReadCallOutput.Execution.CLIENT)
                .status(ResponseVideoReadCallOutput.Status.IN_PROGRESS)
                .output(
                    ResponseVideoMedia.builder()
                        .audio(
                            ResponseVideoMedia.Audio.builder()
                                .startSeconds(0.0)
                                .audioUrl("audio_url")
                                .build()
                        )
                        .addFrame(
                            ResponseVideoMedia.Frame.builder()
                                .timestampSeconds(0.0)
                                .imageUrl("image_url")
                                .build()
                        )
                        .promptCacheBreakpoint(
                            ResponseVideoMedia.PromptCacheBreakpoint.builder()
                                .ttl(PromptCacheBreakpointTtl._30M)
                                .build()
                        )
                        .build()
                )
                .build()

        val responseItem = ResponseItem.ofVideoReadCallOutput(videoReadCallOutput)

        assertThat(responseItem.responseInputMessageItem()).isEmpty
        assertThat(responseItem.responseOutputMessage()).isEmpty
        assertThat(responseItem.fileSearchCall()).isEmpty
        assertThat(responseItem.computerCall()).isEmpty
        assertThat(responseItem.computerCallOutput()).isEmpty
        assertThat(responseItem.webSearchCall()).isEmpty
        assertThat(responseItem.functionCall()).isEmpty
        assertThat(responseItem.functionCallOutput()).isEmpty
        assertThat(responseItem.toolSearchCall()).isEmpty
        assertThat(responseItem.toolSearchOutput()).isEmpty
        assertThat(responseItem.additionalTools()).isEmpty
        assertThat(responseItem.configurationUpdate()).isEmpty
        assertThat(responseItem.reasoning()).isEmpty
        assertThat(responseItem.reasoningDeadline()).isEmpty
        assertThat(responseItem.currentTimeReminder()).isEmpty
        assertThat(responseItem.clockCall()).isEmpty
        assertThat(responseItem.clockCallOutput()).isEmpty
        assertThat(responseItem.program()).isEmpty
        assertThat(responseItem.programOutput()).isEmpty
        assertThat(responseItem.compaction()).isEmpty
        assertThat(responseItem.imageGenerationCall()).isEmpty
        assertThat(responseItem.codeInterpreterCall()).isEmpty
        assertThat(responseItem.localShellCall()).isEmpty
        assertThat(responseItem.localShellCallOutput()).isEmpty
        assertThat(responseItem.shellCall()).isEmpty
        assertThat(responseItem.shellCallOutput()).isEmpty
        assertThat(responseItem.applyPatchCall()).isEmpty
        assertThat(responseItem.applyPatchCallOutput()).isEmpty
        assertThat(responseItem.mcpListTools()).isEmpty
        assertThat(responseItem.mcpApprovalRequest()).isEmpty
        assertThat(responseItem.mcpApprovalResponse()).isEmpty
        assertThat(responseItem.mcpCall()).isEmpty
        assertThat(responseItem.customToolCall()).isEmpty
        assertThat(responseItem.customToolCallOutput()).isEmpty
        assertThat(responseItem.videoMetadataCall()).isEmpty
        assertThat(responseItem.videoReadCall()).isEmpty
        assertThat(responseItem.videoMetadataCallOutput()).isEmpty
        assertThat(responseItem.videoReadCallOutput()).contains(videoReadCallOutput)
    }

    @Test
    fun ofVideoReadCallOutputRoundtrip() {
        val jsonMapper = jsonMapper()
        val responseItem =
            ResponseItem.ofVideoReadCallOutput(
                ResponseVideoReadCallOutput.builder()
                    .id("id")
                    .callId("call_id")
                    .execution(ResponseVideoReadCallOutput.Execution.CLIENT)
                    .status(ResponseVideoReadCallOutput.Status.IN_PROGRESS)
                    .output(
                        ResponseVideoMedia.builder()
                            .audio(
                                ResponseVideoMedia.Audio.builder()
                                    .startSeconds(0.0)
                                    .audioUrl("audio_url")
                                    .build()
                            )
                            .addFrame(
                                ResponseVideoMedia.Frame.builder()
                                    .timestampSeconds(0.0)
                                    .imageUrl("image_url")
                                    .build()
                            )
                            .promptCacheBreakpoint(
                                ResponseVideoMedia.PromptCacheBreakpoint.builder()
                                    .ttl(PromptCacheBreakpointTtl._30M)
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )

        val roundtrippedResponseItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(responseItem),
                jacksonTypeRef<ResponseItem>(),
            )

        assertThat(roundtrippedResponseItem).isEqualTo(responseItem)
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
        val responseItem = jsonMapper().convertValue(testCase.value, jacksonTypeRef<ResponseItem>())

        val e = assertThrows<OpenAIInvalidDataException> { responseItem.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
