package com.openai.helpers

import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.node.ObjectNode
import com.openai.core.jsonMapper
import com.openai.models.beta.responses.BetaClockTool
import com.openai.models.beta.responses.BetaEasyInputMessage
import com.openai.models.beta.responses.BetaResponseInputItem
import com.openai.models.beta.responses.BetaResponseInputMessageItem
import com.openai.models.beta.responses.BetaResponseReturnedVideoReference
import com.openai.models.beta.responses.BetaResponseToolSearchOutputItemParam
import com.openai.models.beta.responses.BetaResponseVideoReadTool
import com.openai.models.beta.responses.BetaResponsesClientEvent
import com.openai.models.beta.responses.BetaTool
import com.openai.models.beta.responses.ResponseCompactParams as BetaResponseCompactParams
import com.openai.models.beta.responses.ResponseCreateParams as BetaResponseCreateParams
import com.openai.models.beta.responses.inputtokens.InputTokenCountParams as BetaInputTokenCountParams
import com.openai.models.conversations.ConversationCreateParams
import com.openai.models.conversations.items.ItemCreateParams
import com.openai.models.responses.ClockTool
import com.openai.models.responses.EasyInputMessage
import com.openai.models.responses.ResponseClockCallOutputParam
import com.openai.models.responses.ResponseClockCallParam
import com.openai.models.responses.ResponseCompactParams
import com.openai.models.responses.ResponseCreateParams
import com.openai.models.responses.ResponseCurrentTimeReminderParam
import com.openai.models.responses.ResponseInputItem
import com.openai.models.responses.ResponseInputMessageItem
import com.openai.models.responses.ResponseMediaInputItem
import com.openai.models.responses.ResponseOutputItem
import com.openai.models.responses.ResponseReasoningDeadlineParam
import com.openai.models.responses.ResponseReplayInputItem
import com.openai.models.responses.ResponseReturnedInputAudio
import com.openai.models.responses.ResponseReturnedVideoReference
import com.openai.models.responses.ResponseToolSearchOutputItemParam
import com.openai.models.responses.ResponseVideoReadTool
import com.openai.models.responses.ResponseWebsocketInputItem
import com.openai.models.responses.ResponsesClientEvent
import com.openai.models.responses.Tool
import com.openai.models.responses.inputtokens.InputTokenCountParams
import org.assertj.core.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.params.provider.ValueSource

internal class ResponseInputItemsTest {
    private val mapper = jsonMapper()

    private fun output(json: String) = mapper.readValue(json, ResponseOutputItem::class.java)

    private fun input(json: String) = mapper.readValue(json, ResponseInputItem::class.java)

    private fun json(value: Any): JsonNode = mapper.valueToTree(value)

    private fun assertExcludedFromConversations(item: ResponseInputItem) {
        val create = ConversationCreateParams.builder()
        val append = ItemCreateParams.builder()
        assertThatIllegalArgumentException().isThrownBy { create.items(listOf(item)) }
        assertThatIllegalArgumentException().isThrownBy { append.items(listOf(item)) }
        assertThatIllegalArgumentException().isThrownBy { create.addItem(item) }
        assertThatIllegalArgumentException().isThrownBy { append.addItem(item) }
    }

    @Test
    fun conversationRequestsRejectConfigurationUpdatesInSharedSetters() {
        val update =
            input(
                """{"type":"configuration_update","reasoning":{"experimental":{"persistent":{"deadline":"24h"}}}}"""
            )
        assertThat(update.isConfigurationUpdate()).isTrue()
        val items = listOf(update)
        ResponseCreateParams.builder().inputOfResponse(items)
        val create = ConversationCreateParams.builder()
        val append = ItemCreateParams.builder()
        assertThatIllegalArgumentException().isThrownBy { create.items(items) }
        assertThatIllegalArgumentException().isThrownBy { append.items(items) }
        assertThatIllegalArgumentException().isThrownBy { create.addItem(update) }
        assertThatIllegalArgumentException().isThrownBy { append.addItem(update) }
        assertThatIllegalArgumentException().isThrownBy {
            create.addItem(update.asConfigurationUpdate())
        }
        assertThatIllegalArgumentException().isThrownBy {
            append.addItem(update.asConfigurationUpdate())
        }
    }

    @Test
    fun conversationRequestsExcludeTimingItemsWhileResponsesSupportsReplay() {
        val timing =
            setOf(
                ResponseClockCallParam::class.java,
                ResponseClockCallOutputParam::class.java,
                ResponseCurrentTimeReminderParam::class.java,
                ResponseReasoningDeadlineParam::class.java,
            )
        val items = emptyList<ResponseInputItem>()
        val builders =
            listOf(
                ConversationCreateParams.builder().items(items),
                ItemCreateParams.builder().items(items),
            )
        for (builder in builders) {
            val adders = builder.javaClass.methods.filter { it.name == "addItem" }
            assertThat(
                    adders.any { it.parameterTypes.singleOrNull() == ResponseInputItem::class.java }
                )
                .isTrue()
            assertThat(adders.none { it.parameterTypes.singleOrNull() in timing }).isTrue()
        }
        fun factories(type: Class<*>) =
            type.methods
                .filter { it.name.startsWith("of") }
                .mapNotNull { it.parameterTypes.singleOrNull() }
                .toSet()
        assertThat(factories(ResponseInputItem::class.java).intersect(timing)).isEmpty()
        for (type in
            listOf(
                ResponseMediaInputItem::class.java,
                ResponseWebsocketInputItem::class.java,
                ResponseReplayInputItem::class.java,
            )) {
            assertThat(factories(type)).containsAll(timing)
        }
    }

    @Test
    fun toolBuildersRespectTheirRequestScopes() {
        val additional = ResponseInputItem.AdditionalTools.builder()
        val betaAdditional = BetaResponseInputItem.AdditionalTools.builder()
        val search = ResponseToolSearchOutputItemParam.builder()
        val betaSearch = BetaResponseToolSearchOutputItemParam.builder()
        val count = InputTokenCountParams.builder()
        val betaCount = BetaInputTokenCountParams.builder()
        val clock = ClockTool.builder().build()
        val betaClock = BetaClockTool.builder().build()
        val video =
            ResponseVideoReadTool.builder()
                .execution(ResponseVideoReadTool.Execution.CLIENT)
                .build()
        val betaVideo =
            BetaResponseVideoReadTool.builder()
                .execution(BetaResponseVideoReadTool.Execution.CLIENT)
                .build()
        ResponseCreateParams.builder().addTool(clock).addTool(video)
        BetaResponseCreateParams.builder().addTool(betaClock).addTool(betaVideo)
        ResponseCompactParams.builder().addTool(clock).addTool(video)
        BetaResponseCompactParams.builder().addTool(betaClock).addTool(betaVideo)
        count.addTool(clock)
        betaCount.addTool(betaClock)
        val replay = listOf(additional, betaAdditional, search, betaSearch)
        for (builder in replay + listOf(count, betaCount)) {
            val methods = builder.javaClass.methods
            val types =
                methods
                    .filter { it.name == "addTool" }
                    .mapNotNull { it.parameterTypes.singleOrNull() }
            assertThat(methods.none { it.name == "addVideoReadTool" }).isTrue()
            assertThat(types).doesNotContain(video.javaClass, betaVideo.javaClass)
            if (builder in replay)
                assertThat(types).doesNotContain(clock.javaClass, betaClock.javaClass)
        }
        // The SDK has already shipped List<Tool> on these methods. Exercise both
        // the shared setter and the single-item adder with an unsupported tool.
        for (tool in listOf(Tool.ofClock(clock), Tool.ofVideoRead(video))) {
            assertThatIllegalArgumentException().isThrownBy { additional.addTool(tool) }
            assertThatIllegalArgumentException().isThrownBy { search.tools(listOf(tool)) }
        }
        for (tool in listOf(BetaTool.ofClock(betaClock), BetaTool.ofVideoRead(betaVideo))) {
            assertThatIllegalArgumentException().isThrownBy { betaAdditional.tools(listOf(tool)) }
            assertThatIllegalArgumentException().isThrownBy { betaSearch.addTool(tool) }
        }
        assertThatIllegalArgumentException().isThrownBy {
            count.tools(listOf(Tool.ofVideoRead(video)))
        }
        assertThatIllegalArgumentException().isThrownBy {
            betaCount.addTool(BetaTool.ofVideoRead(betaVideo))
        }
    }

    @ParameterizedTest
    @ValueSource(strings = ["""[{"id":"msg_1"}]""", """[{"id":"msg_1","type":null}]"""])
    fun preservesOrdinaryReferencesWhenTheTypeIsAbsent(raw: String) {
        val expected = mapper.readTree(raw)
        val stable = mapper.readValue(raw, ResponseCreateParams.Input::class.java)
        val beta = mapper.readValue(raw, BetaResponseCreateParams.Input::class.java)
        val socket = mapper.readValue(raw, ResponsesClientEvent.ResponseCreate.Input::class.java)
        val betaSocket =
            mapper.readValue(raw, BetaResponsesClientEvent.ResponseCreate.Input::class.java)
        assertThat(stable.validate().asResponse().single().asItemReference().idOrThrow())
            .isEqualTo("msg_1")
        assertThat(beta.validate().asBetaResponse().single().asItemReference().idOrThrow())
            .isEqualTo("msg_1")
        assertThat(socket.validate().asResponse().single().asItemReference().idOrThrow())
            .isEqualTo("msg_1")
        assertThat(betaSocket.validate().asBetaResponse().single().asItemReference().idOrThrow())
            .isEqualTo("msg_1")
        assertThat(json(stable.asResponse())).isEqualTo(expected)
        assertThat(json(beta.asBetaResponse())).isEqualTo(expected)
        assertThat(json(socket.asResponse())).isEqualTo(expected)
        assertThat(json(betaSocket.asBetaResponse())).isEqualTo(expected)
    }

    @ParameterizedTest
    @ValueSource(
        strings =
            [
                """[{"role":"user","content":"hello"}]""",
                """[{"role":"user","status":"completed","content":"hello"}]""",
                """[{"role":"user","agent":{"agent_name":"worker"},"status":"completed","content":"hello"}]""",
                """[{"type":"message","role":"user","status":"completed","content":"hello"}]""",
                """[{"type":"message","role":"user","status":"in_progress","content":"string"}]""",
                """[{"role":"user","content":[{"type":"input_text","text":"hello"}]}]""",
                """[{"type":null,"role":"user","content":[{"type":"input_text","text":"hello"}]}]""",
                """[{"type":null,"role":"user","status":"completed","content":"hello"}]""",
                """[{"role":"developer","content":"hi"},{"role":"user","content":"hello"}]""",
                """[{"role":"user","status":"completed","content":[{"type":"input_text","text":"hello"}]}]""",
                """[{"type":"message","role":"user","content":"hello"}]""",
                """[{"type":"message","role":"user","content":[{"type":"input_text","text":"hello"}]}]""",
            ]
    )
    fun preservesOrdinaryTextInTheEnclosingInput(raw: String) {
        val expected = mapper.readTree(raw)
        val stable = mapper.readValue(raw, ResponseCreateParams.Input::class.java)
        val beta = mapper.readValue(raw, BetaResponseCreateParams.Input::class.java)
        val socket = mapper.readValue(raw, ResponsesClientEvent.ResponseCreate.Input::class.java)
        val betaSocket =
            mapper.readValue(raw, BetaResponsesClientEvent.ResponseCreate.Input::class.java)
        assertThat(json(stable.validate().asResponse())).isEqualTo(expected)
        assertThat(json(beta.validate().asBetaResponse())).isEqualTo(expected)
        assertThat(json(socket.validate().asResponse())).isEqualTo(expected)
        assertThat(json(betaSocket.validate().asBetaResponse())).isEqualTo(expected)
    }

    @ParameterizedTest
    @ValueSource(
        strings =
            [
                "",
                "\"type\":null,",
                "\"status\":\"completed\",",
                "\"agent\":{\"agent_name\":\"worker\"},\"status\":\"completed\",",
                "\"type\":\"message\",\"agent\":{\"agent_name\":\"worker\"},\"status\":\"completed\",",
                "\"type\":\"message\",\"status\":\"completed\",",
            ]
    )
    fun messageMetadataDoesNotHideTypedMedia(fields: String) {
        val raw =
            """[{${fields}"id":"msg_1","role":"user","content":[{"type":"input_audio","file_id":"file-a"}]}]"""
        val expected = mapper.readTree(raw).single()
        val stable = mapper.readValue(raw, ResponseCreateParams.Input::class.java)
        val beta = mapper.readValue(raw, BetaResponseCreateParams.Input::class.java)
        val socket = mapper.readValue(raw, ResponsesClientEvent.ResponseCreate.Input::class.java)
        val betaSocket =
            mapper.readValue(raw, BetaResponsesClientEvent.ResponseCreate.Input::class.java)
        assertThat(json(stable.validate().asMediaInputItemList().single().asUserMessage()))
            .isEqualTo(expected)
        assertThat(json(beta.validate().asMediaInputItemList().single().asUserMessage()))
            .isEqualTo(expected)
        assertThat(json(socket.validate().asWebSocketInputItemList().single().asUserMessage()))
            .isEqualTo(expected)
        assertThat(json(betaSocket.validate().asWebSocketInputItemList().single().asUserMessage()))
            .isEqualTo(expected)
        assertThat(
                stable
                    .asMediaInputItemList()
                    .single()
                    .asUserMessage()
                    .contentOrThrow()
                    .single()
                    .asInputAudioFile()
                    .fileIdOrThrow()
            )
            .isEqualTo("file-a")
        assertThat(
                beta
                    .asMediaInputItemList()
                    .single()
                    .asUserMessage()
                    .contentOrThrow()
                    .single()
                    .asInputAudioFile()
                    .fileIdOrThrow()
            )
            .isEqualTo("file-a")
        val event = """{"type":"response.create","input":$raw}"""
        assertThat(
                mapper
                    .readValue(event, ResponsesClientEvent::class.java)
                    .asResponseCreate()
                    .inputOrThrow()
                    .asWebSocketInputItemList()
                    .single()
                    .asUserMessage()
                    .contentOrThrow()
                    .asParts()
                    .single()
                    .asInputAudioFile()
                    .fileIdOrThrow()
            )
            .isEqualTo("file-a")
        assertThat(
                mapper
                    .readValue(event, BetaResponsesClientEvent::class.java)
                    .asResponseCreate()
                    .inputOrThrow()
                    .asWebSocketInputItemList()
                    .single()
                    .asUserMessage()
                    .contentOrThrow()
                    .asParts()
                    .single()
                    .asInputAudioFile()
                    .fileIdOrThrow()
            )
            .isEqualTo("file-a")
    }

