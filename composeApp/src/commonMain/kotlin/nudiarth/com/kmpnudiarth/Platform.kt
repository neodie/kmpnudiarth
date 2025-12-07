package nudiarth.com.kmpnudiarth

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform