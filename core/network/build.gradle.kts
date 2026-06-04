plugins {
    id("modulartemplate.android.library")
    id("modulartemplate.hilt")
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.example.core.network"
}

dependencies {
    implementation(project(":core:common"))
    implementation(libs.findLibrary("kotlinx.coroutines.android").get())
    implementation(libs.findLibrary("kotlinx.serialization.json").get())
    implementation(libs.findLibrary("retrofit.core").get())
    implementation(libs.findLibrary("retrofit.kotlinx.serialization").get())
    implementation(libs.findLibrary("okhttp.core").get())
    implementation(libs.findLibrary("okhttp.logging").get())
}
