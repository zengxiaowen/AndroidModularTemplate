plugins {
    id("modulartemplate.android.library")
    id("modulartemplate.hilt")
    alias(libs.plugins.room)
}

android {
    namespace = "com.example.core.database"
}

room {
    schemaDirectory("$projectDir/schemas")
}

dependencies {
    implementation(project(":core:model"))
    implementation(libs.findLibrary("androidx.room.runtime").get())
    implementation(libs.findLibrary("androidx.room.ktx").get())
    implementation(libs.findLibrary("androidx.room.paging").get())
    implementation(libs.findLibrary("androidx.paging.runtime").get())
    ksp(libs.findLibrary("androidx.room.compiler").get())
}
