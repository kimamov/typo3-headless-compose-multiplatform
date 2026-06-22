package mir.app.headless.t3.util

import mir.app.headless.t3.navigation.T3Route

object T3LinkUtils {
    fun isInternalCmsLink(href: String, baseUrl: String = "https://api.t3pwa.com"): Boolean {
        val trimmed = href.trim()
        if (trimmed.isEmpty()) return false
        if (trimmed.startsWith("/")) return true
        if (trimmed.startsWith("t3://")) return false
        if (trimmed.startsWith("mailto:")) return false
        if (trimmed.startsWith("tel:")) return false
        if (trimmed.startsWith("#")) return false

        val normalizedBase = baseUrl.trimEnd('/')
        return trimmed.startsWith(normalizedBase) || trimmed.startsWith("$normalizedBase/")
    }

    fun normalizeInternalPath(href: String, baseUrl: String = "https://api.t3pwa.com"): T3Route {
        val trimmed = href.trim()
        val withoutBase = if (trimmed.startsWith("http://") || trimmed.startsWith("https://")) {
            val normalizedBase = baseUrl.trimEnd('/')
            trimmed.removePrefix(normalizedBase).ifEmpty { "/" }
        } else {
            trimmed
        }

        val pathAndQuery = withoutBase.removePrefix("/").let { relative ->
            if (relative.isEmpty()) "/" else "/$relative"
        }

        val queryIndex = pathAndQuery.indexOf('?')
        return if (queryIndex >= 0) {
            T3Route(
                path = pathAndQuery.substring(0, queryIndex).ifEmpty { "/" },
                query = pathAndQuery.substring(queryIndex + 1),
            )
        } else {
            T3Route(path = pathAndQuery)
        }
    }

    fun buildApiPath(route: T3Route): String {
        return if (route.query.isBlank()) {
            route.path
        } else {
            "${route.path}?${route.query}"
        }
    }
}
