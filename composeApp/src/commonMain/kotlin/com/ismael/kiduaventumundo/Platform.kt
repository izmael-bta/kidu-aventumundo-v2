package com.ismael.kiduaventumundo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform