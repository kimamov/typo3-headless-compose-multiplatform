package mir.app.headless.t3.model

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject

@Serializable
data class T3Appearance(
    val layout: String = "default",
    val frameClass: String = "default",
    val spaceBefore: String = "",
    val spaceAfter: String = "",
)

@Serializable
data class T3ContentElement(
    val id: Int = 0,
    val type: String = "",
    val colPos: Int = 0,
    val categories: String = "",
    val appearance: T3Appearance = T3Appearance(),
    val content: JsonObject = JsonObject(emptyMap()),
)
