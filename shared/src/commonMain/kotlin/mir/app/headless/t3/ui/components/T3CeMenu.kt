package mir.app.headless.t3.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mir.app.headless.t3.model.T3ContentElement
import mir.app.headless.t3.ui.components.menu.T3MenuListView
import mir.app.headless.t3.ui.components.menu.T3MenuParser

@Composable
fun T3CeMenu(
    element: T3ContentElement,
    onNavigate: (String) -> Unit,
    showAbstract: Boolean = false,
    showSectionContent: Boolean = false,
) {
    val menuItems = T3MenuParser.parseMenu(element.content)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
    ) {
        T3CeHeaderBlock(content = element.content)
        if (menuItems.isNotEmpty()) {
            T3MenuListView(
                items = menuItems,
                onNavigate = onNavigate,
                showAbstract = showAbstract,
                showSectionContent = showSectionContent,
            )
        }
    }
}

@Composable
fun T3CeMenuPages(
    element: T3ContentElement,
    onNavigate: (String) -> Unit,
) = T3CeMenu(element, onNavigate)

@Composable
fun T3CeMenuAbstract(
    element: T3ContentElement,
    onNavigate: (String) -> Unit,
) = T3CeMenu(element, onNavigate, showAbstract = true)

@Composable
fun T3CeMenuSection(
    element: T3ContentElement,
    onNavigate: (String) -> Unit,
) = T3CeMenu(element, onNavigate, showSectionContent = true)
