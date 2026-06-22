package mir.app.headless.t3.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.serialization.json.JsonObject
import mir.app.headless.t3.ui.components.gallery.T3GalleryParser
import mir.app.headless.t3.ui.components.gallery.T3GalleryView
import mir.app.headless.t3.util.T3JsonFields
import mir.app.headless.t3.util.T3HtmlParser

@Composable
internal fun T3CeHeaderBlock(content: JsonObject) {
    val header = T3JsonFields.string(content, "header")
    val subheader = T3JsonFields.string(content, "subheader")

    if (header.isNotBlank()) {
        Text(
            text = header,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = if (subheader.isNotBlank()) 4.dp else 8.dp),
        )
    }
    if (subheader.isNotBlank()) {
        Text(
            text = subheader,
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.padding(bottom = 8.dp),
        )
    }
}

@Composable
fun T3CeContentSection(
    content: JsonObject,
    onNavigate: (String) -> Unit,
    showGallery: Boolean = false,
    galleryColumns: Int? = null,
) {
    val bodytext = T3JsonFields.string(content, "bodytext")
    val images = if (showGallery) T3GalleryParser.parseGallery(content) else emptyList()
    val columns = galleryColumns ?: T3GalleryParser.parseColumnCount(content)

    Column(modifier = Modifier.fillMaxWidth()) {
        T3CeHeaderBlock(content)
        if (showGallery && images.isNotEmpty()) {
            T3GalleryView(
                images = images,
                columns = columns,
                modifier = Modifier.padding(bottom = if (bodytext.isNotBlank()) 8.dp else 0.dp),
            )
        }
        if (bodytext.isNotBlank()) {
            T3HtmlParser.HtmlText(
                html = bodytext,
                onNavigate = onNavigate,
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}
