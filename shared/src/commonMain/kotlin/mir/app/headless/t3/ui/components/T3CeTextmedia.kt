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
import mir.app.headless.platform.openUrl
import mir.app.headless.t3.model.T3ContentElement
import mir.app.headless.t3.ui.components.gallery.T3GalleryParser

@Composable
fun T3CeTextmedia(
    element: T3ContentElement,
    onNavigate: (String) -> Unit,
) {
    val galleryItems = T3GalleryParser.parseGallery(element.content)
    val imageItems = galleryItems.filter { T3GalleryParser.isImageMimeType(it.mimeType) }
    val mediaItems = galleryItems.filter { !T3GalleryParser.isImageMimeType(it.mimeType) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
    ) {
        T3CeContentSection(
            content = element.content,
            onNavigate = onNavigate,
            showGallery = imageItems.isNotEmpty(),
            galleryColumns = 1,
        )

        mediaItems.forEach { media ->
            TextButton(onClick = { openUrl(media.publicUrl) }) {
                Text(
                    text = media.title.ifBlank { "Open media" },
                    style = MaterialTheme.typography.bodyLarge,
                )
            }
        }
    }
}
