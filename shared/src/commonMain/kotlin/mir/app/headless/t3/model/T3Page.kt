package mir.app.headless.t3.model

import kotlinx.serialization.Serializable

@Serializable
data class T3Meta(
    val title: String = "",
    val subtitle: String = "",
    val abstract: String = "",
    val description: String = "",
    val keywords: String = "",
    val canonical: String = "",
    val ogTitle: String = "",
    val ogDescription: String = "",
    val twitterTitle: String = "",
    val twitterDescription: String = "",
)

@Serializable
data class T3PageAppearance(
    val layout: String = "",
    val backendLayout: String = "",
)

@Serializable
data class T3Page(
    val id: Int = 0,
    val type: String = "",
    val slug: String = "/",
    val meta: T3Meta = T3Meta(),
    val breadcrumbs: List<T3Navigation> = emptyList(),
    val appearance: T3PageAppearance = T3PageAppearance(),
    @Serializable(with = T3PageContentMapSerializer::class)
    val content: Map<String, List<T3ContentElement>> = emptyMap(),
    val i18n: List<T3I18n> = emptyList(),
    val redirectUrl: String? = null,
    val statusCode: Int? = null,
)
