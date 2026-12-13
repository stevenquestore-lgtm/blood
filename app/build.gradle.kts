plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "ru.blood.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "ru.blood.app"
        minSdk = 26
        targetSdk = 35
        val releaseVersion = System.getenv("GITHUB_REF_NAME")?.removePrefix("v") ?: "1.0.0"
        val versionParts = releaseVersion.split(".").map { it.toIntOrNull() ?: 0 }
        versionCode = (versionParts.getOrElse(0) { 1 } * 1_000_000) +
            (versionParts.getOrElse(1) { 0 } * 1_000) + versionParts.getOrElse(2) { 0 }
        versionName = releaseVersion
    }

    buildFeatures { compose = true }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.activity:activity-compose:1.10.0")
    implementation(platform("androidx.compose:compose-bom:2024.12.01"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    debugImplementation("androidx.compose.ui:ui-tooling")
}
