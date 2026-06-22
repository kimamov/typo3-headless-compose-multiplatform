package mir.app.headless.t3.model

import kotlinx.serialization.KSerializer
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.MapSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonDecoder
import kotlinx.serialization.json.JsonObject

/**
 * TYPO3 Headless returns page content as a colPos map (`{"colPos0": [...]}`),
 * but some pages (e.g. `/pages/simple`) return an empty array (`[]`) instead.
 */
object T3PageContentMapSerializer : KSerializer<Map<String, List<T3ContentElement>>> {
    private val delegate = MapSerializer(String.serializer(), ListSerializer(T3ContentElement.serializer()))

    override val descriptor: SerialDescriptor = delegate.descriptor

    override fun deserialize(decoder: Decoder): Map<String, List<T3ContentElement>> {
        val jsonDecoder = decoder as? JsonDecoder
            ?: return decoder.decodeSerializableValue(delegate)

        return when (val element = jsonDecoder.decodeJsonElement()) {
            is JsonArray -> emptyMap()
            is JsonObject -> jsonDecoder.json.decodeFromJsonElement(delegate, element)
            else -> emptyMap()
        }
    }

    override fun serialize(encoder: Encoder, value: Map<String, List<T3ContentElement>>) {
        delegate.serialize(encoder, value)
    }
}
