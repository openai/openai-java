package com.openai.helpers

import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.node.ObjectNode
import com.openai.core.jsonMapper
import com.openai.models.responses.EasyInputMessage
import com.openai.models.responses.ResponseInputItem
import com.openai.models.responses.ResponseMediaInputItem
import com.openai.models.responses.ResponseOutputItem
import java.util.Optional

/**
 * Converts locally managed Responses history into input items without modifying the source.
 *
 * Known non-replayable states are omitted. Unknown item types fail explicitly so new API items
 * cannot silently disappear. This helper does not fetch history, validate a complete conversation,
 * or repair missing tool results. Collection methods omit unpaired hosted video calls and results.
 * Client calls and results can be supplied on separate turns. Batch helpers reject unreplayable
 * audio in tool results to avoid leaving the associated call without its result.
 *
 * For inline raw PCM in function and custom tool results, replay requires complete 16-bit mono
 * samples spanning 12.5 milliseconds to 20 minutes, inclusive, at the declared sample rate. This
 * helper cannot check the duration of a recording referenced by file ID.
 */
object ResponseInputItems {
    /**
     * Normalize response output in order. The returned list can be appended to. Video items
     * round-trip as JSON in this union. Use [toMediaInputItems] for typed video access.
     */
    @JvmStatic
    fun toInputItems(items: Iterable<ResponseOutputItem>): List<ResponseInputItem> =
        normalizeHistory(items, ::asInput)

    /** Normalize previously stored input items, including user messages and tool results. */
    @JvmStatic
    fun normalizeInputItems(items: Iterable<ResponseInputItem>): List<ResponseInputItem> =
        normalizeHistory(items, ::asInput)

    /** Returns empty only for a known non-replayable state. */
    @JvmStatic
    fun toInputItem(item: ResponseOutputItem): Optional<ResponseInputItem> =
        Optional.ofNullable(normalize(item)?.let(::asInput))

    /** Returns empty only for a known non-replayable state. */
    @JvmStatic
    fun toInputItem(item: ResponseInputItem): Optional<ResponseInputItem> =
        Optional.ofNullable(normalize(item)?.let(::asInput))

    /**
     * Preserve video and timing items as typed Responses input for
     * `ResponseCreateParams.Builder.inputOfMediaInputItemList`.
     */
    @JvmStatic
    fun toMediaInputItems(items: Iterable<ResponseOutputItem>): List<ResponseMediaInputItem> =
        normalizeHistory(items) { value ->
            val type = value.path("type").asText()
            if (type.startsWith("video_") || type in timingItems) {
                jsonMapper().treeToValue(value, ResponseMediaInputItem::class.java)
            } else {
                ResponseMediaInputItem.ofInput(asInput(value))
            }
        }

    private val timingItems =
        setOf("clock_call", "clock_call_output", "current_time_reminder", "reasoning_deadline")

    private class PendingVideoCall(call: ObjectNode, val index: Int) {
        private val type = call.path("type").asText()
        private val modalities = call.path("modalities").map { it.asText() }.toSet()
        private val start = call.path("start_seconds").doubleValue()
        private val end = call.path("end_seconds").doubleValue()

        fun matches(result: ObjectNode): Boolean {
            if (type != result.path("type").asText().removeSuffix("_output")) return false
            val output = result.path("output")
            if (type != "video_read_call" || output.isTextual) return true
            // A hosted interval may contain only a subset of the requested tracks.
            if (output.hasNonNull("audio") && "audio" !in modalities) return false
            val frames = output.path("frames")
            if (frames.isEmpty) return true
            // Normalization has already checked that frame times strictly increase.
            return "frames" in modalities &&
                frames.path(0).path("timestamp_seconds").doubleValue() >= start &&
                frames.path(frames.size() - 1).path("timestamp_seconds").doubleValue() < end
        }
    }

    private fun <T> normalizeHistory(items: Iterable<Any>, convert: (ObjectNode) -> T): List<T> {
        val result = mutableListOf<T>()
        // Hosted calls can overlap. Match by kind and ID without moving intervening items.
        // Client calls and outputs can arrive on separate turns.
        val pending = mutableMapOf<String, PendingVideoCall>()
        for ((index, item) in items.withIndex()) {
            val value = normalize(item, index) ?: continue
            if (value.path("execution").asText() == "server") {
                val type = value.path("type").asText()
                val callId = value.path("call_id").asText()
                when (type) {
                    "video_read_call",
                    "video_metadata_call" -> {
                        if (pending.containsKey(callId)) continue
                        pending[callId] = PendingVideoCall(value, result.size)
                    }
                    "video_read_call_output",
                    "video_metadata_call_output" -> {
                        if (pending[callId]?.matches(value) != true) continue
                        pending.remove(callId)
                    }
                }
            }
            result.add(convert(value))
        }
        if (pending.isEmpty()) return result
        val unpaired = pending.values.map { it.index }.toSet()
        return result.filterIndexedTo(mutableListOf()) { index, _ -> index !in unpaired }
    }

