package mir.app.headless.t3.model

import kotlinx.serialization.Serializable

@Serializable
data class T3I18n(
    val languageId: Int = 0,
    val locale: String = "",
    val title: String = "",
    val navigationTitle: String = "",
    val twoLetterIsoCode: String = "",
    val hreflang: String = "",
    val direction: String = "ltr",
    val flag: String = "",
    val link: String = "/",
    val active: Int = 0,
    val current: Int = 0,
    val available: Int = 0,
)
