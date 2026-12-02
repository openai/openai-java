package com.openai.example;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.images.ImageGenerateParams;
import com.openai.models.images.ImageModel;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;

public final class ImageGenerationExample {
    private ImageGenerationExample() {}

    public static void main(String[] args) throws IOException {
        // Configures using one of:
        // - The `OPENAI_API_KEY` environment variable
        // - The `OPENAI_BASE_URL` and `AZURE_OPENAI_KEY` environment variables
        OpenAIClient client = OpenAIOkHttpClient.fromEnv();

        ImageGenerateParams imageGenerateParams = ImageGenerateParams.builder()
                .prompt("Two cats playing ping-pong")
                .model(ImageModel.GPT_IMAGE_2_6_SUNBURST)
                .size(ImageGenerateParams.Size._1024X1024)
                .n(1)
                .build();

        String encodedImage = client.images()
                .generate(imageGenerateParams)
                .data()
                .orElseThrow()
                .get(0)
                .b64Json()
                .orElseThrow();
        Path output = Paths.get("generated_image.png");
        Files.write(output, Base64.getDecoder().decode(encodedImage));
        System.out.println(output.toAbsolutePath());
    }
}
