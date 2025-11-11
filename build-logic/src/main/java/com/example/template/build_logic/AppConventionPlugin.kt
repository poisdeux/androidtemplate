package com.example.template.build_logic

import com.android.build.api.dsl.ApplicationExtension
import com.example.template.build_logic.ext.libs
import com.example.template.build_logic.ext.versions
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies

class AppConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply("com.android.application")
                apply("com.google.devtools.ksp")
                apply("org.jetbrains.kotlin.android")
                apply("org.jetbrains.kotlin.plugin.compose")
                apply("com.google.dagger.hilt.android")
                apply<KotlinConventionPlugin>()
            }

            extensions.configure<ApplicationExtension> {
                compileSdk = versions.compile.sdk.get().toInt()

                defaultConfig {
                    minSdk =
                        versions
                            .min
                            .sdk
                            .get()
                            .toInt()

                    targetSdk =
                        versions
                            .target
                            .sdk
                            .get()
                            .toInt()
                    
                    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
                }

                buildFeatures {
                    buildConfig = true
                    compose = true
                }
            }

            dependencies {
                add("ksp", libs.hilt.compiler)

                add("implementation", project(":domain"))
                add("implementation", project(":data"))
                add("implementation", project(":presentation:navigation"))

                add("implementation", libs.hilt.android)
            }
        }
    }
}
