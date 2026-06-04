plugins {
    id("modulartemplate.android.application")
    id("modulartemplate.android.compose")
    id("modulartemplate.hilt")
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.example.modulartemplate"

    defaultConfig {
        applicationId = "com.example.modulartemplate"
        versionCode = 1
        versionName = "1.0.0"
    }
}

dependencies {
    implementation(project(":core:data"))
    implementation(project(":core:ui"))
    implementation(project(":feature:home"))
    implementation(project(":feature:settings"))

    implementation(libs.findLibrary("androidx.activity.compose").get())
    implementation(libs.findLibrary("androidx.lifecycle.runtime.compose").get())
    implementation(libs.findLibrary("androidx.navigation3.runtime").get())
    implementation(libs.findLibrary("androidx.navigation3.ui").get())
    implementation(libs.findLibrary("androidx.navigationevent.compose").get())
    implementation(libs.findLibrary("kotlinx.serialization.json").get())
}
