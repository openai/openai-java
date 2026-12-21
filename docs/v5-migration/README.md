# Migrate from OpenAI SDK v4 to v5

Use this guide to update applications and libraries from v4 to v5. Recompile callers that use changed APIs, and check assertions against model getters: a string and an `Optional<String>` containing that string compare unequal, even if the assertion still compiles.

## Structured outputs with Swagger annotations

Applications that use `@Schema` or `@ArraySchema` must declare the Swagger annotation dependency themselves. Include it at compile time and runtime so structured output can read the annotations.

| Application | Dependency |
| --- | --- |
| Standard Swagger annotations | `swagger-annotations:2.2.31` |
| Jakarta Swagger annotations | `swagger-annotations-jakarta:2.2.31` |
| Plain classes or Jackson annotations only | No Swagger dependency on the classpath |

For standard Swagger annotations, add this Gradle dependency:

```kotlin
implementation("io.swagger.core.v3:swagger-annotations:2.2.31")
```

For Maven:

```xml
<dependency>
  <groupId>io.swagger.core.v3</groupId>
  <artifactId>swagger-annotations</artifactId>
  <version>2.2.31</version>
</dependency>
```

For Jakarta, substitute `swagger-annotations-jakarta` in either declaration.

**Java modules:** If your application resolves the VicTools Swagger module (`com.github.victools.jsonschema.module.swagger.two`), include one annotation variant. Both provide `io.swagger.v3.oas.annotations`. You can omit both variants if that module is not resolved and your application does not use Swagger annotations. `--add-modules ALL-MODULE-PATH` resolves the VicTools module whenever it is present. See the [Responses module-path example](v5-responses-package.md#java-module-path) for explicit roots.

## Responses delegation tools and tool choices

SDK v5 removes the nested `Visitor` interface and `accept(Visitor)` method from these types in `com.openai.models.live`:

- `ResponsesDelegationConfig.Tool`
- `ResponsesDelegationConfig.ToolChoice`
- `ResponsesDelegationUpdateConfig.Tool`
- `ResponsesDelegationUpdateConfig.ToolChoice`

Replace each visitor with a handler and recompile affected callers. Existing handlers can continue using `match`. Binaries compiled against the removed interfaces or methods can fail to link on v5.

These examples use `com.openai.models.live.ResponsesDelegationConfig.Tool`. The old visitor also uses `com.openai.models.live.FunctionTool` and `com.openai.core.JsonValue`.

**Before**

```java
static String kind(Tool tool) {
    return tool.accept(new Tool.Visitor<String>() {
        @Override public String visitFunction(FunctionTool function) { return "function"; }
        @Override public String visitWebSearch(JsonValue webSearch) { return "web_search"; }
        @Override public String unknown(JsonValue json) { return "other"; }
    });
}
```

**After**

```java
static String kind(Tool tool) {
    return tool.match(Tool.Handler.<String>builder()
            .onFunction(function -> "function")
            .onWebSearch(webSearch -> "web_search")
            .onDefault(value -> "other")
            .build());
}
```

**Fallback behavior:**

- `onDefault` receives the union for an unregistered or unknown variant.
- Inspect `value._json()` to read an unknown JSON payload.
- `match` throws `OpenAIInvalidDataException` if no callback applies.

For a Kotlin shell-tool handler that requires a container ID:

```kotlin
Tool.Handler.builder<String>()
    .onShell { it.environment().get().asContainerReference().containerIdOrThrow() }
    .build()
```

## Choose a client dependency

OpenAI SDK v5 adds a smaller package for applications that only use the stable Responses API. Existing applications can keep using the full SDK and its supported client names.

Choose the dependency that matches your application. All dependencies use the `com.openai` group.

| Use case | Dependency |
| --- | --- |
| Full SDK | `openai-java` |
| Full SDK with a custom HTTP transport | `openai-java-core` |
| Responses only | `openai-java-responses` |
| Amazon Bedrock | `openai-java-bedrock` |
| Google Vertex | `openai-java-vertex` |

Use the same v5 release for all SDK dependencies, including installations with both clients. Import `openai-java-bom` to align their versions. See the [Responses client setup guide](v5-responses-package.md) for Maven, Gradle, custom transport, and module-path examples.

## Upgrade dependencies compiled against v4

Upgrade libraries that call SDK APIs removed in v5 before combining them with v5. The BOM aligns SDK versions; it cannot repair references to removed APIs in compiled libraries.

## Migrate OkHttp and X.509 imports

Direct references to undocumented SDK classes for OkHttp or X.509 can fail to link after upgrading. The SDK’s [semantic versioning policy](../../README.md#semantic-versioning) explains compatibility for internal classes.

- **Full SDK:** Keep using `OpenAIOkHttpClient.builder()` or `OpenAIOkHttpClientAsync.builder()`.
- **X.509 authentication:** Import `X509Transport` and `X509WorkloadIdentity` from the same package, matching your chosen client.

See [OkHttp and X.509 imports](v5-responses-package.md#okhttp-and-x509-imports) and the [X.509 setup example](../../README.md#x509-client-certificate-authentication).

## Java and Kotlin dependencies

| Component | Version or requirement |
| --- | --- |
| Java runtime | 8 or later |
| Kotlin application compiler | 2.3.0 or later |
| SDK Kotlin compiler, standard library, reflection | 2.4.21 |
| SDK Kotlin language/API target | 2.0 |
| HTTP | OkHttp 4.12.1, Okio 3.6.0 |
| JSON | Jackson 2.21.8, Jackson annotations 2.21 |
| Minification | R8 9.1.31 or ProGuard 7.10.0 |

- Older Kotlin compilers can reject standard-library metadata even when the Java bytecode target is compatible.
- Jackson 3 applications can exchange JSON bytes with the SDK's Jackson 2 mapper.
- Apply SDK and dependency consumer rules when minifying. Test reflection and Kotlin constructor defaults in the minified application.

## Read a model property

### Required, optional, and raw getters

In v5, model getters return `Optional<T>`. Use `OrThrow()` when your application requires a value.

**Before (v4)**

```java
String id = response.id();
```

**After (v5): required value**

```java
String id = response.idOrThrow();
```

**After (v5): optional value**

```java
Optional<String> id = response.id();
```

| Getter | Behavior |
| --- | --- |
| `id()` | Returns an empty Optional if missing or null. |
| `idOrThrow()` | Throws if missing or null. |
| `_id()` | Returns the raw JSON field. |

Both typed getters reject unexpected JSON types. Use `response._id().isMissing()` and `response._id().isNull()` to distinguish missing fields from explicit null values.

**Kotlin:** Replace `Response::id` with `Response::idOrThrow` when a value is required.

**Exception:** Standalone deprecated beta Realtime models retain their v4 getters.

### Page results

| Getter | Behavior |
| --- | --- |
| `items()` | Returns an empty list if the page data is absent. |
| `dataOrThrow()` | Throws if the data list is absent. |

### Live Decision items

For a received Live Decision item, compare the projected discriminator with the
item’s typed constant. This example imports
`com.openai.models.live.DecisionItemCreatedEvent.Item` and `java.util.Optional`.

```java
static boolean isMessage(Item item) {
    Optional<Item.Type> type = item.type();
    return type.filter(Item.Type.MESSAGE::equals).isPresent();
}
```

- `typeOrThrow()` returns `Item.Type` for the received item.
- `_type()` returns its raw `JsonField<Item.Type>`.
- `com.openai.models.live.DecisionItemCreateEvent.Item` uses its own nested `Type`.
- A leaf can have a different signature. For example, `com.openai.models.live.DecisionStoredUserMessage.typeOrThrow()` returns a `JsonValue`; compare it with `JsonValue.from("message")`.

### All properties

`_additionalProperties()` is removed. Use `_allProperties()` instead:

**Before (v4)**

```java
JsonValue type = error._additionalProperties().get("type");
```

**After (v5)**

```java
JsonValue type = error._allProperties().get("type");
```

The returned map is immutable and includes both declared fields and extra properties.

- A declared field wins a name collision, including when its value is JSON null.
- A missing key returns Java null.
- Forward only the extension keys you intend to copy.
- Builders still support `putAdditionalProperty`.

## Handle new enum and union values

Enum members can be added in minor releases. To handle new values defensively:

- Switch on `value()` with a Java `default` branch or a Kotlin `else` branch. That fallback covers `_UNKNOWN` on an older SDK and new named members after an upgrade.
- Use `known()` or `validate()` only when you want unfamiliar strings to fail. Their v4 behavior is unchanged.

See the [enum guidance](v5-enum-migration.md) for examples.

For evolving union visitors:

- Keep the typed overrides you need and implement `unknown(JsonValue)` for other JSON variants.
- Binary-capable unions can dispatch the original upload to `unknown(Object)`.
- If one class implements two visitor interfaces with conflicting defaults, override the conflict explicitly.
- The three deprecated storage-provider visitors still require their AWS and Azure methods.
- Use handlers for the four Live delegation unions listed above.

### Streaming compatibility

Keep a fallback for unfamiliar Responses stream events:

- **Default validation:** Inspect `event._json()` and continue reading.
- **Strict response validation:** An unknown non-keepalive event can fail during iteration.

If a scalar becomes a union, or a union gains a second variant, its Java type or builder can change. Build the concrete variant, wrap it with its factory, and recompile.

## Migrate retired services and model constants

### Assistants and Threads

Replace `client.beta().assistants()` and `client.beta().threads()`, including messages, runs, and steps, with Responses and Conversations.

**Before (v4)**

```java
String threadId = client.beta().threads().create().id();
```

**After (v5)**

```java
String conversationId = client.conversations().create().idOrThrow();
client.responses().create(ResponseCreateParams.builder()
        .model(configuredModelId)
        .instructions(appInstructions)
        .addTool(appTool)
        .conversation(conversationId)
        .input(userMessage)
        .build());
```

- Keep instructions and tool definitions in your application and pass them with each request's model.
- Reuse the Conversation ID on subsequent turns. Store it separately from historical Assistant and Thread IDs.
- If you used reusable prompt objects, follow the [prompt migration guide](https://developers.openai.com/api/docs/guides/prompting/migrate-from-prompt-object).

### Videos

Remove `videos()`, imports from `com.openai.models.videos`, and batch requests to `/v1/videos`. This affects blocking, async, and raw clients. Sora video generation has no one-to-one replacement.

### Evals

The Evals API shut down on November 30, 2026. Move hosted evaluations to Promptfoo using your saved test cases, prompts, and scoring rules. See the [Evals migration guide](https://developers.openai.com/api/docs/guides/evals).

v5 removes:

- `client.evals()` and `evals()` from blocking, async, and raw clients.
- `EvalService`, `EvalServiceAsync`, and their runs and output-items services.
- Models in `com.openai.models.evals` and its subpackages.

**Fine-tuning graders:** Continue using `client.fineTuning().alpha().graders()`.

### Chat model constants

Select a supported model for new requests. Remove references to these constants and their nested enum members:

| Removed constant | Historical model ID |
| --- | --- |
| `GPT_4_VISION_PREVIEW` | `gpt-4-vision-preview` |
| `GPT_3_5_TURBO_0613` | `gpt-3.5-turbo-0613` |
| `GPT_3_5_TURBO_16K_0613` | `gpt-3.5-turbo-16k-0613` |

### Image model constants

v5 removes these constants and their nested enum members:

- `DALL_E_2`, `DALL_E_3`
- `GPT_IMAGE_1`, `GPT_IMAGE_1_MINI`, `GPT_IMAGE_1_5`
- `CHATGPT_IMAGE_LATEST`

Configure a supported model ID and pass it to `ImageModel.of(configuredModelId)`. See the [image model migration guide](v5-image-model-migration.md).

## Live delegation and Decision items

**MCP tool choices**

- A server label is required; the tool name is optional. Use `addMcpTool(serverLabel)` to select a server.
- In create and update delegation configurations, treat `name()` as optional on both the MCP tool choice and its allowed-tools entry.
- A function choice still requires its name.

**Decision items**

Construct the role-specific message or tool item and pass it to the event builder. `Item.builder()` still creates a user message. For a created event, select the stored variant. Inspect the variant before reading fields, and preserve unknown items with `_json()`.

| Use case | Type |
| --- | --- |
| Created or stored assistant content | `DecisionAssistantMessageContent` |
| Function or custom tool output | `DecisionToolOutput` |
| Tool output list element | `DecisionToolOutputContentPart` |
| Delegation create, update, or trigger question | `DecisionQuestion` |
| Choice builder | `com.openai.models.decisions.DecisionChoiceOption` |

## Responses history and tool calls

**Compacted history**

| API | `outputOrThrow()` type |
| --- | --- |
| GA | `List<ResponseItem>` |
| Beta | `List<BetaResponseItem>` |

Handle retained input messages, assistant output, and compaction records. Preserve order and every field when replaying history. Ordinary create/retrieve responses still contain output items.

`ResponseInputItem.Visitor.visitCompactionTrigger` now accepts `ResponseInputItem.CompactionTrigger`. Construct the typed trigger and pass it to `addItem(trigger)` or `item(trigger)` instead of the old no-argument shortcut.

**Local-shell output**

Set both identifiers when returning an output:

| Setter | Purpose |
| --- | --- |
| `id(outputItemId)` | Identifies the output item. |
| `callId(originalToolCallId)` | Correlates the output with the original tool call. |

Use `callId(...)` instead of an extra property named `call_id`.

## Realtime sessions

Update `SessionUpdateEvent.Session` factories:

| Before (v4) | After (v5) |
| --- | --- |
| `ofRealtimeSessionCreateRequest` | `ofRealtime` |
| `ofRealtimeTranscriptionSessionCreateRequest` | `ofTranscription` |

- Use the corresponding `asRealtime`, `asTranscription`, predicate, and visitor names.
- Read a required update session with `sessionOrThrow()`. Session updates require a session; client-secret creation permits omission.
- The nested wire tag selects the model. Missing, null, and unknown tags preserve the nested JSON.
- Kotlin named builder arguments are `realtime =` and `transcription =`.

See [Realtime request sessions](v5-realtime-request-sessions.md) for all factory, accessor, and visitor names.

## Read response headers from exceptions

In v5, `OpenAIException.headers()` returns `Optional<Headers>`, including for HTTP errors and failures during parsing, validation, or streaming.

For an `OpenAIServiceException e`:

**Before (v4)**

```java
e.headers().values("x-request-id");
```

**After (v5)**

```java
e.headers()
        .map(h -> h.values("x-request-id"))
        .orElse(Collections.emptyList());
```

- If a request fails before receiving a response, the Optional is empty.
- If a response arrives with no headers, the Optional contains an empty `Headers`.
- Recompile code using the v4 `OpenAIServiceException` accessor. Its JVM return type changed, and existing binaries can throw `NoSuchMethodError`.
- Log only individual header values that are safe to expose.

## Graders, deletion results and response shapes

### Graders

Pass a map from entry names to `MultiGrader.Graders` values into `graders(...)`.

| Task | API |
| --- | --- |
| Read a required grader map | `gradersOrThrow()` |
| Handle a missing grader map | `graders()` |
| Calculate the result | Use the map keys in `calculateOutput`. |
| Read archived integer token usage | Inspect `_tokenUsage().asNumber()` before using the typed getter. |

A grader's display name can differ from its map key. Current structured token usage is an object.

### Deletion results

Container, container-file, GA Responses, and beta Responses deletes return typed results.

- For an async wrapper that returns `CompletableFuture<Void>`, append `.thenApply(result -> null)`.
- Raw deletes return `HttpResponseFor<T>`.

### Vector-store file batches

| Source | Discriminator |
| --- | --- |
| Builder | `vector_store.file_batch` |
| Older decoded data | `vector_store.files_batch` (preserved on serialization) |

Update fixtures to expect the builder's spelling.

### Optional response fields

- Treat stored-chat first/last cursors, the outer web-search action, and fine-tuning seed as optional.
- Look up conversation metadata keys in the typed object's `_allProperties()` map. Convert a present JSON value with `asStringOrThrow()`.
- Handle null batch file IDs and lifecycle timestamps according to the result state.

### Managed Agents tools

On the `Function` variant of `AgentTool`, `AgentToolParam`, `PersistedAgentTool`, and `PersistedAgentToolParam`:

- Read the optional Boolean with `async()`.
- Set an explicit value with the builder's `async(boolean)` setter.

## Further examples

- [Structured outputs with JSON schemas](../../README.md#structured-outputs-with-json-schemas)
- [Enum values and minor releases](v5-enum-migration.md)
- [Union visitors](union-visitor-migration.md)
- [Model property accessors](v5-json-property-getters.md#moving-from-v4)
- [Complete property views](v5-property-reads.md)
- [Kotlin consumers](v5-kotlin-migration.md)
- [Transport dependencies](../okhttp-dependencies.md)
- [JVM and Jackson compatibility](../version-support-policy.md#jackson-in-v5)
- [Live delegation and Decision variants](v5-live-migration.md)
- [Assistants and Threads](assistants-migration.md)
- [Videos](v5-videos-migration.md)
- [Retired model constants](v5-chat-model-migration.md)
- [Compacted history](v5-compaction-migration.md)
- [Local shell output IDs](v5-local-shell-output.md)
- [Response contracts and token usage](v5-response-contracts.md)
- [Named graders](v5-multi-grader-migration.md)
- [Reading evolving responses](../api-evolution.md)
- [Exception headers in Java and Kotlin](v5-exception-headers.md)
