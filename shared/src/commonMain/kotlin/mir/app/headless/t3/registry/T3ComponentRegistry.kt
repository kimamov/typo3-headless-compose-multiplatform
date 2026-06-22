package mir.app.headless.t3.registry

import androidx.compose.runtime.Composable
import mir.app.headless.t3.model.T3ContentElement
import mir.app.headless.t3.ui.components.T3CeDefault

typealias T3ContentComposable = @Composable (
    element: T3ContentElement,
    onNavigate: (String) -> Unit,
) -> Unit

object T3ComponentRegistry {
    private val components = mutableMapOf<String, T3ContentComposable>()

    fun addComponent(type: String, component: T3ContentComposable) {
        components[type] = component
    }

    fun getComponent(type: String): T3ContentComposable? = components[type]

    @Composable
    fun Render(
        element: T3ContentElement,
        onNavigate: (String) -> Unit,
    ) {
        val renderer = components[element.type]
            ?: components["default"]
            ?: { el, nav -> T3CeDefault(el, nav) }
        renderer(element, onNavigate)
    }
}
