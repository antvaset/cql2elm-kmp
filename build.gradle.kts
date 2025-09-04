@file:OptIn(ExperimentalWasmDsl::class)

import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    kotlin("multiplatform") version "2.2.10"
    id("com.android.library") version "8.10.1"
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation("info.cqframework:cql-to-elm:4.0.0-SNAPSHOT")
            implementation("org.jetbrains.kotlinx:kotlinx-io-core:0.8.0")
        }
        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }

    androidTarget {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }

    jvm()
    jvmToolchain(17)

    js {
        browser()
        nodejs()
        binaries.executable()
    }

    wasmJs {
        browser()
        nodejs()
        binaries.executable()
    }
}

android {
    namespace = "com.example.cql2elm"
    compileSdk = 36
    defaultConfig {
        minSdk = 24
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}
