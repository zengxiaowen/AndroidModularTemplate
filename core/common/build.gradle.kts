plugins {
    id("modulartemplate.android.library")
    id("modulartemplate.hilt")
}

android {
    namespace = "com.example.core.common"
}

dependencies {
    implementation(libs.findLibrary("kotlinx.coroutines.android").get())
}
