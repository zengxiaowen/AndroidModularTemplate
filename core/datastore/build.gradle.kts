plugins {
    id("modulartemplate.android.library")
    id("modulartemplate.hilt")
}

android {
    namespace = "com.example.core.datastore"
}

dependencies {
    implementation(project(":core:model"))
    implementation(libs.findLibrary("androidx.datastore.preferences").get())
    implementation(libs.findLibrary("kotlinx.coroutines.android").get())
}