    private fun asInput(value: ObjectNode): ResponseInputItem {
        if (!value.hasNonNull("type")) {
            // The generated deserializer needs an explicit discriminator for these variants.
            if (value.has("id") && !value.has("role") && !value.has("content")) {
                return ResponseInputItem.ofItemReference(
                    jsonMapper().treeToValue(value, ResponseInputItem.ItemReference::class.java)
                )
            }
            return ResponseInputItem.ofEasyInputMessage(
                jsonMapper().treeToValue(value, EasyInputMessage::class.java)
            )
        }
        return jsonMapper().treeToValue(value, ResponseInputItem::class.java)
    }

    private const val MIME_PARAMETERS = """(?:;[^;,=]+=[^;,]*)*+"""

    // Video data URLs allow parameters on either side of the base64 marker.
    private fun videoHeader(mime: String) =
        Regex("""\s*data:$mime$MIME_PARAMETERS;(?i:base64)$MIME_PARAMETERS,""")

    private val hostedAudio = videoHeader("audio/pcm")
    private val clientAudio = videoHeader("audio/(?:wav|wave|x-wav|mp4|m4a|x-m4a)")
    private val videoFrame = videoHeader("image/(?:jpeg|png)")

    // Validate and measure even line-wrapped payloads without copying or decoding the media.
    private fun inlineMediaBytes(
        data: String,
        header: Regex,
        allowWhitespace: Boolean = true,
    ): Int? {
        val comma = header.matchAt(data, 0)?.range?.last ?: return null
        var length = 0
        var padding = 0
        for (i in comma + 1 until data.length) {
            when (val c = data[i]) {
                in 'a'..'z',
                in 'A'..'Z',
                in '0'..'9',
                '+',
                '/' -> if (padding != 0) return null
                '=' -> if (++padding > 2) return null
                else -> if (allowWhitespace && c.isWhitespace()) continue else return null
            }
            length++
        }
        if (length == 0 || length % 4 != 0) return null
        return length / 4 * 3 - padding
    }

    private fun isReplayableAudio(audio: JsonNode, hosted: Boolean): Boolean {
        val data = audio.textValue() ?: return false
        if (data.isEmpty() || data.length > 50 * 1024 * 1024) return false
        val bytes = inlineMediaBytes(data, if (hosted) hostedAudio else clientAudio) ?: return false
        return !hosted || bytes % 2 == 0
    }

    private fun hasTextLength(value: JsonNode, max: Int): Boolean {
        val text = value.textValue() ?: return false
        return text.codePointCount(0, text.length) in 1..max
    }

    private fun hasVideoSourceId(value: JsonNode): Boolean {
        val text = value.textValue() ?: return false
        return text.length in 1..64 && text.toByteArray(Charsets.UTF_8).size <= 64
    }

    private fun validReadBounds(call: JsonNode): Boolean {
        val start = call.path("start_seconds")
        val end = call.path("end_seconds")
        val compression = call.path("compression")
        return start.isNumber &&
            start.doubleValue().isFinite() &&
            start.doubleValue() >= 0 &&
            end.isNumber &&
            end.doubleValue().isFinite() &&
            end.doubleValue() > start.doubleValue() &&
            (!call.hasNonNull("compression") ||
                (compression.isNumber && compression.doubleValue() in 0.0..1.0))
    }

    private fun validPixel(value: JsonNode, minimum: Long = 1L): Boolean =
        value.isIntegralNumber &&
            value.canConvertToLong() &&
            value.longValue() in minimum..4_294_967_295L

    private fun validDimensions(value: JsonNode): Boolean =
        validPixel(value.path("width")) && validPixel(value.path("height"))

    private fun isFinitePositive(value: JsonNode): Boolean =
        value.isNumber && value.doubleValue().isFinite() && value.doubleValue() > 0

    private fun validReadOptions(call: JsonNode): Boolean {
        val modalities = call.path("modalities")
        if (!modalities.isArray || modalities.size() !in 1..2) return false
        if (modalities.size() == 2 && modalities[0] == modalities[1]) return false
        if (modalities.any { it.asText() != "audio" && it.asText() != "frames" }) return false
        if (!call.hasNonNull("frames")) return modalities.none { it.asText() == "frames" }
        val frames = call.path("frames")
        if (!isFinitePositive(frames.path("fps"))) return false
        if (frames.hasNonNull("size") && !validDimensions(frames.path("size"))) return false
        if (!frames.hasNonNull("crop")) return true
        val crop = frames.path("crop")
        return validDimensions(crop) &&
            validPixel(crop.path("x"), 0) &&
            validPixel(crop.path("y"), 0)
    }

