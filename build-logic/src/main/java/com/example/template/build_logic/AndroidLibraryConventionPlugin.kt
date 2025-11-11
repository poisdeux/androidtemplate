package com.example.template.build_logic

import com.android.build.api.dsl.LibraryExtension
import com.example.template.build_logic.config.JavaBuildConfig
import com.example.template.build_logic.ext.libs
import com.example.template.build_logic.ext.versions
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies

class AndroidLibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply("com.android.library")
                apply("com.google.devtools.ksp")
                apply("org.jetbrains.kotlin.android")
                apply<KotlinConventionPlugin>()
            }

            extensions.configure<LibraryExtension> {
                compileSdk = versions.compile.sdk.get().toInt()

                defaultConfig {
                    minSdk = versions.min.sdk.get().toInt()

                    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
                    consumerProguardFiles("consumer-rules.pro")
                }

                compileOptions {
                    sourceCompatibility = JavaBuildConfig.JAVA_VERSION
                    targetCompatibility = JavaBuildConfig.JAVA_VERSION
                }

                buildFeatures {
                    buildConfig = true
                }

                testOptions {
                    unitTests.isReturnDefaultValues = true
                }
            }

            dependencies {
                add("implementation", project(":domain"))
                add("ksp", libs.hilt.compiler)
                add("implementation", libs.androidx.hilt.common)
                add("implementation", libs.hilt.android)
            }
        }
    }
}
