// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.memorystores.notes

import com.openai.core.AutoPagerAsync
import com.openai.core.PageAsync
import com.openai.core.checkRequired
import com.openai.services.async.beta.agents.memorystores.NoteServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see NoteServiceAsync.list */
class NoteListPageAsync
private constructor(
    private val service: NoteServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: NoteListParams,
    private val response: NoteListPageResponse,
) : PageAsync<MemoryNoteMetadata> {

    /**
     * Delegates to [NoteListPageResponse], but gracefully handles missing data.
     *
     * @see NoteListPageResponse.data
     */
    fun data(): List<MemoryNoteMetadata> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [NoteListPageResponse], but gracefully handles missing data.
     *
     * @see NoteListPageResponse.hasMore
     */
    fun hasMore(): Optional<Boolean> = response._hasMore().getOptional("has_more")

    override fun items(): List<MemoryNoteMetadata> = data()

    override fun hasNextPage(): Boolean = hasMore().orElse(true) && items().isNotEmpty()

    fun nextPageParams(): NoteListParams =
        params.toBuilder().after(items().last()._id().getOptional("id")).build()

    override fun nextPage(): CompletableFuture<NoteListPageAsync> = service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<MemoryNoteMetadata> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): NoteListParams = params

    /** The response that this page was parsed from. */
    fun response(): NoteListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [NoteListPageAsync].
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

    /** A builder for [NoteListPageAsync]. */
    class Builder internal constructor() {

        private var service: NoteServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: NoteListParams? = null
        private var response: NoteListPageResponse? = null

        @JvmSynthetic
        internal fun from(noteListPageAsync: NoteListPageAsync) = apply {
            service = noteListPageAsync.service
            streamHandlerExecutor = noteListPageAsync.streamHandlerExecutor
            params = noteListPageAsync.params
            response = noteListPageAsync.response
        }

        fun service(service: NoteServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: NoteListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: NoteListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [NoteListPageAsync].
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
        fun build(): NoteListPageAsync =
            NoteListPageAsync(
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

        return other is NoteListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "NoteListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
