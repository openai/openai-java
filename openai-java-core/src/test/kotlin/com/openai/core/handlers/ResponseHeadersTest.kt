package com.openai.core.handlers

import com.fasterxml.jackson.core.JsonProcessingException
import com.fasterxml.jackson.core.type.TypeReference
import com.fasterxml.jackson.databind.json.JsonMapper
import com.openai.core.http.Headers
import com.openai.core.http.HttpResponse
import com.openai.core.jsonMapper
import com.openai.errors.OpenAIException
import com.openai.errors.OpenAIInvalidDataException
import com.openai.errors.OpenAIIoException
import com.openai.errors.SseException
import java.io.InputStream
import java.io.InterruptedIOException
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource
import org.mockito.kotlin.any
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

internal class ResponseHeadersTest {
    private val headers =
        Headers.builder()
            .put("x-request-id", "req_test")
            .put("Set-Cookie", "synthetic-cookie")
            .build()

    private fun assertResponseHeaders(error: OpenAIException) {
        assertThat(error.headers()).contains(headers)
        assertThat(error.headers().get().values("x-request-id")).containsExactly("req_test")
        assertThat(error.message).doesNotContain("req_test", "synthetic-cookie")
        assertThat(error.toString()).doesNotContain("req_test", "synthetic-cookie")
        assertThat(error.stackTraceToString()).doesNotContain("req_test", "synthetic-cookie")
    }

    @Test
    fun jsonHandlersDecodeConcreteAndParameterizedValues() {
        val mapper = jsonMapper()
        val number = jsonHandler(mapper, Long::class.javaObjectType)
        val numbers = jsonHandler<List<Long>>(mapper)

        assertThat(number.handle(response("42".byteInputStream()))).isEqualTo(42L)
        assertThat(numbers.handle(response("[42]".byteInputStream()))).containsExactly(42L)
    }

    @Test
    fun concreteResponsesUseCustomTypeReferenceReaders() {
        val mapper =
            object : JsonMapper(jsonMapper()) {
                override fun <T> readValue(src: InputStream, valueTypeRef: TypeReference<T>): T =
                    if (valueTypeRef.type == Long::class.javaObjectType) {
                        super.readValue("42", valueTypeRef)
                    } else {
                        super.readValue(src, valueTypeRef)
                    }
            }

        val number = jsonHandler(mapper, Long::class.javaObjectType)
        assertThat(number.handle(response("0".byteInputStream()))).isEqualTo(42L)
    }

    @Test
    fun malformedJsonRetainsHeaders() {
        val response = response("{".byteInputStream())
        val error =
            assertThrows<OpenAIInvalidDataException> {
                jsonHandler(jsonMapper(), String::class.java).handle(response)
            }
        assertResponseHeaders(error)
        assertThat(error)
            .hasMessage("Error reading response")
            .hasCauseInstanceOf(JsonProcessingException::class.java)
    }

    @Test
    fun bodyReadTimeoutRetainsHeadersAndCause() {
        val timeout = InterruptedIOException("timeout")
        val response = response(failingBody(timeout))
        val error =
            assertThrows<OpenAIInvalidDataException> {
                jsonHandler<Map<String, String>>(jsonMapper()).handle(response)
            }
        assertResponseHeaders(error)
        assertThat(error).hasMessage("Error reading response").hasCause(timeout)
    }

    @Test
    fun streamReadTimeoutRetainsHeadersAndCause() {
        val timeout = InterruptedIOException("timeout")
        val response = response(failingBody(timeout))
        val error =
            assertThrows<OpenAIIoException> {
                sseHandler(jsonMapper()).handle(response).use { it.stream().count() }
            }
        assertResponseHeaders(error)
        assertThat(error).hasMessage("Stream failed").hasCause(timeout)
    }

    @ParameterizedTest
    @ValueSource(strings = ["{", "[]"])
    fun sseJsonFailuresRetainHeaders(data: String) {
        val response = response("data: $data\n\n".byteInputStream())
        val error =
            assertThrows<OpenAIInvalidDataException> {
                sseHandler(jsonMapper()).mapJson<Map<String, String>>().handle(response).use {
                    it.stream().count()
                }
            }
        assertResponseHeaders(error)
        assertThat(error)
            .hasMessage("Error reading response")
            .hasCauseInstanceOf(JsonProcessingException::class.java)
    }

    @Test
    fun sseServerErrorRetainsHeaders() {
        val body = "data: {\"error\":{\"message\":\"test failure\"}}\n\n"
        val error =
            assertThrows<SseException> {
                sseHandler(jsonMapper()).handle(response(body.byteInputStream())).use {
                    it.stream().count()
                }
            }
        assertResponseHeaders(error)
        assertThat(error.statusCode()).isEqualTo(200)
    }

    @Test
    fun consumerExceptionsAreNotEnriched() {
        val expected = OpenAIInvalidDataException("consumer failed")
        val response = response("data: {}\n\n".byteInputStream())
        val error =
            assertThrows<OpenAIInvalidDataException> {
                sseHandler(jsonMapper()).mapJson<Map<String, String>>().handle(response).use {
                    it.stream().forEach { throw expected }
                }
            }
        assertThat(error).isSameAs(expected)
        assertThat(error.headers()).isEmpty()
    }

    @Test
    fun exceptionsWithoutResponsesHaveNoHeaders() {
        val cause = InterruptedIOException("timeout")
        val ioError = OpenAIIoException("Request failed", cause)
        val dataError = OpenAIInvalidDataException("Invalid local data", cause)
        assertThat(OpenAIException().headers()).isEmpty()
        assertThat(OpenAIException("message", cause).cause).isSameAs(cause)
        assertThat(ioError.headers()).isEmpty()
        assertThat(dataError.headers()).isEmpty()
        assertThat(ioError).hasCause(cause)
        assertThat(dataError).hasCause(cause)
        assertThat(OpenAIIoException().headers()).isEmpty()
        assertThat(OpenAIInvalidDataException().headers()).isEmpty()
        assertThat(OpenAIIoException("message").headers()).isEmpty()
        assertThat(OpenAIInvalidDataException("message").headers()).isEmpty()
    }

    private fun response(body: InputStream): HttpResponse = mock {
        whenever(it.statusCode()).thenReturn(200)
        whenever(it.headers()).thenReturn(headers)
        whenever(it.body()).thenReturn(body)
    }

    private fun failingBody(failure: InterruptedIOException): InputStream = mock {
        whenever(it.read(any<ByteArray>())).thenThrow(failure)
        whenever(it.read(any<ByteArray>(), any(), any())).thenThrow(failure)
        whenever(it.read()).thenThrow(failure)
    }
}
