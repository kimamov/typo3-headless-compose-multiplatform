package mir.app.headless.t3.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import mir.app.headless.platform.openUrl
import mir.app.headless.t3.model.T3ContentElement
import mir.app.headless.t3.model.T3MediaFile

@Composable
fun T3CeUploads(
    element: T3ContentElement,
    onNavigate: (String) -> Unit,
) {
    val files = parseUploadMedia(element.content)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
    ) {
        T3CeContentSection(
            content = element.content,
            onNavigate = onNavigate,
            showGallery = false,
        )

        files.forEach { file ->
            TextButton(
                onClick = { openUrl(file.publicUrl) },
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = file.title.ifBlank { file.filename.ifBlank { file.publicUrl } },
                        style = MaterialTheme.typography.bodyLarge,
                    )
                    if (file.size.isNotBlank()) {
                        Text(
                            text = file.size,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }
    }
}

private fun parseUploadMedia(content: JsonObject): List<T3MediaFile> {
    return content["media"]?.jsonArray?.mapNotNull { item ->
        val mediaObject = item.jsonObject
        val publicUrl = mediaObject["publicUrl"]?.jsonPrimitive?.contentOrNull ?: return@mapNotNull null
        val properties = mediaObject["properties"]?.jsonObject
        T3MediaFile(
            publicUrl = publicUrl,
            title = properties?.get("title")?.jsonPrimitive?.contentOrNull.orEmpty(),
            filename = properties?.get("filename")?.jsonPrimitive?.contentOrNull.orEmpty(),
            size = properties?.get("size")?.jsonPrimitive?.contentOrNull.orEmpty(),
            mimeType = properties?.get("mimeType")?.jsonPrimitive?.contentOrNull.orEmpty(),
        )
    }.orEmpty()
}
