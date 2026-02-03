package tech.yaowen.cmpapplication

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform