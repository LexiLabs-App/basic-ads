import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.android.kotlin.multiplatform.library)
    alias(libs.plugins.jetbrains.compose)
    alias(libs.plugins.jetbrains.kotlin.multiplatform)
    alias(libs.plugins.jetbrains.kotlin.plugin.compose)
}

val bundleId = "app.lexilabs.example.basic.ads"

kotlin {

    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "ComposeApp"
            isStatic = true
        }
        // Required to use SwiftPM with XCFrameworks instead of Cocoapods
        compilerOptions {
            freeCompilerArgs.add("-Xbinary=bundleId=$bundleId")
        }
    }

    sourceSets {

        androidMain.dependencies {
            implementation(libs.bundles.compose.android)
            implementation(libs.google.ads)
            implementation(libs.google.ump)
        }
        commonMain.dependencies {
            implementation(libs.bundles.compose.common)
            implementation(libs.androidx.lifecycle.viewmodel)
            implementation(libs.androidx.lifecycle.runtime.compose)
            implementation(libs.lexilabs.basic.ads)
            implementation(libs.lexilabs.basic.logging)
        }
    }

    android {
        namespace = bundleId
        compileSdk {
            version = release(libs.versions.sdk.compile.major.get().toInt()) {
                minorApiLevel = libs.versions.sdk.compile.minor.get().toInt()
            }
        }
        minSdk = libs.versions.sdk.min.get().toInt()
        withHostTest {  }
        androidResources {
            enable = true
        }
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_26)
        }
        @Suppress("UnstableApiUsage")
        optimization {
            minify = true
        }
    }
}
