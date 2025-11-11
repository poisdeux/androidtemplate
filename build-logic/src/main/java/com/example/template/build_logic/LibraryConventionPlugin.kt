package com.example.template.build_logic

import com.example.template.build_logic.ext.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.tasks.compile.JavaCompile
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.withType

class LibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply("java-library")
                apply("org.jetbrains.kotlin.jvm")
                apply<KotlinConventionPlugin>()
            }

            tasks.withType<JavaCompile>().configureEach {
                sourceCompatibility = libs.versions.java.get()
                targetCompatibility = libs.versions.java.get()
            }
        }
    }
}
