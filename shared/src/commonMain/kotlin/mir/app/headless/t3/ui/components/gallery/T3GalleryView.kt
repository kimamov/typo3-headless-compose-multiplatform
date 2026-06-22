package mir.app.headless.t3.ui.components.gallery

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mir.app.headless.t3.model.T3GalleryImage

@Composable
internal fun T3GalleryView(
    images: List<T3GalleryImage>,
    columns: Int = 1,
    modifier: Modifier = Modifier,
) {
    val imageItems = images.filter { T3GalleryParser.isImageMimeType(it.mimeType) }
    if (imageItems.isEmpty()) return

    val columnCount = columns.coerceAtLeast(1)
    val rows = imageItems.chunked(columnCount)

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        rows.forEach { rowImages ->
            if (columnCount == 1) {
                rowImages.forEach { image ->
                    T3RemoteImage(
                        image = image,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                    )
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    rowImages.forEach { image ->
                        T3RemoteImage(
                            image = image,
                            modifier = Modifier
                                .weight(1f)
                                .padding(vertical = 4.dp),
                        )
                    }
                }
            }
        }
    }
}
