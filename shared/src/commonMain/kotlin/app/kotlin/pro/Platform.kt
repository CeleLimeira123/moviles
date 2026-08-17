package app.kotlin.pro

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform