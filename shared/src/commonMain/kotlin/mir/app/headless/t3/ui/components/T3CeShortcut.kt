package mir.app.headless.t3.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.decodeFromJsonElement
import kotlinx.serialization.json.jsonArray
import mir.app.headless.t3.api.T3ApiClient
import mir.app.headless.t3.model.T3ContentElement
import mir.app.headless.t3.ui.T3ComponentRenderer

@Composable
fun T3CeShortcut(
    element: T3ContentElement,
    onNavigate: (String) -> Unit,
) {
    val shortcutElements = parseShortcutElements(element.content)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
    ) {
        T3ComponentRenderer(
            elements = shortcutElements,
            onNavigate = onNavigate,
        )
    }
}

private fun parseShortcutElements(content: JsonObject): List<T3ContentElement> {
    return content["shortcut"]?.jsonArray?.mapNotNull { item ->
        runCatching {
            T3ApiClient.json.decodeFromJsonElement(T3ContentElement.serializer(), item)
        }.getOrNull()
    }.orEmpty()
}