    @Test
    fun mixedUntaggedMessagesStillUseTheTypedExtensionWhenNeeded() {
        val text = """{"role":"user","content":"hello"}"""
        val reference = """{"id":"msg_1","type":null}"""
        val audio = """{"role":"user","content":[{"type":"input_audio","file_id":"file-a"}]}"""
        val buffer =
            """{"role":"user","content":[{"type":"content_part_buffer_reference","buffer_id":"b"}]}"""
        val http = """[$text,$reference,$audio]"""
        val stable =
            mapper.readValue(http, ResponseCreateParams.Input::class.java).asMediaInputItemList()
        val beta =
            mapper
                .readValue(http, BetaResponseCreateParams.Input::class.java)
                .asMediaInputItemList()
        assertThat(json(stable.first().asInput())).isEqualTo(mapper.readTree(text))
        assertThat(json(beta.first().asResponseInput())).isEqualTo(mapper.readTree(text))
        assertThat(stable[1].validate().asInput().asItemReference().idOrThrow()).isEqualTo("msg_1")
        assertThat(beta[1].validate().asResponseInput().asItemReference().idOrThrow())
            .isEqualTo("msg_1")
        assertThat(json(stable)).isEqualTo(mapper.readTree(http))
        assertThat(json(beta)).isEqualTo(mapper.readTree(http))
        assertThat(json(stable.last().asUserMessage())).isEqualTo(mapper.readTree(audio))
        assertThat(json(beta.last().asUserMessage())).isEqualTo(mapper.readTree(audio))

        val ws = """[$text,$reference,$buffer]"""
        val socket =
            mapper
                .readValue(ws, ResponsesClientEvent.ResponseCreate.Input::class.java)
                .asWebSocketInputItemList()
        val betaSocket =
            mapper
                .readValue(ws, BetaResponsesClientEvent.ResponseCreate.Input::class.java)
                .asWebSocketInputItemList()
        assertThat(json(socket.first().asInput())).isEqualTo(mapper.readTree(text))
        assertThat(json(betaSocket.first().asResponseInput())).isEqualTo(mapper.readTree(text))
        assertThat(socket[1].validate().asInput().asItemReference().idOrThrow()).isEqualTo("msg_1")
        assertThat(betaSocket[1].validate().asResponseInput().asItemReference().idOrThrow())
            .isEqualTo("msg_1")
        assertThat(json(socket)).isEqualTo(mapper.readTree(ws))
        assertThat(json(betaSocket)).isEqualTo(mapper.readTree(ws))
        assertThat(
                socket
                    .last()
                    .asUserMessage()
                    .contentOrThrow()
                    .asParts()
                    .single()
                    .isContentPartBufferReference()
            )
            .isTrue()
        assertThat(
                betaSocket
                    .last()
                    .asUserMessage()
                    .contentOrThrow()
                    .asParts()
                    .single()
                    .isContentPartBufferReference()
            )
            .isTrue()
    }

    @ParameterizedTest
    @ValueSource(
        strings =
            [
                """{"type":"input_audio","file_id":"file-a"}""",
                """{"type":"input_audio","audio_url":"data:audio/wav;base64,AQIDBA=="}""",
                """{"type":"input_video_reference","execution":"client","video_id":"clip"}""",
                """{"type":"input_video_reference","execution":"server","file_id":"file-video"}""",
            ]
    )
    fun roundTripsTypedMediaThroughTheEnclosingInput(part: String) {
        val raw = """[{"type":"message","role":"user","content":[$part]}]"""
        val expected = mapper.readTree(raw)
        val stable = mapper.readValue(raw, ResponseCreateParams.Input::class.java)
        val beta = mapper.readValue(raw, BetaResponseCreateParams.Input::class.java)
        val socket = mapper.readValue(raw, ResponsesClientEvent.ResponseCreate.Input::class.java)
        val betaSocket =
            mapper.readValue(raw, BetaResponsesClientEvent.ResponseCreate.Input::class.java)
        assertThat(json(stable.asMediaInputItemList().single().asUserMessage()))
            .isEqualTo(expected[0])
        assertThat(json(beta.asMediaInputItemList().single().asUserMessage()))
            .isEqualTo(expected[0])
        assertThat(json(socket.asWebSocketInputItemList().single().asUserMessage()))
            .isEqualTo(expected[0])
        assertThat(json(betaSocket.asWebSocketInputItemList().single().asUserMessage()))
            .isEqualTo(expected[0])
        val input = ResponseCreateParams.Input.ofMediaInputItemList(stable.asMediaInputItemList())
        val roundTrip =
            mapper.readValue(
                mapper.writeValueAsBytes(input),
                ResponseCreateParams.Input::class.java,
            )
        assertThat(json(roundTrip.asMediaInputItemList())).isEqualTo(expected)
    }

    private fun assertVideoReferences(message: Any) {
        val expected =
            mapper.readTree(
                """[
                    {"type":"input_video_reference","execution":"server","file_id":"file_1"},
                    {"type":"input_video_reference","execution":"client","video_id":"clip"}
                ]"""
            )
        assertThat(json(message).path("content")).isEqualTo(expected)
    }

    @Test
    fun serializesVideoReferenceSourcesInBothMessageBuilders() {
        val server =
            ResponseReturnedVideoReference.builder()
                .execution(ResponseReturnedVideoReference.Execution.SERVER)
                .fileId("file_1")
                .build()
        val client =
            ResponseReturnedVideoReference.builder()
                .execution(ResponseReturnedVideoReference.Execution.CLIENT)
                .videoId("clip")
                .build()
        val message =
            ResponseInputItem.Message.builder()
                .role(ResponseInputItem.Message.Role.USER)
                .addContent(server)
                .addContent(client)
                .build()
        val item =
            ResponseInputMessageItem.builder()
                .id("msg_1")
                .role(ResponseInputMessageItem.Role.USER)
                .addContent(server)
                .addContent(client)
                .build()
        assertVideoReferences(message.validate())
        assertVideoReferences(item.validate())
    }

    @Test
    fun serializesBetaVideoReferenceSourcesInBothMessageBuilders() {
        val server =
            BetaResponseReturnedVideoReference.builder()
                .execution(BetaResponseReturnedVideoReference.Execution.SERVER)
                .fileId("file_1")
                .build()
        val client =
            BetaResponseReturnedVideoReference.builder()
                .execution(BetaResponseReturnedVideoReference.Execution.CLIENT)
                .videoId("clip")
                .build()
        val message =
            BetaResponseInputItem.Message.builder()
                .role(BetaResponseInputItem.Message.Role.USER)
                .addContent(server)
                .addContent(client)
                .build()
        val item =
            BetaResponseInputMessageItem.builder()
                .id("msg_1")
                .role(BetaResponseInputMessageItem.Role.USER)
                .addContent(server)
                .addContent(client)
                .build()
        assertVideoReferences(message.validate())
        assertVideoReferences(item.validate())
    }

    @Test
    fun conversationsRejectFreshAudioButAcceptStoredItemReferences() {
        val message =
            ResponseInputItem.Message.builder()
                .role(ResponseInputItem.Message.Role.USER)
                .addContent(ResponseReturnedInputAudio.builder().fileId("file-a").build())
                .build()
        val easy =
            EasyInputMessage.builder()
                .role(EasyInputMessage.Role.USER)
                .contentOfResponseInputMessageContentList(message.contentOrThrow())
                .build()
        for (item in
            listOf(
                ResponseInputItem.ofMessage(message),
                ResponseInputItem.ofEasyInputMessage(easy),
                input(json(message).toString()),
                input("""{"role":"user","content":[{"type":"input_audio","file_id":"file-a"}]}"""),
                input(
                    """{"type":"message","role":"user","content":[{"type":"input_audio","audio_url":"data:audio/wav;base64,AQIDBA=="}]}"""
                ),
            )) {
            assertExcludedFromConversations(item)
            ResponseCreateParams.builder().inputOfResponse(listOf(item))
        }
        val stored = input("""{"type":"item_reference","id":"msg_1"}""")
        assertThat(stored.asItemReference().idOrThrow()).isEqualTo("msg_1")
        ConversationCreateParams.builder().items(listOf(stored)).addItem(stored)
        ItemCreateParams.builder().items(listOf(stored)).addItem(stored)
    }

