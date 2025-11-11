import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    `kotlin-dsl`
}

group = "com.example.template.build_logic"

/*
Configure the build-logic plugins to target JDK from version catalog
This matches the JDK used to build the project, and is not related to what is running on device.
*/
val javaVersion =
    libs
        .versions
        .java
        .get()

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.fromTarget(javaVersion)
    }

    jvmToolchain(javaVersion.toInt())
}

dependencies {
    implementation(libs.android.gradlePlugin)
    implementation(libs.kotlin.gradlePlugin)

    /*
    Expose generated type-safe version catalogs accessors accessible from precompiled script plugins
    e.g. add("implementation", libs.koin)
    https://github.com/gradle/gradle/issues/15383
     */
    implementation(files(libs.javaClass.superclass.protectionDomain.codeSource.location))
}

tasks {
    validatePlugins {
        enableStricterValidation = true
        failOnWarning = true
    }
}

gradlePlugin {
    plugins {
        register("appConvention") {
            id = "com.example.template.convention.app"
            implementationClass = "com.example.template.build_logic.AppConventionPlugin"
        }

        register("libraryConvention") {
            id = "com.example.template.convention.library"
            implementationClass = "com.example.template.build_logic.LibraryConventionPlugin"
        }

        register("kotlinConvention") {
            id = "com.example.template.convention.kotlin"
            implementationClass = "com.example.template.build_logic.KotlinConventionPlugin"
        }

        register("androidLibraryConvention") {
            id = "com.example.template.convention.androidlibrary"
            implementationClass = "com.example.template.build_logic.AndroidLibraryConventionPlugin"
        }

        register("featureConvention") {
            id = "com.example.template.convention.feature"
            implementationClass = "com.example.template.build_logic.FeatureConventionPlugin"
        }
    }
}
