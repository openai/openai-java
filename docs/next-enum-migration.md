# Enum values and minor releases

The SDK may add enum members in a minor release when the API introduces new
values. Use `value()` with a `default` branch in Java, or `else` in Kotlin.
The fallback handles strings that your installed SDK does not recognize and
members introduced by a newer SDK. An exhaustive switch without a fallback
can fail to compile after an upgrade or fail at runtime when an older compiled
caller encounters a new member.

Use an exhaustive switch without `default` or `else` only if you intentionally
want a compilation error when the SDK adds an enum member.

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

Use `value()` rather than `known()` when handling an unfamiliar string.
`value()` returns `Value._UNKNOWN`; `known()` throws
`OpenAIInvalidDataException`. Java 5 keeps Java 4's strict validation behavior:
`validate()` also throws for an unfamiliar value, and `isValid()` returns
`false`. Validating a containing model or enabling response validation can
reject the value indirectly. Use `asString()` when you need the exact string.