    @Test
    fun rejectsVideoReferencesOnlyWhereVideoHistoryIsUnsupported() {
        val server =
            ResponseReturnedVideoReference.builder()
                .execution(ResponseReturnedVideoReference.Execution.SERVER)
                .fileId("file_1")
                .build()
        val message =
            ResponseInputItem.Message.builder()
                .role(ResponseInputItem.Message.Role.USER)
                .addContent(server)
                .build()
        val easy =
            EasyInputMessage.builder()
                .role(EasyInputMessage.Role.USER)
                .contentOfResponseInputMessageContentList(message.contentOrThrow())
                .build()
        for (item in
            listOf(
                ResponseInputItem.ofMessage(message),
                ResponseInputItem.ofEasyInputMessage(easy),
                input(json(message).toString()),
                input(json(easy).toString()),
            )) {
            val items = listOf(item)
            ResponseCreateParams.builder().inputOfResponse(items)
            ResponseCompactParams.builder().inputOfResponseInputItems(items)
            assertExcludedFromConversations(item)
            assertThatIllegalArgumentException().isThrownBy {
                InputTokenCountParams.builder().inputOfResponseInputItems(items)
            }
            assertThatIllegalArgumentException().isThrownBy {
                InputTokenCountParams.builder()
                    .inputOfReplayItemList(listOf(ResponseReplayInputItem.ofInput(item)))
            }
        }
        val text =
            listOf(input("""{"role":"user","content":[{"type":"input_text","text":"hi"}]}"""))
        ConversationCreateParams.builder().items(text)
        ItemCreateParams.builder().items(text)
        InputTokenCountParams.builder().inputOfResponseInputItems(text)
    }

    @Test
    fun rejectsBetaVideoReferencesOnlyWhenCountingTokens() {
        val client =
            BetaResponseReturnedVideoReference.builder()
                .execution(BetaResponseReturnedVideoReference.Execution.CLIENT)
                .videoId("clip")
                .build()
        val message =
            BetaResponseInputItem.Message.builder()
                .role(BetaResponseInputItem.Message.Role.USER)
                .addContent(client)
                .build()
        val easy =
            BetaEasyInputMessage.builder()
                .role(BetaEasyInputMessage.Role.USER)
                .contentOfBetaResponseInputMessageContentList(message.contentOrThrow())
                .build()
        for (item in
            listOf(
                BetaResponseInputItem.ofMessage(message),
                BetaResponseInputItem.ofBetaEasyInputMessage(easy),
                mapper.treeToValue(json(message), BetaResponseInputItem::class.java),
                mapper.treeToValue(json(easy), BetaResponseInputItem::class.java),
            )) {
            val items = listOf(item)
            BetaResponseCreateParams.builder().inputOfBetaResponse(items)
            BetaResponseCompactParams.builder().inputOfBetaResponseInputItems(items)
            assertThatIllegalArgumentException().isThrownBy {
                BetaInputTokenCountParams.builder().inputOfBetaResponseInputItems(items)
            }
        }
    }

    @Test
    fun replaysInterleavedHostedVideoPairsInOrder() {
        val source =
            listOf(
                output(
                    """{"type":"video_metadata_call","id":"vmc_1","call_id":"meta","execution":"server","file_id":"file-a"}"""
                ),
                output(
                    """{"type":"video_read_call","id":"vrc_1","call_id":"read","execution":"server","file_id":"file-a","status":"completed","start_seconds":0,"end_seconds":1,"modalities":["audio"]}"""
                ),
                output(
                    """{"type":"video_metadata_call_output","id":"vmco_1","call_id":"meta","execution":"server","output":{"width":4,"height":4,"duration_seconds":1,"has_audio":true}}"""
                ),
                output(
                    """{"type":"video_read_call_output","id":"vrco_1","call_id":"read","execution":"server","status":"completed","output":{"audio":{"start_seconds":0,"audio_url":"data:audio/pcm;base64,AAAAAA=="}}}"""
                ),
            )
        val before = json(source)
        val history = ResponseInputItems.toInputItems(source)
        val request =
            ResponseCreateParams.builder().model("test-model").inputOfResponse(history).build()
        assertThat(json(request._body()).path("input")).isEqualTo(before)
        assertThat(json(ResponseInputItems.normalizeInputItems(history))).isEqualTo(before)
        for (item in history) {
            assertExcludedFromConversations(item)
            val items = listOf(item)
            val wrapped = listOf(ResponseReplayInputItem.ofInput(item))
            val beta = listOf(mapper.treeToValue(json(item), BetaResponseInputItem::class.java))
            ResponseCompactParams.builder().inputOfResponseInputItems(items)
            assertThatIllegalArgumentException().isThrownBy {
                InputTokenCountParams.builder().inputOfResponseInputItems(items)
            }
            assertThatIllegalArgumentException().isThrownBy {
                InputTokenCountParams.builder().inputOfReplayItemList(wrapped)
            }
            BetaResponseCompactParams.builder().inputOfBetaResponseInputItems(beta)
            assertThatIllegalArgumentException().isThrownBy {
                BetaInputTokenCountParams.builder().inputOfBetaResponseInputItems(beta)
            }
        }
        val typed = ResponseInputItems.toMediaInputItems(source)
        assertThat(typed[0].isVideoMetadataCallInput()).isTrue()
        assertThat(typed[1].isVideoReadCallInput()).isTrue()
        assertThat(typed[2].isVideoMetadataCallOutputInput()).isTrue()
        assertThat(typed[3].isVideoReadCallOutputInput()).isTrue()
        val mediaRequest =
            ResponseCreateParams.builder()
                .model("test-model")
                .inputOfMediaInputItemList(typed)
                .build()
        assertThat(json(mediaRequest._body().validate()).path("input")).isEqualTo(before)
        assertThat(json(source)).isEqualTo(before)
    }

    @Test
    fun checksVideoDiagnosticCodePointsBeforeMatchingHostedResults() {
        val calls =
            listOf(
                output(
                    """{"type":"video_metadata_call","id":"vmc_1","call_id":"meta","execution":"server","file_id":"file-a"}"""
                ),
                output(
                    """{"type":"video_read_call","id":"vrc_1","call_id":"read","execution":"server","file_id":"file-a","status":"completed","start_seconds":0,"end_seconds":1,"modalities":["audio"]}"""
                ),
            )

        fun results(message: String) =
            listOf(
                output(
                    """{"type":"video_metadata_call_output","id":"vmco_1","call_id":"meta","execution":"server","output":"$message"}"""
                ),
                output(
                    """{"type":"video_read_call_output","id":"vrco_1","call_id":"read","execution":"server","status":"completed","output":"$message"}"""
                ),
            )

        for (diagnostic in listOf("x", "🎞".repeat(2000))) {
            val valid = results(diagnostic)
            val history =
                calls + results("") + results("x".repeat(2001)) + results("🎞".repeat(2001)) + valid
            assertThat(json(ResponseInputItems.toInputItems(history)))
                .isEqualTo(json(calls + valid))
            assertThat(json(ResponseInputItems.toMediaInputItems(history)))
                .isEqualTo(json(calls + valid))
        }
    }

    @Test
    fun infersExecutionFromTheOnlyVideoReadSourceBeforeMatching() {
        val raw =
            """{"type":"video_read_call","id":"vrc_1","call_id":"read","video_id":"clip","status":"completed","start_seconds":0,"end_seconds":1,"modalities":["audio"]}"""
        val call = output(raw)
        val result =
            output(
                """{"type":"video_read_call_output","id":"vrco_1","call_id":"read","execution":"client","status":"completed","output":"No audio."}"""
            )
        val pair = listOf(call, result)
        val replay = ResponseInputItems.toMediaInputItems(pair)
        val request =
            ResponseCreateParams.builder()
                .model("test-model")
                .inputOfMediaInputItemList(replay)
                .build()
        val expected = json(pair)
        (expected[0] as ObjectNode).put("execution", "client")
        assertThat(json(request._body().validate()).path("input")).isEqualTo(expected)
        assertThat(json(ResponseInputItems.toInputItems(pair))).isEqualTo(expected)
        assertThat(json(call).has("execution")).isFalse()
        fun variant(change: ObjectNode.() -> Unit): ResponseOutputItem {
            val source = mapper.readTree(raw) as ObjectNode
            source.change()
            return mapper.treeToValue(source, ResponseOutputItem::class.java)
        }

        val hosted = variant {
            remove("video_id")
            put("file_id", "file-a")
        }
        val serverResult =
            output(
                """{"type":"video_read_call_output","id":"vrco_1","call_id":"read","execution":"server","status":"completed","output":"No audio."}"""
            )
        val hostedPair = listOf(hosted, serverResult)
        val expectedHosted = json(hostedPair)
        (expectedHosted[0] as ObjectNode).put("execution", "server")
        assertThat(ResponseInputItems.toMediaInputItems(listOf(hosted))).isEmpty()
        assertThat(json(ResponseInputItems.toMediaInputItems(hostedPair))).isEqualTo(expectedHosted)
        assertThat(json(ResponseInputItems.toInputItems(hostedPair))).isEqualTo(expectedHosted)
        assertThat(json(hosted).has("execution")).isFalse()

        for (invalid in
            listOf(
                variant { remove("video_id") },
                variant { put("file_id", "file-a") },
                variant { put("execution", "server") },
                variant { put("execution", "unknown") },
                variant { put("video_id", "") },
            )) {
            assertThat(ResponseInputItems.toInputItem(invalid)).isEmpty()
            assertThat(ResponseInputItems.toMediaInputItems(listOf(invalid))).isEmpty()
        }
    }

