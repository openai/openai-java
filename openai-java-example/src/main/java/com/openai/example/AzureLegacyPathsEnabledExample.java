package com.openai.example;

import com.openai.azure.AzureOpenAIServiceVersion;
import com.openai.azure.AzureUrlPathMode;
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.chat.completions.ChatCompletionCreateParams;

public final class AzureLegacyPathsEnabledExample {
    private AzureLegacyPathsEnabledExample() {}

    public static void main(String[] args) {
        // Azure expects the deployment name configured on your resource.
        String deployment = System.getenv("AZURE_OPENAI_DEPLOYMENT");
        if (deployment == null || deployment.isBlank()) {
            throw new IllegalArgumentException("Set AZURE_OPENAI_DEPLOYMENT to your Azure deployment name.");
        }

        OpenAIClient client = OpenAIOkHttpClient.builder()
                // Gets the API key from the `AZURE_OPENAI_KEY` environment variable
                .fromEnv()
                .azureServiceVersion(AzureOpenAIServiceVersion.getV2024_05_01_PREVIEW())
                // Enabling Azure legacy paths will result in the deployment name being passed as a path parameter
                .azureUrlPathMode(AzureUrlPathMode.LEGACY)
                .build();

        ChatCompletionCreateParams createParams = ChatCompletionCreateParams.builder()
                .model(deployment)
                .maxCompletionTokens(2048)
                .addSystemMessage("You are a helpful assistant.") // Developer doesn't work
                .addUserMessage("Tell me a story about building the best SDK!")
                .build();

        client.chat().completions().create(createParams).choicesOrThrow().stream()
                .flatMap(choice -> choice.messageOrThrow().content().stream())
                .forEach(System.out::println);
    }
}
