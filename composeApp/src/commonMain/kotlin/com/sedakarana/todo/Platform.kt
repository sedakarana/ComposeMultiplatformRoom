package com.sedakarana.todo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform