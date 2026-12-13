package com.openai.client.okhttp

import com.github.tomakehurst.wiremock.client.WireMock.aResponse
import com.github.tomakehurst.wiremock.client.WireMock.get
import com.github.tomakehurst.wiremock.junit5.WireMockRuntimeInfo
import com.github.tomakehurst.wiremock.junit5.WireMockTest
import com.openai.core.RetryEvent
import com.openai.core.Timeout
import com.openai.errors.OpenAIIoException
import java.time.Duration
import java.util.concurrent.CompletionException
import java.util.concurrent.CopyOnWriteArrayList
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.parallel.ResourceLock
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

@WireMockTest
@ResourceLock("https://github.com/wiremock/wiremock/issues/169")
internal class RetryTimeoutTest {
    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun requestTimeoutBeforeHeadersIsReportedAsTimeout(
        async: Boolean,
        server: WireMockRuntimeInfo,
    ) {
        server.wireMock.register(get("/models").willReturn(aResponse().withFixedDelay(3000)))
        val reasons = CopyOnWriteArrayList<RetryEvent.Reason>()
        val client =
            OpenAIOkHttpClient.builder()
                .baseUrl(server.httpBaseUrl)
                .apiKey("fake-local-key")
                .timeout(
                    Timeout.builder()
                        .request(Duration.ofMillis(250))
                        .read(Duration.ofSeconds(10))
                        .build()
                )
                .maxRetries(1)
                .onRetry { reasons.add(it.reason) }
                .build()
        try {
            if (async) {
                val failure =
                    assertThrows<CompletionException> { client.async().models().list().join() }
                assertThat(failure.cause).isInstanceOf(OpenAIIoException::class.java)
            } else {
                assertThrows<OpenAIIoException> { client.models().list() }
            }
            assertThat(reasons).containsExactly(RetryEvent.Reason.TIMEOUT)
        } finally {
            client.close()
        }
    }
}
