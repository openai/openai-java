# Migrate from OpenAI SDK v4 to v5

Recompile applications and libraries that call changed APIs. Check assertions that compare getter results with raw values: an assertion that accepts any object can still compile when a getter returns `Optional<String>`, but the optional and the string compare unequal.

## Structured outputs with Swagger annotations

If your application imports `@Schema` or `@ArraySchema` and relies on the SDK to
bring in those classes, declare an annotation dependency in the application.
Choose the variant your framework uses. Make it available both during
compilation and at runtime so structured output can read the annotations.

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

Jakarta applications can use `swagger-annotations-jakarta` in the same dependency
declaration. On the classpath, applications using only plain classes or Jackson
annotations can omit the Swagger annotations dependency.

On the module path, this also holds if your application does not resolve the
VicTools Swagger module (`com.github.victools.jsonschema.module.swagger.two`).
If your application resolves that module, choose either
`swagger-annotations:2.2.31` or `swagger-annotations-jakarta:2.2.31`.
Both provide the module `io.swagger.v3.oas.annotations`.
`--add-modules ALL-MODULE-PATH` resolves the VicTools Swagger module whenever
it is on the module path. For explicit roots, see the
[Responses module-path example](v5-responses-package.md#java-module-path).

## Responses delegation tools and tool choices

SDK v5 removes the nested `Visitor` interface and `accept(Visitor)` method from these types in `com.openai.models.live`:

- `ResponsesDelegationConfig.Tool`
- `ResponsesDelegationConfig.ToolChoice`
- `ResponsesDelegationUpdateConfig.Tool`
- `ResponsesDelegationUpdateConfig.ToolChoice`

Replace each visitor with a handler and recompile callers that reference a removed symbol. A binary compiled against one of the removed interfaces or methods can fail to link on v5. An existing handler can continue to use `match`.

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

`onDefault` receives the union for an unregistered or unknown variant. Without an applicable callback, `match` throws `OpenAIInvalidDataException`. For an unknown JSON payload, the fallback can inspect `value._json()`.

For a Kotlin shell-tool handler that returns a required container ID, use
`Tool.Handler.builder<String>().onShell { it.environment().get().asContainerReference().containerIdOrThrow() }.build()`.

## Choose a client dependency

OpenAI SDK v5 adds a smaller package for applications that only use the stable Responses API. Existing applications can keep using the full SDK and its supported client names.

Choose the dependency that matches your application. All dependencies use the `com.openai` group.

| Use case | Dependency |
| --- | --- |
| Full SDK | `openai-java` |
| Responses only, with OkHttp | `openai-java-responses` |
| Responses with a custom HTTP transport | `openai-java-responses-api` |
| Amazon Bedrock | `openai-java-bedrock` |
| Google Vertex | `openai-java-vertex` |

Use the same v5 release for every SDK dependency, including applications that install both clients. Import `openai-java-bom` to manage their versions together. See the [Responses client setup guide](v5-responses-package.md) for Maven and Gradle examples, custom transports, and Java modules.

## Upgrade dependencies compiled against v4

Upgrade libraries that call SDK APIs removed in v5 before combining them with v5. The BOM aligns SDK versions; it cannot repair references to removed APIs in compiled libraries.

## Migrate OkHttp and X.509 imports

Direct references to undocumented SDK classes for OkHttp or X.509 can fail to link after upgrading. The SDK’s [semantic versioning policy](../README.md#semantic-versioning) explains compatibility for internal classes.

For the full SDK, continue using `OpenAIOkHttpClient.builder()` or `OpenAIOkHttpClientAsync.builder()`. For X.509 authentication, import both `X509Transport` and `X509WorkloadIdentity` from the package for your chosen client. See the [OkHttp and X.509 imports](v5-responses-package.md#okhttp-and-x509-imports) and [X.509 setup example](../README.md#x509-client-certificate-authentication).

## Java and Kotlin dependencies

- **Java:** Java 8 or later.
- **Kotlin:** Compile applications with Kotlin 2.3.0 or later. The SDK uses compiler, standard library, and reflection 2.4.21, targeting Kotlin language/API 2.0. Older Kotlin compilers can reject the standard library metadata even when the Java bytecode target is compatible.
- **HTTP:** OkHttp 4.12.1 and Okio 3.6.0.
- **JSON:** Jackson 2.21.8 and Jackson annotations 2.21. Applications using Jackson 3 can exchange JSON bytes with the SDK's Jackson 2 mapper.
- **Minification:** R8 9.1.31 or ProGuard 7.10.0. Apply the consumer rules from the SDK and its dependencies, and exercise reflection and Kotlin constructor defaults in your minified application.

## Read a model property

### Required, optional, and raw getters

For a required response ID, change `String id = response.id();` to
`String id = response.idOrThrow();`. Use `Optional<String> id = response.id();`
when the caller can proceed without it. In Kotlin a required method reference
becomes `Response::idOrThrow`. The primary getter returns empty on missing or
explicit null. Both typed getters reject an unexpected JSON type. Inspect
`response._id()` for the original field and distinguish `isMissing()` from
`isNull()`. Standalone deprecated beta Realtime models retain their v4 getters.

### Page results

For a page, `items()` keeps the empty-list fallback. Use `dataOrThrow()` if
an absent list should fail.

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

On that item, `typeOrThrow()` returns `Item.Type` and `_type()` exposes the
underlying `JsonField<Item.Type>`. The create-event counterpart,
`com.openai.models.live.DecisionItemCreateEvent.Item`, uses its own nested
`Type`. Once you select a leaf, use that leaf’s signature. For example,
`com.openai.models.live.DecisionStoredUserMessage.typeOrThrow()` returns
the wire constant as a `JsonValue`, which you can compare with
`JsonValue.from("message")`.

### All properties

`_additionalProperties()` is removed. Use `_allProperties()` instead:

```java
// Before
JsonValue type = error._additionalProperties().get("type");

// After
JsonValue type = error._allProperties().get("type");
```

This immutable view includes declared
fields and extras. A declared value wins a collision, even for JSON null.
A missing key returns Java null. Copy only the extension keys you intend to
forward. Builders still support `putAdditionalProperty`.

## Handle new enum and union values

Enum members may be added in minor releases. Keep using `value()` and include
a `default` branch in Java switches or `else` in Kotlin `when` expressions.
The fallback handles `_UNKNOWN` on an older SDK and new named members after an
upgrade. `known()` and `validate()` keep their v4 behavior and reject
unfamiliar strings. See the [enum guidance](v5-enum-migration.md).

On evolving union visitors keep the typed overrides you use and implement
`unknown(JsonValue)` for other JSON variants. Binary-capable unions can also
dispatch to `unknown(Object)` with the original upload. Override a conflicting
default explicitly if one class implements two visitor interfaces. The three
deprecated storage-provider visitors still require their AWS and Azure methods.
For the four Live delegation unions above, use the handler API.

### Streaming compatibility

During Responses streaming, keep a fallback for unfamiliar events. With default
validation you can inspect `event._json()` and continue reading. With strict
response validation, an unknown non-keepalive event can fail during iteration.

A scalar becoming a union, or a single variant gaining a second one, can change the Java type or builder. Build the concrete variant, wrap it with its factory and recompile.

## Migrate retired services and model constants

### Assistants and Threads

Replace `client.beta().assistants()` and `client.beta().threads()` calls,
including messages, runs and steps, with Responses requests. To keep state,
create a Conversation and pass its ID on subsequent turns. Keep instructions
and tool definitions in your application and pass them with the model in the
request. Follow the [prompt migration guide](https://developers.openai.com/api/docs/guides/prompting/migrate-from-prompt-object)
if you used a reusable prompt object. Store the new Conversation ID separately
from historical Thread and Assistant IDs.

### Videos

Remove `videos()`, `com.openai.models.videos` imports and batch requests to
`/v1/videos`. Sora video generation has no one-to-one replacement. These
removals affect blocking, async and raw clients.

### Evals

Move evaluations that used `client.evals()` to Promptfoo. SDK v5 removes
`evals()` from blocking, async and raw clients, along with `EvalService`,
`EvalServiceAsync`, their runs and output items services, and the models in
`com.openai.models.evals` and its subpackages. The Evals API shut down on
November 30, 2026. Use saved test cases, prompts and scoring rules to recreate
the evaluation. See the [Evals migration guide](https://developers.openai.com/api/docs/guides/evals).
Keep using `client.fineTuning().alpha().graders()` for fine-tuning graders.

### Chat model constants

Replace references to `GPT_4_VISION_PREVIEW`, `GPT_3_5_TURBO_0613` and
`GPT_3_5_TURBO_16K_0613`, including their nested enum members. Select a
supported model for new requests. When reading historical data the respective
wire IDs are `gpt-4-vision-preview`, `gpt-3.5-turbo-0613` and
`gpt-3.5-turbo-16k-0613`.

### Image model constants

SDK v5 removes `DALL_E_2`, `DALL_E_3`, `GPT_IMAGE_1`,
`GPT_IMAGE_1_MINI`, `GPT_IMAGE_1_5`, and `CHATGPT_IMAGE_LATEST`,
including their nested enum members. Configure a supported model ID for
your deployment and pass it to `ImageModel.of(configuredModelId)`.
See the [image model migration guide](v5-image-model-migration.md).

## Live delegation and Decision items

MCP tool choices require a server label and allow an omitted name.
`addMcpTool(serverLabel)` selects a server. In both the create and update
delegation configurations, read `name()` as an optional on the MCP tool choice
and its allowed-tools MCP entry. A function choice still requires its name.

Construct the role-specific message or tool item and pass it to the Decision
event builder. The legacy `Item.builder()` still builds a user message.
For a created event, select the stored variant. Inspect the variant before
reading its fields. Preserve unknown items with `_json()`. Use
`DecisionAssistantMessageContent` for create and stored assistant content,
`DecisionToolOutput` for function and custom tool output, and
`DecisionToolOutputContentPart` for list elements. Use `DecisionQuestion` in
delegation create, update and trigger lists. Import
`com.openai.models.decisions.DecisionChoiceOption` for choice builders.

## Responses history and tool calls

Read compacted GA history with `outputOrThrow()` as `List<ResponseItem>`.
Beta uses `List<BetaResponseItem>`. Handle retained input messages as well
as assistant output and compaction records. Preserve order and all fields on
replay. Ordinary create/retrieve responses still contain output items.
Update `ResponseInputItem.Visitor.visitCompactionTrigger` to accept
`ResponseInputItem.CompactionTrigger`. Construct a typed trigger and pass it
to `addItem(trigger)` or `item(trigger)` in place of the old no-argument
compaction shortcut.

When constructing a returned local-shell output, set both `id(outputItemId)`
and `callId(originalToolCallId)`. The output item's ID and the ID used to
correlate the tool call serve different purposes. Use the typed setter in
place of an extra property named `call_id`.

## Realtime sessions

On `SessionUpdateEvent.Session`, change `ofRealtimeSessionCreateRequest` to
`ofRealtime` and `ofRealtimeTranscriptionSessionCreateRequest` to
`ofTranscription`. Use the corresponding `asRealtime`, `asTranscription`,
predicate and visitor names. Read a required update session with
`sessionOrThrow()`.

The nested wire tag selects the model. Missing, null and
unknown tags preserve the nested JSON. A session update requires a session.
Client-secret creation permits omission. Kotlin callers using named builder arguments should use
`realtime =` or `transcription =`. See [Realtime request sessions](v5-realtime-request-sessions.md) for the factory, accessor and visitor names.

## Read response headers from exceptions

In v5, `OpenAIException.headers()` returns `Optional<Headers>`. Use it to
inspect HTTP errors and failures during response parsing, validation, or streaming.
The optional is empty when the request fails before a response arrives. A
response with zero headers has a present, empty `Headers`.

For an `OpenAIServiceException`, change `e.headers().values("x-request-id")` to
`e.headers().map(h -> h.values("x-request-id")).orElse(Collections.emptyList())`.
Recompile callers that used the v4 service-exception accessor. Its JVM return
type changed, so existing binaries can throw `NoSuchMethodError`. Select
individual safe values when logging.

## Graders, deletion results and response shapes

### Graders

Pass a map of entry names to `MultiGrader.Graders` values to `graders(...)`.
Read the keyed map directly with `gradersOrThrow()` or handle absence with `graders()`. Use the map keys in `calculateOutput`. A grader's display name can differ
from its key. Read structured grader token usage as an object. When reading archived integer usage, inspect `_tokenUsage().asNumber()` before using the typed getter.

### Deletion results

Container, container-file, GA Responses and beta Responses deletes return typed
results. For an async wrapper returning `CompletableFuture<Void>`, use
`.thenApply(result -> null)`. Raw deletes return `HttpResponseFor<T>`.

### Vector-store file batches

Update vector-store file-batch fixtures to expect `vector_store.file_batch`
from the builder. Decoding also accepts the older spelling
`vector_store.files_batch` and preserves it on serialization.

### Optional response fields

Treat stored-chat first/last cursors, the outer web-search action and fine-tuning
seed as optional. For conversation metadata, read the typed metadata object and look up a key in its `_allProperties()` map. Convert a present JSON value with `asStringOrThrow()`.
Handle null batch file IDs and lifecycle timestamps according to the result
state.

### Managed Agents tools

For Managed Agents function tools, use the optional Boolean `async()` on the
`Function` variant of `AgentTool`, `AgentToolParam`, `PersistedAgentTool`
and `PersistedAgentToolParam`. Use the builder’s `async(boolean)` setter
when sending an explicit value.

## Further examples

- [Structured outputs with JSON schemas](../README.md#structured-outputs-with-json-schemas)
- [Enum values and minor releases](v5-enum-migration.md)
- [Union visitors](union-visitor-migration.md)
- [Model property accessors](v5-json-property-getters.md#moving-from-v4)
- [Complete property views](v5-property-reads.md)
- [Kotlin consumers](v5-kotlin-migration.md)
- [Transport dependencies](okhttp-dependencies.md)
- [JVM and Jackson compatibility](version-support-policy.md#jackson-in-v5)
- [Live delegation and Decision variants](v5-live-migration.md)
- [Assistants and Threads](assistants-migration.md)
- [Videos](v5-videos-migration.md)
- [Retired model constants](v5-chat-model-migration.md)
- [Compacted history](v5-compaction-migration.md)
- [Local shell output IDs](v5-local-shell-output.md)
- [Response contracts and token usage](v5-response-contracts.md)
- [Named graders](v5-multi-grader-migration.md)
- [Reading evolving responses](api-evolution.md)
- [Exception headers in Java and Kotlin](v5-exception-headers.md)
