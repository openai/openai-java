package com.openai.example;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.audio.AudioModel;
import com.openai.models.audio.transcriptions.Transcription;
import com.openai.models.audio.transcriptions.TranscriptionCreateParams;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Locale;
import javax.sound.sampled.AudioSystem;

public final class AudioTranscriptionsVttExample {
    private AudioTranscriptionsVttExample() {}

    public static void main(String[] args) throws Exception {
        // Configures using one of:
        // - The `OPENAI_API_KEY` environment variable
        // - The `OPENAI_BASE_URL` and `AZURE_OPENAI_KEY` environment variables
        OpenAIClient client = OpenAIOkHttpClient.fromEnv();

        ClassLoader classloader = Thread.currentThread().getContextClassLoader();
        Path path = Paths.get(classloader.getResource("sports.wav").toURI());

        TranscriptionCreateParams createParams = TranscriptionCreateParams.builder()
                .file(path)
                .model(AudioModel.GPT_TRANSCRIBE)
                .build();

        Transcription transcription =
                client.audio().transcriptions().create(createParams).asTranscription();

        // GPT-Transcribe returns text without timestamps. For this short WAV, make one
        // WebVTT cue that spans the recording.
        var wav = AudioSystem.getAudioFileFormat(path.toFile());
        Duration duration = Duration.ofMillis(
                Math.round(1000.0 * wav.getFrameLength() / wav.getFormat().getFrameRate()));
        String text = transcription
                .textOrThrow()
                .strip()
                .replaceAll("\\R+", " ")
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;");
        System.out.println("WEBVTT\n");
        if (text.isEmpty()) {
            return;
        }
        System.out.printf(
                Locale.ROOT,
                "00:00:00.000 --> %02d:%02d:%02d.%03d%n%s%n",
                duration.toHours(),
                duration.toMinutesPart(),
                duration.toSecondsPart(),
                duration.toMillisPart(),
                text);
    }
}
