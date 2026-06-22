package mir.app.headless.t3.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mir.app.headless.t3.model.T3ContentElement
import mir.app.headless.t3.registry.T3ComponentRegistry

@Composable
fun T3ComponentRenderer(
    elements: List<T3ContentElement>,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        elements.forEach { element ->
            T3ComponentRegistry.Render(
                element = element,
                onNavigate = onNavigate,
            )
        }
    }
}
