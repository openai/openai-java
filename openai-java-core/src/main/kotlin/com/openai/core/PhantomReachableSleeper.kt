package com.openai.core

import java.time.Duration
import java.util.concurrent.CompletableFuture

/** Keep custom sleepers in control of their own clocks. */
@JvmSynthetic
internal fun Sleeper.sleepAsyncUntil(
    duration: Duration,
    notBeforeNanos: Long,
): CompletableFuture<Void> =
    when (this) {
        is DefaultSleeper -> sleepAsync(duration, notBeforeNanos)
        is PhantomReachableSleeper -> sleepAsync(duration, notBeforeNanos)
        else -> sleepAsync(duration)
    }

/**
 * A delegating wrapper around a [Sleeper] that closes it once it's only phantom reachable.
 *
 * This class ensures the [Sleeper] is closed even if the user forgets to do it.
 */
internal class PhantomReachableSleeper(private val sleeper: Sleeper) : Sleeper {

    private val cleanup: AutoCloseable

    init {
        cleanup = registerPhantomCleanup(this, sleeper::close)
    }

    override fun sleep(duration: Duration) = sleeper.sleep(duration)

    override fun sleepAsync(duration: Duration): CompletableFuture<Void> =
        sleeper.sleepAsync(duration)

    internal fun sleepAsync(duration: Duration, notBeforeNanos: Long): CompletableFuture<Void> =
        sleeper.sleepAsyncUntil(duration, notBeforeNanos)

    override fun close() = cleanup.close()
}
