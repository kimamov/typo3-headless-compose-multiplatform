package mir.app.headless.t3.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mir.app.headless.t3.model.T3ContentElement
import mir.app.headless.t3.ui.components.gallery.T3GalleryParser

@Composable
fun T3CeImage(
    element: T3ContentElement,
    onNavigate: (String) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
    ) {
        T3CeContentSection(
            content = element.content,
            onNavigate = onNavigate,
            showGallery = true,
            galleryColumns = T3GalleryParser.parseColumnCount(element.content),
        )
    }
}
