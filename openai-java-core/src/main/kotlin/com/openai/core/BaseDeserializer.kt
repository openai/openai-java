package com.openai.core

import com.fasterxml.jackson.core.JsonParser
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.core.type.TypeReference
import com.fasterxml.jackson.databind.BeanProperty
import com.fasterxml.jackson.databind.DeserializationContext
import com.fasterxml.jackson.databind.JavaType
import com.fasterxml.jackson.databind.JsonDeserializer
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.deser.ContextualDeserializer
import com.fasterxml.jackson.databind.deser.std.StdDeserializer
import java.lang.reflect.ParameterizedType
import java.lang.reflect.Type
import kotlin.reflect.KClass

abstract class BaseDeserializer<T : Any>(type: KClass<T>) :
    StdDeserializer<T>(type.java), ContextualDeserializer {

    override fun createContextual(
        context: DeserializationContext,
        property: BeanProperty?,
    ): JsonDeserializer<T> {
        return this
    }

    override fun deserialize(parser: JsonParser, context: DeserializationContext): T {
        return parser.codec.deserialize(parser.readValueAsTree())
    }

    protected abstract fun ObjectCodec.deserialize(node: JsonNode): T

    @JvmSynthetic
    internal fun <T : Any> ObjectCodec.tryDeserialize(node: JsonNode, type: Class<T>): T? =
        tryDeserialize(node, classTypeRef(type))

    protected fun <T> ObjectCodec.tryDeserialize(node: JsonNode, type: TypeReference<T>): T? =
        try {
            freezeList(
                readValue(treeAsTokens(node), type),
                (type.type as? ParameterizedType)?.rawType,
            )
        } catch (e: Exception) {
            null
        }

    protected fun <T> ObjectCodec.tryDeserialize(node: JsonNode, type: JavaType): T? =
        try {
            freezeList(readValue<T>(treeAsTokens(node), type), type.rawClass)
        } catch (e: Exception) {
            null
        }

    // Both union variants and JsonField retain decoded lists directly. Preserve concrete types.
    private fun <T> freezeList(value: T, rawType: Type?): T {
        if (value !is List<*> || rawType != List::class.java) return value
        @Suppress("UNCHECKED_CAST")
        return value.toImmutable() as T
    }
}
