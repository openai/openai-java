// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.responses.inputitems

import com.openai.core.AutoPagerAsync
import com.openai.core.PageAsync
import com.openai.core.checkRequired
import com.openai.models.responses.ResponseApplyPatchToolCall
import com.openai.models.responses.ResponseApplyPatchToolCallOutput
import com.openai.models.responses.ResponseClockCall
import com.openai.models.responses.ResponseClockCallOutput
import com.openai.models.responses.ResponseCodeInterpreterToolCall
import com.openai.models.responses.ResponseCompactionItem
import com.openai.models.responses.ResponseComputerToolCall
import com.openai.models.responses.ResponseComputerToolCallOutputItem
import com.openai.models.responses.ResponseConfigurationUpdateItem
import com.openai.models.responses.ResponseCurrentTimeReminder
import com.openai.models.responses.ResponseCustomToolCallItem
import com.openai.models.responses.ResponseCustomToolCallOutputItem
import com.openai.models.responses.ResponseFileSearchToolCall
import com.openai.models.responses.ResponseFunctionShellToolCall
import com.openai.models.responses.ResponseFunctionShellToolCallOutput
import com.openai.models.responses.ResponseFunctionToolCallItem
import com.openai.models.responses.ResponseFunctionToolCallOutputItem
import com.openai.models.responses.ResponseFunctionWebSearch
import com.openai.models.responses.ResponseInputMessageItem
import com.openai.models.responses.ResponseItem
import com.openai.models.responses.ResponseOutputMessage
import com.openai.models.responses.ResponseReasoningDeadline
import com.openai.models.responses.ResponseReasoningItem
import com.openai.models.responses.ResponseToolSearchCall
import com.openai.models.responses.ResponseToolSearchOutputItem
import com.openai.models.responses.ResponseVideoMetadataCall
import com.openai.models.responses.ResponseVideoMetadataCallOutput
import com.openai.models.responses.ResponseVideoReadCall
import com.openai.models.responses.ResponseVideoReadCallOutput
import com.openai.services.async.responses.InputItemServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor

