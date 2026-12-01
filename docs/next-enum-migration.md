# Enum values and minor releases

The SDK may add enum members in a minor release when the API introduces new
values. Use `value()` with a `default` branch in Java, or `else` in Kotlin.
The fallback handles strings that your installed SDK does not recognize and
members introduced by a newer SDK. An exhaustive switch without a fallback
can fail to compile after an upgrade or fail at runtime when an older compiled
caller encounters a new member.

## Java

```java
static String tier(ReasoningEffort effort) {
    switch (effort.value()) {
        case LOW: return "low";
        case MEDIUM: return "standard";
        case HIGH: return "high";
        default: return "other";
    }
}
```

`value()` returns `Value._UNKNOWN` for an unfamiliar string. A later SDK may
recognize that string as a new named member; the same `default` branch handles
both cases. Handling only `_UNKNOWN` without `default` does not protect an
exhaustive switch from new enum members.

## Kotlin

```kotlin
fun tier(effort: ReasoningEffort): String = when (effort.value()) {
    ReasoningEffort.Value.LOW -> "low"
    ReasoningEffort.Value.MEDIUM -> "standard"
    ReasoningEffort.Value.HIGH -> "high"
    else -> "other"
}
```

## Unknown strings and validation

Use `ReasoningEffort.of("future-effort")` to send an unfamiliar string and
`asString()` to read its exact value. Java 5 `validate()` accepts unfamiliar
strings but rejects JSON values of the wrong type. `known()` remains strict
and throws `OpenAIInvalidDataException` for an unfamiliar value. `Known`,
`Value`, `known()`, and `value()` remain supported, and their members can grow.
