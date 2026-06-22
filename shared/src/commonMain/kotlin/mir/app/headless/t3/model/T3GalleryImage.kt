package mir.app.headless.t3.model

data class T3GalleryImage(
    val publicUrl: String,
    val alternative: String = "",
    val title: String = "",
    val width: Int? = null,
    val height: Int? = null,
    val mimeType: String = "",
)
