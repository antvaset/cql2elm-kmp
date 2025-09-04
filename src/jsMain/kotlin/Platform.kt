package com.example.cql2elm

actual fun getPlatform() = if (js("typeof process === 'undefined'")) "JS (browser)" else "JS (Node.js)"
