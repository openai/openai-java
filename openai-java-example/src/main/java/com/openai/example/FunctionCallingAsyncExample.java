package com.openai.example;

import static com.openai.core.ObjectMappers.jsonMapper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.openai.client.OpenAIClientAsync;
import com.openai.client.okhttp.OpenAIOkHttpClientAsync;
import com.openai.core.JsonObject;
import com.openai.core.JsonValue;
import com.openai.models.ChatModel;
import com.openai.models.FunctionDefinition;
import com.openai.models.FunctionParameters;
import com.openai.models.ReasoningEffort;
import com.openai.models.chat.completions.*;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public final class FunctionCallingAsyncExample {
    private FunctionCallingAsyncExample() {}

    public static void main(String[] args) {
        // Configures using one of:
        // - The `OPENAI_API_KEY` environment variable
        // - The `OPENAI_BASE_URL` and `AZURE_OPENAI_KEY` environment variables
        OpenAIClientAsync client = OpenAIOkHttpClientAsync.fromEnv();

        ChatCompletionCreateParams.Builder createParamsBuilder = ChatCompletionCreateParams.builder()
                .model(ChatModel.GPT_6_LUNA)
                .reasoningEffort(ReasoningEffort.NONE)
                .maxCompletionTokens(2048)
                .addTool(ChatCompletionFunctionTool.builder()
                        .function(FunctionDefinition.builder()
                                .name("get-sdk-quality")
                                .description("Gets the quality of the given SDK.")
                                .parameters(FunctionParameters.builder()
                                        .putAdditionalProperty("type", JsonValue.from("object"))
                                        .putAdditionalProperty(
                                                "properties", JsonValue.from(Map.of("name", Map.of("type", "string"))))
                                        .putAdditionalProperty("required", JsonValue.from(List.of("name")))
                                        .putAdditionalProperty("additionalProperties", JsonValue.from(false))
                                        .build())
                                .build())
                        .build())
                .addUserMessage("How good are the following SDKs: OpenAI Java SDK, Unknown Company SDK");

        client.chat()
                .completions()
                .create(createParamsBuilder.build())
                .thenComposeAsync(completion -> {
                    completion.choicesOrThrow().stream()
                            .map(ChatCompletion.Choice::messageOrThrow)
                            // Add each assistant message onto the builder so that we keep track of the conversation for
                            // asking a
                            // follow-up question later.
                            .peek(createParamsBuilder::addMessage)
                            .flatMap(message -> {
                                message.content().ifPresent(System.out::println);
                                return message.toolCalls().stream().flatMap(Collection::stream);
                            })
                            .forEach(toolCall -> {
                                String content =
                                        callFunction(toolCall.asFunction().functionOrThrow());
                                // Add the tool call result to the conversation.
                                createParamsBuilder.addMessage(ChatCompletionToolMessageParam.builder()
                                        .toolCallId(toolCall.asFunction().idOrThrow())
                                        .content(content)
                                        .build());
                                System.out.println(content);
                            });
                    System.out.println();

                    // Ask a follow-up question about the function call result.
                    createParamsBuilder.addUserMessage("Why do you say that?");
                    return client.chat().completions().create(createParamsBuilder.build());
                })
                .thenAccept(completion -> completion.choicesOrThrow().stream()
                        .flatMap(choice -> choice.messageOrThrow().content().stream())
                        .forEach(System.out::println))
                .join();
    }

    private static String callFunction(ChatCompletionMessageFunctionToolCall.Function function) {
        if (!function.nameOrThrow().equals("get-sdk-quality")) {
            throw new IllegalArgumentException("Unknown function: " + function.nameOrThrow());
        }

        JsonValue arguments;
        try {
            arguments = JsonValue.from(jsonMapper().readTree(function.argumentsOrThrow()));
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException("Bad function arguments", e);
        }

        String sdkName = ((JsonObject) arguments).values().get("name").asStringOrThrow();
        if (sdkName.contains("OpenAI")) {
            return sdkName + ": It's robust and polished!";
        }

        return sdkName + ": *shrug*";
    }
}
