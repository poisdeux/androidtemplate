plugins {
    id("com.example.template.convention.androidlibrary")
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.template.presentation.utilities"
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.annotation)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
}