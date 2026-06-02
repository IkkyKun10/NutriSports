package org.riezki.nutrisports

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform