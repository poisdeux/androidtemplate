package com.example.template.build_logic

import com.example.template.build_logic.ext.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.kotlinExtension
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

class KotlinConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply("org.jetbrains.kotlin.plugin.serialization")
            }

            kotlinExtension.jvmToolchain(libs.versions.java.get().toInt())

            tasks.withType<KotlinCompile>().configureEach {
                compilerOptions {
                    jvmTarget.set(
                        JvmTarget.fromTarget(
                        libs.versions.java.get()
                    ))

                    freeCompilerArgs.addAll(
                        /*
                        This ensures annotations on data class constructor parameters are applied to both
                        the parameter and the backing field, preventing future breaking changes.
                        See https://youtrack.jetbrains.com/issue/KT-73255: for more details.
                         */
                        "-Xannotation-default-target=param-property",
                    )
                }
            }
        }
    }
}
