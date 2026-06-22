package mir.app.headless.t3.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import mir.app.headless.t3.model.T3ContentElement
import mir.app.headless.t3.util.T3JsonFields

@Composable
fun T3CeHeader(
    element: T3ContentElement,
    onNavigate: (String) -> Unit,
) {
    val content = element.content
    val header = T3JsonFields.string(content, "header")
    val subheader = T3JsonFields.string(content, "subheader")
    val position = T3JsonFields.string(content, "headerPosition")
    val textAlign = if (position == "center") TextAlign.Center else TextAlign.Start

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
    ) {
        if (header.isNotBlank()) {
            Text(
                text = header,
                style = MaterialTheme.typography.headlineSmall,
                textAlign = textAlign,
                modifier = Modifier.fillMaxWidth(),
            )
        }
        if (subheader.isNotBlank()) {
            Text(
                text = subheader,
                style = MaterialTheme.typography.titleMedium,
                textAlign = textAlign,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
            )
        }
    }
}
