package mir.app.headless.t3.ui.components.menu

import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.intOrNull
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import mir.app.headless.t3.model.T3MenuItem
import mir.app.headless.t3.model.T3SectionContentItem

internal object T3MenuParser {
    fun parseMenu(content: JsonObject): List<T3MenuItem> {
        return content["menu"]?.jsonArray?.map { parseMenuItem(it.jsonObject) }.orEmpty()
    }

    private fun parseMenuItem(item: JsonObject): T3MenuItem {
        val children = item["children"]?.jsonArray?.map { parseMenuItem(it.jsonObject) }.orEmpty()
        val sectionContent = item["content"]?.jsonArray?.mapNotNull { contentElement ->
            val contentObject = contentElement.jsonObject
            val header = contentObject["header"]?.jsonPrimitive?.contentOrNull.orEmpty()
            if (header.isBlank()) return@mapNotNull null
            T3SectionContentItem(
                uid = contentObject["uid"]?.jsonPrimitive?.intOrNull ?: 0,
                header = header,
            )
        }.orEmpty()

        return T3MenuItem(
            title = item["title"]?.jsonPrimitive?.contentOrNull.orEmpty(),
            link = item["link"]?.jsonPrimitive?.contentOrNull.orEmpty(),
            target = item["target"]?.jsonPrimitive?.contentOrNull.orEmpty(),
            abstract = item["abstract"]?.jsonPrimitive?.contentOrNull.orEmpty(),
            children = children,
            sectionContent = sectionContent,
        )
    }
}
