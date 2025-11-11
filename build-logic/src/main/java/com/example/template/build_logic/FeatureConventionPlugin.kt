package com.example.template.build_logic

import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies

class FeatureConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply<AndroidLibraryConventionPlugin>()
                apply<KotlinConventionPlugin>()
                apply("com.google.devtools.ksp")
                apply("org.jetbrains.kotlin.plugin.compose")
                apply("com.google.dagger.hilt.android")
            }

            extensions.configure<LibraryExtension> {
                buildFeatures {
                    buildConfig = true
                    compose = true
                }
            }

            dependencies {
                add("implementation", project(":domain"))
                add("implementation", project(":presentation:navigation"))
                add("implementation", project(":presentation:resources"))
                add("implementation", project(":presentation:utilities"))
            }
        }
    }
}
