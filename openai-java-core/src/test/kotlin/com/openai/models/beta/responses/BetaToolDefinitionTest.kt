// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.responses

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.JsonValue
import com.openai.core.jsonMapper
import com.openai.errors.OpenAIInvalidDataException
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaToolDefinitionTest {

    @Test
    fun ofFunction() {
        val function =
            BetaToolDefinition.Function.builder()
                .name("name")
                .addAllowedCaller(BetaToolDefinition.Function.AllowedCaller.DIRECT)
                .async(true)
                .deferLoading(true)
                .description("description")
                .outputSchema(
                    BetaToolDefinition.Function.OutputSchema.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .parameters(JsonValue.from(mapOf<String, Any>()))
                .strict(true)
                .build()

        val betaToolDefinition = BetaToolDefinition.ofFunction(function)

        assertThat(betaToolDefinition.function()).contains(function)
        assertThat(betaToolDefinition.fileSearch()).isEmpty
        assertThat(betaToolDefinition.computer()).isEmpty
        assertThat(betaToolDefinition.computerUsePreview()).isEmpty
        assertThat(betaToolDefinition.webSearchTool()).isEmpty
        assertThat(betaToolDefinition.mcp()).isEmpty
        assertThat(betaToolDefinition.codeInterpreter()).isEmpty
        assertThat(betaToolDefinition.clock()).isEmpty
        assertThat(betaToolDefinition.programmaticToolCalling()).isEmpty
        assertThat(betaToolDefinition.imageGeneration()).isEmpty
        assertThat(betaToolDefinition.shell()).isEmpty
        assertThat(betaToolDefinition.custom()).isEmpty
        assertThat(betaToolDefinition.namespace()).isEmpty
        assertThat(betaToolDefinition.toolSearch()).isEmpty
        assertThat(betaToolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(betaToolDefinition.applyPatch()).isEmpty
        assertThat(betaToolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofFunctionRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolDefinition =
            BetaToolDefinition.ofFunction(
                BetaToolDefinition.Function.builder()
                    .name("name")
                    .addAllowedCaller(BetaToolDefinition.Function.AllowedCaller.DIRECT)
                    .async(true)
                    .deferLoading(true)
                    .description("description")
                    .outputSchema(
                        BetaToolDefinition.Function.OutputSchema.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .parameters(JsonValue.from(mapOf<String, Any>()))
                    .strict(true)
                    .build()
            )

        val roundtrippedBetaToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolDefinition),
                jacksonTypeRef<BetaToolDefinition>(),
            )

        assertThat(roundtrippedBetaToolDefinition).isEqualTo(betaToolDefinition)
    }

    @Test
    fun ofFileSearch() {
        val fileSearch =
            BetaFileSearchTool.builder()
                .addVectorStoreId("string")
                .filters(
                    BetaFileSearchTool.Filters.ComparisonFilter.builder()
                        .key("key")
                        .type(BetaFileSearchTool.Filters.ComparisonFilter.Type.EQ)
                        .value("string")
                        .build()
                )
                .maxNumResults(0L)
                .rankingOptions(
                    BetaFileSearchTool.RankingOptions.builder()
                        .hybridSearch(
                            BetaFileSearchTool.RankingOptions.HybridSearch.builder()
                                .embeddingWeight(0.0)
                                .textWeight(0.0)
                                .build()
                        )
                        .ranker(BetaFileSearchTool.RankingOptions.Ranker.AUTO)
                        .scoreThreshold(0.0)
                        .build()
                )
                .build()

        val betaToolDefinition = BetaToolDefinition.ofFileSearch(fileSearch)

        assertThat(betaToolDefinition.function()).isEmpty
        assertThat(betaToolDefinition.fileSearch()).contains(fileSearch)
        assertThat(betaToolDefinition.computer()).isEmpty
        assertThat(betaToolDefinition.computerUsePreview()).isEmpty
        assertThat(betaToolDefinition.webSearchTool()).isEmpty
        assertThat(betaToolDefinition.mcp()).isEmpty
        assertThat(betaToolDefinition.codeInterpreter()).isEmpty
        assertThat(betaToolDefinition.clock()).isEmpty
        assertThat(betaToolDefinition.programmaticToolCalling()).isEmpty
        assertThat(betaToolDefinition.imageGeneration()).isEmpty
        assertThat(betaToolDefinition.shell()).isEmpty
        assertThat(betaToolDefinition.custom()).isEmpty
        assertThat(betaToolDefinition.namespace()).isEmpty
        assertThat(betaToolDefinition.toolSearch()).isEmpty
        assertThat(betaToolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(betaToolDefinition.applyPatch()).isEmpty
        assertThat(betaToolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofFileSearchRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolDefinition =
            BetaToolDefinition.ofFileSearch(
                BetaFileSearchTool.builder()
                    .addVectorStoreId("string")
                    .filters(
                        BetaFileSearchTool.Filters.ComparisonFilter.builder()
                            .key("key")
                            .type(BetaFileSearchTool.Filters.ComparisonFilter.Type.EQ)
                            .value("string")
                            .build()
                    )
                    .maxNumResults(0L)
                    .rankingOptions(
                        BetaFileSearchTool.RankingOptions.builder()
                            .hybridSearch(
                                BetaFileSearchTool.RankingOptions.HybridSearch.builder()
                                    .embeddingWeight(0.0)
                                    .textWeight(0.0)
                                    .build()
                            )
                            .ranker(BetaFileSearchTool.RankingOptions.Ranker.AUTO)
                            .scoreThreshold(0.0)
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolDefinition),
                jacksonTypeRef<BetaToolDefinition>(),
            )

        assertThat(roundtrippedBetaToolDefinition).isEqualTo(betaToolDefinition)
    }

    @Test
    fun ofComputer() {
        val computer = BetaComputerTool.builder().build()

        val betaToolDefinition = BetaToolDefinition.ofComputer(computer)

        assertThat(betaToolDefinition.function()).isEmpty
        assertThat(betaToolDefinition.fileSearch()).isEmpty
        assertThat(betaToolDefinition.computer()).contains(computer)
        assertThat(betaToolDefinition.computerUsePreview()).isEmpty
        assertThat(betaToolDefinition.webSearchTool()).isEmpty
        assertThat(betaToolDefinition.mcp()).isEmpty
        assertThat(betaToolDefinition.codeInterpreter()).isEmpty
        assertThat(betaToolDefinition.clock()).isEmpty
        assertThat(betaToolDefinition.programmaticToolCalling()).isEmpty
        assertThat(betaToolDefinition.imageGeneration()).isEmpty
        assertThat(betaToolDefinition.shell()).isEmpty
        assertThat(betaToolDefinition.custom()).isEmpty
        assertThat(betaToolDefinition.namespace()).isEmpty
        assertThat(betaToolDefinition.toolSearch()).isEmpty
        assertThat(betaToolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(betaToolDefinition.applyPatch()).isEmpty
        assertThat(betaToolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofComputerRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolDefinition = BetaToolDefinition.ofComputer(BetaComputerTool.builder().build())

        val roundtrippedBetaToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolDefinition),
                jacksonTypeRef<BetaToolDefinition>(),
            )

        assertThat(roundtrippedBetaToolDefinition).isEqualTo(betaToolDefinition)
    }

    @Test
    fun ofComputerUsePreview() {
        val computerUsePreview =
            BetaComputerUsePreviewTool.builder()
                .displayHeight(0L)
                .displayWidth(0L)
                .environment(BetaComputerUsePreviewTool.Environment.WINDOWS)
                .build()

        val betaToolDefinition = BetaToolDefinition.ofComputerUsePreview(computerUsePreview)

        assertThat(betaToolDefinition.function()).isEmpty
        assertThat(betaToolDefinition.fileSearch()).isEmpty
        assertThat(betaToolDefinition.computer()).isEmpty
        assertThat(betaToolDefinition.computerUsePreview()).contains(computerUsePreview)
        assertThat(betaToolDefinition.webSearchTool()).isEmpty
        assertThat(betaToolDefinition.mcp()).isEmpty
        assertThat(betaToolDefinition.codeInterpreter()).isEmpty
        assertThat(betaToolDefinition.clock()).isEmpty
        assertThat(betaToolDefinition.programmaticToolCalling()).isEmpty
        assertThat(betaToolDefinition.imageGeneration()).isEmpty
        assertThat(betaToolDefinition.shell()).isEmpty
        assertThat(betaToolDefinition.custom()).isEmpty
        assertThat(betaToolDefinition.namespace()).isEmpty
        assertThat(betaToolDefinition.toolSearch()).isEmpty
        assertThat(betaToolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(betaToolDefinition.applyPatch()).isEmpty
        assertThat(betaToolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofComputerUsePreviewRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolDefinition =
            BetaToolDefinition.ofComputerUsePreview(
                BetaComputerUsePreviewTool.builder()
                    .displayHeight(0L)
                    .displayWidth(0L)
                    .environment(BetaComputerUsePreviewTool.Environment.WINDOWS)
                    .build()
            )

        val roundtrippedBetaToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolDefinition),
                jacksonTypeRef<BetaToolDefinition>(),
            )

        assertThat(roundtrippedBetaToolDefinition).isEqualTo(betaToolDefinition)
    }

    @Test
    fun ofWebSearchTool() {
        val webSearchTool =
            BetaWebSearchTool.builder()
                .type(BetaWebSearchTool.Type.WEB_SEARCH)
                .externalWebAccess(true)
                .filters(BetaWebSearchTool.Filters.builder().addAllowedDomain("string").build())
                .imageSettings(
                    BetaWebSearchTool.ImageSettings.builder().caption(true).maxResults(1L).build()
                )
                .addSearchContentType(BetaWebSearchTool.SearchContentType.TEXT)
                .searchContextSize(BetaWebSearchTool.SearchContextSize.LOW)
                .userLocation(
                    BetaWebSearchTool.UserLocation.builder()
                        .city("city")
                        .country("country")
                        .region("region")
                        .timezone("timezone")
                        .type(BetaWebSearchTool.UserLocation.Type.APPROXIMATE)
                        .build()
                )
                .build()

        val betaToolDefinition = BetaToolDefinition.ofWebSearchTool(webSearchTool)

        assertThat(betaToolDefinition.function()).isEmpty
        assertThat(betaToolDefinition.fileSearch()).isEmpty
        assertThat(betaToolDefinition.computer()).isEmpty
        assertThat(betaToolDefinition.computerUsePreview()).isEmpty
        assertThat(betaToolDefinition.webSearchTool()).contains(webSearchTool)
        assertThat(betaToolDefinition.mcp()).isEmpty
        assertThat(betaToolDefinition.codeInterpreter()).isEmpty
        assertThat(betaToolDefinition.clock()).isEmpty
        assertThat(betaToolDefinition.programmaticToolCalling()).isEmpty
        assertThat(betaToolDefinition.imageGeneration()).isEmpty
        assertThat(betaToolDefinition.shell()).isEmpty
        assertThat(betaToolDefinition.custom()).isEmpty
        assertThat(betaToolDefinition.namespace()).isEmpty
        assertThat(betaToolDefinition.toolSearch()).isEmpty
        assertThat(betaToolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(betaToolDefinition.applyPatch()).isEmpty
        assertThat(betaToolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofWebSearchToolRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolDefinition =
            BetaToolDefinition.ofWebSearchTool(
                BetaWebSearchTool.builder()
                    .type(BetaWebSearchTool.Type.WEB_SEARCH)
                    .externalWebAccess(true)
                    .filters(BetaWebSearchTool.Filters.builder().addAllowedDomain("string").build())
                    .imageSettings(
                        BetaWebSearchTool.ImageSettings.builder()
                            .caption(true)
                            .maxResults(1L)
                            .build()
                    )
                    .addSearchContentType(BetaWebSearchTool.SearchContentType.TEXT)
                    .searchContextSize(BetaWebSearchTool.SearchContextSize.LOW)
                    .userLocation(
                        BetaWebSearchTool.UserLocation.builder()
                            .city("city")
                            .country("country")
                            .region("region")
                            .timezone("timezone")
                            .type(BetaWebSearchTool.UserLocation.Type.APPROXIMATE)
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolDefinition),
                jacksonTypeRef<BetaToolDefinition>(),
            )

        assertThat(roundtrippedBetaToolDefinition).isEqualTo(betaToolDefinition)
    }

    @Test
    fun ofMcp() {
        val mcp =
            BetaToolDefinition.Mcp.builder()
                .serverLabel("server_label")
                .addAllowedCaller(BetaToolDefinition.Mcp.AllowedCaller.DIRECT)
                .allowedToolsOfMcp(listOf("string"))
                .authorization("authorization")
                .connectorId(BetaToolDefinition.Mcp.ConnectorId.CONNECTOR_DROPBOX)
                .deferLoading(true)
                .headers(
                    BetaToolDefinition.Mcp.Headers.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .requireApproval(
                    BetaToolDefinition.Mcp.RequireApproval.McpToolApprovalSetting.ALWAYS
                )
                .serverDescription("server_description")
                .serverUrl("https://example.com")
                .tunnelId("tunnel_210b9798ad53ecc4y69z31e1071cx03v")
                .build()

        val betaToolDefinition = BetaToolDefinition.ofMcp(mcp)

        assertThat(betaToolDefinition.function()).isEmpty
        assertThat(betaToolDefinition.fileSearch()).isEmpty
        assertThat(betaToolDefinition.computer()).isEmpty
        assertThat(betaToolDefinition.computerUsePreview()).isEmpty
        assertThat(betaToolDefinition.webSearchTool()).isEmpty
        assertThat(betaToolDefinition.mcp()).contains(mcp)
        assertThat(betaToolDefinition.codeInterpreter()).isEmpty
        assertThat(betaToolDefinition.clock()).isEmpty
        assertThat(betaToolDefinition.programmaticToolCalling()).isEmpty
        assertThat(betaToolDefinition.imageGeneration()).isEmpty
        assertThat(betaToolDefinition.shell()).isEmpty
        assertThat(betaToolDefinition.custom()).isEmpty
        assertThat(betaToolDefinition.namespace()).isEmpty
        assertThat(betaToolDefinition.toolSearch()).isEmpty
        assertThat(betaToolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(betaToolDefinition.applyPatch()).isEmpty
        assertThat(betaToolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofMcpRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolDefinition =
            BetaToolDefinition.ofMcp(
                BetaToolDefinition.Mcp.builder()
                    .serverLabel("server_label")
                    .addAllowedCaller(BetaToolDefinition.Mcp.AllowedCaller.DIRECT)
                    .allowedToolsOfMcp(listOf("string"))
                    .authorization("authorization")
                    .connectorId(BetaToolDefinition.Mcp.ConnectorId.CONNECTOR_DROPBOX)
                    .deferLoading(true)
                    .headers(
                        BetaToolDefinition.Mcp.Headers.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .requireApproval(
                        BetaToolDefinition.Mcp.RequireApproval.McpToolApprovalSetting.ALWAYS
                    )
                    .serverDescription("server_description")
                    .serverUrl("https://example.com")
                    .tunnelId("tunnel_210b9798ad53ecc4y69z31e1071cx03v")
                    .build()
            )

        val roundtrippedBetaToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolDefinition),
                jacksonTypeRef<BetaToolDefinition>(),
            )

        assertThat(roundtrippedBetaToolDefinition).isEqualTo(betaToolDefinition)
    }

    @Test
    fun ofCodeInterpreter() {
        val codeInterpreter =
            BetaToolDefinition.CodeInterpreter.builder()
                .container("string")
                .addAllowedCaller(BetaToolDefinition.CodeInterpreter.AllowedCaller.DIRECT)
                .build()

        val betaToolDefinition = BetaToolDefinition.ofCodeInterpreter(codeInterpreter)

        assertThat(betaToolDefinition.function()).isEmpty
        assertThat(betaToolDefinition.fileSearch()).isEmpty
        assertThat(betaToolDefinition.computer()).isEmpty
        assertThat(betaToolDefinition.computerUsePreview()).isEmpty
        assertThat(betaToolDefinition.webSearchTool()).isEmpty
        assertThat(betaToolDefinition.mcp()).isEmpty
        assertThat(betaToolDefinition.codeInterpreter()).contains(codeInterpreter)
        assertThat(betaToolDefinition.clock()).isEmpty
        assertThat(betaToolDefinition.programmaticToolCalling()).isEmpty
        assertThat(betaToolDefinition.imageGeneration()).isEmpty
        assertThat(betaToolDefinition.shell()).isEmpty
        assertThat(betaToolDefinition.custom()).isEmpty
        assertThat(betaToolDefinition.namespace()).isEmpty
        assertThat(betaToolDefinition.toolSearch()).isEmpty
        assertThat(betaToolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(betaToolDefinition.applyPatch()).isEmpty
        assertThat(betaToolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofCodeInterpreterRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolDefinition =
            BetaToolDefinition.ofCodeInterpreter(
                BetaToolDefinition.CodeInterpreter.builder()
                    .container("string")
                    .addAllowedCaller(BetaToolDefinition.CodeInterpreter.AllowedCaller.DIRECT)
                    .build()
            )

        val roundtrippedBetaToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolDefinition),
                jacksonTypeRef<BetaToolDefinition>(),
            )

        assertThat(roundtrippedBetaToolDefinition).isEqualTo(betaToolDefinition)
    }

    @Test
    fun ofClock() {
        val clock = BetaClockTool.builder().build()

        val betaToolDefinition = BetaToolDefinition.ofClock(clock)

        assertThat(betaToolDefinition.function()).isEmpty
        assertThat(betaToolDefinition.fileSearch()).isEmpty
        assertThat(betaToolDefinition.computer()).isEmpty
        assertThat(betaToolDefinition.computerUsePreview()).isEmpty
        assertThat(betaToolDefinition.webSearchTool()).isEmpty
        assertThat(betaToolDefinition.mcp()).isEmpty
        assertThat(betaToolDefinition.codeInterpreter()).isEmpty
        assertThat(betaToolDefinition.clock()).contains(clock)
        assertThat(betaToolDefinition.programmaticToolCalling()).isEmpty
        assertThat(betaToolDefinition.imageGeneration()).isEmpty
        assertThat(betaToolDefinition.shell()).isEmpty
        assertThat(betaToolDefinition.custom()).isEmpty
        assertThat(betaToolDefinition.namespace()).isEmpty
        assertThat(betaToolDefinition.toolSearch()).isEmpty
        assertThat(betaToolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(betaToolDefinition.applyPatch()).isEmpty
        assertThat(betaToolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofClockRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolDefinition = BetaToolDefinition.ofClock(BetaClockTool.builder().build())

        val roundtrippedBetaToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolDefinition),
                jacksonTypeRef<BetaToolDefinition>(),
            )

        assertThat(roundtrippedBetaToolDefinition).isEqualTo(betaToolDefinition)
    }

    @Test
    fun ofProgrammaticToolCalling() {
        val betaToolDefinition = BetaToolDefinition.ofProgrammaticToolCalling()

        assertThat(betaToolDefinition.function()).isEmpty
        assertThat(betaToolDefinition.fileSearch()).isEmpty
        assertThat(betaToolDefinition.computer()).isEmpty
        assertThat(betaToolDefinition.computerUsePreview()).isEmpty
        assertThat(betaToolDefinition.webSearchTool()).isEmpty
        assertThat(betaToolDefinition.mcp()).isEmpty
        assertThat(betaToolDefinition.codeInterpreter()).isEmpty
        assertThat(betaToolDefinition.clock()).isEmpty
        assertThat(betaToolDefinition.programmaticToolCalling())
            .contains(JsonValue.from(mapOf("type" to "programmatic_tool_calling")))
        assertThat(betaToolDefinition.imageGeneration()).isEmpty
        assertThat(betaToolDefinition.shell()).isEmpty
        assertThat(betaToolDefinition.custom()).isEmpty
        assertThat(betaToolDefinition.namespace()).isEmpty
        assertThat(betaToolDefinition.toolSearch()).isEmpty
        assertThat(betaToolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(betaToolDefinition.applyPatch()).isEmpty
        assertThat(betaToolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofProgrammaticToolCallingRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolDefinition = BetaToolDefinition.ofProgrammaticToolCalling()

        val roundtrippedBetaToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolDefinition),
                jacksonTypeRef<BetaToolDefinition>(),
            )

        assertThat(roundtrippedBetaToolDefinition).isEqualTo(betaToolDefinition)
    }

    @Test
    fun ofImageGeneration() {
        val imageGeneration =
            BetaToolDefinition.ImageGeneration.builder()
                .action(BetaToolDefinition.ImageGeneration.Action.GENERATE)
                .background(BetaToolDefinition.ImageGeneration.Background.TRANSPARENT)
                .complexity(BetaToolDefinition.ImageGeneration.Complexity.LOW)
                .frameCount(2L)
                .frameDurationMs(20L)
                .inputFidelity(BetaToolDefinition.ImageGeneration.InputFidelity.HIGH)
                .inputImageMask(
                    BetaToolDefinition.ImageGeneration.InputImageMask.builder()
                        .fileId("file_id")
                        .imageUrl("image_url")
                        .build()
                )
                .model(BetaToolDefinition.ImageGeneration.Model.GPT_IMAGE_2)
                .moderation(BetaToolDefinition.ImageGeneration.Moderation.AUTO)
                .outputCompression(0L)
                .outputFormat(BetaToolDefinition.ImageGeneration.OutputFormat.PNG)
                .partialImages(0L)
                .quality(BetaToolDefinition.ImageGeneration.Quality.LOW)
                .size(BetaToolDefinition.ImageGeneration.Size._1024X1024)
                .svg(
                    BetaToolDefinition.ImageGeneration.Svg.builder()
                        .model("x")
                        .reasoning(
                            BetaToolDefinition.ImageGeneration.Svg.Reasoning.builder()
                                .effort(
                                    BetaToolDefinition.ImageGeneration.Svg.Reasoning
                                        .BetaReasoningEffortEnum
                                        .NONE
                                )
                                .build()
                        )
                        .build()
                )
                .build()

        val betaToolDefinition = BetaToolDefinition.ofImageGeneration(imageGeneration)

        assertThat(betaToolDefinition.function()).isEmpty
        assertThat(betaToolDefinition.fileSearch()).isEmpty
        assertThat(betaToolDefinition.computer()).isEmpty
        assertThat(betaToolDefinition.computerUsePreview()).isEmpty
        assertThat(betaToolDefinition.webSearchTool()).isEmpty
        assertThat(betaToolDefinition.mcp()).isEmpty
        assertThat(betaToolDefinition.codeInterpreter()).isEmpty
        assertThat(betaToolDefinition.clock()).isEmpty
        assertThat(betaToolDefinition.programmaticToolCalling()).isEmpty
        assertThat(betaToolDefinition.imageGeneration()).contains(imageGeneration)
        assertThat(betaToolDefinition.shell()).isEmpty
        assertThat(betaToolDefinition.custom()).isEmpty
        assertThat(betaToolDefinition.namespace()).isEmpty
        assertThat(betaToolDefinition.toolSearch()).isEmpty
        assertThat(betaToolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(betaToolDefinition.applyPatch()).isEmpty
        assertThat(betaToolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofImageGenerationRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolDefinition =
            BetaToolDefinition.ofImageGeneration(
                BetaToolDefinition.ImageGeneration.builder()
                    .action(BetaToolDefinition.ImageGeneration.Action.GENERATE)
                    .background(BetaToolDefinition.ImageGeneration.Background.TRANSPARENT)
                    .complexity(BetaToolDefinition.ImageGeneration.Complexity.LOW)
                    .frameCount(2L)
                    .frameDurationMs(20L)
                    .inputFidelity(BetaToolDefinition.ImageGeneration.InputFidelity.HIGH)
                    .inputImageMask(
                        BetaToolDefinition.ImageGeneration.InputImageMask.builder()
                            .fileId("file_id")
                            .imageUrl("image_url")
                            .build()
                    )
                    .model(BetaToolDefinition.ImageGeneration.Model.GPT_IMAGE_2)
                    .moderation(BetaToolDefinition.ImageGeneration.Moderation.AUTO)
                    .outputCompression(0L)
                    .outputFormat(BetaToolDefinition.ImageGeneration.OutputFormat.PNG)
                    .partialImages(0L)
                    .quality(BetaToolDefinition.ImageGeneration.Quality.LOW)
                    .size(BetaToolDefinition.ImageGeneration.Size._1024X1024)
                    .svg(
                        BetaToolDefinition.ImageGeneration.Svg.builder()
                            .model("x")
                            .reasoning(
                                BetaToolDefinition.ImageGeneration.Svg.Reasoning.builder()
                                    .effort(
                                        BetaToolDefinition.ImageGeneration.Svg.Reasoning
                                            .BetaReasoningEffortEnum
                                            .NONE
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolDefinition),
                jacksonTypeRef<BetaToolDefinition>(),
            )

        assertThat(roundtrippedBetaToolDefinition).isEqualTo(betaToolDefinition)
    }

    @Test
    fun ofShell() {
        val shell =
            BetaFunctionShellTool.builder()
                .addAllowedCaller(BetaFunctionShellTool.AllowedCaller.DIRECT)
                .environment(
                    BetaContainerAuto.builder()
                        .addFileId("file-123")
                        .memoryLimit(BetaContainerAuto.MemoryLimit._1G)
                        .networkPolicy(BetaContainerNetworkPolicyDisabled.builder().build())
                        .addSkill(
                            BetaSkillReference.builder().skillId("x").version("version").build()
                        )
                        .build()
                )
                .build()

        val betaToolDefinition = BetaToolDefinition.ofShell(shell)

        assertThat(betaToolDefinition.function()).isEmpty
        assertThat(betaToolDefinition.fileSearch()).isEmpty
        assertThat(betaToolDefinition.computer()).isEmpty
        assertThat(betaToolDefinition.computerUsePreview()).isEmpty
        assertThat(betaToolDefinition.webSearchTool()).isEmpty
        assertThat(betaToolDefinition.mcp()).isEmpty
        assertThat(betaToolDefinition.codeInterpreter()).isEmpty
        assertThat(betaToolDefinition.clock()).isEmpty
        assertThat(betaToolDefinition.programmaticToolCalling()).isEmpty
        assertThat(betaToolDefinition.imageGeneration()).isEmpty
        assertThat(betaToolDefinition.shell()).contains(shell)
        assertThat(betaToolDefinition.custom()).isEmpty
        assertThat(betaToolDefinition.namespace()).isEmpty
        assertThat(betaToolDefinition.toolSearch()).isEmpty
        assertThat(betaToolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(betaToolDefinition.applyPatch()).isEmpty
        assertThat(betaToolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofShellRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolDefinition =
            BetaToolDefinition.ofShell(
                BetaFunctionShellTool.builder()
                    .addAllowedCaller(BetaFunctionShellTool.AllowedCaller.DIRECT)
                    .environment(
                        BetaContainerAuto.builder()
                            .addFileId("file-123")
                            .memoryLimit(BetaContainerAuto.MemoryLimit._1G)
                            .networkPolicy(BetaContainerNetworkPolicyDisabled.builder().build())
                            .addSkill(
                                BetaSkillReference.builder().skillId("x").version("version").build()
                            )
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolDefinition),
                jacksonTypeRef<BetaToolDefinition>(),
            )

        assertThat(roundtrippedBetaToolDefinition).isEqualTo(betaToolDefinition)
    }

    @Test
    fun ofCustom() {
        val custom =
            BetaCustomTool.builder()
                .name("name")
                .addAllowedCaller(BetaCustomTool.AllowedCaller.DIRECT)
                .async(true)
                .deferLoading(true)
                .description("description")
                .formatText()
                .build()

        val betaToolDefinition = BetaToolDefinition.ofCustom(custom)

        assertThat(betaToolDefinition.function()).isEmpty
        assertThat(betaToolDefinition.fileSearch()).isEmpty
        assertThat(betaToolDefinition.computer()).isEmpty
        assertThat(betaToolDefinition.computerUsePreview()).isEmpty
        assertThat(betaToolDefinition.webSearchTool()).isEmpty
        assertThat(betaToolDefinition.mcp()).isEmpty
        assertThat(betaToolDefinition.codeInterpreter()).isEmpty
        assertThat(betaToolDefinition.clock()).isEmpty
        assertThat(betaToolDefinition.programmaticToolCalling()).isEmpty
        assertThat(betaToolDefinition.imageGeneration()).isEmpty
        assertThat(betaToolDefinition.shell()).isEmpty
        assertThat(betaToolDefinition.custom()).contains(custom)
        assertThat(betaToolDefinition.namespace()).isEmpty
        assertThat(betaToolDefinition.toolSearch()).isEmpty
        assertThat(betaToolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(betaToolDefinition.applyPatch()).isEmpty
        assertThat(betaToolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofCustomRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolDefinition =
            BetaToolDefinition.ofCustom(
                BetaCustomTool.builder()
                    .name("name")
                    .addAllowedCaller(BetaCustomTool.AllowedCaller.DIRECT)
                    .async(true)
                    .deferLoading(true)
                    .description("description")
                    .formatText()
                    .build()
            )

        val roundtrippedBetaToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolDefinition),
                jacksonTypeRef<BetaToolDefinition>(),
            )

        assertThat(roundtrippedBetaToolDefinition).isEqualTo(betaToolDefinition)
    }

    @Test
    fun ofNamespace() {
        val namespace =
            BetaNamespaceTool.builder()
                .description("description")
                .name("x")
                .addTool(
                    BetaNamespaceTool.Tool.Function.builder()
                        .name("name")
                        .addAllowedCaller(BetaNamespaceTool.Tool.Function.AllowedCaller.DIRECT)
                        .async(true)
                        .deferLoading(true)
                        .description("description")
                        .outputSchema(
                            BetaNamespaceTool.Tool.Function.OutputSchema.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .parameters(JsonValue.from(mapOf<String, Any>()))
                        .strict(true)
                        .build()
                )
                .build()

        val betaToolDefinition = BetaToolDefinition.ofNamespace(namespace)

        assertThat(betaToolDefinition.function()).isEmpty
        assertThat(betaToolDefinition.fileSearch()).isEmpty
        assertThat(betaToolDefinition.computer()).isEmpty
        assertThat(betaToolDefinition.computerUsePreview()).isEmpty
        assertThat(betaToolDefinition.webSearchTool()).isEmpty
        assertThat(betaToolDefinition.mcp()).isEmpty
        assertThat(betaToolDefinition.codeInterpreter()).isEmpty
        assertThat(betaToolDefinition.clock()).isEmpty
        assertThat(betaToolDefinition.programmaticToolCalling()).isEmpty
        assertThat(betaToolDefinition.imageGeneration()).isEmpty
        assertThat(betaToolDefinition.shell()).isEmpty
        assertThat(betaToolDefinition.custom()).isEmpty
        assertThat(betaToolDefinition.namespace()).contains(namespace)
        assertThat(betaToolDefinition.toolSearch()).isEmpty
        assertThat(betaToolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(betaToolDefinition.applyPatch()).isEmpty
        assertThat(betaToolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofNamespaceRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolDefinition =
            BetaToolDefinition.ofNamespace(
                BetaNamespaceTool.builder()
                    .description("description")
                    .name("x")
                    .addTool(
                        BetaNamespaceTool.Tool.Function.builder()
                            .name("name")
                            .addAllowedCaller(BetaNamespaceTool.Tool.Function.AllowedCaller.DIRECT)
                            .async(true)
                            .deferLoading(true)
                            .description("description")
                            .outputSchema(
                                BetaNamespaceTool.Tool.Function.OutputSchema.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .parameters(JsonValue.from(mapOf<String, Any>()))
                            .strict(true)
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolDefinition),
                jacksonTypeRef<BetaToolDefinition>(),
            )

        assertThat(roundtrippedBetaToolDefinition).isEqualTo(betaToolDefinition)
    }

    @Test
    fun ofToolSearch() {
        val toolSearch =
            BetaToolSearchTool.builder()
                .description("description")
                .execution(BetaToolSearchTool.Execution.SERVER)
                .parameters(JsonValue.from(mapOf<String, Any>()))
                .build()

        val betaToolDefinition = BetaToolDefinition.ofToolSearch(toolSearch)

        assertThat(betaToolDefinition.function()).isEmpty
        assertThat(betaToolDefinition.fileSearch()).isEmpty
        assertThat(betaToolDefinition.computer()).isEmpty
        assertThat(betaToolDefinition.computerUsePreview()).isEmpty
        assertThat(betaToolDefinition.webSearchTool()).isEmpty
        assertThat(betaToolDefinition.mcp()).isEmpty
        assertThat(betaToolDefinition.codeInterpreter()).isEmpty
        assertThat(betaToolDefinition.clock()).isEmpty
        assertThat(betaToolDefinition.programmaticToolCalling()).isEmpty
        assertThat(betaToolDefinition.imageGeneration()).isEmpty
        assertThat(betaToolDefinition.shell()).isEmpty
        assertThat(betaToolDefinition.custom()).isEmpty
        assertThat(betaToolDefinition.namespace()).isEmpty
        assertThat(betaToolDefinition.toolSearch()).contains(toolSearch)
        assertThat(betaToolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(betaToolDefinition.applyPatch()).isEmpty
        assertThat(betaToolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofToolSearchRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolDefinition =
            BetaToolDefinition.ofToolSearch(
                BetaToolSearchTool.builder()
                    .description("description")
                    .execution(BetaToolSearchTool.Execution.SERVER)
                    .parameters(JsonValue.from(mapOf<String, Any>()))
                    .build()
            )

        val roundtrippedBetaToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolDefinition),
                jacksonTypeRef<BetaToolDefinition>(),
            )

        assertThat(roundtrippedBetaToolDefinition).isEqualTo(betaToolDefinition)
    }

    @Test
    fun ofWebSearchPreviewTool() {
        val webSearchPreviewTool =
            BetaWebSearchPreviewTool.builder()
                .type(BetaWebSearchPreviewTool.Type.WEB_SEARCH_PREVIEW)
                .addSearchContentType(BetaWebSearchPreviewTool.SearchContentType.TEXT)
                .searchContextSize(BetaWebSearchPreviewTool.SearchContextSize.LOW)
                .userLocation(
                    BetaWebSearchPreviewTool.UserLocation.builder()
                        .city("city")
                        .country("country")
                        .region("region")
                        .timezone("timezone")
                        .build()
                )
                .build()

        val betaToolDefinition = BetaToolDefinition.ofWebSearchPreviewTool(webSearchPreviewTool)

        assertThat(betaToolDefinition.function()).isEmpty
        assertThat(betaToolDefinition.fileSearch()).isEmpty
        assertThat(betaToolDefinition.computer()).isEmpty
        assertThat(betaToolDefinition.computerUsePreview()).isEmpty
        assertThat(betaToolDefinition.webSearchTool()).isEmpty
        assertThat(betaToolDefinition.mcp()).isEmpty
        assertThat(betaToolDefinition.codeInterpreter()).isEmpty
        assertThat(betaToolDefinition.clock()).isEmpty
        assertThat(betaToolDefinition.programmaticToolCalling()).isEmpty
        assertThat(betaToolDefinition.imageGeneration()).isEmpty
        assertThat(betaToolDefinition.shell()).isEmpty
        assertThat(betaToolDefinition.custom()).isEmpty
        assertThat(betaToolDefinition.namespace()).isEmpty
        assertThat(betaToolDefinition.toolSearch()).isEmpty
        assertThat(betaToolDefinition.webSearchPreviewTool()).contains(webSearchPreviewTool)
        assertThat(betaToolDefinition.applyPatch()).isEmpty
        assertThat(betaToolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofWebSearchPreviewToolRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolDefinition =
            BetaToolDefinition.ofWebSearchPreviewTool(
                BetaWebSearchPreviewTool.builder()
                    .type(BetaWebSearchPreviewTool.Type.WEB_SEARCH_PREVIEW)
                    .addSearchContentType(BetaWebSearchPreviewTool.SearchContentType.TEXT)
                    .searchContextSize(BetaWebSearchPreviewTool.SearchContextSize.LOW)
                    .userLocation(
                        BetaWebSearchPreviewTool.UserLocation.builder()
                            .city("city")
                            .country("country")
                            .region("region")
                            .timezone("timezone")
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolDefinition),
                jacksonTypeRef<BetaToolDefinition>(),
            )

        assertThat(roundtrippedBetaToolDefinition).isEqualTo(betaToolDefinition)
    }

    @Test
    fun ofApplyPatch() {
        val applyPatch =
            BetaApplyPatchTool.builder()
                .addAllowedCaller(BetaApplyPatchTool.AllowedCaller.DIRECT)
                .build()

        val betaToolDefinition = BetaToolDefinition.ofApplyPatch(applyPatch)

        assertThat(betaToolDefinition.function()).isEmpty
        assertThat(betaToolDefinition.fileSearch()).isEmpty
        assertThat(betaToolDefinition.computer()).isEmpty
        assertThat(betaToolDefinition.computerUsePreview()).isEmpty
        assertThat(betaToolDefinition.webSearchTool()).isEmpty
        assertThat(betaToolDefinition.mcp()).isEmpty
        assertThat(betaToolDefinition.codeInterpreter()).isEmpty
        assertThat(betaToolDefinition.clock()).isEmpty
        assertThat(betaToolDefinition.programmaticToolCalling()).isEmpty
        assertThat(betaToolDefinition.imageGeneration()).isEmpty
        assertThat(betaToolDefinition.shell()).isEmpty
        assertThat(betaToolDefinition.custom()).isEmpty
        assertThat(betaToolDefinition.namespace()).isEmpty
        assertThat(betaToolDefinition.toolSearch()).isEmpty
        assertThat(betaToolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(betaToolDefinition.applyPatch()).contains(applyPatch)
        assertThat(betaToolDefinition.videoRead()).isEmpty
    }

    @Test
    fun ofApplyPatchRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolDefinition =
            BetaToolDefinition.ofApplyPatch(
                BetaApplyPatchTool.builder()
                    .addAllowedCaller(BetaApplyPatchTool.AllowedCaller.DIRECT)
                    .build()
            )

        val roundtrippedBetaToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolDefinition),
                jacksonTypeRef<BetaToolDefinition>(),
            )

        assertThat(roundtrippedBetaToolDefinition).isEqualTo(betaToolDefinition)
    }

    @Test
    fun ofVideoRead() {
        val videoRead =
            BetaResponseVideoReadTool.builder()
                .execution(BetaResponseVideoReadTool.Execution.CLIENT)
                .build()

        val betaToolDefinition = BetaToolDefinition.ofVideoRead(videoRead)

        assertThat(betaToolDefinition.function()).isEmpty
        assertThat(betaToolDefinition.fileSearch()).isEmpty
        assertThat(betaToolDefinition.computer()).isEmpty
        assertThat(betaToolDefinition.computerUsePreview()).isEmpty
        assertThat(betaToolDefinition.webSearchTool()).isEmpty
        assertThat(betaToolDefinition.mcp()).isEmpty
        assertThat(betaToolDefinition.codeInterpreter()).isEmpty
        assertThat(betaToolDefinition.clock()).isEmpty
        assertThat(betaToolDefinition.programmaticToolCalling()).isEmpty
        assertThat(betaToolDefinition.imageGeneration()).isEmpty
        assertThat(betaToolDefinition.shell()).isEmpty
        assertThat(betaToolDefinition.custom()).isEmpty
        assertThat(betaToolDefinition.namespace()).isEmpty
        assertThat(betaToolDefinition.toolSearch()).isEmpty
        assertThat(betaToolDefinition.webSearchPreviewTool()).isEmpty
        assertThat(betaToolDefinition.applyPatch()).isEmpty
        assertThat(betaToolDefinition.videoRead()).contains(videoRead)
    }

    @Test
    fun ofVideoReadRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolDefinition =
            BetaToolDefinition.ofVideoRead(
                BetaResponseVideoReadTool.builder()
                    .execution(BetaResponseVideoReadTool.Execution.CLIENT)
                    .build()
            )

        val roundtrippedBetaToolDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolDefinition),
                jacksonTypeRef<BetaToolDefinition>(),
            )

        assertThat(roundtrippedBetaToolDefinition).isEqualTo(betaToolDefinition)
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
        val betaToolDefinition =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<BetaToolDefinition>())

        val e = assertThrows<OpenAIInvalidDataException> { betaToolDefinition.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
