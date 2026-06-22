package mir.app.headless.t3.ui.components.gallery

import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage
import mir.app.headless.t3.model.T3GalleryImage

@Composable
internal fun T3RemoteImage(
    image: T3GalleryImage,
    modifier: Modifier = Modifier,
) {
    val aspectRatio = if (image.width != null && image.height != null && image.height > 0) {
        image.width.toFloat() / image.height.toFloat()
    } else {
        16f / 9f
    }

    AsyncImage(
        model = image.publicUrl,
        contentDescription = image.alternative.ifBlank { image.title }.ifBlank { null },
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(aspectRatio),
        contentScale = ContentScale.FillWidth,
    )
}