    @Test
    fun checksHostedReadBoundsBeforeMatchingHistory() {
        val call =
            output(
                """{"type":"video_read_call","id":"vrc_1","call_id":"a","execution":"server","file_id":"file-a","status":"completed","start_seconds":0.25,"end_seconds":1,"modalities":["frames"],"frames":{"fps":4}}"""
            )
        fun frames(first: Double, last: Double) =
            output(
                """{"type":"video_read_call_output","id":"vrco_1","call_id":"a","execution":"server","status":"completed","output":{"frames":[{"timestamp_seconds":$first,"image_url":"data:image/jpeg;base64,AAAA"},{"timestamp_seconds":$last,"image_url":"data:image/jpeg;base64,AAAA"}]}}"""
            )
        val good = frames(0.25, 0.75)
        val expected = json(listOf(call, good))
        for (bad in listOf(frames(0.0, 0.5), frames(0.5, 1.0))) {
            val history = listOf(call, bad, good)
            assertThat(json(ResponseInputItems.toInputItems(history))).isEqualTo(expected)
            assertThat(json(ResponseInputItems.toMediaInputItems(history))).isEqualTo(expected)
        }
        for ((field, number) in
            listOf(
                "start_seconds" to -1.0,
                "end_seconds" to 0.25,
                "compression" to -0.1,
                "compression" to 1.1,
            )) {
            val invalid = (json(call) as ObjectNode).put(field, number)
            val bad = output(invalid.toString())
            val history = listOf(bad, call, good)
            assertThat(ResponseInputItems.toInputItem(bad)).isEmpty()
            assertThat(json(ResponseInputItems.toInputItems(history))).isEqualTo(expected)
            assertThat(json(ResponseInputItems.toMediaInputItems(history))).isEqualTo(expected)
        }
    }

    @Test
    fun validatesFrameOptionsBeforeReservingARead() {
        fun read(options: String) =
            output(
                """{"type":"video_read_call","id":"vrc_1","call_id":"r","execution":"server","file_id":"file-a","status":"completed","start_seconds":0,"end_seconds":1,"modalities":["frames"],"frames":$options}"""
            )
        val call = read("""{"fps":1,"crop":{"width":1,"height":4294967295,"x":0,"y":4294967295}}""")
        val result =
            output(
                """{"type":"video_read_call_output","id":"vrco_1","call_id":"r","execution":"server","status":"completed","output":"No frames"}"""
            )
        val expected = json(listOf(call, result))
        for (options in
            listOf(
                """{"fps":1,"size":{"width":0,"height":1}}""",
                """{"fps":1,"crop":{"width":1,"height":4294967296,"x":0,"y":0}}""",
                """{"fps":1,"crop":{"width":1,"height":1,"x":-1,"y":0}}""",
                """{"fps":1,"crop":{"width":1,"height":1,"x":0,"y":4294967296}}""",
                """{"fps":0}""",
            )) {
            val history = listOf(read(options), call, result)
            assertThat(json(ResponseInputItems.toInputItems(history))).isEqualTo(expected)
            assertThat(json(ResponseInputItems.toMediaInputItems(history))).isEqualTo(expected)
        }
    }

    @Test
    fun checksFrameBytesBeforeBase64Encoding() {
        val result =
            mapper.readTree(
                """{"type":"video_read_call_output","id":"vrco_1","call_id":"r","execution":"server","status":"completed","output":{"frames":[{"timestamp_seconds":0}]}}"""
            )
        // With one byte of padding the payload is exactly 50 MiB.
        val prefix = "data:image/jpeg;base64," + "A".repeat(4 * ((50 * 1024 * 1024 + 2) / 3) - 1)
        fun replayable(suffix: String): Boolean {
            (result.at("/output/frames/0") as ObjectNode).put("image_url", prefix + suffix)
            val item = mapper.treeToValue(result, ResponseOutputItem::class.java)
            return ResponseInputItems.toInputItem(item).isPresent
        }
        assertThat(replayable("=")).isTrue()
        assertThat(replayable("A")).isFalse()
    }

    @Test
    fun checksMetadataDurationAndFrameRateBeforePairing() {
        fun metadata(execution: String, duration: Double, fps: Double) =
            output(
                """{"type":"video_metadata_call_output","id":"vmco_1","call_id":"m","execution":"$execution","output":{"width":4,"height":4,"duration_seconds":$duration,"source_fps":$fps,"has_audio":false}}"""
            )
        val call =
            output(
                """{"type":"video_metadata_call","id":"vmc_1","call_id":"m","execution":"server","file_id":"file-a"}"""
            )
        val good = metadata("server", 1.0, 0.25)
        val incomplete = json(good)
        (incomplete.path("output") as ObjectNode).remove("has_audio")
        val historyWithMissingAudioFlag = listOf(call, output(incomplete.toString()), good)
        assertThat(json(ResponseInputItems.toInputItems(historyWithMissingAudioFlag)))
            .isEqualTo(json(listOf(call, good)))
        (incomplete.path("output") as ObjectNode).put("has_audio", "false")
        assertThat(ResponseInputItems.toInputItem(output(incomplete.toString()))).isEmpty()
        for ((duration, fps) in listOf(0.0 to 1.0, -1.0 to 1.0, 1.0 to 0.0, 1.0 to -1.0)) {
            val history = listOf(call, metadata("server", duration, fps), good)
            assertThat(json(ResponseInputItems.toMediaInputItems(history)))
                .isEqualTo(json(listOf(call, good)))
            assertThat(ResponseInputItems.toInputItem(metadata("client", duration, fps))).isEmpty()
        }
        assertThat(ResponseInputItems.toInputItem(metadata("client", 1.0, 0.25))).isPresent()
    }

    @Test
    fun videoReplayPreservesInlineMediaParameters() {
        val frame = "data:image/png;name=frame.png;base64, AA=="
        for ((execution, source, audio) in
            listOf(
                Triple("client", "video_id", "data:audio/wav;BASE64,UklGRgAAAABXQVZF"),
                Triple("server", "file_id", "data:audio/pcm;BaSe64;rate=24000,AQID BA=="),
            )) {
            val pair =
                listOf(
                    output(
                        """{"type":"video_read_call","id":"vrc_1","call_id":"read","execution":"$execution","$source":"clip","status":"completed","start_seconds":0,"end_seconds":1,"modalities":["audio","frames"],"frames":{"fps":1}}"""
                    ),
                    output(
                        """{"type":"video_read_call_output","id":"vrco_1","call_id":"read","execution":"$execution","status":"completed","output":{"frames":[{"timestamp_seconds":0,"image_url":"$frame"}],"audio":{"start_seconds":0,"audio_url":"$audio"}}}"""
                    ),
                )
            val before = json(pair)
            val history = ResponseInputItems.toInputItems(pair)
            assertThat(json(ResponseInputItems.normalizeInputItems(history))).isEqualTo(before)
            assertThat(json(ResponseInputItems.toMediaInputItems(pair))).isEqualTo(before)
        }
    }

