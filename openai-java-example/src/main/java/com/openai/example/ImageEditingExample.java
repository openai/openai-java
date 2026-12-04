package com.openai.example;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.core.MultipartField;
import com.openai.models.images.ImageEditParams;
import com.openai.models.images.ImageEditParams.Image;
import com.openai.models.images.ImageModel;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;

public final class ImageEditingExample {
    private ImageEditingExample() {}

    public static void main(String[] args) throws IOException {
        // Configures using one of:
        // - The OPENAI_API_KEY environment variable
        // - The OPENAI_BASE_URL and AZURE_OPENAI_KEY environment variables
        OpenAIClient client = OpenAIOkHttpClient.fromEnv();

        ClassLoader classloader = Thread.currentThread().getContextClassLoader();
        String alohaFilename = "aloha.png";
        InputStream alohaStream = classloader.getResourceAsStream(alohaFilename);
        String maskFilename = "aloha-mask.png";
        InputStream maskStream = classloader.getResourceAsStream(maskFilename);

        ImageEditParams editParams = ImageEditParams.builder()
                .image(MultipartField.<Image>builder()
                        .value(
                                // Or use `Image.ofInputStreams` and pass a `List` to edit multiple images.
                                Image.ofInputStream(alohaStream))
                        .contentType("image/png")
                        .filename(alohaFilename)
                        .build())
                .mask(MultipartField.<InputStream>builder()
                        .value(maskStream)
                        .contentType("image/png")
                        .filename(maskFilename)
                        .build())
                .prompt("Fill the mask area with sand.")
                .model(ImageModel.GPT_IMAGE_2_6_SUNBURST)
                .n(1)
                .build();

        String encodedImage = client.images()
                .edit(editParams)
                .data()
                .orElseThrow()
                .get(0)
                .b64Json()
                .orElseThrow();
        Path output = Paths.get("edited_image.png");
        Files.write(output, Base64.getDecoder().decode(encodedImage));
        System.out.println(output.toAbsolutePath());
    }
}
