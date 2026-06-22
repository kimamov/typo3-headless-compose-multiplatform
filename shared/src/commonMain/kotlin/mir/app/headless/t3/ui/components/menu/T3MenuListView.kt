package mir.app.headless.t3.ui.components.menu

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
import mir.app.headless.t3.model.T3MenuItem
import mir.app.headless.t3.util.T3LinkUtils

@Composable
internal fun T3MenuListView(
    items: List<T3MenuItem>,
    onNavigate: (String) -> Unit,
    showAbstract: Boolean = false,
    showSectionContent: Boolean = false,
    depth: Int = 0,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(start = (depth * 12).dp),
    ) {
        items.forEach { item ->
            if (item.link.isNotBlank()) {
                TextButton(
                    onClick = {
                        if (T3LinkUtils.isInternalCmsLink(item.link)) {
                            onNavigate(item.link)
                        } else {
                            openUrl(item.link)
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = item.title.ifBlank { item.link },
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            } else if (item.title.isNotBlank()) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.padding(vertical = 4.dp),
                )
            }

            if (showAbstract && item.abstract.isNotBlank()) {
                Text(
                    text = item.abstract,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = 8.dp, bottom = 4.dp),
                )
            }

            if (showSectionContent && item.sectionContent.isNotEmpty()) {
                Column(modifier = Modifier.padding(start = 16.dp, bottom = 8.dp)) {
                    item.sectionContent.forEach { sectionItem ->
                        Text(
                            text = "• ${sectionItem.header}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(vertical = 2.dp),
                        )
                    }
                }
            }

            if (item.children.isNotEmpty()) {
                T3MenuListView(
                    items = item.children,
                    onNavigate = onNavigate,
                    showAbstract = showAbstract,
                    showSectionContent = showSectionContent,
                    depth = depth + 1,
                )
            }
        }
    }
}
