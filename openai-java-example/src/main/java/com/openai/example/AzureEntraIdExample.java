package com.openai.example;

import com.azure.identity.AuthenticationUtil;
import com.azure.identity.DefaultAzureCredentialBuilder;
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.credential.BearerTokenCredential;
import com.openai.models.chat.completions.ChatCompletionCreateParams;

public final class AzureEntraIdExample {
    private AzureEntraIdExample() {}

    public static void main(String[] args) {
        // Azure expects the deployment name configured on your resource.
        String deployment = System.getenv("AZURE_OPENAI_DEPLOYMENT");
        if (deployment == null || deployment.isBlank()) {
            throw new IllegalArgumentException("Set AZURE_OPENAI_DEPLOYMENT to your Azure deployment name.");
        }

        OpenAIClient client = OpenAIOkHttpClient.builder()
                // Gets the API key from the `AZURE_OPENAI_KEY` environment variable
                .fromEnv()
                // Set the Azure Entra ID
                .credential(BearerTokenCredential.create(AuthenticationUtil.getBearerTokenSupplier(
                        new DefaultAzureCredentialBuilder().build(), "https://cognitiveservices.azure.com/.default")))
                .build();

        ChatCompletionCreateParams createParams = ChatCompletionCreateParams.builder()
                .model(deployment)
                .maxCompletionTokens(2048)
                .addDeveloperMessage("You are a helpful assistant.")
                .addUserMessage("Tell me a story about building the best SDK!")
                .build();

        client.chat().completions().create(createParams).choicesOrThrow().stream()
                .flatMap(choice -> choice.messageOrThrow().content().stream())
                .forEach(System.out::println);
    }
}
