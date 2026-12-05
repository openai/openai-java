// File generated from our OpenAPI spec by Castiron. See CONTRIBUTING.md for details.

package com.openai.models.beta.agents.memorystores.notes

import com.openai.core.AutoPager
import com.openai.core.Page
import com.openai.core.checkRequired
import com.openai.services.blocking.beta.agents.memorystores.NoteService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see NoteService.list */
class NoteListPage
private constructor(
    private val service: NoteService,
    private val params: NoteListParams,
    private val response: NoteListPageResponse,
) : Page<MemoryNoteMetadata> {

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

    override fun nextPage(): NoteListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<MemoryNoteMetadata> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): NoteListParams = params

    /** The response that this page was parsed from. */
    fun response(): NoteListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [NoteListPage].
         *
         * The following fields are required:
         * ```java
         * .service()
         * .params()
         * .response()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [NoteListPage]. */
    class Builder internal constructor() {

        private var service: NoteService? = null
        private var params: NoteListParams? = null
        private var response: NoteListPageResponse? = null

        @JvmSynthetic
        internal fun from(noteListPage: NoteListPage) = apply {
            service = noteListPage.service
            params = noteListPage.params
            response = noteListPage.response
        }

        fun service(service: NoteService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: NoteListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: NoteListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [NoteListPage].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .service()
         * .params()
         * .response()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): NoteListPage =
            NoteListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is NoteListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() = "NoteListPage{service=$service, params=$params, response=$response}"
}
