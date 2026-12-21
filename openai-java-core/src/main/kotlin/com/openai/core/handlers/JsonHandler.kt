@file:JvmName("JsonHandler")

package com.openai.core.handlers

import com.fasterxml.jackson.databind.json.JsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.openai.core.classTypeRef
import com.openai.core.http.HttpResponse
import com.openai.core.http.HttpResponse.Handler
import com.openai.errors.OpenAIInvalidDataException
import java.io.InputStream

// Most service responses are concrete models. Share one handler class across those endpoints.
@JvmSynthetic
internal fun <T> jsonHandler(jsonMapper: JsonMapper, type: Class<T>): Handler<T> =
    jsonResponseHandler {
        jsonMapper.readValue(it, classTypeRef(type))
    }

// Parameterized types need their full Jackson type reference.
@JvmSynthetic
internal inline fun <reified T> jsonHandler(jsonMapper: JsonMapper): Handler<T> =
    jsonResponseHandler {
        jsonMapper.readValue(it, jacksonTypeRef<T>())
    }

private inline fun <T> jsonResponseHandler(crossinline read: (InputStream) -> T): Handler<T> =
    object : Handler<T> {
        override fun handle(response: HttpResponse): T =
            try {
                read(response.body())
            } catch (e: Exception) {
                throw OpenAIInvalidDataException("Error reading response", e)
                    .withHeaders(response.headers())
            }
    }
