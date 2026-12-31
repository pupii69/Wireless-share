plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.pupi.wirelessshare.watch"
    compileSdk = 35

    defaultConfig {
        // Keep the same application ID on phone and watch for Wearable Data Layer access.
        applicationId = "com.pupi.wirelessshare"
        minSdk = 30
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0"
    }
}
dependencies {
    implementation("com.google.android.gms:play-services-wearable:19.0.0")
}
