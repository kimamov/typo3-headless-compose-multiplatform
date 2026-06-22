package mir.app.headless.t3.ui.components.gallery

import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.intOrNull
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import mir.app.headless.t3.model.T3GalleryImage

internal object T3GalleryParser {
    fun parseGallery(content: JsonObject): List<T3GalleryImage> {
        val gallery = content["gallery"]?.jsonObject ?: return emptyList()
        val rows = gallery["rows"]?.jsonObject ?: return emptyList()

        return rows.values.flatMap { rowElement ->
            val columns = rowElement.jsonObject["columns"]?.jsonObject ?: return@flatMap emptyList()
            columns.values.mapNotNull(::parseGalleryColumn)
        }
    }

    fun parseColumnCount(content: JsonObject): Int {
        return content["gallery"]
            ?.jsonObject
            ?.get("count")
            ?.jsonObject
            ?.get("columns")
            ?.jsonPrimitive
            ?.intOrNull
            ?.coerceAtLeast(1)
            ?: 1
    }

    fun isImageMimeType(mimeType: String): Boolean {
        return mimeType.startsWith("image/") || mimeType.isBlank()
    }

    private fun parseGalleryColumn(columnElement: JsonElement): T3GalleryImage? {
        val column = columnElement.jsonObject
        val publicUrl = column["publicUrl"]?.jsonPrimitive?.contentOrNull ?: return null
        val properties = column["properties"]?.jsonObject
        val dimensions = properties?.get("dimensions")?.jsonObject

        return T3GalleryImage(
            publicUrl = publicUrl,
            alternative = properties?.get("alternative")?.jsonPrimitive?.contentOrNull.orEmpty(),
            title = properties?.get("title")?.jsonPrimitive?.contentOrNull.orEmpty(),
            width = dimensions?.get("width")?.jsonPrimitive?.intOrNull,
            height = dimensions?.get("height")?.jsonPrimitive?.intOrNull,
            mimeType = properties?.get("mimeType")?.jsonPrimitive?.contentOrNull.orEmpty(),
        )
    }
}
