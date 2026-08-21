import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

kotlin {
    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "Shared"
            isStatic = true
        }
    }
    
    android {
       namespace = "com.truelokal.vetra.shared"
       compileSdk = libs.versions.android.compileSdk.get().toInt()
       minSdk = libs.versions.android.minSdk.get().toInt()
    
       compilerOptions {
           jvmTarget = JvmTarget.JVM_11
       }
       androidResources {
           enable = true
       }
       withHostTest {
           isIncludeAndroidResources = true
       }
       withDeviceTestBuilder {
           sourceSetTreeName = "test"
       }.configure {
           instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
       }
    }
    
    sourceSets {
        androidMain.dependencies {
            implementation("io.ktor:ktor-client-okhttp:3.5.0") // Android

            implementation(libs.compose.uiToolingPreview)
            implementation(libs.compose.uiTooling)
        }
        commonMain.dependencies {
            // Networking Dependencies
            implementation("io.ktor:ktor-client-core:3.5.0")
            implementation("io.ktor:ktor-client-content-negotiation:3.5.0")
            implementation("io.ktor:ktor-serialization-kotlinx-json:3.5.0")
            implementation("io.ktor:ktor-client-logging:3.5.0")
            implementation("io.ktor:ktor-client-websockets:3.5.0")

            // Async Image Loading using Kamel Dependency !
            implementation("media.kamel:kamel-image-default:1.0.9")
            implementation("media.kamel:kamel-image:1.0.9")

            // Coil Image Loading!
            implementation("io.coil-kt.coil3:coil-compose:3.3.0")
//            implementation("io.coil-kt.coil3:coil-network:3.3.0")

            // Kotlin Coroutines !
            implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")

            // Shimmering effect for KMP
            implementation("com.valentinilk.shimmer:compose-shimmer:1.4.0")

            // Materials Icons Extended !
            implementation("org.jetbrains.compose.material:material-icons-core:1.7.3")
            implementation("org.jetbrains.compose.material:material-icons-extended:1.7.3")

            // File picking for compose multiplatform
            implementation("io.github.vinceglb:filekit-core:0.8.8")
            implementation("io.github.vinceglb:filekit-compose:0.8.8")
            implementation("io.github.vinceglb:filekit-dialogs:0.13.0")
            implementation("io.github.vinceglb:filekit-dialogs-compose:0.13.0")
            implementation("io.github.vinceglb:filekit-coil:0.13.0")

            // Multiplatform Settings
            implementation("com.russhwolf:multiplatform-settings-no-arg:1.3.0")

            // Compose Charts !
            implementation("io.github.ehsannarmani:compose-charts:0.2.5")

            // Navigation
            implementation("org.jetbrains.androidx.navigation:navigation-compose:2.9.2")

            // ViewModel
            implementation("org.jetbrains.androidx.lifecycle:lifecycle-viewmodel-compose:2.9.0")
            implementation("org.jetbrains.androidx.lifecycle:lifecycle-runtime-compose:2.9.0")

            // Camera K
            // Core library
            implementation("io.github.kashif-mehmood-km:camerak:1.1")

            // Optional plugins
            implementation("io.github.kashif-mehmood-km:image_saver_plugin:1.1")
            implementation("io.github.kashif-mehmood-km:qr_scanner_plugin:1.1")
            implementation("io.github.kashif-mehmood-km:ocr_plugin:1.1")
            implementation("io.github.kashif-mehmood-km:video_recorder_plugin:1.1")
            implementation("io.github.kashif-mehmood-km:analyzer_plugin:1.1")

            // Compose Video Player
            implementation("io.github.kdroidfilter:composemediaplayer:0.11.3")

            // Compose Audio Player
            implementation("io.github.kdroidfilter:composemediaplayer-audio:0.11.3")

            // Compose Nav Graph
//            implementation("com.github.skydoves:compose-nav-graph-annotations:0.2.1")

            // KScan
            implementation("io.github.ismai117:KScan:0.9.2")

            // Splash screen
//            implementation("io.github.kmpbits:splash-runtime:1.4.0")

            // Icon Libraries
//            implementation("com.composables:icons-bootstrap-fill-cmp:2.2.1")
//            implementation("com.composables:icons-bootstrap-outline-cmp:2.2.1")
//
//            implementation("com.composables:icons-codicons-cmp:2.2.1")
//
//            implementation("com.composables:icons-feather-cmp:2.2.1")
//
//            implementation("com.composables:icons-font-awesome-solid-cmp:2.2.1")
//            implementation("com.composables:icons-font-awesome-regular-cmp:2.2.1")
//            implementation("com.composables:icons-font-awesome-brands-cmp:2.2.1")
//
//            implementation("com.composables:icons-heroicons-outline-cmp:2.2.1")
//            implementation("com.composables:icons-heroicons-solid-cmp:2.2.1")
//            implementation("com.composables:icons-heroicons-mini-cmp:2.2.1")
//            implementation("com.composables:icons-heroicons-micro-cmp:2.2.1")
//
//            implementation("com.composables:icons-lucide-cmp:2.2.1")
//
//            implementation("com.composables:icons-material-icons-filled-cmp:2.2.1")
//            implementation("com.composables:icons-material-icons-outlined-cmp:2.2.1")
//            implementation("com.composables:icons-material-icons-rounded-cmp:2.2.1")
//            implementation("com.composables:icons-material-icons-sharp-cmp:2.2.1")
//            implementation("com.composables:icons-material-icons-twotone-cmp:2.2.1")
//
//            implementation("com.composables:icons-material-symbols-outlined-cmp:2.2.1")
//            implementation("com.composables:icons-material-symbols-rounded-cmp:2.2.1")
//            implementation("com.composables:icons-material-symbols-sharp-cmp:2.2.1")
//            implementation("com.composables:icons-material-symbols-outlined-filled-cmp:2.2.1")
//            implementation("com.composables:icons-material-symbols-rounded-filled-cmp:2.2.1")
//            implementation("com.composables:icons-material-symbols-sharp-filled-cmp:2.2.1")
//
//            implementation("com.composables:icons-radix-cmp:2.2.1")
//
//            implementation("com.composables:icons-tabler-outline-cmp:2.2.1")
//            implementation("com.composables:icons-tabler-filled-cmp:2.2.1")

            // DI (Koin)
            implementation("io.insert-koin:koin-core:4.1.1")
            implementation("io.insert-koin:koin-compose:4.1.1")
            implementation("io.insert-koin:koin-compose-viewmodel:4.1.1")

            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
        iosMain.dependencies {
            implementation("io.ktor:ktor-client-darwin:3.5.0") // iOS
        }
    }
}

dependencies {
    androidRuntimeClasspath(libs.compose.uiTooling)
}