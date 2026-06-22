package mir.app.headless.t3.model

data class T3MenuItem(
    val title: String = "",
    val link: String = "",
    val target: String = "",
    val abstract: String = "",
    val children: List<T3MenuItem> = emptyList(),
    val sectionContent: List<T3SectionContentItem> = emptyList(),
)

data class T3SectionContentItem(
    val uid: Int = 0,
    val header: String = "",
)

data class T3MediaFile(
    val publicUrl: String,
    val title: String = "",
    val filename: String = "",
    val size: String = "",
    val mimeType: String = "",
)