    private fun hasValidVideoMedia(output: JsonNode): Boolean {
        if (output.hasNonNull("audio")) {
            val start = output.path("audio").path("start_seconds")
            if (!start.isNumber || !start.doubleValue().isFinite() || start.doubleValue() < 0)
                return false
        }
        if (!output.hasNonNull("frames")) return true
        val frames = output.path("frames")
        if (!frames.isArray || frames.size() > 16_384) return false
        var previous = -1.0
        for (frame in frames) {
            val time = frame.path("timestamp_seconds")
            if (!time.isNumber) return false
            val seconds = time.doubleValue()
            if (!seconds.isFinite() || seconds < 0 || seconds <= previous) return false
            val url = frame.path("image_url").textValue() ?: return false
            val bytes = inlineMediaBytes(url, videoFrame) ?: return false
            if (bytes > 50 * 1024 * 1024) return false
            previous = seconds
        }
        return true
    }

    private val toolAudioHeader = Regex("""data:(audio/[a-z0-9-]+);base64,""")
    private val containers =
        setOf("audio/wav", "audio/mpeg", "audio/mp4", "audio/webm", "audio/ogg")

    // Locally managed history can contain malformed parts. Check the source before replay.
    private fun replayableToolAudio(part: JsonNode): Boolean {
        if (part.has("file_id") == part.has("audio_url")) return false
        val cache = part.get("prompt_cache_breakpoint")
        if (
            cache != null &&
                !cache.isNull &&
                (cache.path("mode").textValue() != "explicit" ||
                    cache.size() != (if (cache.has("ttl")) 2 else 1) ||
                    cache.has("ttl") && cache.path("ttl").textValue() !in setOf("30m", "12h"))
        )
            return false
        val format = part.get("format")
        var bytes: Int? = null
        if (part.has("file_id")) {
            if (part.path("file_id").textValue().isNullOrBlank()) return false
        } else {
            val data = part.path("audio_url").textValue() ?: return false
            if (data.length > 50 * 1024 * 1024) return false
            val source = toolAudioHeader.matchAt(data, 0)?.groupValues?.get(1) ?: return false
            // Tool audio does not use the relaxed video base64 grammar.
            bytes = inlineMediaBytes(data, toolAudioHeader, allowWhitespace = false) ?: return false
            val mime =
                when (source) {
                    "audio/wave",
                    "audio/x-wav" -> "audio/wav"
                    "audio/mp3" -> "audio/mpeg"
                    "audio/m4a",
                    "audio/x-m4a" -> "audio/mp4"
                    else -> source
                }
            if (format == null) return mime in containers
            if (format.path("type").textValue() != mime) return false
        }
        if (format == null) return true
        val kind = format.path("type").textValue() ?: return false
        if (kind != "audio/pcm") return kind in containers && format.size() == 1
        val rate = format.path("sample_rate")
        if (
            format.size() != 2 ||
                !rate.isIntegralNumber ||
                !rate.canConvertToInt() ||
                rate.intValue() !in 8000..48000
        )
            return false
        if (bytes == null) return true
        val samples = bytes / 2
        return bytes % 2 == 0 &&
            samples * 80L >= rate.intValue() &&
            samples <= rate.intValue() * 1200L
    }

