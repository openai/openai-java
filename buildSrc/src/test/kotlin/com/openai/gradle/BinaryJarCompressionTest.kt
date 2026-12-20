package com.openai.gradle

import java.io.File
import java.util.jar.JarFile
import java.util.zip.Deflater
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import org.apache.commons.compress.archivers.zip.UnixStat
import org.apache.commons.compress.archivers.zip.ZipArchiveEntry
import org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream
import org.apache.commons.compress.archivers.zip.ZipFile
import org.junit.jupiter.api.io.TempDir

class BinaryJarCompressionTest {
    @Test
    fun `smaller jars preserve bytecode and resource metadata reproducibly`(
        @TempDir directory: File
    ) {
        val original = directory.resolve("original.jar")
        val classPath = "com/openai/gradle/BinaryJarCompressionTest.class"
        val bytecode =
            javaClass.getResourceAsStream("BinaryJarCompressionTest.class")!!.use { it.readBytes() }
        val entries =
            mapOf(
                "META-INF/" to byteArrayOf(),
                "META-INF/MANIFEST.MF" to "Manifest-Version: 1.0\r\n\r\n".toByteArray(),
                classPath to bytecode,
                "META-INF/example.kotlin_module" to byteArrayOf(1, 2, 3),
            )
        ZipArchiveOutputStream(original).use { jar ->
            jar.setLevel(Deflater.BEST_SPEED)
            entries.forEach { (name, bytes) ->
                val entry = ZipArchiveEntry(name)
                entry.time = 1_700_000_000_000
                entry.unixMode =
                    if (entry.isDirectory) UnixStat.DEFAULT_DIR_PERM else UnixStat.DEFAULT_FILE_PERM
                jar.putArchiveEntry(entry)
                jar.write(bytes)
                jar.closeArchiveEntry()
            }
        }

        val first = original.copyTo(directory.resolve("first.jar"))
        val second = original.copyTo(directory.resolve("second.jar"))
        compressBinaryJar(first)
        compressBinaryJar(second)

        assertTrue(first.length() < original.length())
        assertContentEquals(first.readBytes(), second.readBytes())
        JarFile(first).use { jar ->
            val originalClassSize =
                JarFile(original).use { it.getJarEntry(classPath).compressedSize }
            assertTrue(jar.getJarEntry(classPath).compressedSize < originalClassSize)
            assertEquals(entries.keys.toList(), jar.entries().asSequence().map { it.name }.toList())
            entries.forEach { (name, expected) ->
                val actual = jar.getInputStream(jar.getJarEntry(name)).use { it.readBytes() }
                assertContentEquals(expected, actual, name)
            }
        }
        ZipFile.builder().setFile(first).get().use { jar ->
            jar.entries.asSequence().forEach { entry ->
                assertEquals(1_700_000_000_000, entry.time)
                val mode =
                    if (entry.isDirectory) UnixStat.DEFAULT_DIR_PERM else UnixStat.DEFAULT_FILE_PERM
                assertEquals(mode, entry.unixMode)
            }
        }
    }
}
