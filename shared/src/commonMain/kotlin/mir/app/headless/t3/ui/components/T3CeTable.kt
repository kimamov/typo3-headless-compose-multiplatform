package mir.app.headless.t3.ui.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonPrimitive
import mir.app.headless.t3.model.T3ContentElement
import mir.app.headless.t3.util.T3JsonFields

@Composable
fun T3CeTable(
    element: T3ContentElement,
    onNavigate: (String) -> Unit,
) {
    val rows = parseTableRows(element.content)
    val hasHeaderRow = (T3JsonFields.int(element.content, "tableHeaderPosition") ?: 0) == 1 && rows.isNotEmpty()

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

        if (rows.isNotEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(top = 8.dp),
            ) {
                rows.forEachIndexed { index, row ->
                    val isHeader = hasHeaderRow && index == 0
                    Row(modifier = Modifier.fillMaxWidth()) {
                        row.forEach { cell ->
                            Text(
                                text = cell,
                                style = if (isHeader) {
                                    MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                                } else {
                                    MaterialTheme.typography.bodyMedium
                                },
                                modifier = Modifier
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                            )
                        }
                    }
                    HorizontalDivider()
                }
            }
        }
    }
}

private fun parseTableRows(content: JsonObject): List<List<String>> {
    return content["bodytext"]?.jsonArray?.mapNotNull { rowElement ->
        rowElement.jsonArray.mapNotNull { cell -> cell.jsonPrimitive.contentOrNull }
    }.orEmpty()
}