    private fun normalize(item: Any, index: Int? = null): ObjectNode? {
        // Deep-copy even raw JsonValue-backed union variants before removing fields.
        val tree = jsonMapper().valueToTree<JsonNode>(item)
        require(tree is ObjectNode) { "Expected a Responses history item object" }
        val value = tree.deepCopy()
        value.remove("created_by")
        val type = value.get("type")
        if (type == null || type.isNull) {
            val reference =
                item is ResponseInputItem &&
                    value.path("id").isTextual &&
                    !value.has("role") &&
                    !value.has("content")
            require(
                reference ||
                    (value.path("role").asText() in
                        setOf("user", "assistant", "system", "developer") &&
                        (value.path("content").isTextual || value.path("content").isArray))
            ) {
                "Expected a message or item reference when the history item type is omitted"
            }
            return value
        }
        require(type.isTextual && type.asText() in supportedTypes) {
            "Unsupported Responses history item type; update the SDK or convert it explicitly"
        }
        if (type.asText() == "function_call_output" || type.asText() == "custom_tool_call_output") {
            val parts = value.path("output")
            if (parts.isArray) {
                val invalid =
                    parts.indexOfFirst {
                        it.path("type").textValue() == "input_audio" && !replayableToolAudio(it)
                    }
                if (invalid >= 0) {
                    require(index == null) {
                        "Cannot replay items[$index].output[$invalid] without a valid audio source. " +
                            "Supply the original recording or continue from the stored response."
                    }
                    return null
                }
            }
        }
        if (type.asText().startsWith("video_") && !hasTextLength(value.path("call_id"), 64))
            return null
        when (type.asText()) {
            "video_read_call",
            "video_metadata_call" -> {
                if (!value.path("id").isTextual) return null
                // A completed read needs an explicit mode on replay even if output omitted it.
                if (type.asText() == "video_read_call" && !value.hasNonNull("execution")) {
                    value.put("execution", if (value.hasNonNull("file_id")) "server" else "client")
                }
                val validSource =
                    when (value.path("execution").asText()) {
                        "server" ->
                            hasVideoSourceId(value.path("file_id")) && !value.hasNonNull("video_id")
                        "client" ->
                            hasVideoSourceId(value.path("video_id")) && !value.hasNonNull("file_id")
                        else -> false
                    }
                if (!validSource) return null
                if (
                    type.asText() == "video_read_call" &&
                        (value.path("status").asText() != "completed" ||
                            !validReadBounds(value) ||
                            !validReadOptions(value))
                )
                    return null
            }
            "video_metadata_call_output" -> {
                val output = value.path("output")
                val hosted = value.path("execution").asText() == "server"
                if (output.isObject) {
                    if (
                        !validDimensions(output) ||
                            !output.path("has_audio").isBoolean ||
                            !isFinitePositive(output.path("duration_seconds"))
                    )
                        return null
                    if (
                        (!hosted || output.hasNonNull("source_fps")) &&
                            !isFinitePositive(output.path("source_fps"))
                    )
                        return null
                } else if (!hosted || !hasTextLength(output, 2000)) return null
            }
            "video_read_call_output" -> {
                val output = value.path("output")
                if (value.path("status").asText() != "completed") return null
                val hosted =
                    when (value.path("execution").asText()) {
                        "server" -> true
                        "client" -> false
                        else -> return null
                    }
                if (output.isTextual) {
                    if (!hasTextLength(output, 2000)) return null
                } else {
                    if (!output.isObject || !hasValidVideoMedia(output)) return null
                    val frames = output.path("frames")
                    val audio = output.path("audio").path("audio_url")
                    if (output.hasNonNull("audio") && !isReplayableAudio(audio, hosted)) return null
                    if (hosted && !output.hasNonNull("audio") && frames.isEmpty) return null
                }
            }
            "additional_tools" -> if (value.path("role").asText() != "developer") return null
            "computer_call_output" -> if (value.path("status").asText() == "failed") return null
            "custom_tool_call_output" -> {
                if (value.hasNonNull("status") && value.path("status").asText() != "completed") {
                    return null
                }
                value.remove("status")
            }
            "function_call" -> value.remove("parsed_arguments")
            "message" -> {
                if (value.path("role").asText() == "assistant" && value.has("id")) {
                    val content = value.path("content")
                    if (content.isArray) {
                        for (part in content) {
                            if (
                                part is ObjectNode &&
                                    part.path("type").asText() in setOf("output_text", "refusal")
                            ) {
                                part.remove("parsed")
                            }
                        }
                    }
                }
            }
            "shell_call_output" -> {
                val output = value.path("output")
                require(output.isArray) { "Expected shell output chunks in a history item" }
                for (chunk in output) {
                    require(chunk is ObjectNode) { "Expected a shell output chunk object" }
                    chunk.remove("created_by")
                }
            }
        }
        return value
    }

    // Matches the maintained Node ResponseInputItems helper. Keep this explicit: passing unknown
    // item kinds through would claim replay semantics we do not yet know.
    private val supportedTypes =
        setOf(
            "message",
            "function_call",
            "additional_tools",
            "shell_call_output",
            "computer_call_output",
            "custom_tool_call_output",
            "apply_patch_call",
            "apply_patch_call_output",
            "code_interpreter_call",
            "compaction",
            "compaction_trigger",
            "computer_call",
            "configuration_update",
            "custom_tool_call",
            "file_search_call",
            "function_call_output",
            "image_generation_call",
            "item_reference",
            "local_shell_call",
            "local_shell_call_output",
            "mcp_approval_request",
            "mcp_approval_response",
            "mcp_call",
            "mcp_list_tools",
            "program",
            "program_output",
            "reasoning",
            "reasoning_deadline",
            "current_time_reminder",
            "clock_call",
            "clock_call_output",
            "shell_call",
            "tool_search_call",
            "tool_search_output",
            "video_metadata_call",
            "video_metadata_call_output",
            "video_read_call",
            "video_read_call_output",
            "web_search_call",
        )
}
