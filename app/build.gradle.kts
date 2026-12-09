plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "fr.example.listecourses"
    compileSdk = 36

    defaultConfig {
        applicationId = "fr.example.listecourses"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
