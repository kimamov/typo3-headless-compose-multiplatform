package mir.app.headless.t3.api

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.header
import mir.app.headless.t3.model.T3InitialData
import mir.app.headless.t3.model.T3Page
import kotlinx.serialization.json.Json

class T3ApiClient(
    private val config: T3Config = T3Config(),
    private val httpClient: HttpClient = createT3HttpClient(),
) {
    suspend fun getInitialData(): T3InitialData {
        return httpClient.get(buildUrl(config.initialDataEndpoint)) {
            header("Accept", "application/json")
        }.body()
    }

    suspend fun getPage(path: String): T3Page {
        val normalizedPath = if (path.isBlank() || path == "/") "/" else path
        return httpClient.get(buildUrl(normalizedPath)) {
            header("Accept", "application/json")
        }.body()
    }

    private fun buildUrl(path: String): String {
        val base = config.baseUrl.trimEnd('/')
        return if (path.startsWith("http://") || path.startsWith("https://")) {
            path
        } else if (path.startsWith("/")) {
            "$base$path"
        } else {
            "$base/$path"
        }
    }

    companion object {
        val json = Json {
            ignoreUnknownKeys = true
            isLenient = true
            coerceInputValues = true
        }
    }
}