    @Test
    fun validatesClientAudioBeforeReplayingVideoResults() {
        fun result(url: String) =
            output(
                """{"type":"video_read_call_output","id":"vrco_1","call_id":"read","execution":"client","status":"completed","output":{"audio":{"start_seconds":0,"audio_url":"$url"}}}"""
            )
        for (mime in listOf("wav", "wave", "x-wav", "mp4", "m4a", "x-m4a")) {
            val item = result("data:audio/$mime;base64,AAAA")
            assertThat(ResponseInputItems.toInputItem(item)).isPresent()
        }
        for (url in
            listOf(
                "https://example.invalid/clip.wav",
                "data:audio/pcm;base64,AAA=",
                "data:audio/mpeg;base64,AAAA",
                "data:audio/wav;base64,",
                "data:audio/wav;base64,AAA",
                "data:audio/mp4;base64,AA?=",
                "data:audio/wav;name=clip.wav,AAAA",
                "data:audio/wav;base64;BASE64,AAAA",
                "data:audio/wav;name=clip.wav;BASE64,AA?=",
            )) {
            assertThat(ResponseInputItems.toInputItem(result(url))).isEmpty()
        }
    }

    @Test
    fun invalidVideoDimensionsCannotReplaceUsableMetadata() {
        val call =
            output(
                """{"type":"video_metadata_call","id":"vmc_1","call_id":"m","execution":"server","file_id":"file-a"}"""
            )
        fun metadata(width: Long, height: Long, execution: String) =
            output(
                """{"type":"video_metadata_call_output","id":"vmco_1","call_id":"m","execution":"$execution","output":{"width":$width,"height":$height,"duration_seconds":1,"source_fps":1,"has_audio":true}}"""
            )
        val good = metadata(1, 4294967295, "server")
        val expected = json(listOf(call, good))
        for ((width, height) in listOf(0L to 1L, 1L to 4294967296L)) {
            val history = listOf(call, metadata(width, height, "server"), good)
            assertThat(json(ResponseInputItems.toInputItems(history))).isEqualTo(expected)
            assertThat(json(ResponseInputItems.toMediaInputItems(history))).isEqualTo(expected)
            assertThat(ResponseInputItems.toInputItem(metadata(width, height, "client"))).isEmpty()
        }
    }

    @Test
    fun incompleteVideoCallsCannotReserveTheCallId() {
        for (kind in listOf("video_metadata_call", "video_read_call")) {
            val readFields =
                if (kind == "video_read_call") {
                    ""","status":"completed","start_seconds":0,"end_seconds":1,"modalities":["audio"]"""
                } else ""
            val call =
                output(
                    """{"type":"$kind","call_id":"a","id":"first","execution":"server","file_id":"clip"$readFields}"""
                )
            val incomplete = json(call) as ObjectNode
            incomplete.remove("id")
            val invalid = mapper.treeToValue(incomplete, ResponseOutputItem::class.java)
            val result =
                output(
                    """{"type":"${kind}_output","call_id":"a","id":"result","execution":"server","status":"completed","output":"Unavailable"}"""
                )
            val history = listOf(invalid, call, result)
            val expected = json(listOf(call, result))
            assertThat(json(ResponseInputItems.toInputItems(history))).isEqualTo(expected)
            assertThat(json(ResponseInputItems.toMediaInputItems(history))).isEqualTo(expected)
        }
    }

    @Test
    fun checksVideoIdsBeforeReservingOrMatchingCalls() {
        fun call(source: String, id: String) =
            output(
                """{"type":"video_metadata_call","id":"vmc_1","call_id":"$id","execution":"server","file_id":"$source"}"""
            )
        fun result(id: String) =
            output(
                """{"type":"video_metadata_call_output","id":"vmco_1","call_id":"$id","execution":"server","output":"Unavailable"}"""
            )
        val limit = "🎬".repeat(64)
        val source = "é".repeat(32)
        val pair = listOf(call(source, limit), result(limit))
        assertThat(ResponseInputItems.toInputItem(call(source + "é", limit))).isEmpty()
        for (invalid in listOf("", "x".repeat(65), limit + "x")) {
            val items = listOf(call(invalid, limit)) + pair
            assertThat(json(ResponseInputItems.toInputItems(items))).isEqualTo(json(pair))
            assertThat(json(ResponseInputItems.toMediaInputItems(items))).isEqualTo(json(pair))
            assertThat(ResponseInputItems.toInputItem(call(source, invalid))).isEmpty()
            assertThat(ResponseInputItems.toInputItem(result(invalid))).isEmpty()
            val client =
                output(
                    """{"type":"video_read_call","id":"vrc_1","call_id":"read","execution":"client","video_id":"$invalid","status":"completed","start_seconds":0,"end_seconds":1,"modalities":["audio"]}"""
                )
            assertThat(ResponseInputItems.toInputItem(client)).isEmpty()
        }
    }

    @Test
    fun keepsOnlyCompleteHostedPcmSamples() {
        fun pcm(payload: String) =
            output(
                """{"type":"video_read_call_output","id":"vrco_1","call_id":"read","execution":"server","status":"completed","output":{"audio":{"start_seconds":0,"audio_url":"data:audio/pcm;base64,$payload"}}}"""
            )
        for (payload in listOf("AA==", "AAAA", "AAAAAAA=")) {
            assertThat(ResponseInputItems.toInputItem(pcm(payload))).isEmpty()
        }
        for (payload in listOf("AAA=", "AAAAAA==", "AAAAAAAA")) {
            assertThat(ResponseInputItems.toInputItem(pcm(payload))).isPresent()
        }
    }

    @Test
    fun replaysAvailableHostedTracksAndRejectsUnrequestedMedia() {
        val call =
            output(
                """{"type":"video_read_call","id":"vrc_1","call_id":"read","execution":"server","file_id":"file-a","status":"completed","start_seconds":0,"end_seconds":1,"modalities":["frames","audio"],"frames":{"fps":1}}"""
            )
        val partial =
            output(
                """{"type":"video_read_call_output","id":"vrco_1","call_id":"read","execution":"server","status":"completed","output":{"frames":[],"audio":{"start_seconds":0,"audio_url":"data:audio/pcm;base64,AAAAAA=="}}}"""
            )
        val diagnostic =
            output(
                """{"type":"video_read_call_output","id":"vrco_2","call_id":"read","execution":"server","status":"completed","output":"No frames."}"""
            )

        val frames =
            output(
                """{"type":"video_read_call_output","id":"vrco_3","call_id":"read","execution":"server","status":"completed","output":{"frames":[{"timestamp_seconds":0,"image_url":"data:image/jpeg;base64,AAAA"}]}}"""
            )
        fun timedFrames(vararg times: Double): ResponseOutputItem {
            val item = json(frames)
            val values = (item.path("output") as ObjectNode).putArray("frames")
            for (time in times) {
                values
                    .addObject()
                    .put("timestamp_seconds", time)
                    .put("image_url", "data:image/jpeg;base64,AAAA")
            }
            return output(item.toString())
        }
        val negativeAudio = json(partial)
        (negativeAudio.at("/output/audio") as ObjectNode).put("start_seconds", -1.0)
        val ordered = timedFrames(0.0, 0.5)
        for (result in listOf(partial, frames, ordered, diagnostic)) {
            val pair = listOf(call, result)
            assertThat(json(ResponseInputItems.toInputItems(pair))).isEqualTo(json(pair))
            assertThat(json(ResponseInputItems.toMediaInputItems(pair))).isEqualTo(json(pair))
        }
        for (invalid in
            listOf(
                output(
                    json(partial)
                        .toString()
                        .replace(
                            "data:audio/pcm;base64,AAAAAA==",
                            "https://example.invalid/clip.wav",
                        )
                ),
                output(json(partial).toString().replace("audio/pcm", "audio/wav")),
                output(json(partial).toString().replace("AAAAAA==", "AAAA")),
                timedFrames(*DoubleArray(16_385) { it / 16_385.0 }),
                output(negativeAudio.toString()),
                timedFrames(-1.0),
                timedFrames(0.0, 0.0),
                timedFrames(0.5, 0.0),
                output(
                    json(frames)
                        .toString()
                        .replace("data:image/jpeg;base64,AAAA", "https://example.invalid/frame.jpg")
                ),
                output(json(frames).toString().replace("base64,AAAA", "base64,")),
                output(json(frames).toString().replace("base64,AAAA", "base64,AAA")),
                output(json(frames).toString().replace("base64,AAAA", "base64,AA?=")),
            )) {
            for (valid in listOf(ordered, diagnostic)) {
                val history = listOf(call, invalid, valid)
                val expected = json(listOf(call, valid))
                assertThat(json(ResponseInputItems.toInputItems(history))).isEqualTo(expected)
                assertThat(json(ResponseInputItems.toMediaInputItems(history))).isEqualTo(expected)
            }
        }
        val framesOnly =
            output(
                """{"type":"video_read_call","id":"vrc_2","call_id":"read","execution":"server","file_id":"file-a","status":"completed","start_seconds":0,"end_seconds":1,"modalities":["frames"],"frames":{"fps":1}}"""
            )
        assertThat(ResponseInputItems.toInputItems(listOf(framesOnly, partial))).isEmpty()
        val history = listOf(framesOnly, partial, diagnostic)
        val expected = json(listOf(framesOnly, diagnostic))
        assertThat(json(ResponseInputItems.toInputItems(history))).isEqualTo(expected)
        assertThat(json(ResponseInputItems.toMediaInputItems(history))).isEqualTo(expected)
    }

