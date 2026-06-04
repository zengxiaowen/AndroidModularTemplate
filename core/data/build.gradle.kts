plugins {
    id("modulartemplate.android.library")
    id("modulartemplate.hilt")
}

android {
    namespace = "com.example.core.data"
}

dependencies {
    implementation(project(":core:common"))
    implementation(project(":core:model"))
    implementation(project(":core:network"))
    implementation(project(":core:database"))
    implementation(project(":core:datastore"))
    implementation(project(":domain"))

    implementation(libs.findLibrary("androidx.paging.runtime").get())
    implementation(libs.findLibrary("androidx.room.ktx").get())
    implementation(libs.findLibrary("kotlinx.coroutines.android").get())

    testImplementation(libs.findLibrary("junit").get())
    testImplementation(libs.findLibrary("kotlinx.coroutines.test").get())
}
