package com.openai.client.okhttp;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import com.openai.client.OpenAIClient;
import com.openai.client.OpenAIClientAsync;
import com.openai.core.CallFinishedEvent;
import com.openai.core.RequestOptions;
import com.openai.core.RetryEvent;
import com.openai.errors.OpenAIServiceException;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class RetryObserversTest {
    @Test
    void sharedConsumerAndPerRequestOverrides() throws Exception {
        try (MockWebServer server = new MockWebServer()) {
            for (int i = 0; i < 2; i++) {
                server.enqueue(new MockResponse()
                        .setResponseCode(429)
                        .setHeader("retry-after-ms", "1")
                        .setHeader("x-request-id", "req_retry"));
                server.enqueue(new MockResponse()
                        .setHeader("Content-Type", "application/json")
                        .setBody("{\"object\":\"list\",\"data\":[]}"));
            }
            List<Object> events = new CopyOnWriteArrayList<>();
            Consumer<Object> record = events::add;
            OpenAIClientAsync client = OpenAIOkHttpClientAsync.builder()
                    .baseUrl(server.url("/v1").toString())
                    .apiKey("fake-local-key")
                    .maxRetries(1)
                    .onRetry(record)
                    .onCallFinished(record)
                    .build();
            try {
                client.models().list().get(30, TimeUnit.SECONDS);
                assertThat(events).hasSize(2);
                RetryEvent retry = (RetryEvent) events.get(0);
                CallFinishedEvent finished = (CallFinishedEvent) events.get(1);
                assertThat(retry.callId()).isEqualTo(finished.callId());
                assertThat(retry.statusCode()).contains(429);
                assertThat(retry.requestId()).contains("req_retry");
                assertThat(retry.serverDelay()).contains(Duration.ofMillis(1));
                assertThat(finished.outcome()).isEqualTo(CallFinishedEvent.Outcome.SUCCESS);
                assertThat(finished.attemptsSent()).isEqualTo(2);
                assertThat(finished.retriesSent()).isEqualTo(1);

                List<CallFinishedEvent> summaries = new CopyOnWriteArrayList<>();
                RequestOptions options = RequestOptions.builder()
                        .onRetry(null)
                        .onCallFinished(summaries::add)
                        .build();
                client.models().list(options).get(30, TimeUnit.SECONDS);
                assertThat(events).hasSize(2);
                assertThat(summaries).hasSize(1);
                assertThat(summaries.get(0).callId()).isNotEqualTo(finished.callId());
                assertThat(server.getRequestCount()).isEqualTo(4);
            } finally {
                client.close();
            }
        }
    }

    @ParameterizedTest
    @CsvSource({"false,0", "true,0", "false,2147483648", "true,2147483648"})
    void retryAfterCannotOverrideStopOn503(boolean async, String delay) throws Exception {
        try (MockWebServer server = new MockWebServer()) {
            server.enqueue(new MockResponse()
                    .setResponseCode(503)
                    .setHeader("X-Should-Retry", "false")
                    .setHeader("Retry-After", delay)
                    .setHeader("X-Request-Id", "req_stop")
                    .setHeader("Content-Type", "application/json")
                    .setBody("{\"error\":{\"message\":\"stopped\"}}"));
            server.enqueue(new MockResponse().setBody("{\"object\":\"list\",\"data\":[]}"));
            List<Object> events = new CopyOnWriteArrayList<>();
            OpenAIClient client = OpenAIOkHttpClient.builder()
                    .baseUrl(server.url("/v1").toString())
                    .apiKey("fake-local-key")
                    .maxRetries(1)
                    .onRetry(events::add)
                    .onCallFinished(events::add)
                    .build();
            try {
                Throwable failure = catchThrowable(() -> {
                    if (async) {
                        client.async().models().list().get(10, TimeUnit.SECONDS);
                    } else {
                        client.models().list();
                    }
                });
                assertThat(server.getRequestCount()).isOne();
                assertThat(failure).isInstanceOf(async ? ExecutionException.class : OpenAIServiceException.class);
                OpenAIServiceException error = (OpenAIServiceException) (async ? failure.getCause() : failure);
                assertThat(error.statusCode()).isEqualTo(503);
                assertThat(error.requestId()).contains("req_stop");
                assertThat(error.headers().get().values("Retry-After")).containsExactly(delay);
                assertThat(error).hasMessageContaining("stopped");
                assertThat(events).hasSize(1);
                CallFinishedEvent finished = (CallFinishedEvent) events.get(0);
                assertThat(finished.attemptsSent()).isOne();
                assertThat(finished.outcome()).isEqualTo(CallFinishedEvent.Outcome.ERROR);
                assertThat(finished.requestId()).contains("req_stop");
            } finally {
                client.close();
            }
        }
    }

    @Test
    void sdkOwnsZeroDelayRetryOn503() throws Exception {
        try (MockWebServer server = new MockWebServer()) {
            server.enqueue(new MockResponse().setResponseCode(503).setHeader("Retry-After", "0"));
            server.enqueue(new MockResponse()
                    .setHeader("Content-Type", "application/json")
                    .setBody("{\"object\":\"list\",\"data\":[]}"));
            List<Object> events = new CopyOnWriteArrayList<>();
            OpenAIClient client = OpenAIOkHttpClient.builder()
                    .baseUrl(server.url("/v1").toString())
                    .apiKey("fake-local-key")
                    .maxRetries(1)
                    .onRetry(events::add)
                    .onCallFinished(events::add)
                    .build();
            try {
                client.models().list();
                assertThat(server.getRequestCount()).isEqualTo(2);
                assertThat(server.takeRequest().getHeader("X-Stainless-Retry-Count"))
                        .isEqualTo("0");
                assertThat(server.takeRequest().getHeader("X-Stainless-Retry-Count"))
                        .isEqualTo("1");
                assertThat(events).hasSize(2);
                RetryEvent retry = (RetryEvent) events.get(0);
                assertThat(retry.statusCode()).contains(503);
                assertThat(retry.serverDelay()).contains(Duration.ZERO);
                assertThat(((CallFinishedEvent) events.get(1)).attemptsSent()).isEqualTo(2);
            } finally {
                client.close();
            }
        }
    }
}