    @Test
    fun omitsUnreplayableHostedPairsAndKeepsCompleteDiagnostics() {
        val failed =
            output(
                """{"type":"video_read_call","id":"vrc_0","call_id":"a","status":"incomplete"}"""
            )
        val diagnostic =
            output(
                """{"type":"video_read_call_output","id":"vrco_0","call_id":"a","execution":"server","status":"completed","output":"Invalid video call."}"""
            )
        val call =
            output(
                """{"type":"video_read_call","id":"vrc_1","call_id":"b","execution":"server","file_id":"file-a","status":"completed","start_seconds":0,"end_seconds":1,"modalities":["frames"],"frames":{"fps":1}}"""
            )
        val redacted =
            output(
                """{"type":"video_read_call_output","id":"vrco_1","call_id":"b","execution":"server","status":"completed","output":{"frames":[{"timestamp_seconds":0}]}}"""
            )
        val complete =
            output(
                """{"type":"video_read_call_output","id":"vrco_2","call_id":"b","execution":"server","status":"completed","output":"No frames."}"""
            )
        val emptyMedia =
            output(
                """{"type":"video_read_call_output","id":"vrco_3","call_id":"b","execution":"server","status":"completed","output":{"frames":[]}}"""
            )
        val wrongKind =
            output(
                """{"type":"video_metadata_call_output","id":"vmco_1","call_id":"b","execution":"server","output":"No metadata."}"""
            )
        val media =
            output(
                """{"type":"video_read_call_output","id":"vrco_4","call_id":"b","execution":"server","status":"completed","output":{"frames":[{"timestamp_seconds":0,"image_url":"data:image/jpeg;base64,AAAA"}]}}"""
            )
        for (result in listOf(complete, media)) {
            for (mode in listOf(null, "unknown")) {
                val raw = json(result) as ObjectNode
                if (mode == null) raw.remove("execution") else raw.put("execution", mode)
                val malformed = mapper.treeToValue(raw, ResponseOutputItem::class.java)
                assertThat(ResponseInputItems.toInputItem(malformed)).isEmpty()
                assertThat(ResponseInputItems.toInputItems(listOf(call, malformed))).isEmpty()
                val history = listOf(call, malformed, result)
                val expected = json(listOf(call, result))
                assertThat(json(ResponseInputItems.toInputItems(history))).isEqualTo(expected)
                assertThat(json(ResponseInputItems.toMediaInputItems(history))).isEqualTo(expected)
            }
        }
        assertThat(ResponseInputItems.toInputItems(listOf(call, emptyMedia))).isEmpty()
        assertThat(ResponseInputItems.toInputItems(listOf(call, wrongKind))).isEmpty()
        assertThat(ResponseInputItems.toInputItems(listOf(complete, call))).isEmpty()
        assertThat(json(ResponseInputItems.toInputItems(listOf(call, call, complete))))
            .isEqualTo(json(listOf(call, complete)))
        val reasoning = output("""{"type":"reasoning","id":"rs_1","summary":[]}""")
        assertThat(ResponseInputItems.toInputItem(failed)).isEmpty()
        assertThat(ResponseInputItems.toInputItem(redacted)).isEmpty()
        val replay =
            ResponseInputItems.toInputItems(listOf(failed, call, reasoning, diagnostic, redacted))
        assertThat(json(replay)).isEqualTo(json(listOf(reasoning)))
        val typed =
            ResponseInputItems.toMediaInputItems(
                listOf(failed, call, reasoning, diagnostic, redacted)
            )
        assertThat(typed.single().asInput().isReasoning()).isTrue()
        assertThat(json(ResponseInputItems.toInputItems(listOf(call, complete))))
            .isEqualTo(json(listOf(call, complete)))
    }

    @Test
    fun keepsClientCallsAndResultsAcrossTurns() {
        val call =
            output(
                """{"type":"video_metadata_call","id":"vmc_1","call_id":"client","execution":"client","video_id":"clip"}"""
            )
        val result =
            input(
                """{"type":"video_metadata_call_output","call_id":"client","output":{"width":4,"height":4,"duration_seconds":1,"source_fps":30,"has_audio":false}}"""
            )
        val missingFps =
            input(
                """{"type":"video_metadata_call_output","call_id":"client","output":{"width":4,"height":4,"duration_seconds":1,"has_audio":false}}"""
            )
        assertThat(json(ResponseInputItems.toInputItems(listOf(call))))
            .isEqualTo(json(listOf(call)))
        assertThat(json(ResponseInputItems.normalizeInputItems(listOf(result))))
            .isEqualTo(json(listOf(result)))
        assertThat(ResponseInputItems.toInputItem(missingFps)).isEmpty()
    }

    @Test
    fun preservesReasoningMessagesAndToolRelationshipsInNextRequest() {
        val source =
            listOf(
                output(
                    """{"type":"reasoning","id":"rs_1","summary":[],"encrypted_content":"opaque","created_by":"server"}"""
                ),
                output(
                    """{"type":"message","id":"msg_1","role":"assistant","status":"completed","phase":"commentary","content":[{"type":"output_text","text":"Checking","annotations":[],"parsed":{"private":"sdk"}}],"created_by":"server"}"""
                ),
                output(
                    """{"type":"function_call","id":"fc_1","call_id":"call_1","name":"weather","arguments":"{\"city\":\"Paris\"}","status":"completed","parsed_arguments":{"city":"Paris"},"created_by":"server","future_field":{"keep":true}}"""
                ),
            )
        val before = json(source)
        val history = ResponseInputItems.toInputItems(source).toMutableList()
        assertThat(history[0].reasoning().get().encryptedContent()).contains("opaque")
        assertThat(history[1].responseOutputMessage().get().phase().get().toString())
            .isEqualTo("commentary")
        assertThat(history[2].functionCall().get().callIdOrThrow()).isEqualTo("call_1")
        history.add(
            input("""{"type":"function_call_output","call_id":"call_1","output":"sunny"}""")
        )
        val request =
            ResponseCreateParams.builder()
                .model("test-model")
                .inputOfResponse(history)
                .store(false)
                .build()
        val body = json(request._body())
        val replayed = body.path("input")
        assertThat(replayed.map { it.path("type").asText() })
            .containsExactly("reasoning", "message", "function_call", "function_call_output")
        assertThat(replayed[0].path("encrypted_content").asText()).isEqualTo("opaque")
        assertThat(replayed[1].path("phase").asText()).isEqualTo("commentary")
        assertThat(replayed[1].path("content")[0].has("parsed")).isFalse()
        assertThat(replayed[2].has("parsed_arguments")).isFalse()
        assertThat(replayed[2].path("arguments").asText()).isEqualTo("""{"city":"Paris"}""")
        assertThat(replayed[2].path("future_field").path("keep").asBoolean()).isTrue()
        assertThat(replayed.any { it.has("created_by") }).isFalse()
        assertThat(json(source)).isEqualTo(before)
    }

