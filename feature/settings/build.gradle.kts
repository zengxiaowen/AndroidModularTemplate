plugins {
    id("modulartemplate.android.library")
    id("modulartemplate.android.compose")
    id("modulartemplate.hilt")
}

android {
    namespace = "com.example.feature.settings"
}

dependencies {
    implementation(project(":core:model"))
    implementation(project(":domain"))

    implementation(libs.findLibrary("androidx.hilt.navigation.compose").get())
    implementation(libs.findLibrary("androidx.lifecycle.runtime.compose").get())
    implementation(libs.findLibrary("androidx.lifecycle.viewmodel.compose").get())
    implementation(libs.findLibrary("androidx.lifecycle.viewmodel.ktx").get())
    implementation(libs.findLibrary("kotlinx.coroutines.android").get())
}