/** @see InputItemServiceAsync.list */
class InputItemListPageAsync
private constructor(
    private val service: InputItemServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: InputItemListParams,
    private val response: ResponseItemList,
) : PageAsync<ResponseItem> {

    /** @see ResponseItemList.data */
    fun data() = response.data()

    fun dataOrThrow(): List<ResponseItem> =
        data().orElseGet { response._data().getRequired("data") }

    fun _data() = response._data()

    /** @see ResponseItemList.hasMore */
    fun hasMore() = response.hasMore()

    fun hasMoreOrThrow(): Boolean =
        hasMore().orElseGet { response._hasMore().getRequired("has_more") }

    fun _hasMore() = response._hasMore()

    override fun items(): List<ResponseItem> = data().orElseGet { emptyList() }

    override fun hasNextPage(): Boolean = hasMore().orElse(true) && items().isNotEmpty()

    fun nextPageParams(): InputItemListParams {
        val envelopeCursor = response._lastId().getOptional("last_id")
        if (envelopeCursor.isPresent) {
            return params.toBuilder().after(envelopeCursor).build()
        }
        return params
            .toBuilder()
            .after(
                items()
                    .last()
                    .accept(
                        object : ResponseItem.Visitor<Optional<String>> {
                            override fun visitResponseInputMessageItem(
                                responseInputMessageItem: ResponseInputMessageItem
                            ): Optional<String> = responseInputMessageItem._id().getOptional("id")

                            override fun visitResponseOutputMessage(
                                responseOutputMessage: ResponseOutputMessage
                            ): Optional<String> = responseOutputMessage._id().getOptional("id")

                            override fun visitFileSearchCall(
                                fileSearchCall: ResponseFileSearchToolCall
                            ): Optional<String> = fileSearchCall._id().getOptional("id")

                            override fun visitComputerCall(
                                computerCall: ResponseComputerToolCall
                            ): Optional<String> = computerCall._id().getOptional("id")

                            override fun visitComputerCallOutput(
                                computerCallOutput: ResponseComputerToolCallOutputItem
                            ): Optional<String> = computerCallOutput._id().getOptional("id")

                            override fun visitWebSearchCall(
                                webSearchCall: ResponseFunctionWebSearch
                            ): Optional<String> = webSearchCall._id().getOptional("id")

                            override fun visitFunctionCall(
                                functionCall: ResponseFunctionToolCallItem
                            ): Optional<String> = functionCall._id().getOptional("id")

                            override fun visitFunctionCallOutput(
                                functionCallOutput: ResponseFunctionToolCallOutputItem
                            ): Optional<String> = functionCallOutput._id().getOptional("id")

                            override fun visitToolSearchCall(
                                toolSearchCall: ResponseToolSearchCall
                            ): Optional<String> = toolSearchCall._id().getOptional("id")

                            override fun visitToolSearchOutput(
                                toolSearchOutput: ResponseToolSearchOutputItem
                            ): Optional<String> = toolSearchOutput._id().getOptional("id")

                            override fun visitAdditionalTools(
                                additionalTools: ResponseItem.AdditionalTools
                            ): Optional<String> = additionalTools._id().getOptional("id")

                            override fun visitConfigurationUpdate(
                                configurationUpdate: ResponseConfigurationUpdateItem
                            ): Optional<String> = configurationUpdate._id().getOptional("id")

                            override fun visitReasoning(
                                reasoning: ResponseReasoningItem
                            ): Optional<String> = reasoning._id().getOptional("id")

                            override fun visitReasoningDeadline(
                                reasoningDeadline: ResponseReasoningDeadline
                            ): Optional<String> = reasoningDeadline._id().getOptional("id")

                            override fun visitCurrentTimeReminder(
                                currentTimeReminder: ResponseCurrentTimeReminder
                            ): Optional<String> = currentTimeReminder._id().getOptional("id")

                            override fun visitClockCall(
                                clockCall: ResponseClockCall
                            ): Optional<String> = clockCall._id().getOptional("id")

                            override fun visitClockCallOutput(
                                clockCallOutput: ResponseClockCallOutput
                            ): Optional<String> = clockCallOutput._id().getOptional("id")

                            override fun visitProgram(
                                program: ResponseItem.Program
                            ): Optional<String> = program._id().getOptional("id")

                            override fun visitProgramOutput(
                                programOutput: ResponseItem.ProgramOutput
                            ): Optional<String> = programOutput._id().getOptional("id")

                            override fun visitCompaction(
                                compaction: ResponseCompactionItem
                            ): Optional<String> = compaction._id().getOptional("id")

                            override fun visitImageGenerationCall(
                                imageGenerationCall: ResponseItem.ImageGenerationCall
                            ): Optional<String> = imageGenerationCall._id().getOptional("id")

                            override fun visitCodeInterpreterCall(
                                codeInterpreterCall: ResponseCodeInterpreterToolCall
                            ): Optional<String> = codeInterpreterCall._id().getOptional("id")

                            override fun visitLocalShellCall(
                                localShellCall: ResponseItem.LocalShellCall
                            ): Optional<String> = localShellCall._id().getOptional("id")

                            override fun visitLocalShellCallOutput(
                                localShellCallOutput: ResponseItem.LocalShellCallOutput
                            ): Optional<String> = localShellCallOutput._id().getOptional("id")

                            override fun visitShellCall(
                                shellCall: ResponseFunctionShellToolCall
                            ): Optional<String> = shellCall._id().getOptional("id")

                            override fun visitShellCallOutput(
                                shellCallOutput: ResponseFunctionShellToolCallOutput
                            ): Optional<String> = shellCallOutput._id().getOptional("id")

                            override fun visitApplyPatchCall(
                                applyPatchCall: ResponseApplyPatchToolCall
                            ): Optional<String> = applyPatchCall._id().getOptional("id")

                            override fun visitApplyPatchCallOutput(
                                applyPatchCallOutput: ResponseApplyPatchToolCallOutput
                            ): Optional<String> = applyPatchCallOutput._id().getOptional("id")

                            override fun visitMcpListTools(
                                mcpListTools: ResponseItem.McpListTools
                            ): Optional<String> = mcpListTools._id().getOptional("id")

                            override fun visitMcpApprovalRequest(
                                mcpApprovalRequest: ResponseItem.McpApprovalRequest
                            ): Optional<String> = mcpApprovalRequest._id().getOptional("id")

                            override fun visitMcpApprovalResponse(
                                mcpApprovalResponse: ResponseItem.McpApprovalResponse
                            ): Optional<String> = mcpApprovalResponse._id().getOptional("id")

                            override fun visitMcpCall(
                                mcpCall: ResponseItem.McpCall
                            ): Optional<String> = mcpCall._id().getOptional("id")

                            override fun visitCustomToolCall(
                                customToolCall: ResponseCustomToolCallItem
                            ): Optional<String> = customToolCall._id().getOptional("id")

                            override fun visitCustomToolCallOutput(
                                customToolCallOutput: ResponseCustomToolCallOutputItem
                            ): Optional<String> = customToolCallOutput._id().getOptional("id")

                            override fun visitVideoMetadataCall(
                                videoMetadataCall: ResponseVideoMetadataCall
                            ): Optional<String> = videoMetadataCall._id().getOptional("id")

                            override fun visitVideoReadCall(
                                videoReadCall: ResponseVideoReadCall
                            ): Optional<String> = videoReadCall._id().getOptional("id")

                            override fun visitVideoMetadataCallOutput(
                                videoMetadataCallOutput: ResponseVideoMetadataCallOutput
                            ): Optional<String> = videoMetadataCallOutput._id().getOptional("id")

                            override fun visitVideoReadCallOutput(
                                videoReadCallOutput: ResponseVideoReadCallOutput
                            ): Optional<String> = videoReadCallOutput._id().getOptional("id")
                        }
                    )
            )
            .build()
    }

    override fun nextPage(): CompletableFuture<InputItemListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<ResponseItem> = AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): InputItemListParams = params

    /** The response that this page was parsed from. */
    fun response(): ResponseItemList = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [InputItemListPageAsync].
         *
         * The following fields are required:
         * ```java
         * .service()
         * .streamHandlerExecutor()
         * .params()
         * .response()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [InputItemListPageAsync]. */
    class Builder internal constructor() {

        private var service: InputItemServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: InputItemListParams? = null
        private var response: ResponseItemList? = null

        @JvmSynthetic
        internal fun from(inputItemListPageAsync: InputItemListPageAsync) = apply {
            service = inputItemListPageAsync.service
            streamHandlerExecutor = inputItemListPageAsync.streamHandlerExecutor
            params = inputItemListPageAsync.params
            response = inputItemListPageAsync.response
        }

        fun service(service: InputItemServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: InputItemListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: ResponseItemList) = apply { this.response = response }

        /**
         * Returns an immutable instance of [InputItemListPageAsync].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .service()
         * .streamHandlerExecutor()
         * .params()
         * .response()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): InputItemListPageAsync =
            InputItemListPageAsync(
                checkRequired("service", service),
                checkRequired("streamHandlerExecutor", streamHandlerExecutor),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is InputItemListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "InputItemListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