    @ParameterizedTest
    @CsvSource(
        "additional_tools,completed,assistant,false",
        "additional_tools,completed,developer,true",
        "computer_call_output,failed,assistant,false",
        "computer_call_output,completed,assistant,true",
        "custom_tool_call_output,in_progress,assistant,false",
        "custom_tool_call_output,failed,assistant,false",
        "custom_tool_call_output,completed,assistant,true",
    )
    fun omitsOnlySpecifiedNonReplayableStates(
        type: String,
        status: String,
        role: String,
        retained: Boolean,
    ) {
        val item =
            output(
                """{"type":"$type","status":"$status","role":"$role","id":"item_1","call_id":"call_1","output":"result","tools":[],"created_by":"server"}"""
            )
        val before = json(item)
        val result = ResponseInputItems.toInputItem(item)
        assertThat(result.isPresent).isEqualTo(retained)
        if (retained) {
            assertThat(json(result.get()).has("created_by")).isFalse()
            assertThat(json(result.get()).has("status"))
                .isEqualTo(type != "custom_tool_call_output")
        }
        assertThat(json(item)).isEqualTo(before)
    }

    @Test
    fun customOutputWithoutStatusCanBeReplayed() {
        val item =
            input("""{"type":"custom_tool_call_output","call_id":"call_1","output":"result"}""")
        assertThat(json(ResponseInputItems.toInputItem(item).get())).isEqualTo(json(item))
    }

    @Test
    fun customAudioOutputWithNullStatusCanBeReplayed() {
        val item =
            input(
                """{"type":"custom_tool_call_output","call_id":"call_1","output":[{"type":"input_audio","file_id":"file-a"}],"status":null}"""
            )
        val expected = json(item) as ObjectNode
        expected.remove("status")
        assertThat(json(ResponseInputItems.toInputItem(item).get())).isEqualTo(expected)
        assertThat(json(ResponseInputItems.normalizeInputItems(listOf(item)).single()))
            .isEqualTo(expected)
    }

    @ParameterizedTest
    @ValueSource(strings = ["{}", "{\"type\":null}"])
    fun preservesTypedAccessForReferencesAndMessagesWithoutDiscriminator(typeFields: String) {
        val suffix = if (typeFields == "{}") "" else ",\"type\":null"
        val reference =
            ResponseInputItem.ofItemReference(
                ResponseInputItem.ItemReference.builder().id("msg_1").build()
            )
        for (item in listOf(reference, input("""{"id":"msg_1"$suffix}"""))) {
            val normalized = ResponseInputItems.toInputItem(item).get()
            assertThat(normalized.itemReference().get().idOrThrow()).isEqualTo("msg_1")
            assertThat(json(normalized)).isEqualTo(json(item))
        }
        val message = input("""{"role":"user","content":"hello"$suffix}""")
        val normalized = ResponseInputItems.toInputItem(message).get()
        assertThat(normalized.easyInputMessage().get().contentOrThrow().asTextInput())
            .isEqualTo("hello")
        assertThat(json(normalized)).isEqualTo(json(message))
    }

    @Test
    fun shellChunksLoseOnlyTheirProvenance() {
        val item =
            output(
                """{"type":"shell_call_output","id":"out_1","call_id":"call_1","created_by":"server","output":[{"stdout":"ok","stderr":"","outcome":{"type":"exit","exit_code":0},"created_by":"server","extension":{"created_by":"application"}}]}"""
            )
        val before = json(item)
        val result = json(ResponseInputItems.toInputItem(item).get())
        assertThat(result.has("created_by")).isFalse()
        assertThat(result.path("output")[0].has("created_by")).isFalse()
        assertThat(result.path("output")[0].path("stdout").asText()).isEqualTo("ok")
        assertThat(result.path("output")[0].path("extension").path("created_by").asText())
            .isEqualTo("application")
        assertThat(json(item)).isEqualTo(before)
    }

    @ParameterizedTest
    @ValueSource(
        strings =
            [
                """{"type":"reasoning_deadline","id":"rd_1","deadline":"2026-12-10T12:34:56.123456789Z","reason":"activated"}""",
                """{"type":"current_time_reminder","id":"ctr_1","current_time":"2026-12-09T12:34:56.123456789Z"}""",
                """{"type":"clock_call","id":"cc_1","call_id":"call_clock"}""",
                """{"type":"clock_call_output","id":"cco_1","call_id":"call_clock","output":"2026-12-09T12:34:56.123456789Z"}""",
            ]
    )
    fun preservesClockAndDeadlineItemsWhenReplayingHistory(raw: String) {
        val typed = ResponseInputItems.toMediaInputItems(listOf(output(raw))).single()
        assertThat(typed.isInput()).isFalse()
        assertThat(json(typed.validate())).isEqualTo(mapper.readTree(raw))
        val replayed = ResponseInputItems.toInputItem(output(raw)).get()
        assertExcludedFromConversations(replayed)
        ResponseCompactParams.builder().inputOfResponseInputItems(listOf(replayed))
        InputTokenCountParams.builder().inputOfResponseInputItems(listOf(replayed))
        assertThat(json(replayed)).isEqualTo(mapper.readTree(raw))
        assertThat(json(ResponseInputItems.toInputItem(replayed).get())).isEqualTo(json(replayed))
    }

    @Test
    fun inputHistoryPreservesUserContentAndIsIdempotent() {
        val user =
            ResponseInputItem.ofEasyInputMessage(
                EasyInputMessage.builder()
                    .role(EasyInputMessage.Role.USER)
                    .content("Continue")
                    .build()
            )
        val message =
            input(
                """{"type":"message","id":"msg_1","role":"assistant","status":"completed","content":[{"type":"refusal","refusal":"No","parsed":"sdk"}]}"""
            )
        val normalized = ResponseInputItems.normalizeInputItems(listOf(user, message))
        assertThat(json(normalized[0])).isEqualTo(json(user))
        assertThat(json(normalized[1]).path("content")[0].has("parsed")).isFalse()
        assertThat(json(ResponseInputItems.normalizeInputItems(normalized)))
            .isEqualTo(json(normalized))
        assertThat(ResponseInputItems.toInputItems(emptyList())).isEmpty()
    }

    @ParameterizedTest
    @ValueSource(
        strings =
            [
                "item_reference",
                "program",
                "program_output",
                "compaction",
                "compaction_trigger",
                "configuration_update",
                "tool_search_call",
                "tool_search_output",
                "mcp_approval_response",
            ]
    )
    fun preservesNewerReplayTypesAndOpaquePayloads(type: String) {
        // Deliberately use raw union fallback data: normalization must preserve extension fields
        // even when a newer payload cannot be hydrated into this release's typed variant.
        val item =
            input(
                """{"type":"$type","id":"item_1","created_by":"server","extension":{"data":[1,2,3],"encrypted_content":"opaque"}}"""
            )
        val result = json(ResponseInputItems.toInputItem(item).get())
        assertThat(result.path("type").asText()).isEqualTo(type)
        assertThat(result.path("extension")).isEqualTo(json(item).path("extension"))
        assertThat(result.has("created_by")).isFalse()
    }

    @ParameterizedTest
    @ValueSource(strings = ["{\"type\":\"future_secret_type\"}", "{\"type\":42}", "{}", "[]"])
    fun unsupportedItemsFailExplicitlyWithoutEchoingHistory(raw: String) {
        val error = catchThrowable { ResponseInputItems.toInputItem(output(raw)) }
        assertThat(error).isInstanceOf(IllegalArgumentException::class.java)
        assertThat(error.message).doesNotContain("future_secret_type")
    }
}
