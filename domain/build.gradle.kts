plugins {
    id("modulartemplate.jvm.library")
}

dependencies {
    implementation(project(":core:model"))
    implementation(libs.findLibrary("androidx.paging.common").get())
    implementation(libs.findLibrary("kotlinx.coroutines.core").get())
    implementation(libs.findLibrary("javax.inject").get())
}
