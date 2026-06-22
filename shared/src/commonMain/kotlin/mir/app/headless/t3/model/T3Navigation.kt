package mir.app.headless.t3.model

import kotlinx.serialization.Serializable

@Serializable
data class T3Navigation(
    val title: String = "",
    val link: String = "",
    val target: String = "",
    val active: Int = 0,
    val current: Int = 0,
    val spacer: Int = 0,
    val hasSubpages: Int = 0,
    val children: List<T3Navigation>? = null,
)
