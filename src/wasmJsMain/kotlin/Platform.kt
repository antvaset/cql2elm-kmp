package com.example.cql2elm

fun isBrowser(): Boolean = js("typeof process === 'undefined'")

actual fun getPlatform() = if (isBrowser()) "WASM JS (browser)" else "WASM JS (Node.js)"
