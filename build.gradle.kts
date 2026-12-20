plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.example.videowall"
    compileSdk = 34
    defaultConfig {
        applicationId = "com.example.videowall"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
        ndk { abiFilters += listOf("arm64-v8a", "armeabi-v7a") }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
    // required by youtubedl-android (native binaries must be extracted)
    packaging { jniLibs { useLegacyPackaging = true } }
}
dependencies {
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.4")
    implementation("androidx.media3:media3-exoplayer:1.3.1")
    // yt-dlp for Android: downloads from YouTube, TikTok, Instagram, Facebook...
    // check the latest version on GitHub: JunkFood02/youtubedl-android
    implementation("io.github.junkfood02.youtubedl-android:library:0.17.2")
}
