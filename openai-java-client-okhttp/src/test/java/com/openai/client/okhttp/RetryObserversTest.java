package com.openai.client.okhttp;

import static org.assertj.core.api.Assertions.assertThat;

import com.openai.client.OpenAIClientAsync;
import com.openai.core.CallFinishedEvent;
import com.openai.core.RequestOptions;
import com.openai.core.RetryEvent;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import org.junit.jupiter.api.Test;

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
}
