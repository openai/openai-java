package com.openai.helpers

import com.openai.core.jsonMapper
import com.openai.models.conversations.ConversationCreateParams
import com.openai.models.conversations.items.ItemCreateParams
import com.openai.models.responses.ResponseInputItem
import com.openai.models.responses.ResponseOutputItem
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatIllegalArgumentException
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

internal class ToolResultBoundaryTest {
    private val mapper = jsonMapper()

    private fun input(raw: String) = mapper.readValue(raw, ResponseInputItem::class.java)

    private fun result(kind: String, parts: String) =
        """{"type":"${kind}_output","id":"item_1","call_id":"call_1","status":"completed","output":[$parts]}"""

    private val text = """{"type":"input_text","text":"ok"}"""

    @ParameterizedTest
    @ValueSource(strings = ["function_call", "custom_tool_call"])
    fun nonAudioStillWorks(kind: String) {
        val item = input(result(kind, text))
        ConversationCreateParams.builder().items(listOf(item)).addItem(item)
        ItemCreateParams.builder().items(listOf(item)).addItem(item)
    }

    @ParameterizedTest
    @ValueSource(strings = ["function_call", "custom_tool_call"])
    fun validRecordingsRoundTrip(kind: String) {
        val sources =
            listOf(""","file_id":"file-audio"""", ""","audio_url":"data:audio/wav;base64,AAAA"""")
        for (src in sources) {
            val raw = result(kind, """$text,{"type":"input_audio"$src}""")
            val output = mapper.readValue(raw, ResponseOutputItem::class.java)
            val read = input(raw)
            val typed =
                if (kind == "function_call")
                    ResponseInputItem.ofFunctionCallOutput(read.asFunctionCallOutput())
                else ResponseInputItem.ofCustomToolCallOutput(read.asCustomToolCallOutput())
            assertThat(typed._json()).isEmpty()
            for (item in
                listOf(
                    ResponseInputItems.toInputItem(output).get(),
                    ResponseInputItems.toInputItem(typed).get(),
                )) {
                val result = mapper.readTree(mapper.writeValueAsString(item))
                assertThat(result.get("output")).isEqualTo(mapper.readTree(raw).get("output"))
            }
        }
    }

    @ParameterizedTest
    @ValueSource(strings = ["function_call", "custom_tool_call"])
    fun rejectsUnreplayable(kind: String) {
        // At 24 kHz, 299 complete samples fall one sample short of 12.5 ms.
        val shortPcm = java.util.Base64.getEncoder().encodeToString(ByteArray(598))
        val args = if (kind == "function_call") """"arguments":"{}"""" else """"input":"record()""""
        val call =
            mapper.readValue(
                """{"type":"$kind","id":"c1","call_id":"call_1","name":"record","status":"completed",$args}""",
                ResponseOutputItem::class.java,
            )
        for (invalid in
            listOf(
                "",
                ""","file_id":"  """",
                ""","file_id":"file-audio","audio_url":"data:audio/wav;base64,AAAA"""",
                ""","audio_url":"https://example.invalid/recording"""",
                ""","audio_url":"data:audio/wav;base64,!!!!"""",
                ""","audio_url":"data:audio/pcm;base64,AAAA"""",
                ""","audio_url":"data:audio/pcm;base64,AAAA","format":{"type":"audio/pcm","sample_rate":24000}""",
                ""","audio_url":"data:audio/pcm;base64,$shortPcm","format":{"type":"audio/pcm","sample_rate":24000}""",
                ""","file_id":"file-audio","prompt_cache_breakpoint":{"mode":"explicit","ttl":"20d"}""",
                ""","file_id":"file-audio","format":{"type":"audio/wav","sample_rate":24000}""",
            )) {
            val raw = result(kind, """$text,{"type":"input_audio"$invalid},$text""")
            val out = mapper.readValue(raw, ResponseOutputItem::class.java)
            val before = mapper.writeValueAsString(out)
            assertThat(ResponseInputItems.toInputItem(out)).isEmpty()
            assertThat(ResponseInputItems.toInputItem(input(raw))).isEmpty()
            assertThatIllegalArgumentException()
                .isThrownBy { ResponseInputItems.toInputItems(listOf(call, out)) }
                .withMessageContaining("items[1].output[1]")
                .withMessageContaining("audio source")
                .withMessageNotContaining("file-audio")
                .withMessageNotContaining("base64")
            assertThatIllegalArgumentException().isThrownBy {
                ResponseInputItems.normalizeInputItems(listOf(input(raw)))
            }
            assertThatIllegalArgumentException().isThrownBy {
                ResponseInputItems.toMediaInputItems(listOf(call, out))
            }
            assertThat(mapper.writeValueAsString(out)).isEqualTo(before)
        }
    }

    @ParameterizedTest
    @ValueSource(strings = ["function_call", "custom_tool_call"])
    fun allowsStructuredResults(kind: String) {
        // At 24 kHz, 300 complete samples span exactly 12.5 ms.
        val pcm = java.util.Base64.getEncoder().encodeToString(ByteArray(600))
        for (valid in
            listOf(
                ""","audio_url":"data:audio/pcm;base64,$pcm","format":{"type":"audio/pcm","sample_rate":24000}""",
                ""","file_id":"file-audio","prompt_cache_breakpoint":{"mode":"explicit","ttl":"30m"}""",
                ""","audio_url":"data:audio/wav;base64,AAAA","format":{"type":"audio/wav"}""",
            )) {
            val raw = result(kind, """$text,{"type":"input_audio"$valid},$text""")
            val out = mapper.readValue(raw, ResponseOutputItem::class.java)
            val converted = ResponseInputItems.toInputItems(listOf(out)).single()
            assertThat(mapper.readTree(mapper.writeValueAsString(converted)).get("output"))
                .isEqualTo(mapper.readTree(raw).get("output"))
        }
    }
}
