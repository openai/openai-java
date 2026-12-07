@file:JvmName("Properties")

package com.openai.core

import java.io.IOException
import java.util.Properties as JavaProperties

fun getOsArch(): String {
    val osArch = System.getProperty("os.arch")

    return when (osArch) {
        null -> "unknown"
        "i386",
        "x32",
        "x86" -> "x32"
        "amd64",
        "x86_64" -> "x64"
        "arm" -> "arm"
        "aarch64" -> "arm64"
        else -> "other:$osArch"
    }
}

fun getOsName(): String {
    val osName = System.getProperty("os.name")
    val vendorUrl = System.getProperty("java.vendor.url")

    return when {
        osName == null -> "Unknown"
        osName.startsWith("Linux") && vendorUrl == "http://www.android.com/" -> "Android"
        osName.startsWith("Linux") -> "Linux"
        osName.startsWith("Mac OS") -> "MacOS"
        osName.startsWith("Windows") -> "Windows"
        else -> "Other:$osName"
    }
}

fun getOsVersion(): String = System.getProperty("os.version", "unknown") ?: "unknown"

// Repackaged JARs can drop the SDK manifest or replace it with the application's manifest.
private val embeddedPackageVersion: String? by lazy {
    try {
        val resource =
            ClientOptions::class.java.getResourceAsStream("/openai-java-runtime-version.properties")
        resource?.use {
            JavaProperties().apply { load(it) }.getProperty("version")?.takeIf(String::isNotBlank)
        }
    } catch (_: IOException) {
        null
    } catch (_: IllegalArgumentException) {
        null
    } catch (_: SecurityException) {
        null
    }
}

fun getPackageVersion(): String =
    embeddedPackageVersion
        ?: ClientOptions::class.java.`package`?.implementationVersion
        ?: "unknown"

fun getJavaVersion(): String = System.getProperty("java.version", "unknown") ?: "unknown"
