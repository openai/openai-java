# Migrate retired image model constants

Java 5 removes these named constants and their matching `Known` and `Value`
enum members from the image model types that exposed them.

| Removed constant | Model ID | API shutdown |
| --- | --- | --- |
| `DALL_E_2` | `dall-e-2` | May 12, 2026 |
| `DALL_E_3` | `dall-e-3` | May 12, 2026 |
| `GPT_IMAGE_1` | `gpt-image-1` | October 23, 2026 |
| `GPT_IMAGE_1_MINI` | `gpt-image-1-mini` | December 1, 2026 |
| `GPT_IMAGE_1_5` | `gpt-image-1.5` | December 1, 2026 |
| `CHATGPT_IMAGE_LATEST` | `chatgpt-image-latest` | December 1, 2026 |

The `gpt-image-1.5-2025-12-16` snapshot also shut down on December 1, 2026.
Java did not expose a named constant for that snapshot.

Update uses of `com.openai.models.images.ImageModel` and the nested
`ImageGeneration.Model` wrappers in the GA and beta Responses tools and
tool-search outputs. Replace retired enum cases and recompile your code.
See the [API shutdown schedule](https://developers.openai.com/api/docs/deprecations#past-deprecations).

**Before**

```java
ImageGenerateParams params = ImageGenerateParams.builder()
    .prompt("A lighthouse at dusk")
    .model(ImageModel.GPT_IMAGE_1_5)
    .build();
```

**After**

```java
ImageGenerateParams params = ImageGenerateParams.builder()
    .prompt("A lighthouse at dusk")
    .model(ImageModel.GPT_IMAGE_2_6_SUNBURST)
    .build();
```

For historical data, use `ImageModel.of(storedModelId).asString()` to preserve
the original ID. The Responses image tool wrappers also provide `of(String)`
and `asString()`. For retired IDs, `value()` returns `Value._UNKNOWN`. Both
`known()` and `validate()` throw `OpenAIInvalidDataException`. Choose a
supported model when sending new requests.

Use a `default` branch in a Java `switch` or an `else` branch in a Kotlin
`when` on `value()` to handle unfamiliar IDs and enum members added later.

If you used `images().createVariation(...)` with DALL·E 2, pass the original
image and a prompt describing the desired variation to `images().edit(...)`
with a supported image model.
