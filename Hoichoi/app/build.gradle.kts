plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.ketoy.compiler)
}

android {
    namespace = "dev.ketoy.hoichoi"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "dev.ketoy.hoichoi"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    buildFeatures {
        compose = true
    }
}

// KetoyVM: compile this app module's `@KetoyComposable` closure into a `main.ktx`
// bundle emitted into `src/main/assets/ketoy/`. The embedded K2 compiler
// (version-pinned inside the Ketoy Gradle plugin) does the KBC lowering, so this
// app's own Kotlin/AGP/Gradle versions stay free of any Ketoy compiler on the
// classpath (the ADR-0004 version-decoupling contract).
ketoy {
    exportFromAppModule = true
    bundleId = "main"
    bundleVariant = "debug"
    capabilityRegistryFile = file("ketoy-capabilities.json")
}

dependencies {
    // ── Ketoy SDK ───────────────────────────────────────────────────────
    implementation(platform(libs.ketoy.bom))
    implementation(libs.ketoy.runtime)
    implementation(libs.ketoy.koin)
    implementation(libs.ketoy.adapters.material3)
    implementation(libs.ketoy.capabilities.core)
    implementation(libs.ketoy.capabilities.navigation)

    // ── DI ──────────────────────────────────────────────────────────────
    implementation(platform(libs.koin.bom))
    implementation(libs.koin.android)
    implementation(libs.koin.androidx.compose)

    // ── Networking (TVMaze over Ktor) ───────────────────────────────────
    implementation(libs.ktor.client.core)
    implementation(libs.ktor.client.okhttp)
    implementation(libs.ktor.client.content.negotiation)
    implementation(libs.ktor.serialization.kotlinx.json)
    implementation(libs.kotlinx.serialization.json)

    // ── Image loading (remote TVMaze posters/banners) ───────────────────
    implementation(libs.coil.compose)

    // ── AndroidX ────────────────────────────────────────────────────────
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.datastore.preferences)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.extended)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}
