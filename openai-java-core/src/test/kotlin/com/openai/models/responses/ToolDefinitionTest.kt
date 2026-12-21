// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import com.openai.errors.OpenAIInvalidDataException
import com.openai.models.ComparisonFilter
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class ToolDefinitionTest {

    @Test
    fun ofFunction() {
        val function =
            ToolDefinition.Function.builder()
                .name("name")
                .addAllowedCaller(ToolDefinition.Function.AllowedCaller.DIRECT)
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

        val toolDefinition = ToolDefinition.ofFunction(function)

        assertThat(toolDefinition.function()).contains(function)
        assertThat(toolDefinition.fileSearch()).isEmpty
        assertThat(toolDefinition.computer()).isEmpty
        assertThat(toolDefinition.computerUsePreview()).isEmpty
        assertThat(toolDefinition.webSearchTool()).isEmpty
        assertThat(toolDefinition.mcp()).isEmpty
        assertThat(toolDefinition.codeInterpreter()).isEmpty
        assertThat(toolDefinition.clock()).isEmpty
        assertThat(toolDefinition.programmaticToolCalling()).isEmpty
        assertThat(toolDefinition.imageGeneration()).isEmpty
        assertThat(toolDefinition.shell()).isEmpty
        assertThat(toolDefinition.custom()).isEmpty
        assertThat(toolDefinition.namespace()).isEmpty
        assertThat(toolDefinition.toolSearch()).isEmpty
        assertThat(toolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(toolDefinition.applyPatch()).isEmpty
        assertThat(toolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofFunctionRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolDefinition =
            ToolDefinition.ofFunction(
                ToolDefinition.Function.builder()
                    .name("name")
                    .addAllowedCaller(ToolDefinition.Function.AllowedCaller.DIRECT)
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

        val roundtrippedToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolDefinition),
                jacksonTypeRef<ToolDefinition>(),
            )

        assertThat(roundtrippedToolDefinition).isEqualTo(toolDefinition)
    }

    @Test
    fun ofFileSearch() {
        val fileSearch =
            FileSearchTool.builder()
                .addVectorStoreId("string")
                .filters(
                    ComparisonFilter.builder()
                        .key("key")
                        .type(ComparisonFilter.Type.EQ)
                        .value("string")
                        .build()
                )
                .maxNumResults(0L)
                .rankingOptions(
                    FileSearchTool.RankingOptions.builder()
                        .hybridSearch(
                            FileSearchTool.RankingOptions.HybridSearch.builder()
                                .embeddingWeight(0.0)
                                .textWeight(0.0)
                                .build()
                        )
                        .ranker(FileSearchTool.RankingOptions.Ranker.AUTO)
                        .scoreThreshold(0.0)
                        .build()
                )
                .build()

        val toolDefinition = ToolDefinition.ofFileSearch(fileSearch)

        assertThat(toolDefinition.function()).isEmpty
        assertThat(toolDefinition.fileSearch()).contains(fileSearch)
        assertThat(toolDefinition.computer()).isEmpty
        assertThat(toolDefinition.computerUsePreview()).isEmpty
        assertThat(toolDefinition.webSearchTool()).isEmpty
        assertThat(toolDefinition.mcp()).isEmpty
        assertThat(toolDefinition.codeInterpreter()).isEmpty
        assertThat(toolDefinition.clock()).isEmpty
        assertThat(toolDefinition.programmaticToolCalling()).isEmpty
        assertThat(toolDefinition.imageGeneration()).isEmpty
        assertThat(toolDefinition.shell()).isEmpty
        assertThat(toolDefinition.custom()).isEmpty
        assertThat(toolDefinition.namespace()).isEmpty
        assertThat(toolDefinition.toolSearch()).isEmpty
        assertThat(toolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(toolDefinition.applyPatch()).isEmpty
        assertThat(toolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofFileSearchRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolDefinition =
            ToolDefinition.ofFileSearch(
                FileSearchTool.builder()
                    .addVectorStoreId("string")
                    .filters(
                        ComparisonFilter.builder()
                            .key("key")
                            .type(ComparisonFilter.Type.EQ)
                            .value("string")
                            .build()
                    )
                    .maxNumResults(0L)
                    .rankingOptions(
                        FileSearchTool.RankingOptions.builder()
                            .hybridSearch(
                                FileSearchTool.RankingOptions.HybridSearch.builder()
                                    .embeddingWeight(0.0)
                                    .textWeight(0.0)
                                    .build()
                            )
                            .ranker(FileSearchTool.RankingOptions.Ranker.AUTO)
                            .scoreThreshold(0.0)
                            .build()
                    )
                    .build()
            )

        val roundtrippedToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolDefinition),
                jacksonTypeRef<ToolDefinition>(),
            )

        assertThat(roundtrippedToolDefinition).isEqualTo(toolDefinition)
    }

    @Test
    fun ofComputer() {
        val computer = ComputerTool.builder().build()

        val toolDefinition = ToolDefinition.ofComputer(computer)

        assertThat(toolDefinition.function()).isEmpty
        assertThat(toolDefinition.fileSearch()).isEmpty
        assertThat(toolDefinition.computer()).contains(computer)
        assertThat(toolDefinition.computerUsePreview()).isEmpty
        assertThat(toolDefinition.webSearchTool()).isEmpty
        assertThat(toolDefinition.mcp()).isEmpty
        assertThat(toolDefinition.codeInterpreter()).isEmpty
        assertThat(toolDefinition.clock()).isEmpty
        assertThat(toolDefinition.programmaticToolCalling()).isEmpty
        assertThat(toolDefinition.imageGeneration()).isEmpty
        assertThat(toolDefinition.shell()).isEmpty
        assertThat(toolDefinition.custom()).isEmpty
        assertThat(toolDefinition.namespace()).isEmpty
        assertThat(toolDefinition.toolSearch()).isEmpty
        assertThat(toolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(toolDefinition.applyPatch()).isEmpty
        assertThat(toolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofComputerRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolDefinition = ToolDefinition.ofComputer(ComputerTool.builder().build())

        val roundtrippedToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolDefinition),
                jacksonTypeRef<ToolDefinition>(),
            )

        assertThat(roundtrippedToolDefinition).isEqualTo(toolDefinition)
    }

    @Test
    fun ofComputerUsePreview() {
        val computerUsePreview =
            ComputerUsePreviewTool.builder()
                .displayHeight(0L)
                .displayWidth(0L)
                .environment(ComputerUsePreviewTool.Environment.WINDOWS)
                .build()

        val toolDefinition = ToolDefinition.ofComputerUsePreview(computerUsePreview)

        assertThat(toolDefinition.function()).isEmpty
        assertThat(toolDefinition.fileSearch()).isEmpty
        assertThat(toolDefinition.computer()).isEmpty
        assertThat(toolDefinition.computerUsePreview()).contains(computerUsePreview)
        assertThat(toolDefinition.webSearchTool()).isEmpty
        assertThat(toolDefinition.mcp()).isEmpty
        assertThat(toolDefinition.codeInterpreter()).isEmpty
        assertThat(toolDefinition.clock()).isEmpty
        assertThat(toolDefinition.programmaticToolCalling()).isEmpty
        assertThat(toolDefinition.imageGeneration()).isEmpty
        assertThat(toolDefinition.shell()).isEmpty
        assertThat(toolDefinition.custom()).isEmpty
        assertThat(toolDefinition.namespace()).isEmpty
        assertThat(toolDefinition.toolSearch()).isEmpty
        assertThat(toolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(toolDefinition.applyPatch()).isEmpty
        assertThat(toolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofComputerUsePreviewRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolDefinition =
            ToolDefinition.ofComputerUsePreview(
                ComputerUsePreviewTool.builder()
                    .displayHeight(0L)
                    .displayWidth(0L)
                    .environment(ComputerUsePreviewTool.Environment.WINDOWS)
                    .build()
            )

        val roundtrippedToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolDefinition),
                jacksonTypeRef<ToolDefinition>(),
            )

        assertThat(roundtrippedToolDefinition).isEqualTo(toolDefinition)
    }

    @Test
    fun ofWebSearchTool() {
        val webSearchTool =
            WebSearchTool.builder()
                .type(WebSearchTool.Type.WEB_SEARCH)
                .externalWebAccess(true)
                .filters(WebSearchTool.Filters.builder().addAllowedDomain("string").build())
                .imageSettings(
                    WebSearchTool.ImageSettings.builder().caption(true).maxResults(1L).build()
                )
                .addSearchContentType(WebSearchTool.SearchContentType.TEXT)
                .searchContextSize(WebSearchTool.SearchContextSize.LOW)
                .userLocation(
                    WebSearchTool.UserLocation.builder()
                        .city("city")
                        .country("country")
                        .region("region")
                        .timezone("timezone")
                        .type(WebSearchTool.UserLocation.Type.APPROXIMATE)
                        .build()
                )
                .build()

        val toolDefinition = ToolDefinition.ofWebSearchTool(webSearchTool)

        assertThat(toolDefinition.function()).isEmpty
        assertThat(toolDefinition.fileSearch()).isEmpty
        assertThat(toolDefinition.computer()).isEmpty
        assertThat(toolDefinition.computerUsePreview()).isEmpty
        assertThat(toolDefinition.webSearchTool()).contains(webSearchTool)
        assertThat(toolDefinition.mcp()).isEmpty
        assertThat(toolDefinition.codeInterpreter()).isEmpty
        assertThat(toolDefinition.clock()).isEmpty
        assertThat(toolDefinition.programmaticToolCalling()).isEmpty
        assertThat(toolDefinition.imageGeneration()).isEmpty
        assertThat(toolDefinition.shell()).isEmpty
        assertThat(toolDefinition.custom()).isEmpty
        assertThat(toolDefinition.namespace()).isEmpty
        assertThat(toolDefinition.toolSearch()).isEmpty
        assertThat(toolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(toolDefinition.applyPatch()).isEmpty
        assertThat(toolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofWebSearchToolRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolDefinition =
            ToolDefinition.ofWebSearchTool(
                WebSearchTool.builder()
                    .type(WebSearchTool.Type.WEB_SEARCH)
                    .externalWebAccess(true)
                    .filters(WebSearchTool.Filters.builder().addAllowedDomain("string").build())
                    .imageSettings(
                        WebSearchTool.ImageSettings.builder().caption(true).maxResults(1L).build()
                    )
                    .addSearchContentType(WebSearchTool.SearchContentType.TEXT)
                    .searchContextSize(WebSearchTool.SearchContextSize.LOW)
                    .userLocation(
                        WebSearchTool.UserLocation.builder()
                            .city("city")
                            .country("country")
                            .region("region")
                            .timezone("timezone")
                            .type(WebSearchTool.UserLocation.Type.APPROXIMATE)
                            .build()
                    )
                    .build()
            )

        val roundtrippedToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolDefinition),
                jacksonTypeRef<ToolDefinition>(),
            )

        assertThat(roundtrippedToolDefinition).isEqualTo(toolDefinition)
    }

    @Test
    fun ofMcp() {
        val mcp =
            ToolDefinition.Mcp.builder()
                .serverLabel("server_label")
                .addAllowedCaller(ToolDefinition.Mcp.AllowedCaller.DIRECT)
                .allowedToolsOfMcp(listOf("string"))
                .authorization("authorization")
                .connectorId(ToolDefinition.Mcp.ConnectorId.CONNECTOR_DROPBOX)
                .deferLoading(true)
                .headers(
                    ToolDefinition.Mcp.Headers.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .requireApproval(ToolDefinition.Mcp.RequireApproval.McpToolApprovalSetting.ALWAYS)
                .serverDescription("server_description")
                .serverUrl("https://example.com")
                .tunnelId("tunnel_210b9798ad53ecc4y69z31e1071cx03v")
                .build()

        val toolDefinition = ToolDefinition.ofMcp(mcp)

        assertThat(toolDefinition.function()).isEmpty
        assertThat(toolDefinition.fileSearch()).isEmpty
        assertThat(toolDefinition.computer()).isEmpty
        assertThat(toolDefinition.computerUsePreview()).isEmpty
        assertThat(toolDefinition.webSearchTool()).isEmpty
        assertThat(toolDefinition.mcp()).contains(mcp)
        assertThat(toolDefinition.codeInterpreter()).isEmpty
        assertThat(toolDefinition.clock()).isEmpty
        assertThat(toolDefinition.programmaticToolCalling()).isEmpty
        assertThat(toolDefinition.imageGeneration()).isEmpty
        assertThat(toolDefinition.shell()).isEmpty
        assertThat(toolDefinition.custom()).isEmpty
        assertThat(toolDefinition.namespace()).isEmpty
        assertThat(toolDefinition.toolSearch()).isEmpty
        assertThat(toolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(toolDefinition.applyPatch()).isEmpty
        assertThat(toolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofMcpRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolDefinition =
            ToolDefinition.ofMcp(
                ToolDefinition.Mcp.builder()
                    .serverLabel("server_label")
                    .addAllowedCaller(ToolDefinition.Mcp.AllowedCaller.DIRECT)
                    .allowedToolsOfMcp(listOf("string"))
                    .authorization("authorization")
                    .connectorId(ToolDefinition.Mcp.ConnectorId.CONNECTOR_DROPBOX)
                    .deferLoading(true)
                    .headers(
                        ToolDefinition.Mcp.Headers.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .requireApproval(
                        ToolDefinition.Mcp.RequireApproval.McpToolApprovalSetting.ALWAYS
                    )
                    .serverDescription("server_description")
                    .serverUrl("https://example.com")
                    .tunnelId("tunnel_210b9798ad53ecc4y69z31e1071cx03v")
                    .build()
            )

        val roundtrippedToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolDefinition),
                jacksonTypeRef<ToolDefinition>(),
            )

        assertThat(roundtrippedToolDefinition).isEqualTo(toolDefinition)
    }

    @Test
    fun ofCodeInterpreter() {
        val codeInterpreter =
            ToolDefinition.CodeInterpreter.builder()
                .container("string")
                .addAllowedCaller(ToolDefinition.CodeInterpreter.AllowedCaller.DIRECT)
                .build()

        val toolDefinition = ToolDefinition.ofCodeInterpreter(codeInterpreter)

        assertThat(toolDefinition.function()).isEmpty
        assertThat(toolDefinition.fileSearch()).isEmpty
        assertThat(toolDefinition.computer()).isEmpty
        assertThat(toolDefinition.computerUsePreview()).isEmpty
        assertThat(toolDefinition.webSearchTool()).isEmpty
        assertThat(toolDefinition.mcp()).isEmpty
        assertThat(toolDefinition.codeInterpreter()).contains(codeInterpreter)
        assertThat(toolDefinition.clock()).isEmpty
        assertThat(toolDefinition.programmaticToolCalling()).isEmpty
        assertThat(toolDefinition.imageGeneration()).isEmpty
        assertThat(toolDefinition.shell()).isEmpty
        assertThat(toolDefinition.custom()).isEmpty
        assertThat(toolDefinition.namespace()).isEmpty
        assertThat(toolDefinition.toolSearch()).isEmpty
        assertThat(toolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(toolDefinition.applyPatch()).isEmpty
        assertThat(toolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofCodeInterpreterRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolDefinition =
            ToolDefinition.ofCodeInterpreter(
                ToolDefinition.CodeInterpreter.builder()
                    .container("string")
                    .addAllowedCaller(ToolDefinition.CodeInterpreter.AllowedCaller.DIRECT)
                    .build()
            )

        val roundtrippedToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolDefinition),
                jacksonTypeRef<ToolDefinition>(),
            )

        assertThat(roundtrippedToolDefinition).isEqualTo(toolDefinition)
    }

    @Test
    fun ofClock() {
        val clock = ClockTool.builder().build()

        val toolDefinition = ToolDefinition.ofClock(clock)

        assertThat(toolDefinition.function()).isEmpty
        assertThat(toolDefinition.fileSearch()).isEmpty
        assertThat(toolDefinition.computer()).isEmpty
        assertThat(toolDefinition.computerUsePreview()).isEmpty
        assertThat(toolDefinition.webSearchTool()).isEmpty
        assertThat(toolDefinition.mcp()).isEmpty
        assertThat(toolDefinition.codeInterpreter()).isEmpty
        assertThat(toolDefinition.clock()).contains(clock)
        assertThat(toolDefinition.programmaticToolCalling()).isEmpty
        assertThat(toolDefinition.imageGeneration()).isEmpty
        assertThat(toolDefinition.shell()).isEmpty
        assertThat(toolDefinition.custom()).isEmpty
        assertThat(toolDefinition.namespace()).isEmpty
        assertThat(toolDefinition.toolSearch()).isEmpty
        assertThat(toolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(toolDefinition.applyPatch()).isEmpty
        assertThat(toolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofClockRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolDefinition = ToolDefinition.ofClock(ClockTool.builder().build())

        val roundtrippedToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolDefinition),
                jacksonTypeRef<ToolDefinition>(),
            )

        assertThat(roundtrippedToolDefinition).isEqualTo(toolDefinition)
    }

    @Test
    fun ofProgrammaticToolCalling() {
        val toolDefinition = ToolDefinition.ofProgrammaticToolCalling()

        assertThat(toolDefinition.function()).isEmpty
        assertThat(toolDefinition.fileSearch()).isEmpty
        assertThat(toolDefinition.computer()).isEmpty
        assertThat(toolDefinition.computerUsePreview()).isEmpty
        assertThat(toolDefinition.webSearchTool()).isEmpty
        assertThat(toolDefinition.mcp()).isEmpty
        assertThat(toolDefinition.codeInterpreter()).isEmpty
        assertThat(toolDefinition.clock()).isEmpty
        assertThat(toolDefinition.programmaticToolCalling())
            .contains(JsonValue.from(mapOf("type" to "programmatic_tool_calling")))
        assertThat(toolDefinition.imageGeneration()).isEmpty
        assertThat(toolDefinition.shell()).isEmpty
        assertThat(toolDefinition.custom()).isEmpty
        assertThat(toolDefinition.namespace()).isEmpty
        assertThat(toolDefinition.toolSearch()).isEmpty
        assertThat(toolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(toolDefinition.applyPatch()).isEmpty
        assertThat(toolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofProgrammaticToolCallingRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolDefinition = ToolDefinition.ofProgrammaticToolCalling()

        val roundtrippedToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolDefinition),
                jacksonTypeRef<ToolDefinition>(),
            )

        assertThat(roundtrippedToolDefinition).isEqualTo(toolDefinition)
    }

    @Test
    fun ofImageGeneration() {
        val imageGeneration =
            ToolDefinition.ImageGeneration.builder()
                .action(ToolDefinition.ImageGeneration.Action.GENERATE)
                .background(ToolDefinition.ImageGeneration.Background.TRANSPARENT)
                .complexity(ToolDefinition.ImageGeneration.Complexity.LOW)
                .frameCount(2L)
                .frameDurationMs(20L)
                .inputFidelity(ToolDefinition.ImageGeneration.InputFidelity.HIGH)
                .inputImageMask(
                    ToolDefinition.ImageGeneration.InputImageMask.builder()
                        .fileId("file_id")
                        .imageUrl("image_url")
                        .build()
                )
                .model(ToolDefinition.ImageGeneration.Model.GPT_IMAGE_2)
                .moderation(ToolDefinition.ImageGeneration.Moderation.AUTO)
                .outputCompression(0L)
                .outputFormat(ToolDefinition.ImageGeneration.OutputFormat.PNG)
                .partialImages(0L)
                .quality(ToolDefinition.ImageGeneration.Quality.LOW)
                .size(ToolDefinition.ImageGeneration.Size._1024X1024)
                .svg(
                    ToolDefinition.ImageGeneration.Svg.builder()
                        .model("x")
                        .reasoning(
                            ToolDefinition.ImageGeneration.Svg.Reasoning.builder()
                                .effort(
                                    ToolDefinition.ImageGeneration.Svg.Reasoning.ReasoningEffortEnum
                                        .NONE
                                )
                                .build()
                        )
                        .build()
                )
                .build()

        val toolDefinition = ToolDefinition.ofImageGeneration(imageGeneration)

        assertThat(toolDefinition.function()).isEmpty
        assertThat(toolDefinition.fileSearch()).isEmpty
        assertThat(toolDefinition.computer()).isEmpty
        assertThat(toolDefinition.computerUsePreview()).isEmpty
        assertThat(toolDefinition.webSearchTool()).isEmpty
        assertThat(toolDefinition.mcp()).isEmpty
        assertThat(toolDefinition.codeInterpreter()).isEmpty
        assertThat(toolDefinition.clock()).isEmpty
        assertThat(toolDefinition.programmaticToolCalling()).isEmpty
        assertThat(toolDefinition.imageGeneration()).contains(imageGeneration)
        assertThat(toolDefinition.shell()).isEmpty
        assertThat(toolDefinition.custom()).isEmpty
        assertThat(toolDefinition.namespace()).isEmpty
        assertThat(toolDefinition.toolSearch()).isEmpty
        assertThat(toolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(toolDefinition.applyPatch()).isEmpty
        assertThat(toolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofImageGenerationRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolDefinition =
            ToolDefinition.ofImageGeneration(
                ToolDefinition.ImageGeneration.builder()
                    .action(ToolDefinition.ImageGeneration.Action.GENERATE)
                    .background(ToolDefinition.ImageGeneration.Background.TRANSPARENT)
                    .complexity(ToolDefinition.ImageGeneration.Complexity.LOW)
                    .frameCount(2L)
                    .frameDurationMs(20L)
                    .inputFidelity(ToolDefinition.ImageGeneration.InputFidelity.HIGH)
                    .inputImageMask(
                        ToolDefinition.ImageGeneration.InputImageMask.builder()
                            .fileId("file_id")
                            .imageUrl("image_url")
                            .build()
                    )
                    .model(ToolDefinition.ImageGeneration.Model.GPT_IMAGE_2)
                    .moderation(ToolDefinition.ImageGeneration.Moderation.AUTO)
                    .outputCompression(0L)
                    .outputFormat(ToolDefinition.ImageGeneration.OutputFormat.PNG)
                    .partialImages(0L)
                    .quality(ToolDefinition.ImageGeneration.Quality.LOW)
                    .size(ToolDefinition.ImageGeneration.Size._1024X1024)
                    .svg(
                        ToolDefinition.ImageGeneration.Svg.builder()
                            .model("x")
                            .reasoning(
                                ToolDefinition.ImageGeneration.Svg.Reasoning.builder()
                                    .effort(
                                        ToolDefinition.ImageGeneration.Svg.Reasoning
                                            .ReasoningEffortEnum
                                            .NONE
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )

        val roundtrippedToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolDefinition),
                jacksonTypeRef<ToolDefinition>(),
            )

        assertThat(roundtrippedToolDefinition).isEqualTo(toolDefinition)
    }

    @Test
    fun ofShell() {
        val shell =
            FunctionShellTool.builder()
                .addAllowedCaller(FunctionShellTool.AllowedCaller.DIRECT)
                .environment(
                    ContainerAuto.builder()
                        .addFileId("file-123")
                        .memoryLimit(ContainerAuto.MemoryLimit._1G)
                        .networkPolicy(ContainerNetworkPolicyDisabled.builder().build())
                        .addSkill(SkillReference.builder().skillId("x").version("version").build())
                        .build()
                )
                .build()

        val toolDefinition = ToolDefinition.ofShell(shell)

        assertThat(toolDefinition.function()).isEmpty
        assertThat(toolDefinition.fileSearch()).isEmpty
        assertThat(toolDefinition.computer()).isEmpty
        assertThat(toolDefinition.computerUsePreview()).isEmpty
        assertThat(toolDefinition.webSearchTool()).isEmpty
        assertThat(toolDefinition.mcp()).isEmpty
        assertThat(toolDefinition.codeInterpreter()).isEmpty
        assertThat(toolDefinition.clock()).isEmpty
        assertThat(toolDefinition.programmaticToolCalling()).isEmpty
        assertThat(toolDefinition.imageGeneration()).isEmpty
        assertThat(toolDefinition.shell()).contains(shell)
        assertThat(toolDefinition.custom()).isEmpty
        assertThat(toolDefinition.namespace()).isEmpty
        assertThat(toolDefinition.toolSearch()).isEmpty
        assertThat(toolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(toolDefinition.applyPatch()).isEmpty
        assertThat(toolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofShellRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolDefinition =
            ToolDefinition.ofShell(
                FunctionShellTool.builder()
                    .addAllowedCaller(FunctionShellTool.AllowedCaller.DIRECT)
                    .environment(
                        ContainerAuto.builder()
                            .addFileId("file-123")
                            .memoryLimit(ContainerAuto.MemoryLimit._1G)
                            .networkPolicy(ContainerNetworkPolicyDisabled.builder().build())
                            .addSkill(
                                SkillReference.builder().skillId("x").version("version").build()
                            )
                            .build()
                    )
                    .build()
            )

        val roundtrippedToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolDefinition),
                jacksonTypeRef<ToolDefinition>(),
            )

        assertThat(roundtrippedToolDefinition).isEqualTo(toolDefinition)
    }

    @Test
    fun ofCustom() {
        val custom =
            CustomTool.builder()
                .name("name")
                .addAllowedCaller(CustomTool.AllowedCaller.DIRECT)
                .async(true)
                .deferLoading(true)
                .description("description")
                .formatText()
                .build()

        val toolDefinition = ToolDefinition.ofCustom(custom)

        assertThat(toolDefinition.function()).isEmpty
        assertThat(toolDefinition.fileSearch()).isEmpty
        assertThat(toolDefinition.computer()).isEmpty
        assertThat(toolDefinition.computerUsePreview()).isEmpty
        assertThat(toolDefinition.webSearchTool()).isEmpty
        assertThat(toolDefinition.mcp()).isEmpty
        assertThat(toolDefinition.codeInterpreter()).isEmpty
        assertThat(toolDefinition.clock()).isEmpty
        assertThat(toolDefinition.programmaticToolCalling()).isEmpty
        assertThat(toolDefinition.imageGeneration()).isEmpty
        assertThat(toolDefinition.shell()).isEmpty
        assertThat(toolDefinition.custom()).contains(custom)
        assertThat(toolDefinition.namespace()).isEmpty
        assertThat(toolDefinition.toolSearch()).isEmpty
        assertThat(toolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(toolDefinition.applyPatch()).isEmpty
        assertThat(toolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofCustomRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolDefinition =
            ToolDefinition.ofCustom(
                CustomTool.builder()
                    .name("name")
                    .addAllowedCaller(CustomTool.AllowedCaller.DIRECT)
                    .async(true)
                    .deferLoading(true)
                    .description("description")
                    .formatText()
                    .build()
            )

        val roundtrippedToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolDefinition),
                jacksonTypeRef<ToolDefinition>(),
            )

        assertThat(roundtrippedToolDefinition).isEqualTo(toolDefinition)
    }

    @Test
    fun ofNamespace() {
        val namespace =
            NamespaceTool.builder()
                .description("description")
                .name("x")
                .addTool(
                    NamespaceTool.Tool.Function.builder()
                        .name("name")
                        .addAllowedCaller(NamespaceTool.Tool.Function.AllowedCaller.DIRECT)
                        .async(true)
                        .deferLoading(true)
                        .description("description")
                        .outputSchema(
                            NamespaceTool.Tool.Function.OutputSchema.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .parameters(JsonValue.from(mapOf<String, Any>()))
                        .strict(true)
                        .build()
                )
                .build()

        val toolDefinition = ToolDefinition.ofNamespace(namespace)

        assertThat(toolDefinition.function()).isEmpty
        assertThat(toolDefinition.fileSearch()).isEmpty
        assertThat(toolDefinition.computer()).isEmpty
        assertThat(toolDefinition.computerUsePreview()).isEmpty
        assertThat(toolDefinition.webSearchTool()).isEmpty
        assertThat(toolDefinition.mcp()).isEmpty
        assertThat(toolDefinition.codeInterpreter()).isEmpty
        assertThat(toolDefinition.clock()).isEmpty
        assertThat(toolDefinition.programmaticToolCalling()).isEmpty
        assertThat(toolDefinition.imageGeneration()).isEmpty
        assertThat(toolDefinition.shell()).isEmpty
        assertThat(toolDefinition.custom()).isEmpty
        assertThat(toolDefinition.namespace()).contains(namespace)
        assertThat(toolDefinition.toolSearch()).isEmpty
        assertThat(toolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(toolDefinition.applyPatch()).isEmpty
        assertThat(toolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofNamespaceRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolDefinition =
            ToolDefinition.ofNamespace(
                NamespaceTool.builder()
                    .description("description")
                    .name("x")
                    .addTool(
                        NamespaceTool.Tool.Function.builder()
                            .name("name")
                            .addAllowedCaller(NamespaceTool.Tool.Function.AllowedCaller.DIRECT)
                            .async(true)
                            .deferLoading(true)
                            .description("description")
                            .outputSchema(
                                NamespaceTool.Tool.Function.OutputSchema.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .parameters(JsonValue.from(mapOf<String, Any>()))
                            .strict(true)
                            .build()
                    )
                    .build()
            )

        val roundtrippedToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolDefinition),
                jacksonTypeRef<ToolDefinition>(),
            )

        assertThat(roundtrippedToolDefinition).isEqualTo(toolDefinition)
    }

    @Test
    fun ofToolSearch() {
        val toolSearch =
            ToolSearchTool.builder()
                .description("description")
                .execution(ToolSearchTool.Execution.SERVER)
                .parameters(JsonValue.from(mapOf<String, Any>()))
                .build()

        val toolDefinition = ToolDefinition.ofToolSearch(toolSearch)

        assertThat(toolDefinition.function()).isEmpty
        assertThat(toolDefinition.fileSearch()).isEmpty
        assertThat(toolDefinition.computer()).isEmpty
        assertThat(toolDefinition.computerUsePreview()).isEmpty
        assertThat(toolDefinition.webSearchTool()).isEmpty
        assertThat(toolDefinition.mcp()).isEmpty
        assertThat(toolDefinition.codeInterpreter()).isEmpty
        assertThat(toolDefinition.clock()).isEmpty
        assertThat(toolDefinition.programmaticToolCalling()).isEmpty
        assertThat(toolDefinition.imageGeneration()).isEmpty
        assertThat(toolDefinition.shell()).isEmpty
        assertThat(toolDefinition.custom()).isEmpty
        assertThat(toolDefinition.namespace()).isEmpty
        assertThat(toolDefinition.toolSearch()).contains(toolSearch)
        assertThat(toolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(toolDefinition.applyPatch()).isEmpty
        assertThat(toolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofToolSearchRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolDefinition =
            ToolDefinition.ofToolSearch(
                ToolSearchTool.builder()
                    .description("description")
                    .execution(ToolSearchTool.Execution.SERVER)
                    .parameters(JsonValue.from(mapOf<String, Any>()))
                    .build()
            )

        val roundtrippedToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolDefinition),
                jacksonTypeRef<ToolDefinition>(),
            )

        assertThat(roundtrippedToolDefinition).isEqualTo(toolDefinition)
    }

    @Test
    fun ofWebSearchPreviewTool() {
        val webSearchPreviewTool =
            WebSearchPreviewTool.builder()
                .type(WebSearchPreviewTool.Type.WEB_SEARCH_PREVIEW)
                .addSearchContentType(WebSearchPreviewTool.SearchContentType.TEXT)
                .searchContextSize(WebSearchPreviewTool.SearchContextSize.LOW)
                .userLocation(
                    WebSearchPreviewTool.UserLocation.builder()
                        .city("city")
                        .country("country")
                        .region("region")
                        .timezone("timezone")
                        .build()
                )
                .build()

        val toolDefinition = ToolDefinition.ofWebSearchPreviewTool(webSearchPreviewTool)

        assertThat(toolDefinition.function()).isEmpty
        assertThat(toolDefinition.fileSearch()).isEmpty
        assertThat(toolDefinition.computer()).isEmpty
        assertThat(toolDefinition.computerUsePreview()).isEmpty
        assertThat(toolDefinition.webSearchTool()).isEmpty
        assertThat(toolDefinition.mcp()).isEmpty
        assertThat(toolDefinition.codeInterpreter()).isEmpty
        assertThat(toolDefinition.clock()).isEmpty
        assertThat(toolDefinition.programmaticToolCalling()).isEmpty
        assertThat(toolDefinition.imageGeneration()).isEmpty
        assertThat(toolDefinition.shell()).isEmpty
        assertThat(toolDefinition.custom()).isEmpty
        assertThat(toolDefinition.namespace()).isEmpty
        assertThat(toolDefinition.toolSearch()).isEmpty
        assertThat(toolDefinition.webSearchPreviewTool()).contains(webSearchPreviewTool)
        assertThat(toolDefinition.applyPatch()).isEmpty
        assertThat(toolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofWebSearchPreviewToolRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolDefinition =
            ToolDefinition.ofWebSearchPreviewTool(
                WebSearchPreviewTool.builder()
                    .type(WebSearchPreviewTool.Type.WEB_SEARCH_PREVIEW)
                    .addSearchContentType(WebSearchPreviewTool.SearchContentType.TEXT)
                    .searchContextSize(WebSearchPreviewTool.SearchContextSize.LOW)
                    .userLocation(
                        WebSearchPreviewTool.UserLocation.builder()
                            .city("city")
                            .country("country")
                            .region("region")
                            .timezone("timezone")
                            .build()
                    )
                    .build()
            )

        val roundtrippedToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolDefinition),
                jacksonTypeRef<ToolDefinition>(),
            )

        assertThat(roundtrippedToolDefinition).isEqualTo(toolDefinition)
    }

    @Test
    fun ofApplyPatch() {
        val applyPatch =
            ApplyPatchTool.builder().addAllowedCaller(ApplyPatchTool.AllowedCaller.DIRECT).build()

        val toolDefinition = ToolDefinition.ofApplyPatch(applyPatch)

        assertThat(toolDefinition.function()).isEmpty
        assertThat(toolDefinition.fileSearch()).isEmpty
        assertThat(toolDefinition.computer()).isEmpty
        assertThat(toolDefinition.computerUsePreview()).isEmpty
        assertThat(toolDefinition.webSearchTool()).isEmpty
        assertThat(toolDefinition.mcp()).isEmpty
        assertThat(toolDefinition.codeInterpreter()).isEmpty
        assertThat(toolDefinition.clock()).isEmpty
        assertThat(toolDefinition.programmaticToolCalling()).isEmpty
        assertThat(toolDefinition.imageGeneration()).isEmpty
        assertThat(toolDefinition.shell()).isEmpty
        assertThat(toolDefinition.custom()).isEmpty
        assertThat(toolDefinition.namespace()).isEmpty
        assertThat(toolDefinition.toolSearch()).isEmpty
        assertThat(toolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(toolDefinition.applyPatch()).contains(applyPatch)
        assertThat(toolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofApplyPatchRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolDefinition =
            ToolDefinition.ofApplyPatch(
                ApplyPatchTool.builder()
                    .addAllowedCaller(ApplyPatchTool.AllowedCaller.DIRECT)
                    .build()
            )

        val roundtrippedToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolDefinition),
                jacksonTypeRef<ToolDefinition>(),
            )

        assertThat(roundtrippedToolDefinition).isEqualTo(toolDefinition)
    }

    @Test
    fun ofVideoRead() {
        val videoRead =
            ResponseVideoReadTool.builder()
                .execution(ResponseVideoReadTool.Execution.CLIENT)
                .build()

        val toolDefinition = ToolDefinition.ofVideoRead(videoRead)

        assertThat(toolDefinition.function()).isEmpty
        assertThat(toolDefinition.fileSearch()).isEmpty
        assertThat(toolDefinition.computer()).isEmpty
        assertThat(toolDefinition.computerUsePreview()).isEmpty
        assertThat(toolDefinition.webSearchTool()).isEmpty
        assertThat(toolDefinition.mcp()).isEmpty
        assertThat(toolDefinition.codeInterpreter()).isEmpty
        assertThat(toolDefinition.clock()).isEmpty
        assertThat(toolDefinition.programmaticToolCalling()).isEmpty
        assertThat(toolDefinition.imageGeneration()).isEmpty
        assertThat(toolDefinition.shell()).isEmpty
        assertThat(toolDefinition.custom()).isEmpty
        assertThat(toolDefinition.namespace()).isEmpty
        assertThat(toolDefinition.toolSearch()).isEmpty
        assertThat(toolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(toolDefinition.applyPatch()).isEmpty
        assertThat(toolDefinition.videoRead()).contains(videoRead)
    }

    @Test
    fun ofVideoReadRoundtrip() {
        val jsonMapper = jsonMapper()
        val toolDefinition =
            ToolDefinition.ofVideoRead(
                ResponseVideoReadTool.builder()
                    .execution(ResponseVideoReadTool.Execution.CLIENT)
                    .build()
            )

        val roundtrippedToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolDefinition),
                jacksonTypeRef<ToolDefinition>(),
            )

        assertThat(roundtrippedToolDefinition).isEqualTo(toolDefinition)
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
        val toolDefinition =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<ToolDefinition>())

        val e = assertThrows<OpenAIInvalidDataException> { toolDefinition.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
