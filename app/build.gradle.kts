plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.oan1.infinity"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.oan1.infinity"
        minSdk = 30
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }
}
