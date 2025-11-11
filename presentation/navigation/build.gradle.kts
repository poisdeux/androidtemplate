plugins {
    id("com.example.template.convention.androidlibrary")
}

android {
    namespace = "com.example.template.presentation.navigation"
}

dependencies {
    implementation(libs.androidx.navigation.compose)
}