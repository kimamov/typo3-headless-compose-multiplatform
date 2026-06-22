package mir.app.headless.t3.navigation

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import mir.app.headless.t3.util.T3LinkUtils

data class T3Route(
    val path: String = "/",
    val query: String = "",
) {
    val apiPath: String
        get() = if (query.isBlank()) path else "$path?$query"

    fun matchesPath(otherPath: String): Boolean {
        val normalizedOther = if (otherPath.isBlank()) "/" else otherPath
        return path == normalizedOther
    }
}

class T3Navigator(
    initialRoute: T3Route = T3Route(),
) {
    private val _currentRoute = MutableStateFlow(initialRoute)
    val currentRoute: StateFlow<T3Route> = _currentRoute.asStateFlow()

    private val _backStack = MutableStateFlow<List<T3Route>>(emptyList())
    val backStack: StateFlow<List<T3Route>> = _backStack.asStateFlow()

    private val _navigationDirection = MutableStateFlow(T3NavigationDirection.Replace)
    val navigationDirection: StateFlow<T3NavigationDirection> = _navigationDirection.asStateFlow()

    fun navigate(href: String, baseUrl: String = "https://api.t3pwa.com") {
        val route = if (T3LinkUtils.isInternalCmsLink(href, baseUrl)) {
            T3LinkUtils.normalizeInternalPath(href, baseUrl)
        } else {
            return
        }
        navigate(route)
    }

    fun navigate(route: T3Route) {
        val current = _currentRoute.value
        if (current == route) return
        _backStack.value = _backStack.value + current
        _navigationDirection.value = T3NavigationDirection.Forward
        _currentRoute.value = route
    }

    fun replace(route: T3Route) {
        _navigationDirection.value = T3NavigationDirection.Replace
        _currentRoute.value = route
    }

    fun navigateBack(): Boolean {
        val stack = _backStack.value
        if (stack.isEmpty()) return false
        _navigationDirection.value = T3NavigationDirection.Back
        _currentRoute.value = stack.last()
        _backStack.value = stack.dropLast(1)
        return true
    }
}
