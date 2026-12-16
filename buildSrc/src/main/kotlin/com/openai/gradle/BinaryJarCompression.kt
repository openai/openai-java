package com.openai.gradle

import com.googlecode.pngtastic.core.processing.zopfli.Options
import com.googlecode.pngtastic.core.processing.zopfli.Zopfli
import java.io.ByteArrayOutputStream
import java.io.File
import java.nio.file.Files
import java.nio.file.StandardCopyOption
import java.util.concurrent.Executors
import java.util.zip.ZipEntry
import org.apache.commons.compress.archivers.zip.ZipArchiveEntry
import org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream
import org.apache.commons.compress.archivers.zip.ZipFile

// Class files are small. Searching for block boundaries costs much more than optimizing each
// class as one DEFLATE block. Reuse the encoder's working buffers across entries on each worker.
private val options = Options(Options.OutputFormat.DEFLATE, Options.BlockSplitting.NONE, 3)

fun compressBinaryJar(jar: File) {
    val temporary = File.createTempFile("compressed-", ".jar", jar.parentFile)
    try {
        ZipFile.builder().setFile(jar).get().use { source ->
            ZipArchiveOutputStream(temporary).use { target -> source.copyEntries(target) }
        }
        Files.move(temporary.toPath(), jar.toPath(), StandardCopyOption.REPLACE_EXISTING)
    } finally {
        Files.deleteIfExists(temporary.toPath())
    }
}

private fun ZipFile.copyEntries(target: ZipArchiveOutputStream) {
    val workers = Executors.newFixedThreadPool(minOf(6, Runtime.getRuntime().availableProcessors()))
    val encoders = ThreadLocal.withInitial { Zopfli(64 * 1024) }
    try {
        // Bound pending buffers and write in Gradle's order, regardless of worker timing.
        for (batch in entries.asSequence().chunked(128)) {
            val results =
                batch.map { entry ->
                    workers.submit<ByteArray?> {
                        if (entry.method == ZipEntry.DEFLATED && entry.name.endsWith(".class")) {
                            compressClass(entry, encoders.get())
                        } else null
                    }
                }
            for ((index, entry) in batch.withIndex()) {
                val compressed = results[index].get()
                if (compressed != null) {
                    entry.compressedSize = compressed.size.toLong()
                    target.addRawArchiveEntry(entry, compressed.inputStream())
                } else {
                    getRawInputStream(entry).use { target.addRawArchiveEntry(entry, it) }
                }
            }
        }
    } finally {
        workers.shutdownNow()
    }
}

private fun ZipFile.compressClass(entry: ZipArchiveEntry, encoder: Zopfli): ByteArray? {
    val bytes = getInputStream(entry).use { it.readBytes() }
    val output = ByteArrayOutputStream()
    encoder.compress(options, bytes, output)
    return if (output.size() < entry.compressedSize) output.toByteArray() else null
}
