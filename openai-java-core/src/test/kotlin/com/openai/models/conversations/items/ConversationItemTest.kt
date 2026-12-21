// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.conversations.items

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import com.openai.errors.OpenAIInvalidDataException
import com.openai.models.PromptCacheBreakpointTtl
import com.openai.models.ReasoningEffort
import com.openai.models.ResponseFormatText
import com.openai.models.conversations.Message
import com.openai.models.responses.ComputerAction
import com.openai.models.responses.FunctionTool
import com.openai.models.responses.McpToolCallError
import com.openai.models.responses.ReplaceToolUpdate
import com.openai.models.responses.ResponseApplyPatchToolCall
import com.openai.models.responses.ResponseApplyPatchToolCallOutput
import com.openai.models.responses.ResponseCodeInterpreterToolCall
import com.openai.models.responses.ResponseCompactionItem
import com.openai.models.responses.ResponseComputerToolCall
import com.openai.models.responses.ResponseComputerToolCallOutputItem
import com.openai.models.responses.ResponseComputerToolCallOutputScreenshot
import com.openai.models.responses.ResponseConfigurationUpdateItem
import com.openai.models.responses.ResponseCustomToolCall
import com.openai.models.responses.ResponseCustomToolCallOutput
import com.openai.models.responses.ResponseFileSearchToolCall
import com.openai.models.responses.ResponseFunctionShellToolCall
import com.openai.models.responses.ResponseFunctionShellToolCallOutput
import com.openai.models.responses.ResponseFunctionToolCall
import com.openai.models.responses.ResponseFunctionToolCallItem
import com.openai.models.responses.ResponseFunctionToolCallOutputItem
import com.openai.models.responses.ResponseFunctionWebSearch
import com.openai.models.responses.ResponseInputText
import com.openai.models.responses.ResponseLocalEnvironment
import com.openai.models.responses.ResponseReasoningItem
import com.openai.models.responses.ResponseToolSearchCall
import com.openai.models.responses.ResponseToolSearchOutputItem
import com.openai.models.responses.ToolDefinition
import com.openai.models.responses.ToolDefinitionEntry
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class ConversationItemTest {

    @Test
    fun ofMessage() {
        val message =
            Message.builder()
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
                .role(Message.Role.UNKNOWN)
                .status(Message.Status.IN_PROGRESS)
                .phase(Message.Phase.COMMENTARY)
                .build()

        val conversationItem = ConversationItem.ofMessage(message)

        assertThat(conversationItem.message()).contains(message)
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofMessageRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofMessage(
                Message.builder()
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
                    .role(Message.Role.UNKNOWN)
                    .status(Message.Status.IN_PROGRESS)
                    .phase(Message.Phase.COMMENTARY)
                    .build()
            )

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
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

        val conversationItem = ConversationItem.ofFunctionCall(functionCall)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).contains(functionCall)
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofFunctionCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofFunctionCall(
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

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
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

        val conversationItem = ConversationItem.ofFunctionCallOutput(functionCallOutput)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).contains(functionCallOutput)
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofFunctionCallOutputRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofFunctionCallOutput(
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

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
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

        val conversationItem = ConversationItem.ofFileSearchCall(fileSearchCall)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).contains(fileSearchCall)
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofFileSearchCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofFileSearchCall(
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

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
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

        val conversationItem = ConversationItem.ofWebSearchCall(webSearchCall)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).contains(webSearchCall)
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofWebSearchCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofWebSearchCall(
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

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
    }

    @Test
    fun ofImageGenerationCall() {
        val imageGenerationCall =
            ConversationItem.ImageGenerationCall.builder()
                .id("id")
                .result("result")
                .status(ConversationItem.ImageGenerationCall.Status.IN_PROGRESS)
                .action(ConversationItem.ImageGenerationCall.Action.GENERATE)
                .background(ConversationItem.ImageGenerationCall.Background.TRANSPARENT)
                .error(
                    ConversationItem.ImageGenerationCall.Error.builder()
                        .code("code")
                        .message("message")
                        .param("param")
                        .type("type")
                        .moderationDetails(
                            ConversationItem.ImageGenerationCall.Error.ModerationDetails.builder()
                                .addCategory("string")
                                .moderationStage(
                                    ConversationItem.ImageGenerationCall.Error.ModerationDetails
                                        .ModerationStage
                                        .INPUT
                                )
                                .build()
                        )
                        .build()
                )
                .outputFormat(ConversationItem.ImageGenerationCall.OutputFormat.PNG)
                .quality(ConversationItem.ImageGenerationCall.Quality.LOW)
                .revisedPrompt("revised_prompt")
                .size(ConversationItem.ImageGenerationCall.Size._1024X1024)
                .svgUsage(
                    ConversationItem.ImageGenerationCall.SvgUsage.builder()
                        .inputTokens(0L)
                        .model("model")
                        .outputTokens(0L)
                        .reasoningTokens(0L)
                        .totalTokens(0L)
                        .build()
                )
                .build()

        val conversationItem = ConversationItem.ofImageGenerationCall(imageGenerationCall)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).contains(imageGenerationCall)
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofImageGenerationCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofImageGenerationCall(
                ConversationItem.ImageGenerationCall.builder()
                    .id("id")
                    .result("result")
                    .status(ConversationItem.ImageGenerationCall.Status.IN_PROGRESS)
                    .action(ConversationItem.ImageGenerationCall.Action.GENERATE)
                    .background(ConversationItem.ImageGenerationCall.Background.TRANSPARENT)
                    .error(
                        ConversationItem.ImageGenerationCall.Error.builder()
                            .code("code")
                            .message("message")
                            .param("param")
                            .type("type")
                            .moderationDetails(
                                ConversationItem.ImageGenerationCall.Error.ModerationDetails
                                    .builder()
                                    .addCategory("string")
                                    .moderationStage(
                                        ConversationItem.ImageGenerationCall.Error.ModerationDetails
                                            .ModerationStage
                                            .INPUT
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .outputFormat(ConversationItem.ImageGenerationCall.OutputFormat.PNG)
                    .quality(ConversationItem.ImageGenerationCall.Quality.LOW)
                    .revisedPrompt("revised_prompt")
                    .size(ConversationItem.ImageGenerationCall.Size._1024X1024)
                    .svgUsage(
                        ConversationItem.ImageGenerationCall.SvgUsage.builder()
                            .inputTokens(0L)
                            .model("model")
                            .outputTokens(0L)
                            .reasoningTokens(0L)
                            .totalTokens(0L)
                            .build()
                    )
                    .build()
            )

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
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

        val conversationItem = ConversationItem.ofComputerCall(computerCall)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).contains(computerCall)
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofComputerCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofComputerCall(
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

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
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

        val conversationItem = ConversationItem.ofComputerCallOutput(computerCallOutput)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).contains(computerCallOutput)
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofComputerCallOutputRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofComputerCallOutput(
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

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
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

        val conversationItem = ConversationItem.ofToolSearchCall(toolSearchCall)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).contains(toolSearchCall)
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofToolSearchCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofToolSearchCall(
                ResponseToolSearchCall.builder()
                    .id("id")
                    .arguments(JsonValue.from(mapOf<String, Any>()))
                    .callId("call_id")
                    .execution(ResponseToolSearchCall.Execution.SERVER)
                    .status(ResponseToolSearchCall.Status.IN_PROGRESS)
                    .createdBy("created_by")
                    .build()
            )

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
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

        val conversationItem = ConversationItem.ofToolSearchOutput(toolSearchOutput)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).contains(toolSearchOutput)
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofToolSearchOutputRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofToolSearchOutput(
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

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
    }

    @Test
    fun ofAdditionalTools() {
        val additionalTools =
            ConversationItem.AdditionalTools.builder()
                .id("id")
                .role(ConversationItem.AdditionalTools.Role.UNKNOWN)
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

        val conversationItem = ConversationItem.ofAdditionalTools(additionalTools)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).contains(additionalTools)
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofAdditionalToolsRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofAdditionalTools(
                ConversationItem.AdditionalTools.builder()
                    .id("id")
                    .role(ConversationItem.AdditionalTools.Role.UNKNOWN)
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

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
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

        val conversationItem = ConversationItem.ofConfigurationUpdate(configurationUpdate)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).contains(configurationUpdate)
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofConfigurationUpdateRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofConfigurationUpdate(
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

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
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

        val conversationItem = ConversationItem.ofReasoning(reasoning)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).contains(reasoning)
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofReasoningRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofReasoning(
                ResponseReasoningItem.builder()
                    .id("id")
                    .addSummary(ResponseReasoningItem.Summary.builder().text("text").build())
                    .addContent(ResponseReasoningItem.Content.builder().text("text").build())
                    .encryptedContent("encrypted_content")
                    .status(ResponseReasoningItem.Status.IN_PROGRESS)
                    .build()
            )

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
    }

    @Test
    fun ofProgram() {
        val program =
            ConversationItem.Program.builder()
                .id("id")
                .callId("call_id")
                .code("code")
                .fingerprint("fingerprint")
                .build()

        val conversationItem = ConversationItem.ofProgram(program)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).contains(program)
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofProgramRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofProgram(
                ConversationItem.Program.builder()
                    .id("id")
                    .callId("call_id")
                    .code("code")
                    .fingerprint("fingerprint")
                    .build()
            )

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
    }

    @Test
    fun ofProgramOutput() {
        val programOutput =
            ConversationItem.ProgramOutput.builder()
                .id("id")
                .callId("call_id")
                .result("result")
                .status(ConversationItem.ProgramOutput.Status.COMPLETED)
                .build()

        val conversationItem = ConversationItem.ofProgramOutput(programOutput)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).contains(programOutput)
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofProgramOutputRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofProgramOutput(
                ConversationItem.ProgramOutput.builder()
                    .id("id")
                    .callId("call_id")
                    .result("result")
                    .status(ConversationItem.ProgramOutput.Status.COMPLETED)
                    .build()
            )

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
    }

    @Test
    fun ofCompaction() {
        val compaction =
            ResponseCompactionItem.builder()
                .id("id")
                .encryptedContent("encrypted_content")
                .createdBy("created_by")
                .build()

        val conversationItem = ConversationItem.ofCompaction(compaction)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).contains(compaction)
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofCompactionRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofCompaction(
                ResponseCompactionItem.builder()
                    .id("id")
                    .encryptedContent("encrypted_content")
                    .createdBy("created_by")
                    .build()
            )

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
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

        val conversationItem = ConversationItem.ofCodeInterpreterCall(codeInterpreterCall)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).contains(codeInterpreterCall)
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofCodeInterpreterCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofCodeInterpreterCall(
                ResponseCodeInterpreterToolCall.builder()
                    .id("id")
                    .code("code")
                    .containerId("container_id")
                    .addLogsOutput("logs")
                    .status(ResponseCodeInterpreterToolCall.Status.IN_PROGRESS)
                    .build()
            )

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
    }

    @Test
    fun ofLocalShellCall() {
        val localShellCall =
            ConversationItem.LocalShellCall.builder()
                .id("id")
                .action(
                    ConversationItem.LocalShellCall.Action.builder()
                        .addCommand("string")
                        .env(
                            ConversationItem.LocalShellCall.Action.Env.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .timeoutMs(0L)
                        .user("user")
                        .workingDirectory("working_directory")
                        .build()
                )
                .callId("call_id")
                .status(ConversationItem.LocalShellCall.Status.IN_PROGRESS)
                .build()

        val conversationItem = ConversationItem.ofLocalShellCall(localShellCall)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).contains(localShellCall)
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofLocalShellCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofLocalShellCall(
                ConversationItem.LocalShellCall.builder()
                    .id("id")
                    .action(
                        ConversationItem.LocalShellCall.Action.builder()
                            .addCommand("string")
                            .env(
                                ConversationItem.LocalShellCall.Action.Env.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("string"))
                                    .build()
                            )
                            .timeoutMs(0L)
                            .user("user")
                            .workingDirectory("working_directory")
                            .build()
                    )
                    .callId("call_id")
                    .status(ConversationItem.LocalShellCall.Status.IN_PROGRESS)
                    .build()
            )

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
    }

    @Test
    fun ofLocalShellCallOutput() {
        val localShellCallOutput =
            ConversationItem.LocalShellCallOutput.builder()
                .id("id")
                .callId("call_id")
                .output("output")
                .status(ConversationItem.LocalShellCallOutput.Status.IN_PROGRESS)
                .build()

        val conversationItem = ConversationItem.ofLocalShellCallOutput(localShellCallOutput)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).contains(localShellCallOutput)
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofLocalShellCallOutputRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofLocalShellCallOutput(
                ConversationItem.LocalShellCallOutput.builder()
                    .id("id")
                    .callId("call_id")
                    .output("output")
                    .status(ConversationItem.LocalShellCallOutput.Status.IN_PROGRESS)
                    .build()
            )

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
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

        val conversationItem = ConversationItem.ofShellCall(shellCall)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).contains(shellCall)
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofShellCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofShellCall(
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

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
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

        val conversationItem = ConversationItem.ofShellCallOutput(shellCallOutput)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).contains(shellCallOutput)
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofShellCallOutputRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofShellCallOutput(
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

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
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

        val conversationItem = ConversationItem.ofApplyPatchCall(applyPatchCall)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).contains(applyPatchCall)
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofApplyPatchCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofApplyPatchCall(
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

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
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

        val conversationItem = ConversationItem.ofApplyPatchCallOutput(applyPatchCallOutput)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).contains(applyPatchCallOutput)
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofApplyPatchCallOutputRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofApplyPatchCallOutput(
                ResponseApplyPatchToolCallOutput.builder()
                    .id("id")
                    .callId("call_id")
                    .status(ResponseApplyPatchToolCallOutput.Status.COMPLETED)
                    .callerDirect()
                    .createdBy("created_by")
                    .output("output")
                    .build()
            )

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
    }

    @Test
    fun ofMcpListTools() {
        val mcpListTools =
            ConversationItem.McpListTools.builder()
                .id("id")
                .serverLabel("server_label")
                .addTool(
                    ConversationItem.McpListTools.Tool.builder()
                        .inputSchema(JsonValue.from(mapOf<String, Any>()))
                        .name("name")
                        .annotations(JsonValue.from(mapOf<String, Any>()))
                        .description("description")
                        .build()
                )
                .error("error")
                .build()

        val conversationItem = ConversationItem.ofMcpListTools(mcpListTools)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).contains(mcpListTools)
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofMcpListToolsRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofMcpListTools(
                ConversationItem.McpListTools.builder()
                    .id("id")
                    .serverLabel("server_label")
                    .addTool(
                        ConversationItem.McpListTools.Tool.builder()
                            .inputSchema(JsonValue.from(mapOf<String, Any>()))
                            .name("name")
                            .annotations(JsonValue.from(mapOf<String, Any>()))
                            .description("description")
                            .build()
                    )
                    .error("error")
                    .build()
            )

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
    }

    @Test
    fun ofMcpApprovalRequest() {
        val mcpApprovalRequest =
            ConversationItem.McpApprovalRequest.builder()
                .id("id")
                .arguments("arguments")
                .name("name")
                .serverLabel("server_label")
                .build()

        val conversationItem = ConversationItem.ofMcpApprovalRequest(mcpApprovalRequest)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).contains(mcpApprovalRequest)
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofMcpApprovalRequestRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofMcpApprovalRequest(
                ConversationItem.McpApprovalRequest.builder()
                    .id("id")
                    .arguments("arguments")
                    .name("name")
                    .serverLabel("server_label")
                    .build()
            )

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
    }

    @Test
    fun ofMcpApprovalResponse() {
        val mcpApprovalResponse =
            ConversationItem.McpApprovalResponse.builder()
                .id("id")
                .approvalRequestId("approval_request_id")
                .approve(true)
                .reason("reason")
                .build()

        val conversationItem = ConversationItem.ofMcpApprovalResponse(mcpApprovalResponse)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).contains(mcpApprovalResponse)
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofMcpApprovalResponseRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofMcpApprovalResponse(
                ConversationItem.McpApprovalResponse.builder()
                    .id("id")
                    .approvalRequestId("approval_request_id")
                    .approve(true)
                    .reason("reason")
                    .build()
            )

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
    }

    @Test
    fun ofMcpCall() {
        val mcpCall =
            ConversationItem.McpCall.builder()
                .id("id")
                .arguments("arguments")
                .name("name")
                .serverLabel("server_label")
                .approvalRequestId("approval_request_id")
                .error(
                    McpToolCallError.McpProtocolError.builder().code(0L).message("message").build()
                )
                .output("output")
                .status(ConversationItem.McpCall.Status.IN_PROGRESS)
                .build()

        val conversationItem = ConversationItem.ofMcpCall(mcpCall)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).contains(mcpCall)
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofMcpCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofMcpCall(
                ConversationItem.McpCall.builder()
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
                    .status(ConversationItem.McpCall.Status.IN_PROGRESS)
                    .build()
            )

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
    }

    @Test
    fun ofCustomToolCall() {
        val customToolCall =
            ResponseCustomToolCall.builder()
                .callId("call_id")
                .input("input")
                .name("name")
                .id("id")
                .async(true)
                .callerDirect()
                .namespace("namespace")
                .build()

        val conversationItem = ConversationItem.ofCustomToolCall(customToolCall)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).contains(customToolCall)
        assertThat(conversationItem.customToolCallOutput()).isEmpty
    }

    @Test
    fun ofCustomToolCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofCustomToolCall(
                ResponseCustomToolCall.builder()
                    .callId("call_id")
                    .input("input")
                    .name("name")
                    .id("id")
                    .async(true)
                    .callerDirect()
                    .namespace("namespace")
                    .build()
            )

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
    }

    @Test
    fun ofCustomToolCallOutput() {
        val customToolCallOutput =
            ResponseCustomToolCallOutput.builder()
                .callId("call_id")
                .output("string")
                .id("id")
                .callerDirect()
                .build()

        val conversationItem = ConversationItem.ofCustomToolCallOutput(customToolCallOutput)

        assertThat(conversationItem.message()).isEmpty
        assertThat(conversationItem.functionCall()).isEmpty
        assertThat(conversationItem.functionCallOutput()).isEmpty
        assertThat(conversationItem.fileSearchCall()).isEmpty
        assertThat(conversationItem.webSearchCall()).isEmpty
        assertThat(conversationItem.imageGenerationCall()).isEmpty
        assertThat(conversationItem.computerCall()).isEmpty
        assertThat(conversationItem.computerCallOutput()).isEmpty
        assertThat(conversationItem.toolSearchCall()).isEmpty
        assertThat(conversationItem.toolSearchOutput()).isEmpty
        assertThat(conversationItem.additionalTools()).isEmpty
        assertThat(conversationItem.configurationUpdate()).isEmpty
        assertThat(conversationItem.reasoning()).isEmpty
        assertThat(conversationItem.program()).isEmpty
        assertThat(conversationItem.programOutput()).isEmpty
        assertThat(conversationItem.compaction()).isEmpty
        assertThat(conversationItem.codeInterpreterCall()).isEmpty
        assertThat(conversationItem.localShellCall()).isEmpty
        assertThat(conversationItem.localShellCallOutput()).isEmpty
        assertThat(conversationItem.shellCall()).isEmpty
        assertThat(conversationItem.shellCallOutput()).isEmpty
        assertThat(conversationItem.applyPatchCall()).isEmpty
        assertThat(conversationItem.applyPatchCallOutput()).isEmpty
        assertThat(conversationItem.mcpListTools()).isEmpty
        assertThat(conversationItem.mcpApprovalRequest()).isEmpty
        assertThat(conversationItem.mcpApprovalResponse()).isEmpty
        assertThat(conversationItem.mcpCall()).isEmpty
        assertThat(conversationItem.customToolCall()).isEmpty
        assertThat(conversationItem.customToolCallOutput()).contains(customToolCallOutput)
    }

    @Test
    fun ofCustomToolCallOutputRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationItem =
            ConversationItem.ofCustomToolCallOutput(
                ResponseCustomToolCallOutput.builder()
                    .callId("call_id")
                    .output("string")
                    .id("id")
                    .callerDirect()
                    .build()
            )

        val roundtrippedConversationItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationItem),
                jacksonTypeRef<ConversationItem>(),
            )

        assertThat(roundtrippedConversationItem).isEqualTo(conversationItem)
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
        val conversationItem =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<ConversationItem>())

        val e = assertThrows<OpenAIInvalidDataException> { conversationItem.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
