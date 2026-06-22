package mir.app.headless

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform