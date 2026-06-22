package mir.app.headless.t3.util

import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.intOrNull
import kotlinx.serialization.json.jsonPrimitive

internal object T3JsonFields {
    fun string(content: JsonObject, key: String): String {
        return content[key]?.let { element ->
            (element as? JsonPrimitive)?.contentOrNull
        }.orEmpty()
    }

    fun int(content: JsonObject, key: String): Int? {
        return content[key]?.jsonPrimitive?.intOrNull
    }
}
