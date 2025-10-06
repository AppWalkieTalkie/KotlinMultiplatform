package com.example.appwalkietalkie

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform