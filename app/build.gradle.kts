plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "ir.habib.dastnevis"
    compileSdk = 35
    defaultConfig {
        applicationId = "ir.habib.dastnevis"
        minSdk = 28
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
