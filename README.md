# OpenAI Java API Library

<!-- These URLs intentionally omit versions and stay outside Release Please markers so they track the latest release. -->
[![Maven Central](https://img.shields.io/maven-central/v/com.openai/openai-java)](https://central.sonatype.com/artifact/com.openai/openai-java)
[![javadoc](https://javadoc.io/badge2/com.openai/openai-java/javadoc.svg)](https://javadoc.io/doc/com.openai/openai-java)

The OpenAI Java SDK provides convenient access to the [OpenAI REST API](https://platform.openai.com/docs) from applications written in Java.

The REST API documentation can be found on [platform.openai.com](https://platform.openai.com/docs). Javadocs are available on [javadoc.io](https://javadoc.io/doc/com.openai/openai-java).

## Installation

<!-- x-release-please-start-version -->

### Gradle

```kotlin
implementation("com.openai:openai-java:5.10.0")
```

### Maven

```xml
<dependency>
  <groupId>com.openai</groupId>
  <artifactId>openai-java</artifactId>
  <version>5.10.0</version>
</dependency>
```

<!-- x-release-please-end -->

### Responses-only installation (v5)

Applications that use only the stable Responses API can depend on `com.openai:openai-java-responses`
and construct a client with `com.openai.responses.okhttp.OpenAIResponsesOkHttpClient.fromEnv()`.
Use the same dependency for a [custom HTTP transport](docs/v5-migration/v5-responses-package.md#custom-transport).
See the [Responses installation and module-path guide](docs/v5-migration/v5-responses-package.md).

## Requirements

The framework-neutral SDK artifacts require Java 8 or later. Runtime floors and lifecycle states
are declared per artifact in the [Java version support policy](docs/version-support-policy.md).

### Local development

Before building the repository, check that the local environment uses the development JDK declared
by `build.jdk` in `gradle/version-support.properties`, then run lint:

```sh
./scripts/check-env
./scripts/lint
```

See [CONTRIBUTING.md](CONTRIBUTING.md) for the complete development workflow.

## Usage

> [!TIP]
> See the [`openai-java-example`](openai-java-example/src/main/java/com/openai/example) directory for complete and runnable examples!

The primary API for interacting with OpenAI models is the [Responses API](https://platform.openai.com/docs/api-reference/responses). You can generate text from the model with the code below.

```java
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.ChatModel;
import com.openai.models.responses.Response;
import com.openai.models.responses.ResponseCreateParams;

// Configures using the `OPENAI_API_KEY`, `OPENAI_ORG_ID` and `OPENAI_PROJECT_ID` environment variables
OpenAIClient client = OpenAIOkHttpClient.fromEnv();

ResponseCreateParams params = ResponseCreateParams.builder()
        .input("Say this is a test")
        .model(ChatModel.GPT_6_2_SOL)
        .build();
Response response = client.responses().create(params);
```

## Amazon Bedrock

Use the optional `openai-java-bedrock` artifact to call OpenAI-compatible APIs on Amazon Bedrock
with normal AWS credentials:

<!-- x-release-please-start-version -->

```kotlin
implementation("com.openai:openai-java-bedrock:5.10.0")
```

<!-- x-release-please-end -->

```java
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.BedrockOpenAIOkHttpClient;

// Uses the standard AWS credential chain, including environment credentials,
// ~/.aws/credentials, AWS_PROFILE, workload roles, and instance metadata.
OpenAIClient client = BedrockOpenAIOkHttpClient.builder()
        .awsRegion("us-east-1")
        .build();
```

Requests are signed with fresh AWS credentials on every attempt. Existing
`AWS_BEARER_TOKEN_BEDROCK` bearer credentials remain supported as a compatibility fallback. See
the [Amazon Bedrock guide](bedrock.md) for named profiles, temporary credentials, custom credential
providers, async streaming, precedence rules, and security guidance.

## Client configuration

Configure the client using system properties or environment variables:

```java
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;

// Configures using the `openai.apiKey`, `openai.adminKey`, `openai.orgId`, `openai.projectId`, `openai.webhookSecret` and `openai.baseUrl` system properties
// Or configures using the `OPENAI_API_KEY`, `OPENAI_ADMIN_KEY`, `OPENAI_ORG_ID`, `OPENAI_PROJECT_ID`, `OPENAI_WEBHOOK_SECRET` and `OPENAI_BASE_URL` environment variables
OpenAIClient client = OpenAIOkHttpClient.fromEnv();
```

Or manually:

```java
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;

OpenAIClient client = OpenAIOkHttpClient.builder()
    .apiKey("My API Key")
    .adminApiKey("My Admin API Key")
    .build();
```

Or using a combination of the two approaches:

```java
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;

OpenAIClient client = OpenAIOkHttpClient.builder()
    // Configures using the `openai.apiKey`, `openai.adminKey`, `openai.orgId`, `openai.projectId`, `openai.webhookSecret` and `openai.baseUrl` system properties
    // Or configures using the `OPENAI_API_KEY`, `OPENAI_ADMIN_KEY`, `OPENAI_ORG_ID`, `OPENAI_PROJECT_ID`, `OPENAI_WEBHOOK_SECRET` and `OPENAI_BASE_URL` environment variables
    .fromEnv()
    .apiKey("My API Key")
    .build();
```

See this table for the available options:

| Setter          | System property        | Environment variable    | Required | Default value                 |
| --------------- | ---------------------- | ----------------------- | -------- | ----------------------------- |
| `apiKey`        | `openai.apiKey`        | `OPENAI_API_KEY`        | false    | -                             |
| `adminApiKey`   | `openai.adminKey`      | `OPENAI_ADMIN_KEY`      | false    | -                             |
| `organization`  | `openai.orgId`         | `OPENAI_ORG_ID`         | false    | -                             |
| `project`       | `openai.projectId`     | `OPENAI_PROJECT_ID`     | false    | -                             |
| `webhookSecret` | `openai.webhookSecret` | `OPENAI_WEBHOOK_SECRET` | false    | -                             |
| `baseUrl`       | `openai.baseUrl`       | `OPENAI_BASE_URL`       | true     | `"https://api.openai.com/v1"` |

System properties take precedence over environment variables.

> [!TIP]
> Don't create more than one client in the same application. Each client has a connection pool and
> thread pools, which are more efficient to share between requests.

### Modifying configuration

To temporarily use a modified client configuration, while reusing the same connection and thread pools, call `withOptions()` on any client or service:

```java
import com.openai.client.OpenAIClient;

OpenAIClient clientWithOptions = client.withOptions(optionsBuilder -> {
    optionsBuilder.baseUrl("https://example.com");
    optionsBuilder.maxRetries(42);
});
```

The `withOptions()` method does not affect the original client or service.

### Workload identity authentication

Workload identity authentication allows applications running in cloud environments (Kubernetes, Azure, GCP) to authenticate using short-lived tokens issued by the cloud provider, instead of long-lived API keys.

#### Basic setup

```java
import com.openai.auth.*;
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;

SubjectTokenProvider provider = K8sServiceAccountTokenProvider.builder().build();

WorkloadIdentity workloadIdentity = WorkloadIdentity.builder()
    .identityProviderId("your-identity-provider-id")
    .serviceAccountId("your-service-account-id")
    .provider(provider)
    .build();

OpenAIClient client = OpenAIOkHttpClient.builder()
    .workloadIdentity(workloadIdentity)
    .build();
```

#### X.509 client certificate authentication

Applications with a client certificate can exchange that certificate directly for short-lived
OpenAI access tokens without providing a JWT or implementing `SubjectTokenProvider`:

```java
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.client.okhttp.X509Transport;
import com.openai.client.okhttp.X509WorkloadIdentity;
import java.time.Duration;
import javax.net.ssl.X509ExtendedKeyManager;
import javax.net.ssl.X509TrustManager;

X509ExtendedKeyManager keyManager = /* load your PKCS#12 key manager */;
X509TrustManager trustManager = /* load your trusted server roots */;

X509Transport transport = X509Transport.builder()
    .keyManager(keyManager)
    .certificateAlias("client-certificate")
    .trustManager(trustManager)
    .build();

X509WorkloadIdentity identity = X509WorkloadIdentity.builder()
    .identityProviderId("your-identity-provider-id")
    .serviceAccountId("your-service-account-id")
    .transport(transport)
    .refreshBuffer(Duration.ofMinutes(10)) // Optional; defaults to 20 minutes.
    .build();

OpenAIClient client = OpenAIOkHttpClient.builder()
    .x509WorkloadIdentity(identity)
    .build();
```

`OpenAIOkHttpClientAsync.builder()` supports the same `x509WorkloadIdentity` option. Tokens are
obtained lazily, cached, and refreshed before expiration. Both the token exchange and API requests
use the configured fixed certificate alias, isolated direct mutual-TLS connections, and native
hostname verification; redirects and custom transport settings are not supported. Close the SDK
client to release both connection pools. For a complete compilable PKCS#12 setup, see
[`X509WorkloadIdentityExample`](openai-java-example/src/main/java/com/openai/example/X509WorkloadIdentityExample.java).

#### Kubernetes service account token provider

```java
// Use default token path (/var/run/secrets/kubernetes.io/serviceaccount/token)
SubjectTokenProvider provider = K8sServiceAccountTokenProvider.builder().build();
```

```java
// Or specify a custom token path
SubjectTokenProvider provider = K8sServiceAccountTokenProvider.builder()
    .tokenPath("/custom/path/to/token")
    .build();
```

#### Azure Managed Identity provider

```java
import com.openai.auth.*;

// Use defaults (resource: https://management.azure.com/, api-version: 2018-02-01)
SubjectTokenProvider provider = AzureManagedIdentityTokenProvider.builder()
    .build();
```

```java
import com.openai.auth.*;

// Or customize
SubjectTokenProvider provider = AzureManagedIdentityTokenProvider.builder()
    .resource("https://management.azure.com/")
    .apiVersion("2018-02-01")
    .build();
```

#### GCP ID token provider

```java
import com.openai.auth.*;

SubjectTokenProvider provider = GcpIdTokenProvider.builder()
    .build();
```

```java
import com.openai.auth.*;

// Or customize the audience
SubjectTokenProvider provider = GcpIdTokenProvider.builder()
    .audience("https://api.openai.com/v1")
    .build();
```

## Requests and responses

To send a request to the OpenAI API, build an instance of some `Params` class and pass it to the corresponding client method. When the response is received, it will be deserialized into an instance of a Java class.

For example, `client.responses().create(...)` takes a `ResponseCreateParams` and returns a `Response`.

## Immutability

Each class in the SDK has an associated [builder](https://blogs.oracle.com/javamagazine/post/exploring-joshua-blochs-builder-design-pattern-in-java) or factory method for constructing it.

Each class is [immutable](https://docs.oracle.com/javase/tutorial/essential/concurrency/immutable.html) once constructed. If the class has an associated builder, then it has a `toBuilder()` method, which can be used to convert it back to a builder for making a modified copy.

Because each class is immutable, builder modification will _never_ affect already built class instances.

## Asynchronous execution

The default client is synchronous. To switch to asynchronous execution, call the `async()` method:

```java
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.ChatModel;
import com.openai.models.responses.Response;
import com.openai.models.responses.ResponseCreateParams;
import java.util.concurrent.CompletableFuture;

// Configures using the `openai.apiKey`, `openai.adminKey`, `openai.orgId`, `openai.projectId`, `openai.webhookSecret` and `openai.baseUrl` system properties
// Or configures using the `OPENAI_API_KEY`, `OPENAI_ADMIN_KEY`, `OPENAI_ORG_ID`, `OPENAI_PROJECT_ID`, `OPENAI_WEBHOOK_SECRET` and `OPENAI_BASE_URL` environment variables
OpenAIClient client = OpenAIOkHttpClient.fromEnv();

ResponseCreateParams params = ResponseCreateParams.builder()
    .input("Say this is a test")
    .model(ChatModel.GPT_6_2_SOL)
    .build();
CompletableFuture<Response> response = client.async().responses().create(params);
```

Or create an asynchronous client from the beginning:

```java
import com.openai.client.OpenAIClientAsync;
import com.openai.client.okhttp.OpenAIOkHttpClientAsync;
import com.openai.models.ChatModel;
import com.openai.models.responses.Response;
import com.openai.models.responses.ResponseCreateParams;
import java.util.concurrent.CompletableFuture;

// Configures using the `openai.apiKey`, `openai.adminKey`, `openai.orgId`, `openai.projectId`, `openai.webhookSecret` and `openai.baseUrl` system properties
// Or configures using the `OPENAI_API_KEY`, `OPENAI_ADMIN_KEY`, `OPENAI_ORG_ID`, `OPENAI_PROJECT_ID`, `OPENAI_WEBHOOK_SECRET` and `OPENAI_BASE_URL` environment variables
OpenAIClientAsync client = OpenAIOkHttpClientAsync.fromEnv();

ResponseCreateParams params = ResponseCreateParams.builder()
    .input("Say this is a test")
    .model(ChatModel.GPT_6_2_SOL)
    .build();
CompletableFuture<Response> response = client.responses().create(params);
```

The asynchronous client supports the same options as the synchronous one, except most methods return `CompletableFuture`s.

## Streaming

The SDK defines methods that return response "chunk" streams, where each chunk can be individually processed as soon as it arrives instead of waiting on the full response. Streaming methods generally correspond to [SSE](https://developer.mozilla.org/en-US/docs/Web/API/Server-sent_events) or [JSONL](https://jsonlines.org) responses.

Some of these methods may have streaming and non-streaming variants, but a streaming method will always have a `Streaming` suffix in its name, even if it doesn't have a non-streaming variant.

These streaming methods return [`StreamResponse`](openai-java-core/src/main/kotlin/com/openai/core/http/StreamResponse.kt) for synchronous clients:

```java
import com.openai.core.http.StreamResponse;
import com.openai.models.responses.ResponseStreamEvent;

try (StreamResponse<ResponseStreamEvent> streamResponse = client.responses().createStreaming(params)) {
    streamResponse.stream().forEach(chunk -> {
        System.out.println(chunk);
    });
    System.out.println("No more chunks!");
}
```

Or [`AsyncStreamResponse`](openai-java-core/src/main/kotlin/com/openai/core/http/AsyncStreamResponse.kt) for asynchronous clients:

```java
import com.openai.core.http.AsyncStreamResponse;
import com.openai.models.responses.ResponseStreamEvent;
import java.util.Optional;

client.async().responses().createStreaming(params).subscribe(chunk -> {
    System.out.println(chunk);
});

// If you need to handle errors or completion of the stream
client.async().responses().createStreaming(params).subscribe(new AsyncStreamResponse.Handler<>() {
    @Override
    public void onNext(ResponseStreamEvent event) {
        System.out.println(event);
    }

    @Override
    public void onComplete(Optional<Throwable> error) {
        if (error.isPresent()) {
            System.out.println("Something went wrong!");
            throw new RuntimeException(error.get());
        } else {
            System.out.println("No more chunks!");
        }
    }
});

// Or use futures
client.async().responses().createStreaming(params)
    .subscribe(chunk -> {
        System.out.println(chunk);
    })
    .onCompleteFuture()
    .whenComplete((unused, error) -> {
        if (error != null) {
            System.out.println("Something went wrong!");
            throw new RuntimeException(error);
        } else {
            System.out.println("No more chunks!");
        }
    });
```

Async streaming uses a dedicated per-client cached thread pool [`Executor`](https://docs.oracle.com/javase/8/docs/api/java/util/concurrent/Executor.html) to stream without blocking the current thread. This default is suitable for most purposes.

To use a different `Executor`, configure the subscription using the `executor` parameter:

```java
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

Executor executor = Executors.newFixedThreadPool(4);
client.async().responses().createStreaming(params).subscribe(
    chunk -> System.out.println(chunk), executor
);
```

Or configure the client globally using the `streamHandlerExecutor` method:

```java
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import java.util.concurrent.Executors;

OpenAIClient client = OpenAIOkHttpClient.builder()
    .fromEnv()
    .streamHandlerExecutor(Executors.newFixedThreadPool(4))
    .build();
```

### Responses history normalization

Use [`ResponseInputItems`](docs/response-history.md) to convert previous response output into
typed input items for a locally managed conversation. It preserves reasoning and tool-call
relationships, removes known replay-only metadata, and leaves the source history unchanged.

```java
history.addAll(ResponseInputItems.toInputItems(response.outputOrThrow()));
```

### Streaming helpers

See [streaming accumulation and final results](docs/streaming-accumulation.md) for
finality, snapshots, cancellation, and error handling.

The SDK provides conveniences for streamed responses. A
[`ResponseAccumulator`](openai-java-core/src/main/kotlin/com/openai/helpers/ResponseAccumulator.kt)
can record the stream of response events as they are processed and accumulate a
[`Response`](openai-java-core/src/main/kotlin/com/openai/models/responses/Response.kt)
object similar to that which would have been returned by the non-streaming API.

For a synchronous response add a
[`Stream.peek()`](https://docs.oracle.com/javase/8/docs/api/java/util/stream/Stream.html#peek-java.util.function.Consumer-)
call to the stream pipeline to accumulate each event:

```java
import com.openai.core.http.StreamResponse;
import com.openai.helpers.ResponseAccumulator;
import com.openai.models.responses.Response;
import com.openai.models.responses.ResponseStreamEvent;

ResponseAccumulator responseAccumulator = ResponseAccumulator.create();

try (StreamResponse<ResponseStreamEvent> streamResponse =
        client.responses().createStreaming(createParams)) {
    streamResponse.stream()
            .peek(responseAccumulator::accumulate)
            .flatMap(event -> event.outputTextDelta().stream())
            .forEach(textEvent -> System.out.print(textEvent.deltaOrThrow()));
}

Response response = responseAccumulator.response();
```

For an asynchronous response, add the `ResponseAccumulator` to the `subscribe()` call:

```java
import com.openai.helpers.ResponseAccumulator;
import com.openai.models.responses.Response;

ResponseAccumulator responseAccumulator = ResponseAccumulator.create();

client.async().responses()
        .createStreaming(createParams)
        .subscribe(event -> responseAccumulator.accumulate(event)
                .outputTextDelta().ifPresent(textEvent -> System.out.print(textEvent.deltaOrThrow())))
        .onCompleteFuture()
        .join();

Response response = responseAccumulator.response();
```

## Structured outputs with JSON schemas

Open AI [Structured Outputs](https://platform.openai.com/docs/guides/structured-outputs)
is a feature that ensures that the model will always generate responses that adhere to a supplied
[JSON schema](https://json-schema.org/overview/what-is-jsonschema).

You can supply a JSON schema in the response text configuration or let the SDK derive one
from a Java class. The SDK converts the JSON response into an instance of that class.
See the [complete example](openai-java-example/src/main/java/com/openai/example/ResponsesStructuredOutputsExample.java).

Java classes can contain fields declared to be instances of other classes and can use collections
(see [Defining JSON schema properties](#defining-json-schema-properties) for more details):

```java
class Person {
    public String name;
    public int birthYear;
}

class Book {
    public String title;
    public Person author;
    public int publicationYear;
}

class BookList {
    public List<Book> books;
}
```

Pass the top-level class—`BookList` in this example—to `text(Class<T>)` when building the
parameters and then access an instance of `BookList` from the generated message content in the
response:

```java
import com.openai.models.ChatModel;
import com.openai.models.responses.ResponseCreateParams;
import com.openai.models.responses.StructuredResponseCreateParams;

StructuredResponseCreateParams<BookList> params = ResponseCreateParams.builder()
        .input("List some famous late twentieth century novels.")
        .model(ChatModel.GPT_6_2_SOL)
        .text(BookList.class)
        .build();

client.responses().create(params).outputOrThrow().stream()
        .flatMap(item -> item.message().stream())
        .flatMap(message -> message.contentOrThrow().stream())
        .flatMap(content -> content.outputText().stream())
        .flatMap(bookList -> bookList.books.stream())
        .forEach(book -> System.out.println(book.title + " by " + book.author.name));
```

You can start building the parameters with an instance of
[`ResponseCreateParams.Builder`](openai-java-core/src/main/kotlin/com/openai/models/responses/ResponseCreateParams.kt)
or
[`StructuredResponseCreateParams.Builder`](openai-java-core/src/main/kotlin/com/openai/models/responses/StructuredResponseCreateParams.kt).
If you start with the former (which allows for more compact code) the builder type will change to
the latter when `ResponseCreateParams.Builder.text(Class<T>)` is called.

If a field in a class is optional and does not require a defined value, you can represent this using
the [`java.util.Optional`](https://docs.oracle.com/javase/8/docs/api/java/util/Optional.html) class.
It is up to the AI model to decide whether to provide a value for that field or leave it empty.

```java
import java.util.Optional;

class Book {
    public String title;
    public Person author;
    public int publicationYear;
    public Optional<String> isbn;
}
```

Generic type information for fields is retained in the class's metadata, but _generic type erasure_
applies in other scopes. While, for example, a JSON schema defining an array of books can be derived
from the `BookList.books` field with type `List<Book>`, a valid JSON schema cannot be derived from a
local variable of that same type, so the following will _not_ work:

```java
List<Book> books = new ArrayList<>();

StructuredResponseCreateParams<List<Book>> params = ResponseCreateParams.builder()
        .text(books.getClass())
        // ...
        .build();
```

If an error occurs while converting a JSON response to an instance of a Java class, the error
message will include the JSON response to assist in diagnosis. For instance, if the response is
truncated, the JSON data will be incomplete and cannot be converted to a class instance. If your
JSON response may contain sensitive information, avoid logging it directly, or ensure that you
redact any sensitive details from the error message.

### Local JSON schema validation

Structured Outputs supports a
[subset](https://platform.openai.com/docs/guides/structured-outputs#supported-schemas) of the JSON
Schema language. Schemas are generated automatically from classes to align with this subset.
However, due to the inherent structure of the classes, the generated schema may still violate
certain OpenAI schema restrictions, such as exceeding the maximum nesting depth or utilizing
unsupported data types.

To facilitate compliance, the method `text(Class<T>)` performs a validation check on the
schema derived from the specified class. This validation ensures that all restrictions are adhered
to. If any issues are detected, an exception will be thrown, providing a detailed message outlining
the reasons for the validation failure.

- **Local Validation**: The validation process occurs locally, meaning no requests are sent to the
  remote AI model. If the schema passes local validation, it is likely to pass remote validation as
  well.
- **Remote Validation**: The remote AI model will conduct its own validation upon receiving the JSON
  schema in the request.
- **Version Compatibility**: There may be instances where local validation fails while remote
  validation succeeds. This can occur if the SDK version is outdated compared to the restrictions
  enforced by the remote AI model.
- **Disabling Local Validation**: If you encounter compatibility issues and wish to bypass local
  validation, you can disable it by passing
  [`JsonSchemaLocalValidation.NO`](openai-java-core/src/main/kotlin/com/openai/core/JsonSchemaLocalValidation.kt)
  to the `text(Class<T>, JsonSchemaLocalValidation)` method when building the parameters.
  (The default value for this parameter is `JsonSchemaLocalValidation.YES`.)

```java
import com.openai.core.JsonSchemaLocalValidation;
import com.openai.models.ChatModel;
import com.openai.models.responses.ResponseCreateParams;
import com.openai.models.responses.StructuredResponseCreateParams;

StructuredResponseCreateParams<BookList> params = ResponseCreateParams.builder()
        .input("List some famous late twentieth century novels.")
        .model(ChatModel.GPT_6_2_SOL)
        .text(BookList.class, JsonSchemaLocalValidation.NO)
        .build();
```

By following these guidelines, you can ensure that your structured outputs conform to the necessary
schema requirements and minimize the risk of remote validation errors.

### Text configuration and verbosity

Instead of using `ResponseCreateParams.text(Class<T>)`, you can build a
[`StructuredResponseTextConfig`](openai-java-core/src/main/kotlin/com/openai/models/responses/StructuredResponseTextConfig.kt)
and set it on the `ResponseCreateParams` using the `text(StructuredResponseTextConfig)` method.
Similar to using `ResponseCreateParams`, you can start with a `ResponseTextConfig.Builder` and its
`format(Class<T>)` method will change it to a `StructuredResponseTextConfig.Builder`. This also
allows you to set the `verbosity` configuration parameter on the text configuration before adding it
to the `ResponseCreateParams`.

For a full example of the usage of _Structured Outputs_ with the `ResponseTextConfig` and its
`verbosity` parameter, see
[`ResponsesStructuredOutputsVerbosityExample`](openai-java-example/src/main/java/com/openai/example/ResponsesStructuredOutputsVerbosityExample.java).

### Usage with streaming

Accumulate events while streaming using the
[`ResponseAccumulator`](openai-java-core/src/main/kotlin/com/openai/helpers/ResponseAccumulator.kt).
Once accumulated, use `ResponseAccumulator.response(Class<T>)` to convert the accumulated `Response`
into a
[`StructuredResponse`](openai-java-core/src/main/kotlin/com/openai/models/responses/StructuredResponse.kt).
The `StructuredResponse` can then automatically deserialize the JSON strings into instances of
your Java class.

For a full example of the usage of _Structured Outputs_ with Streaming and the Responses API, see
[`ResponsesStructuredOutputsStreamingExample`](openai-java-example/src/main/java/com/openai/example/ResponsesStructuredOutputsStreamingExample.java).

### Defining JSON schema properties

When a JSON schema is derived from your Java classes, all properties represented by `public` fields
or `public` getter methods are included in the schema by default. Non-`public` fields and getter
methods are _not_ included by default. You can exclude `public`, or include non-`public` fields or
getter methods, by using the `@JsonIgnore` or `@JsonProperty` annotations respectively (see
[Annotating classes and JSON schemas](#annotating-classes-and-json-schemas) for details).

If you do not want to define `public` fields, you can define `private` fields and corresponding
`public` getter methods. For example, a `private` field `myValue` with a `public` getter method
`getMyValue()` will result in a `"myValue"` property being included in the JSON schema. If you
prefer not to use the conventional Java "get" prefix for the name of the getter method, then you
_must_ annotate the getter method with the `@JsonProperty` annotation and the full method name will
be used as the property name. You do not have to define any corresponding setter methods if you do
not need them.

Each of your classes _must_ define at least one property to be included in the JSON schema. A
validation error will occur if any class contains no fields or getter methods from which schema
properties can be derived. This may occur if, for example:

- There are no fields or getter methods in the class.
- All fields and getter methods are `public`, but all are annotated with `@JsonIgnore`.
- All fields and getter methods are non-`public`, but none are annotated with `@JsonProperty`.
- A field or getter method is declared with a `Map` type. A `Map` is treated like a separate class
  with no named properties, so it will result in an empty `"properties"` field in the JSON schema.
  If you need arbitrary key/value data, model it as a list of entry objects with named fields so the
  generated schema still has concrete property names.

For example, replace `Map<String, Integer> coolMap` with a list of entries:

```java
class TestMap {
    public List<Entry> coolMap;
}

class Entry {
    public String key;
    public int value;
}
```

The entry list does not enforce unique keys; handle duplicates when converting it back to a map.

### Annotating classes and JSON schemas

You can use annotations to add further information to the JSON schema derived from your Java
classes, or to control which fields or getter methods will be included in the schema. Details from
annotations captured in the JSON schema may be used by the AI model to improve its response. The SDK
supports the use of [Jackson Databind](https://github.com/FasterXML/jackson-databind) annotations.

```java
import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

class Person {
    @JsonPropertyDescription("The first name and surname of the person")
    public String name;
    public int birthYear;
    @JsonPropertyDescription("The year the person died, or 'present' if the person is living.")
    public String deathYear;
}

@JsonClassDescription("The details of one published book")
class Book {
    public String title;
    public Person author;
    @JsonPropertyDescription("The year in which the book was first published.")
    public int publicationYear;
    @JsonIgnore public String genre;
}

class BookList {
    public List<Book> books;
}
```

- Use `@JsonClassDescription` to add a detailed description to a class.
- Use `@JsonPropertyDescription` to add a detailed description to a field or getter method of a
  class.
- Use `@JsonIgnore` to exclude a `public` field or getter method of a class from the generated JSON
  schema.
- Use `@JsonProperty` to include a non-`public` field or getter method of a class in the generated
  JSON schema.

If you use `@JsonProperty(required = false)`, the `false` value will be ignored. OpenAI JSON schemas
must mark all properties as _required_, so the schema generated from your Java classes will respect
that restriction and ignore any annotation that would violate it.

Plain classes and Jackson annotations work with the SDK alone. To use Swagger
annotations on your models, add one annotation artifact to your application's
compile and runtime classpaths. For standard Swagger annotations, use:

```kotlin
implementation("io.swagger.core.v3:swagger-annotations:2.2.31")
```

```xml
<dependency>
  <groupId>io.swagger.core.v3</groupId>
  <artifactId>swagger-annotations</artifactId>
  <version>2.2.31</version>
</dependency>
```

For Jakarta, use `swagger-annotations-jakarta` as the artifact name in either
snippet. When upgrading, add the dependency explicitly if your source imports
these annotations. Already-compiled models also need their annotation artifact
at runtime for Structured Outputs and function tools to retain their constraints.

You can use [OpenAPI Swagger 2](https://swagger.io/specification/v2/)
[`@Schema`](https://github.com/swagger-api/swagger-core/wiki/Swagger-2.X---Annotations#schema) and
[`@ArraySchema`](https://github.com/swagger-api/swagger-core/wiki/Swagger-2.X---Annotations#arrayschema)
annotations. These allow type-specific constraints to be added to your schema properties. You can
learn more about the supported constraints in the OpenAI documentation on
[Supported properties](https://platform.openai.com/docs/guides/structured-outputs#supported-properties).

```java
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.ArraySchema;

class Article {
    @ArraySchema(minItems = 1, maxItems = 10)
    public List<String> authors;

    @Schema(pattern = "^[A-Za-z ]+$")
    public String title;

    @Schema(format = "date")
    public String publicationDate;

    @Schema(minimum = "1")
    public int pageCount;
}
```

Local validation will check that you have not used any unsupported constraint keywords. However, the
values of the constraints are _not_ validated locally. For example, if you use a value for the
`"format"` constraint of a string property that is not in the list of
[supported format names](https://platform.openai.com/docs/guides/structured-outputs#supported-properties),
then local validation will pass, but the AI model may report an error.

If you use both Jackson and Swagger annotations to set the same schema field, the Jackson annotation
will take precedence. In the following example, the description of `myProperty` will be set to
"Jackson description"; "Swagger description" will be ignored:

```java
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import io.swagger.v3.oas.annotations.media.Schema;

class MyObject {
    @Schema(description = "Swagger description")
    @JsonPropertyDescription("Jackson description")
    public String myProperty;
}
```

## Function calling with JSON schemas

With [function calling](https://platform.openai.com/docs/guides/function-calling), the model
can request that your application run a function with arguments that follow a JSON schema.
Supply the schema in a `FunctionTool` or derive it from a Java class with `addTool(Class<T>)`.

Like for [Structured Outputs](#structured-outputs-with-json-schemas), Java classes can contain
fields declared to be instances of other classes and can use collections (see
[Defining JSON schema properties](#defining-json-schema-properties) for more details). Optionally,
annotations can be used to set the descriptions of the function (class) and its parameters (fields)
to assist the AI model in understanding the purpose of the function and the possible values of its
parameters.

```java
import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

@JsonClassDescription("Gets the quality of the given SDK.")
static class GetSdkQuality {
    @JsonPropertyDescription("The name of the SDK.")
    public String name;

    public SdkQuality execute() {
        return new SdkQuality(
                name, name.contains("OpenAI") ? "It's robust and polished!" : "*shrug*");
    }
}

static class SdkQuality {
    public String quality;

    public SdkQuality(String name, String evaluation) {
        quality = name + ": " + evaluation;
    }
}

@JsonClassDescription("Gets the review score (out of 10) for the named SDK.")
static class GetSdkScore {
  public String name;

  public int execute() {
    return name.contains("OpenAI") ? 10 : 3;
  }
}
```

Pass the top-level class to `addTool(Class<T>)` when building the parameters. In the response, look for
[`ResponseOutputItem`](openai-java-core/src/main/kotlin/com/openai/models/responses/ResponseOutputItem.kt)
instances that are function calls. Parse the parameters to each function call to an instance of the
class using
[`ResponseFunctionToolCall.arguments(Class<T>)`](openai-java-core/src/main/kotlin/com/openai/models/responses/ResponseFunctionToolCall.kt).
Send each result as a function call output linked to its call ID. Use the first response's
ID to continue the same conversation.

For a full example of the usage of _Function Calling_ with the Responses API using the low-level
API to define and parse function parameters, see
[`ResponsesFunctionCallingRawExample`](openai-java-example/src/main/java/com/openai/example/ResponsesFunctionCallingRawExample.java).

For a full example of the usage of _Function Calling_ with the Responses API using Java classes to
define and parse function parameters, see
[`ResponsesFunctionCallingExample`](openai-java-example/src/main/java/com/openai/example/ResponsesFunctionCallingExample.java).

Configure a class-derived Responses tool with an optional builder callback, including when using
structured responses or streaming:

```java
var params = ResponseCreateParams.builder()
    .model(ChatModel.GPT_6_2_SOL)
    .input("Look up item A123.")
    .addTool(ToolSearchTool.builder().build())
    .addTool(LookupItem.class, tool -> tool.deferLoading(true))
    .build();
```

The callback runs after the usual schema generation and local validation. Function arguments still
parse with `call.arguments(LookupItem.class)`; the API validates tool-search configuration.

### Local function JSON schema validation

Like for _Structured Outputs_, you can perform local validation to check that the JSON schema
derived from your function class respects the restrictions imposed by OpenAI on such schemas. Local
validation is enabled by default, but it can be disabled by adding `JsonSchemaLocalValidation.NO` to
the call to `addTool`.

```java
ResponseCreateParams.Builder createParamsBuilder = ResponseCreateParams.builder()
        .model(ChatModel.GPT_6_2_SOL)
        .maxOutputTokens(2048)
        .addTool(GetSdkQuality.class, JsonSchemaLocalValidation.NO)
        .addTool(GetSdkScore.class, JsonSchemaLocalValidation.NO)
        .input("How good are the following SDKs and what do reviewers say: "
                + "OpenAI Java SDK, Unknown Company SDK.");
```

See [Local JSON schema validation](#local-json-schema-validation) for more details on local schema
validation and under what circumstances you might want to disable it.

### Annotating function classes

You can use annotations to add further information about functions to the JSON schemas that are
derived from your function classes, or to control which fields or getter methods will be used as
parameters to the function. Details from annotations captured in the JSON schema may be used by the
AI model to improve its response. The SDK supports the use of
[Jackson Databind](https://github.com/FasterXML/jackson-databind) annotations.

- Use `@JsonClassDescription` to add a description to a function class detailing when and how to use
  that function.
- Use `@JsonTypeName` to set the function name to something other than the simple name of the class,
  which is used by default.
- Use `@JsonPropertyDescription` to add a detailed description to function parameter (a field or
  getter method of a function class).
- Use `@JsonIgnore` to exclude a `public` field or getter method of a class from the generated JSON
  schema for a function's parameters.
- Use `@JsonProperty` to include a non-`public` field or getter method of a class in the generated
  JSON schema for a function's parameters.

OpenAI provides some
[Best practices for defining functions](https://platform.openai.com/docs/guides/function-calling#best-practices-for-defining-functions)
that may help you to understand how to use the above annotations effectively for your functions.

See also [Defining JSON schema properties](#defining-json-schema-properties) for more details on how
to use fields and getter methods and combine access modifiers and annotations to define the
parameters of your functions. The same rules apply to function classes and to the structured output
classes described in that section.

## File uploads

The SDK defines methods that accept files.

To upload a file, pass a [`Path`](https://docs.oracle.com/javase/8/docs/api/java/nio/file/Path.html):

```java
import com.openai.models.files.FileCreateParams;
import com.openai.models.files.FileObject;
import com.openai.models.files.FilePurpose;
import java.nio.file.Paths;

FileCreateParams params = FileCreateParams.builder()
    .purpose(FilePurpose.FINE_TUNE)
    .file(Paths.get("input.jsonl"))
    .build();
FileObject fileObject = client.files().create(params);
```

Or an arbitrary [`InputStream`](https://docs.oracle.com/javase/8/docs/api/java/io/InputStream.html):

```java
import com.openai.models.files.FileCreateParams;
import com.openai.models.files.FileObject;
import com.openai.models.files.FilePurpose;
import java.net.URL;

FileCreateParams params = FileCreateParams.builder()
    .purpose(FilePurpose.FINE_TUNE)
    .file(new URL("https://example.com/input.jsonl").openStream())
    .build();
FileObject fileObject = client.files().create(params);
```

Or a `byte[]` array:

```java
import com.openai.models.files.FileCreateParams;
import com.openai.models.files.FileObject;
import com.openai.models.files.FilePurpose;

FileCreateParams params = FileCreateParams.builder()
    .purpose(FilePurpose.FINE_TUNE)
    .file("content".getBytes())
    .build();
FileObject fileObject = client.files().create(params);
```

Note that when passing a non-`Path` its filename is unknown so it will not be included in the request. To manually set a filename, pass a [`MultipartField`](openai-java-core/src/main/kotlin/com/openai/core/Values.kt):

```java
import com.openai.core.MultipartField;
import com.openai.models.files.FileCreateParams;
import com.openai.models.files.FileObject;
import com.openai.models.files.FilePurpose;
import java.io.InputStream;
import java.net.URL;

FileCreateParams params = FileCreateParams.builder()
    .purpose(FilePurpose.FINE_TUNE)
    .file(MultipartField.<InputStream>builder()
        .value(new URL("https://example.com/input.jsonl").openStream())
        .filename("input.jsonl")
        .build())
    .build();
FileObject fileObject = client.files().create(params);
```

If serializing a multipart upload fails, the SDK attempts to close all of its input streams,
including files it has not read yet. Rebuild the upload parameters with fresh streams before
retrying after a serialization failure.

### Vector-store polling and bulk uploads

Use [`VectorStoreHelpers`](docs/vector-store-helpers.md) to poll existing vector-store files or
batches, attach files and wait for ingestion, or upload local files with bounded concurrency before
creating and polling a batch. The helper preserves failed/cancelled terminal states for inspection
and never deletes remote files automatically. Async methods use a caller-owned worker executor.
See [VectorStorePollingExample](openai-java-example/src/main/java/com/openai/example/VectorStorePollingExample.java)
for a complete bulk-upload example.

## Webhook Verification

Verifying webhook signatures is _optional but encouraged_.

For more information about webhooks, see [the API docs](https://platform.openai.com/docs/guides/webhooks).

### Parsing webhook payloads

For most use cases, you will likely want to verify the webhook and parse the payload at the same time. To achieve this, we provide the method `client.webhooks().unwrap()`, which parses a webhook request and verifies that it was sent by OpenAI. This method will throw an exception if the signature is invalid.

Note that the `body` parameter must be the raw JSON string sent from the server (do not parse it first). The `.unwrap()` method will parse this JSON for you into an event object after verifying the webhook was sent from OpenAI.

```java
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.core.http.Headers;
import com.openai.models.webhooks.UnwrapWebhookEvent;
import java.util.Optional;

OpenAIClient client = OpenAIOkHttpClient.fromEnv(); // OPENAI_WEBHOOK_SECRET env var used by default

public void handleWebhook(String body, Map<String, String> headers) {
    try {
        Headers headersList = Headers.builder()
                .putAll(headers)
                .build();

        UnwrapWebhookEvent event = client.webhooks().unwrap(body, headersList, Optional.empty());

        if (event.isResponseCompletedWebhookEvent()) {
            System.out.println("Response completed: " + event.asResponseCompletedWebhookEvent().dataOrThrow());
        } else if (event.isResponseFailed()) {
            System.out.println("Response failed: " + event.asResponseFailed().dataOrThrow());
        } else {
            System.out.println("Unhandled event type: " + event.getClass().getSimpleName());
        }
    } catch (Exception e) {
        System.err.println("Invalid webhook signature: " + e.getMessage());
        // Handle invalid signature
    }
}
```

### Verifying webhook payloads directly

In some cases, you may want to verify the webhook separately from parsing the payload. If you prefer to handle these steps separately, we provide the method `client.webhooks().verifySignature()` to _only verify_ the signature of a webhook request. Like `.unwrap()`, this method will throw an exception if the signature is invalid.

Note that the `body` parameter must be the raw JSON string sent from the server (do not parse it first). You will then need to parse the body after verifying the signature.

```java
import com.fasterxml.jackson.databind.ObjectMapper;
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.core.http.Headers;
import com.openai.models.webhooks.WebhookVerificationParams;
import java.util.Optional;

OpenAIClient client = OpenAIOkHttpClient.fromEnv(); // OPENAI_WEBHOOK_SECRET env var used by default
ObjectMapper objectMapper = new ObjectMapper();

public void handleWebhook(String body, Map<String, String> headers) {
    try {
        Headers headersList = Headers.builder()
                .putAll(headers)
                .build();

        client.webhooks().verifySignature(
            WebhookVerificationParams.builder()
                .payload(body)
                .headers(headersList)
                .build()
        );

        // Parse the body after verification
        Map<String, Object> event = objectMapper.readValue(body, Map.class);
        System.out.println("Verified event: " + event);
    } catch (Exception e) {
        System.err.println("Invalid webhook signature: " + e.getMessage());
        // Handle invalid signature
    }
}
```

## Binary responses

The SDK defines methods that return binary responses, which are used for API responses that shouldn't necessarily be parsed, like non-JSON data.

These methods return [`HttpResponse`](openai-java-core/src/main/kotlin/com/openai/core/http/HttpResponse.kt):

```java
import com.openai.core.http.HttpResponse;
import com.openai.models.files.FileContentParams;

HttpResponse response = client.files().content("file_id");
```

To save the response content to a file, use the [`Files.copy(...)`](https://docs.oracle.com/javase/8/docs/api/java/nio/file/Files.html#copy-java.io.InputStream-java.nio.file.Path-java.nio.file.CopyOption...-) method:

```java
import com.openai.core.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

try (HttpResponse response = client.files().content(params)) {
    Files.copy(
        response.body(),
        Paths.get(path),
        StandardCopyOption.REPLACE_EXISTING
    );
} catch (Exception e) {
    System.out.println("Something went wrong!");
    throw new RuntimeException(e);
}
```

Or transfer the response content to any [`OutputStream`](https://docs.oracle.com/javase/8/docs/api/java/io/OutputStream.html):

```java
import com.openai.core.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Paths;

try (HttpResponse response = client.files().content(params)) {
    response.body().transferTo(Files.newOutputStream(Paths.get(path)));
} catch (Exception e) {
    System.out.println("Something went wrong!");
    throw new RuntimeException(e);
}
```

## Raw responses

The SDK defines methods that deserialize responses into instances of Java classes. However, these methods don't provide access to the response headers, status code, or the raw response body.

To access this data, prefix any HTTP method call on a client or service with `withRawResponse()`:

```java
import com.openai.core.http.Headers;
import com.openai.core.http.HttpResponseFor;
import com.openai.models.ChatModel;
import com.openai.models.responses.Response;
import com.openai.models.responses.ResponseCreateParams;

ResponseCreateParams params = ResponseCreateParams.builder()
    .input("Say this is a test")
    .model(ChatModel.GPT_6_2_SOL)
    .build();
HttpResponseFor<Response> rawResponse = client.responses().withRawResponse().create(params);

int statusCode = rawResponse.statusCode();
Headers headers = rawResponse.headers();
```

You can still deserialize the response into an instance of a Java class if needed:

```java
import com.openai.models.responses.Response;

Response parsedResponse = rawResponse.parse();
```

### Request IDs

> For more information on debugging requests, see [the API docs](https://platform.openai.com/docs/api-reference/debugging-requests).

When using raw responses, you can access the `x-request-id` response header using the `requestId()` method:

```java
import com.openai.core.http.HttpResponseFor;
import com.openai.models.responses.Response;
import java.util.Optional;

HttpResponseFor<Response> rawResponse = client.responses().withRawResponse().create(params);
Optional<String> requestId = rawResponse.requestId();
```

HTTP errors and SSE errors thrown as `OpenAIServiceException` expose the same server ID:

```java
import com.openai.errors.OpenAIServiceException;

try {
    client.responses().create(params);
} catch (OpenAIServiceException error) {
    Optional<String> requestId = error.requestId();
    // Include the request ID when reporting the failure to OpenAI.
    throw error;
}
```

`requestId()` returns an empty `Optional` when the response has no `x-request-id` header.
It does not substitute your `X-Client-Request-Id`, which you can send through additional request
headers. SSE event IDs are separate from HTTP request IDs; typed error events delivered as data
are not exceptions and are not covered by this accessor.

## Error handling

Call `OpenAIException.headers()` to read response headers when a request fails.
[v5 migration examples](docs/v5-migration/v5-exception-headers.md) show how to read a request ID in Java and Kotlin.

The SDK throws custom unchecked exception types:

- [`OpenAIServiceException`](openai-java-core/src/main/kotlin/com/openai/errors/OpenAIServiceException.kt): Base class for HTTP errors. See this table for which exception subclass is thrown for each HTTP status code:

  | Status | Exception                                                                                                              |
  | ------ | ---------------------------------------------------------------------------------------------------------------------- |
  | 400    | [`BadRequestException`](openai-java-core/src/main/kotlin/com/openai/errors/BadRequestException.kt)                     |
  | 401    | [`UnauthorizedException`](openai-java-core/src/main/kotlin/com/openai/errors/UnauthorizedException.kt)                 |
  | 403    | [`PermissionDeniedException`](openai-java-core/src/main/kotlin/com/openai/errors/PermissionDeniedException.kt)         |
  | 404    | [`NotFoundException`](openai-java-core/src/main/kotlin/com/openai/errors/NotFoundException.kt)                         |
  | 422    | [`UnprocessableEntityException`](openai-java-core/src/main/kotlin/com/openai/errors/UnprocessableEntityException.kt)   |
  | 429    | [`RateLimitException`](openai-java-core/src/main/kotlin/com/openai/errors/RateLimitException.kt)                       |
  | 5xx    | [`InternalServerException`](openai-java-core/src/main/kotlin/com/openai/errors/InternalServerException.kt)             |
  | others | [`UnexpectedStatusCodeException`](openai-java-core/src/main/kotlin/com/openai/errors/UnexpectedStatusCodeException.kt) |

  [`SseException`](openai-java-core/src/main/kotlin/com/openai/errors/SseException.kt) is thrown for errors encountered during [SSE streaming](https://developer.mozilla.org/en-US/docs/Web/API/Server-sent_events) after a successful initial HTTP response.

- [`OpenAIIoException`](openai-java-core/src/main/kotlin/com/openai/errors/OpenAIIoException.kt): I/O networking errors.

- [`OpenAIRetryableException`](openai-java-core/src/main/kotlin/com/openai/errors/OpenAIRetryableException.kt): Generic error indicating a failure that could be retried by the client.

- [`OpenAIInvalidDataException`](openai-java-core/src/main/kotlin/com/openai/errors/OpenAIInvalidDataException.kt): Failure to interpret successfully parsed data. For example, when accessing a property that's supposed to be required, but the API unexpectedly omitted it from the response.

- [`InvalidResourceIdException`](openai-java-core/src/main/kotlin/com/openai/errors/InvalidResourceIdException.kt): Local rejection of an empty resource ID or one exactly equal to `.` or `..`. Extends `IllegalArgumentException`, not `OpenAIException`; no HTTP request is sent.

- [`OpenAIException`](openai-java-core/src/main/kotlin/com/openai/errors/OpenAIException.kt): Base class for SDK service, I/O, and data exceptions. Most errors will result in one of the previously mentioned ones, but completely generic errors may be thrown using the base class.

## Pagination

You can iterate over all files in your project or request one page at a time.

### Auto-pagination

The synchronous client's `autoPager()` fetches pages as needed. Use it as an
[`Iterable`](https://docs.oracle.com/javase/8/docs/api/java/lang/Iterable.html):

```java
import com.openai.models.files.FileListPage;
import com.openai.models.files.FileObject;

FileListPage page = client.files().list();
for (FileObject file : page.autoPager()) {
    file.id().ifPresent(System.out::println);
}
```

Alternatively, use a stream to process up to 50 files:

```java
client.files().list().autoPager().stream()
    .limit(50)
    .forEach(file -> file.id().ifPresent(System.out::println));
```

With the asynchronous client, `autoPager()` returns an
[`AsyncStreamResponse`](openai-java-core/src/main/kotlin/com/openai/core/http/AsyncStreamResponse.kt).
Use `thenCompose` to wait for the first page and the entire subscription.
The resulting future completes exceptionally if either step fails.

```java
import java.util.concurrent.CompletableFuture;

CompletableFuture<Void> done = client.async().files().list()
    .thenCompose(page -> page.autoPager()
        .subscribe(file -> file.id().ifPresent(System.out::println))
        .onCompleteFuture());

done.join();
```

### Manual pagination

Use `items()` for the current page and check `hasNextPage()` before calling `nextPage()`:

```java
import com.openai.models.files.FileListPage;
import com.openai.models.files.FileObject;

FileListPage page = client.files().list();
while (true) {
    for (FileObject file : page.items()) {
        file.id().ifPresent(System.out::println);
    }
    if (!page.hasNextPage()) {
        break;
    }
    page = page.nextPage();
}
```

## Logging

Enable logging by setting the `OPENAI_LOG` environment variable to `info`:

```sh
export OPENAI_LOG=info
```

Debug logs can include request and response bodies, even when the API returns an error.
Use `debug` only with synthetic or sanitized data. Redact sensitive details before sharing logs.

```sh
export OPENAI_LOG=debug
```

Or configure the client manually using the `logLevel` method:

```java
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.core.LogLevel;

OpenAIClient client = OpenAIOkHttpClient.builder()
    .fromEnv()
    .logLevel(LogLevel.INFO)
    .build();
```

## ProGuard and R8

Although the SDK uses reflection, it is still usable with [ProGuard](https://github.com/Guardsquare/proguard) and [R8](https://developer.android.com/topic/performance/app-optimization/enable-app-optimization) because `openai-java-core` is published with a [configuration file](openai-java-core/src/main/resources/META-INF/proguard/openai-java-core.pro) containing [keep rules](https://www.guardsquare.com/manual/configuration/usage).

ProGuard and R8 should automatically detect and use the published rules, but you can also manually copy the keep rules if necessary.

## GraalVM

Although the SDK uses reflection, it is still usable in [GraalVM](https://www.graalvm.org) because `openai-java-core` is published with [reachability metadata](https://www.graalvm.org/latest/reference-manual/native-image/metadata/).

GraalVM should automatically detect and use the published metadata, but [manual configuration](https://www.graalvm.org/jdk24/reference-manual/native-image/overview/BuildConfiguration/) is also available.

## Spring Boot

> [!WARNING]
> `openai-java-spring-boot-starter` targets Spring Boot 2.7 and is OpenAI EOL as of 2026-07-27.
> Version 4.45.0 is the final supported, tested, and published release. The artifact remains
> downloadable but receives no fixes, testing, or compatibility support, and its source is no
> longer part of the active build. See the
> [Spring Boot 2 EOL decision and migration path](docs/spring-boot-2-eol.md). New Spring
> applications should depend on `openai-java` directly and provide an `OpenAIClient` bean until a
> supported, generation-specific integration is available.

Existing Spring Boot 2 users can refer to the
[`v4.45.0` Spring Boot documentation](https://github.com/openai/openai-java/blob/v4.45.0/README.md#spring-boot)
for the final legacy configuration and usage instructions.

## Jackson

The SDK depends on [Jackson](https://github.com/FasterXML/jackson) for JSON serialization/deserialization. It uses Jackson 2.x starting at 2.13.4, and its default dependency is the [published Jackson version](gradle/libs.versions.toml).

Applications using Jackson 3 can [keep their own mapper alongside the SDK](docs/version-support-policy.md#jackson-in-v5).

The SDK throws an exception if it detects an incompatible Jackson version at runtime (e.g. if the default version was overridden in your Maven or Gradle config).

If the SDK threw an exception, but you're _certain_ the version is compatible, then disable the version check using the `checkJacksonVersionCompatibility` on [`OpenAIOkHttpClient`](openai-java-client-okhttp/src/main/kotlin/com/openai/client/okhttp/OpenAIOkHttpClient.kt) or [`OpenAIOkHttpClientAsync`](openai-java-client-okhttp/src/main/kotlin/com/openai/client/okhttp/OpenAIOkHttpClientAsync.kt).

> [!CAUTION]
> We make no guarantee that the SDK works correctly when the Jackson version check is disabled.

Also note that there are bugs in older Jackson versions that can affect the SDK. We don't work around all Jackson bugs ([example](https://github.com/FasterXML/jackson-databind/issues/3240)) and expect users to upgrade Jackson for those instead.

## Microsoft Azure

To use this library with [Azure OpenAI](https://learn.microsoft.com/azure/ai-services/openai/overview), use the same
OpenAI client builder but with the Azure-specific configuration.

```java
OpenAIClient client = OpenAIOkHttpClient.builder()
        // Gets the API key and endpoint from the `AZURE_OPENAI_KEY` and `OPENAI_BASE_URL` environment variables, respectively
        .fromEnv()
        // Set the Azure Entra ID
        .credential(BearerTokenCredential.create(AuthenticationUtil.getBearerTokenSupplier(
                new DefaultAzureCredentialBuilder().build(), "https://cognitiveservices.azure.com/.default")))
        .build();
```

To run the [Azure Entra ID example](openai-java-example/src/main/java/com/openai/example/AzureEntraIdExample.java)
or the other Azure examples, set `AZURE_OPENAI_DEPLOYMENT` to the name you gave your chat deployment.
Pass that name to `.model(...)`, even when it differs from the underlying model ID.

### Optional: URL path mode configuration

The [`ClientOptions`](openai-java-core/src/main/kotlin/com/openai/core/ClientOptions.kt) can be configured to treat Azure OpenAI endpoint URLs differently, depending on your service setup. The default value is [`AzureUrlPathMode.AUTO`](openai-java-core/src/main/kotlin/com/openai/azure/AzureUrlPathMode.kt). To customize the SDK behavior, each value does the following:
- `AzureUrlPathMode.LEGACY`: forces the deployment or model name into the path.
- `AzureUrlPathMode.UNIFIED`: for newer endpoints ending in `/openai/v1` the service behaviour matches OpenAI's, therefore [`AzureOpenAIServiceVersion`](openai-java-core/src/main/kotlin/com/openai/azure/AzureOpenAIServiceVersion.kt) becomes optional and the model is passed in the request object.
- `AzureUrlPathMode.AUTO`: automatically detects the path mode based on the base URL. Default value.

## Network options

### OkHttp application interceptors

```java
OpenAIClient client = OpenAIOkHttpClient.builder()
    .fromEnv()
    .addInterceptor(chain -> chain.proceed(chain.request().newBuilder()
        .header("X-Application", "my-java-app")
        .build()))
    .build();
```

`addInterceptor(okhttp3.Interceptor)` is available on `OpenAIOkHttpClient.builder()`,
`OpenAIOkHttpClientAsync.builder()`, and the SDK's lower-level `OkHttpClient.builder()`.
OkHttp is exposed as a transitive API dependency; no additional dependency is needed to implement
an interceptor. See the [sync and async Java example](openai-java-example/src/main/java/com/openai/example/InterceptorsExample.java).

These are OkHttp application interceptors: requests pass through them in registration order,
and responses return through them in reverse order. They run again for each SDK retry, but do
not run separately for redirects within an attempt. Interceptor instances may be called
concurrently. Adding an interceptor to a builder does not change clients already built from it.
Interceptors cannot be combined with X.509 workload identity.

### Full OkHttp configuration

```java
Dispatcher dispatcher = new Dispatcher();
dispatcher.setMaxRequests(100);
dispatcher.setMaxRequestsPerHost(20);

okhttp3.OkHttpClient transport = new okhttp3.OkHttpClient.Builder()
    .dispatcher(dispatcher)
    .connectTimeout(Duration.ofSeconds(15))
    .readTimeout(Duration.ofMinutes(2))
    .addInterceptor(existingOkHttpInterceptor)
    .build();

OpenAIClient client = OpenAIOkHttpClient.builder()
    .fromEnv()
    .okHttpClient(transport)
    .build();
try {
    client.models().list();
} finally {
    client.close();
    // Release these only after every user of the shared transport has finished.
    transport.dispatcher().executorService().shutdown();
    transport.connectionPool().evictAll();
    if (transport.cache() != null) transport.cache().close();
}
```

`okHttpClient(okhttp3.OkHttpClient)` is available on both `OpenAIOkHttpClient.builder()` and
`OpenAIOkHttpClientAsync.builder()`. Configure DNS, dispatchers, connection pools, proxies,
authenticators, TLS, caching, event listeners, and application or network interceptors with
OkHttp's own Java API. See the [complete Java example](openai-java-example/src/main/java/com/openai/example/OkHttpConfigurationExample.java).

The SDK derives a client that shares the supplied dispatcher's executor, pool, and cache.
Closing an SDK client closes its WebSockets but leaves these caller-owned resources available
for other clients. It does not cancel shared HTTP calls. Close response streams and wait for
outstanding requests before releasing shared resources. Existing SDK-created transports retain
their current shutdown behavior.

Native timeouts become SDK defaults. Supplying a stock `new okhttp3.OkHttpClient()` changes
read and write timeouts from ten minutes to ten seconds, the connect timeout from one minute
to ten seconds, and the overall per-attempt deadline from ten minutes to no deadline.
To retain SDK timeouts while borrowing a client:

```java
OpenAIClient client = OpenAIOkHttpClient.builder()
    .fromEnv()
    .okHttpClient(transport)
    .timeout(com.openai.core.Timeout.builder().build())
    .build();
```

An explicit SDK builder `timeout(...)` replaces the native timeout defaults regardless of setter
order. Request-level timeout fields override the resulting defaults. SDK `addInterceptor(...)`
calls append application interceptors after those on the supplied client.

Configure other transport options on the supplied native client. Combining it with SDK proxy,
TLS, connection-pool, dispatcher, or redirect setters fails at `build()` rather than silently
ignoring either configuration. X.509 workload identity requires its isolated transport and
cannot use a supplied native client.

For HTTP requests, SDK `maxRetries` controls retries, so native connection retries are disabled.
After caller network interceptors run, the SDK removes both `Authorization` and `api-key` when
the request's origin differs from the original call's origin, including application-interceptor
URL rewrites. The borrowed proxy authenticator receives only proxy challenges; a `407` from
an HTTPS origin inside a proxy tunnel cannot request proxy credentials. Proxy credentials stay
bound to the selected proxy across redirects, including preemptive headers and authenticator replies. The SDK removes
`Proxy-Authorization` before direct requests or requests inside TLS tunnels. Other native settings
and dispatcher limits are retained. Custom interceptors, authenticators, and logging hooks are
trusted application code and can access credentials and request bodies.

SDK WebSockets use a separate dispatcher and disable redirects and compression. A native client
with any caller network interceptor, or an `authenticator` or `proxyAuthenticator` other than
`okhttp3.Authenticator.NONE`, is accepted at SDK `build()` but rejected when connecting a
WebSocket, before a network connection starts. Application interceptors are supported.
Supplying a native client does not change these WebSocket restrictions.

TLS WebSockets and explicitly configured direct or SOCKS routes omit `Proxy-Authorization` from the
origin request. Plaintext WebSockets through an explicit or automatically selected HTTP proxy retain
preemptive proxy credentials. For automatic plaintext proxy selection, the SDK does not remove
`Proxy-Authorization`.

### Telemetry headers

Disable SDK-generated telemetry for a client:

```java
OpenAIClient client = OpenAIOkHttpClient.builder()
    .fromEnv()
    .disableTelemetry(true)
    .build();
```

To set the default for newly built clients in the JVM, set the system property before constructing
clients, or pass `-Dopenai.disableTelemetry=true` to Java:

```java
System.setProperty("openai.disableTelemetry", "true");
```

An explicit `.disableTelemetry(true)` or `.disableTelemetry(false)` overrides the system property.
Without either setting, telemetry remains enabled. The property is read at build time; existing
clients and `withOptions` clones retain their resolved setting unless explicitly overridden.

Disabling telemetry omits SDK-generated `X-Stainless-*` headers and the SDK's `User-Agent` from API
requests, including retries and WebSocket handshakes. Explicit caller headers are preserved, including
caller-supplied telemetry headers. Authentication, Azure API versions, and actual timeout behavior
are unchanged. The HTTP transport may still supply its own `User-Agent`.

### Retries

The SDK automatically retries 2 times by default, with a short exponential backoff between requests.

Only the following error types are retried:

- Connection errors (for example, due to a network connectivity problem)
- 408 Request Timeout
- 409 Conflict
- 429 Rate Limit
- 5xx Internal

The API may also explicitly instruct the SDK to retry or not retry a request.

To set a custom number of retries, configure the client using the `maxRetries` method:

```java
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;

OpenAIClient client = OpenAIOkHttpClient.builder()
    .fromEnv()
    .maxRetries(4)
    .build();
```

#### Rate limits

On HTTP 429, `x-should-retry: false` stops retries even if the response specifies a wait.
Otherwise, the SDK uses `retry-after-ms` first, then `retry-after` in seconds or as an
HTTP date. If neither is valid, it uses exponential backoff with jitter. Rate-limit reset
headers and error codes don't determine whether to retry.

By default, the SDK caps each wait at 8 seconds. If the server asks for 90 seconds,
the SDK can retry after 8 seconds. This can succeed or result in another 429.
To honor the full wait or skip the retry, set `RequestOptions.builder().retryDeadline(Instant)`.
For a Flex request, `retryDeadline(Instant.now().plusSeconds(360))` allows a
300-second server delay if enough time remains.

The deadline limits when a retry can start. If 10 seconds remain and the server asks
for 90, the SDK throws the original `RateLimitException` with its body, code and
request ID without waiting or calling `onRetry`. It checks the
deadline again after the wait and just before sending the next attempt. The deadline
doesn't interrupt an attempt in progress. The usual `timeout` still applies to each attempt.

With a deadline, the SDK releases the connection before waiting. It saves up to 4 MiB
of a streamed 429 body in case time runs out before the retry starts. Set the number
of bytes to keep for a request with `retryDeadline(deadline, maxSavedErrorBytes)`.
For example, `retryDeadline(Instant.now().plusSeconds(10), 6 * 1024 * 1024)` can
preserve a 5 MiB error even if authentication uses up the remaining time.

If the copy exceeds your allowance or the read fails, the SDK discards the
copy and can still retry. If time then runs out, the exception retains the
status and request ID, but the body and code are unavailable. This allowance
doesn't limit terminal reads or bodies already buffered in memory.

X.509 token exchanges have a separate error policy. A complete issuer 429 is
terminal. If the error body disconnects or times out after the headers arrive,
a single `x-should-retry: false` still stops the exchange. Otherwise, the
usual connection retry applies. With a retry deadline, the SDK honors the
issuer's delay or skips the retry. For that wait, `onRetry` reports
`AUTHENTICATION` and status 429. The SDK redacts issuer IDs, so
`requestId()` is empty. If the wait won't fit, you get the pending API
429 if there is one. Otherwise you get the sanitized issuer error. Token
exchanges don't count as API attempts.

#### Observing retries

Use `onRetry` to see each planned wait. Use `onCallFinished` to measure time spent waiting,
including on successful calls. To run this example, set `OPENAI_API_KEY`.

```java
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.core.RequestOptions;
import java.time.Instant;

public class RetryExample {
    public static void main(String[] args) {
        OpenAIClient client = OpenAIOkHttpClient.builder()
            .fromEnv()
            .onRetry(e -> System.out.printf("%s attempt %d in %s (%s)%n",
                e.callId(), e.nextAttempt(), e.plannedDelay(), e.delaySource()))
            .onCallFinished(e -> System.out.printf("%s %s after %d sends, waited %s%n",
                e.callId(), e.stopReason(), e.attemptsSent(), e.totalWait()))
            .build();
        try {
            client.models().list(RequestOptions.builder()
                .retryDeadline(Instant.now().plusSeconds(10))
                .build());
        } finally {
            client.close();
        }
    }
}
```

- `serverDelay()` is the full parsed server hint. For 429s, `plannedDelay()` rounds up
  to whole milliseconds and applies the default cap unless you set a retry deadline.
  `RETRY_DELAY_EXCEEDED` means the SDK couldn't represent the wait or the deadline
  left no time for another attempt. Cancellation can interrupt a wait.
- `attempt()` counts attempts against the retry budget. `attemptsSent()` counts dispatches to
  the API HTTP client, excluding token exchanges and redirects. `totalWait()` measures time
  inside the sleeper. `elapsed()` covers the whole call through parsing or response handoff.
- Each page has its own local call ID. A raw response or stream finishes at handoff. Later
  reads, parsing and stream errors do not change that outcome.
- Events are immutable and omit URLs, headers, bodies and exceptions. Both events include
  the server's `requestId()` when available. Keep request and call IDs out of metrics.
- Set either callback independently on the sync or async client, through `withOptions`, or
  on `RequestOptions.builder()`. Passing `null` disables that callback. Callbacks run inline,
  potentially on different threads for async calls. Keep them fast and thread-safe. Exceptions
  from callbacks are ignored.

Run the [offline example](openai-java-example/src/main/java/com/openai/example/RetryObserversExample.java)
with `./gradlew :openai-java-example:run -Pexample=RetryObservers` to simulate a 429, a 503 and a successful response.

### Timeouts

Requests time out after 10 minutes by default.

To set a custom timeout, configure the method call using the `timeout` method:

```java
import com.openai.models.responses.Response;

Response response = client.responses().create(
  params, RequestOptions.builder().timeout(Duration.ofSeconds(30)).build()
);
```

Or configure the default for all method calls at the client level:

```java
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import java.time.Duration;

OpenAIClient client = OpenAIOkHttpClient.builder()
    .fromEnv()
    .timeout(Duration.ofSeconds(30))
    .build();
```

### Proxies

To route requests through a proxy, configure the client using the `proxy` method:

```java
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import java.net.InetSocketAddress;
import java.net.Proxy;

OpenAIClient client = OpenAIOkHttpClient.builder()
    .fromEnv()
    .proxy(new Proxy(
      Proxy.Type.HTTP, new InetSocketAddress(
        "https://example.com", 8080
      )
    ))
    .build();
```

If the proxy responds with `407 Proxy Authentication Required`, supply credentials by also configuring `proxyAuthenticator`:

```java
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.core.http.ProxyAuthenticator;

OpenAIClient client = OpenAIOkHttpClient.builder()
    .fromEnv()
    .proxy(...)
    // Or a custom implementation of `ProxyAuthenticator`.
    .proxyAuthenticator(ProxyAuthenticator.basic("username", "password"))
    .build();
```

### Connection pooling

To customize the underlying OkHttp connection pool, configure the client using the `maxIdleConnections` and `keepAliveDuration` methods:

```java
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import java.time.Duration;

OpenAIClient client = OpenAIOkHttpClient.builder()
    .fromEnv()
    // If `maxIdleConnections` is set, then `keepAliveDuration` must be set, and vice versa.
    .maxIdleConnections(10)
    .keepAliveDuration(Duration.ofMinutes(2))
    .build();
```

If both options are unset, OkHttp's default connection pool settings are used.

### HTTPS

> [!NOTE]
> Most applications should not call these methods, and instead use the system defaults. The defaults include
> special optimizations that can be lost if the implementations are modified.

To configure how HTTPS connections are secured, configure the client using the `sslSocketFactory`, `trustManager`, and `hostnameVerifier` methods:

```java
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;

OpenAIClient client = OpenAIOkHttpClient.builder()
    .fromEnv()
    // If `sslSocketFactory` is set, then `trustManager` must be set, and vice versa.
    .sslSocketFactory(yourSSLSocketFactory)
    .trustManager(yourTrustManager)
    .hostnameVerifier(yourHostnameVerifier)
    .build();
```

#### Mutual TLS with native JSSE

API-key authenticated HTTP requests can use mTLS without a dedicated SDK API. Build an
`SSLContext` using Java's native JSSE APIs and pass it through the existing OkHttp TLS hooks.

To opt in, follow the
[OpenAI Mutual TLS Beta Program](https://help.openai.com/en/articles/10876024-openai-mutual-tls-beta-program)
guide to upload a CA certificate and activate it for your project or organization before
configuring the client.

Certificate-chain support is a separate mTLS beta capability that is available by request. Contact
your Account Director or OpenAI Support to enable it. When it is enabled, the PKCS#12 key store must
contain the client private key and the complete certificate chain: the leaf certificate first,
followed by every required intermediate certificate. Without certificate-chain support, the client
leaf certificate must be directly signed by an active CA certificate that you uploaded to OpenAI.

Keep server trust separate from the client identity. Initializing `TrustManagerFactory` with a null
`KeyStore` retains the JVM's normal server-trust configuration.

```java
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import java.io.InputStream;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.KeyStore;
import java.util.Arrays;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

String apiKey = System.getProperty("openai.apiKey");
if (apiKey == null) {
    apiKey = System.getenv("OPENAI_API_KEY");
}
if (apiKey == null || apiKey.isEmpty()) {
    throw new IllegalStateException(
        "openai.apiKey or OPENAI_API_KEY must be set for OpenAI mTLS");
}
String baseUrl = System.getProperty("openai.baseUrl");
if (baseUrl == null) {
    baseUrl = System.getenv("OPENAI_BASE_URL");
}
if (baseUrl == null) {
    baseUrl = "https://mtls.api.openai.com/v1";
} else if (baseUrl.isEmpty()) {
    throw new IllegalStateException(
        "openai.baseUrl or OPENAI_BASE_URL must not be empty for OpenAI mTLS");
}
URI baseUri;
try {
    baseUri = URI.create(baseUrl);
} catch (IllegalArgumentException ignored) {
    // URI parse exceptions include the rejected value, which may contain credentials.
    throw new IllegalStateException("OpenAI mTLS requires a valid HTTPS base URL");
}
if (!"https".equalsIgnoreCase(baseUri.getScheme()) || baseUri.getRawAuthority() == null) {
    throw new IllegalStateException("OpenAI mTLS requires a valid HTTPS base URL");
}
String organization = System.getProperty("openai.orgId");
if (organization == null) {
    organization = System.getenv("OPENAI_ORG_ID");
}
String project = System.getProperty("openai.projectId");
if (project == null) {
    project = System.getenv("OPENAI_PROJECT_ID");
}

String keyStorePath = System.getenv("OPENAI_MTLS_KEYSTORE");
String keyStorePassword = System.getenv("OPENAI_MTLS_KEYSTORE_PASSWORD");
if (keyStorePath == null || keyStorePath.isEmpty()) {
    throw new IllegalStateException("OPENAI_MTLS_KEYSTORE must be set");
}
if (keyStorePassword == null || keyStorePassword.isEmpty()) {
    throw new IllegalStateException("OPENAI_MTLS_KEYSTORE_PASSWORD must be set");
}

char[] password = keyStorePassword.toCharArray();
KeyStore clientKeyStore = KeyStore.getInstance("PKCS12");
KeyManagerFactory keyManagers =
    KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
try {
    try (InputStream input = Files.newInputStream(Paths.get(keyStorePath))) {
        clientKeyStore.load(input, password);
    }
    keyManagers.init(clientKeyStore, password);
} finally {
    Arrays.fill(password, '\0');
}

TrustManagerFactory trustManagers =
    TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
trustManagers.init((KeyStore) null);
X509TrustManager trustManager = Arrays.stream(trustManagers.getTrustManagers())
    .filter(X509TrustManager.class::isInstance)
    .map(X509TrustManager.class::cast)
    .findFirst()
    .orElseThrow(() -> new IllegalStateException(
        "The default TrustManagerFactory did not provide an X509TrustManager"));

SSLContext sslContext = SSLContext.getInstance("TLS");
sslContext.init(keyManagers.getKeyManagers(), new TrustManager[] {trustManager}, null);

OpenAIClient client = OpenAIOkHttpClient.builder()
    // Set the OpenAI credential explicitly so an Azure key cannot be selected accidentally.
    .apiKey(apiKey)
    // Preserve the organization and project scope selected by normal SDK configuration.
    .organization(organization)
    .project(project)
    .baseUrl(baseUrl)
    // Avoid presenting the client identity to a redirect target.
    .followRedirects(false)
    .sslSocketFactory(sslContext.getSocketFactory())
    .trustManager(trustManager)
    .build();
```

Set `openai.baseUrl` or `OPENAI_BASE_URL` to `https://mtls-eu.api.openai.com/v1` for EU Data
Residency, or to an appropriate custom mTLS gateway. If neither is set, the recipe uses
`https://mtls.api.openai.com/v1`. The SDK does not inspect or rewrite that URL. To rotate the client
identity, build a new `SSLContext`, HTTP transport, and SDK client, then close the old client. This
recipe applies to ordinary HTTP API-key traffic; it does not add certificate-only authentication or
Realtime/WebSocket mTLS support.

See the complete, compilable
[`MutualTlsExample`](openai-java-example/src/main/java/com/openai/example/MutualTlsExample.java).

### Custom HTTP client

The full SDK uses these artifacts:

- `openai-java-core`
  - Contains core SDK logic
  - Does not depend on [OkHttp](https://lysine.dev/okhttp/)
  - Exposes [`OpenAIClient`](openai-java-core/src/main/kotlin/com/openai/client/OpenAIClient.kt), [`OpenAIClientAsync`](openai-java-core/src/main/kotlin/com/openai/client/OpenAIClientAsync.kt), [`OpenAIClientImpl`](openai-java-core/src/main/kotlin/com/openai/client/OpenAIClientImpl.kt), and [`OpenAIClientAsyncImpl`](openai-java-core/src/main/kotlin/com/openai/client/OpenAIClientAsyncImpl.kt), all of which can work with any HTTP client
- `openai-java-client-okhttp`
  - Depends on [OkHttp](https://lysine.dev/okhttp/)
  - Exposes [`OpenAIOkHttpClient`](openai-java-client-okhttp/src/main/kotlin/com/openai/client/okhttp/OpenAIOkHttpClient.kt) and [`OpenAIOkHttpClientAsync`](openai-java-client-okhttp/src/main/kotlin/com/openai/client/okhttp/OpenAIOkHttpClientAsync.kt), which provide a way to construct [`OpenAIClientImpl`](openai-java-core/src/main/kotlin/com/openai/client/OpenAIClientImpl.kt) and [`OpenAIClientAsyncImpl`](openai-java-core/src/main/kotlin/com/openai/client/OpenAIClientAsyncImpl.kt), respectively, using OkHttp
- `openai-java`
  - Depends on and exposes the APIs of both `openai-java-core` and `openai-java-client-okhttp`
  - Does not have its own logic

This structure allows replacing the SDK's default HTTP client without pulling in unnecessary dependencies.

#### Customized [`OkHttpClient`](https://lysine.dev/okhttp/4.x/okhttp/okhttp3/-ok-http-client/)

> [!TIP]
> Try the available [network options](#network-options) before replacing the default client.

To use a customized `OkHttpClient`:

Keep the `openai-java` dependency and pass your configured `okhttp3.OkHttpClient` to
`OpenAIOkHttpClient.builder().okHttpClient(transport)` or
`OpenAIOkHttpClientAsync.builder().okHttpClient(transport)`. See [full OkHttp configuration](#full-okhttp-configuration)
for ownership, timeout precedence, and WebSocket restrictions. Use
[`addInterceptor(...)`](#okhttp-application-interceptors) when you only need application interceptors.

### Completely custom HTTP client

To use a completely custom HTTP client:

1. Replace your [`openai-java` dependency](#installation) with `openai-java-core`
2. Write a class that implements the [`HttpClient`](openai-java-core/src/main/kotlin/com/openai/core/http/HttpClient.kt) interface
3. Construct [`OpenAIClientImpl`](openai-java-core/src/main/kotlin/com/openai/client/OpenAIClientImpl.kt) or [`OpenAIClientAsyncImpl`](openai-java-core/src/main/kotlin/com/openai/client/OpenAIClientAsyncImpl.kt), similarly to [`OpenAIOkHttpClient`](openai-java-client-okhttp/src/main/kotlin/com/openai/client/okhttp/OpenAIOkHttpClient.kt) or [`OpenAIOkHttpClientAsync`](openai-java-client-okhttp/src/main/kotlin/com/openai/client/okhttp/OpenAIOkHttpClientAsync.kt), using your new client class

## Undocumented API functionality

For endpoints without a generated service method, use the handwritten
[`CustomRequests`](docs/custom-requests.md) helper to send a relative-path request through
your existing client configuration and receive a raw response.

The SDK is typed for convenient usage of the documented API. However, it also supports working with undocumented or not yet supported parts of the API.

### Parameters

To set undocumented parameters, call the `putAdditionalHeader`, `putAdditionalQueryParam`, or `putAdditionalBodyProperty` methods on any `Params` class:

```java
import com.openai.core.JsonValue;
import com.openai.models.responses.ResponseCreateParams;

ResponseCreateParams params = ResponseCreateParams.builder()
    .putAdditionalHeader("Secret-Header", "42")
    .putAdditionalQueryParam("secret_query_param", "42")
    .putAdditionalBodyProperty("secretProperty", JsonValue.from("42"))
    .build();
```

These can be accessed on the built object later using the `_additionalHeaders()`, `_additionalQueryParams()`, and `_additionalBodyProperties()` methods.

To set undocumented parameters on _nested_ headers, query params, or body classes, call the `putAdditionalProperty` method on the nested class:

```java
import com.openai.core.JsonValue;
import com.openai.models.responses.ResponseCreateParams;
import com.openai.models.responses.ResponseTextConfig;

ResponseCreateParams params = ResponseCreateParams.builder()
    .text(ResponseTextConfig.builder()
        .putAdditionalProperty("secretProperty", JsonValue.from("42"))
        .build())
    .build();
```

To read raw JSON properties from a nested JSON-backed object, call `_allProperties()`. It returns both declared and additional properties.

To set a documented parameter or property to an undocumented or not yet supported _value_, pass a [`JsonValue`](openai-java-core/src/main/kotlin/com/openai/core/Values.kt) object to its setter:

```java
import com.openai.core.JsonValue;
import com.openai.models.ChatModel;
import com.openai.models.responses.ResponseCreateParams;

ResponseCreateParams params = ResponseCreateParams.builder()
    .instructions(JsonValue.from(42))
    .model(ChatModel.GPT_6_2_SOL)
    .build();
```

The most straightforward way to create a [`JsonValue`](openai-java-core/src/main/kotlin/com/openai/core/Values.kt) is using its `from(...)` method:

```java
import com.openai.core.JsonValue;
import java.util.List;
import java.util.Map;

// Create primitive JSON values
JsonValue nullValue = JsonValue.from(null);
JsonValue booleanValue = JsonValue.from(true);
JsonValue numberValue = JsonValue.from(42);
JsonValue stringValue = JsonValue.from("Hello World!");

// Create a JSON array value equivalent to `["Hello", "World"]`
JsonValue arrayValue = JsonValue.from(List.of(
  "Hello", "World"
));

// Create a JSON object value equivalent to `{ "a": 1, "b": 2 }`
JsonValue objectValue = JsonValue.from(Map.of(
  "a", 1,
  "b", 2
));

// Create an arbitrarily nested JSON equivalent to:
// {
//   "a": [1, 2],
//   "b": [3, 4]
// }
JsonValue complexValue = JsonValue.from(Map.of(
  "a", List.of(
    1, 2
  ),
  "b", List.of(
    3, 4
  )
));
```

### Response properties

To access raw response properties, including undocumented properties, call the `_allProperties()` method:

```java
import com.openai.core.JsonValue;
import java.util.Map;

Map<String, JsonValue> allProperties = client.responses().create(params)._allProperties();
JsonValue secretPropertyValue = allProperties.get("secretProperty");

String result = secretPropertyValue.accept(new JsonValue.Visitor<>() {
    @Override
    public String visitNull() {
        return "It's null!";
    }

    @Override
    public String visitBoolean(boolean value) {
        return "It's a boolean!";
    }

    @Override
    public String visitNumber(Number value) {
        return "It's a number!";
    }

    // Other methods include `visitMissing`, `visitString`, `visitArray`, and `visitObject`
    // The default implementation of each unimplemented method delegates to `visitDefault`, which throws by default, but can also be overridden
});
```

To access a property's raw JSON value, which may be undocumented, call its `_` prefixed method:

```java
import com.openai.core.JsonField;
import com.openai.models.responses.Response;
import java.util.Optional;

JsonField<Response.Instructions> instructions = client.responses().create(params)._instructions();

if (instructions.isMissing()) {
  // The property is absent from the JSON response
} else if (instructions.isNull()) {
  // The property was set to literal null
} else {
  // Check if value was provided as a string
  // Other methods include `asNumber()`, `asBoolean()`, etc.
  Optional<String> jsonString = instructions.asString();

  // Try to deserialize into a custom type
  MyClass myObject = instructions.asUnknown().orElseThrow().convert(MyClass.class);
}
```

### Response validation

In rare cases, the API may return a response that doesn't match the expected type. For example, the SDK may expect a property to contain a `String`, but the API could return something else.

By default, the SDK will not throw an exception in this case. It will throw [`OpenAIInvalidDataException`](openai-java-core/src/main/kotlin/com/openai/errors/OpenAIInvalidDataException.kt) only if you directly access the property.

Validating the response is _not_ forwards compatible with new types from the API for existing fields.

If you would still prefer to check that the response is completely well-typed upfront, then either call `validate()`:

```java
import com.openai.models.responses.Response;

Response response = client.responses().create(params).validate();
```

Or configure the method call to validate the response using the `responseValidation` method:

```java
import com.openai.models.responses.Response;

Response response = client.responses().create(
  params, RequestOptions.builder().responseValidation(true).build()
);
```

Or configure the default for all method calls at the client level:

```java
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;

OpenAIClient client = OpenAIOkHttpClient.builder()
    .fromEnv()
    .responseValidation(true)
    .build();
```

## FAQ

### Why don't you use plain `enum` classes?

Java `enum` classes are not trivially forwards compatible. Using them in the SDK could cause runtime exceptions if the API is updated to respond with a new enum value.

SDK enum members can grow in minor releases. Switch on `value()` with a `default` branch in Java, or use `else` in Kotlin, to handle unfamiliar strings and future members. `known()` and enum validation remain strict and can throw for unfamiliar values. See [enum values and minor releases](docs/v5-migration/v5-enum-migration.md).

### Why do you represent fields using `JsonField<T>` instead of just plain `T`?

Using `JsonField<T>` enables a few features:

- Allowing usage of [undocumented API functionality](#undocumented-api-functionality)
- Lazily [validating the API response against the expected shape](#response-validation)
- Representing absent vs explicitly null values

### Why don't you use [`data` classes](https://kotlinlang.org/docs/data-classes.html)?

It is not [backwards compatible to add new fields to a data class](https://kotlinlang.org/docs/api-guidelines-backward-compatibility.html#avoid-using-data-classes-in-your-api) and we don't want to introduce a breaking change every time we add a field to a class.

### Why don't you use checked exceptions?

Checked exceptions are widely considered a mistake in the Java programming language. In fact, they were omitted from Kotlin for this reason.

Checked exceptions:

- Are verbose to handle
- Encourage error handling at the wrong level of abstraction, where nothing can be done about the error
- Are tedious to propagate due to the [function coloring problem](https://journal.stuffwithstuff.com/2015/02/01/what-color-is-your-function)
- Don't play well with lambdas (also due to the function coloring problem)

## Semantic versioning

This package generally follows [SemVer](https://semver.org/spec/v2.0.0.html) conventions, though certain backwards-incompatible changes may be released as minor versions:

1. Changes to library internals which are technically public but not intended or documented for external use. _(Please open a GitHub issue to let us know if you are relying on such internals.)_
2. Changes that we do not expect to impact the vast majority of users in practice.

Those exceptions do not apply to raising a supported JVM or JDK API floor, changing an integration's
framework generation, removing a published artifact, or removing a transitive dependency that
consumers may rely on; those changes require a major release. Announcing EOL without removing or
changing the last available artifact may be a minor release.

We take backwards-compatibility seriously and work hard to ensure you can rely on a smooth upgrade experience.

We are keen for your feedback; please open an [issue](https://www.github.com/openai/openai-java/issues) with questions, bugs, or suggestions.

## Reconnecting to Realtime

Set `RealtimeWebSocketOptions.builder().reconnect(true).build()` to reconnect
after a temporary connection failure. This option is off by default. It does not
support transcription sessions or connections to an existing call. The SDK does
not retry normal closures, rejected credentials, or TLS failures.

Reconnecting keeps the same Java object but starts a new server session. The SDK
refreshes credentials for each attempt and allows five reconnect attempts in
total by default. Use `maxReconnectAttempts` to change this limit and
`reconnectDelayMillis` to set the initial delay. Delays grow to eight seconds.
Closing the connection cancels pending retries.

By default, the SDK rejects sends while reconnecting. Set `maxPendingBytes` to
hold unsent commands up to that size in bytes. Use `onReconnected` to restore any
session settings and conversation state your application needs. Pause other
application sends and wait for in-flight sends to finish before restoring state;
the callback does not block them. Then call `flushPending()` to send the waiting commands. To remove them without sending,
call `takePending()` instead. The SDK does not resend commands it already tried
to send. A successful send does not confirm that the server received the command.

## Contributing

Please share bug reports and feature requests through [GitHub issues](https://github.com/openai/openai-java/issues).
Pull requests are limited to repository collaborators; we do not accept pull requests from non-collaborators.
See [CONTRIBUTING.md](./CONTRIBUTING.md) for the contribution policy and development guide.
For security vulnerabilities, follow [SECURITY.md](SECURITY.md).
