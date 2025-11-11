plugins {
    id("com.example.template.convention.app")
}

android {
    namespace = "com.example.template.app"

    defaultConfig {
        applicationId = "com.example.template"
        versionCode = 1
        versionName = "1.0"
    }
}


dependencies {
    implementation(project(":presentation:feature:examplefeature"))
    implementation(project(":presentation:utilities"))
    implementation(project(":presentation:resources"))

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.timber)

    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.paging.testing)
    androidTestImplementation(libs.junit)
    androidTestImplementation(libs.kotlinx.coroutines.test)
    androidTestImplementation(libs.robolectric)
    androidTestImplementation(libs.androidx.junit.ktx)
    androidTestImplementation(libs.mockito.core)
    androidTestImplementation(libs.androidx.espresso.core)
}