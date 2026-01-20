package ar.reloadergames.mmorg

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform