plugins {
    id("com.android.application")
}

android {
    namespace = "com.example.linearlayout"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.linearlayout"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.7.1")
}
