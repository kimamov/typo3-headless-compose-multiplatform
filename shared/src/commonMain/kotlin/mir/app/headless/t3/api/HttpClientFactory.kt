package mir.app.headless.t3.api

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json

expect fun createPlatformHttpClient(): HttpClient

fun createT3HttpClient(): HttpClient = createPlatformHttpClient().config {
    install(ContentNegotiation) {
        json(T3ApiClient.json)
    }
}
