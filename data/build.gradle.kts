plugins {
    id("com.example.template.convention.androidlibrary")
}

android {
    namespace = "com.example.template.data"

    defaultConfig {
        buildConfigField("String", "BASE_URL", "\"https://example.com/api/\"")
    }
}

dependencies {
    implementation(libs.retrofit)
    implementation(libs.converter.gson)
    implementation(libs.logging.interceptor)
}