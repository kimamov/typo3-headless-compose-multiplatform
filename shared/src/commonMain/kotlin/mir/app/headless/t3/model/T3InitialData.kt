package mir.app.headless.t3.model

import kotlinx.serialization.Serializable

@Serializable
data class T3InitialData(
    val navigation: List<T3Navigation> = emptyList(),
    val i18n: List<T3I18n> = emptyList(),
    val externalLinks: List<T3Navigation>? = null,
)
