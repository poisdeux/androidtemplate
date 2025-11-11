plugins {
    id("com.example.template.convention.androidlibrary")
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.template.presentation.resources"
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.material)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.tooling)
    implementation(libs.androidx.compose.material3)
}