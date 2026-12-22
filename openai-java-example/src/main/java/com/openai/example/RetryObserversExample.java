package com.openai.example;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.core.RequestOptions;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.concurrent.atomic.AtomicInteger;

/** Exercises the real HTTP retry loop on localhost. No credentials or external requests needed. */
public final class RetryObserversExample {
    private RetryObserversExample() {}

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        AtomicInteger sends = new AtomicInteger();
        server.createContext("/v1/models", exchange -> {
            int attempt = sends.incrementAndGet();
            int status = attempt == 1 ? 429 : attempt == 2 ? 503 : 200;
            String json = status == 200 ? "{\"object\":\"list\",\"data\":[]}" : "{\"error\":{\"message\":\"retry\"}}";
            byte[] body = json.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.getResponseHeaders().set("x-request-id", "req_" + attempt);
            if (status != 200) {
                exchange.getResponseHeaders().set("retry-after-ms", "25");
            }
            exchange.sendResponseHeaders(status, body.length);
            try (var output = exchange.getResponseBody()) {
                output.write(body);
            }
        });
        server.start();
        try {
            OpenAIClient client = OpenAIOkHttpClient.builder()
                    .baseUrl("http://127.0.0.1:" + server.getAddress().getPort() + "/v1")
                    .apiKey("fake-local-key")
                    .onRetry(event -> System.out.printf(
                            "%s %s, attempt %d in %d ms (%s)%n",
                            event.callId(),
                            event.statusCode()
                                    .map(status -> "HTTP " + status)
                                    .orElseGet(() -> event.reason().name()),
                            event.nextAttempt(),
                            event.plannedDelay().toMillis(),
                            event.delaySource()))
                    .onCallFinished(event -> System.out.printf(
                            "%s %s, %d sends, %d retries, waited %d ms, elapsed %d ms%n",
                            event.callId(),
                            event.outcome(),
                            event.attemptsSent(),
                            event.retriesSent(),
                            event.totalWait().toMillis(),
                            event.elapsed().toMillis()))
                    .build();
            try {
                client.models()
                        .list(RequestOptions.builder()
                                .retryDeadline(Instant.now().plusSeconds(10))
                                .build());
            } finally {
                client.close();
            }
        } finally {
            server.stop(0);
        }
    }
}
