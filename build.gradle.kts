/**
 * FROM https://developer.android.com/build:
 *
 * Use `apply false` in the top-level build.gradle file to add a Gradle
 * plugin as a build dependency but not apply it to the current (root)
 * project. Don't use `apply false` in sub-projects.
 */

// This top level is considered the root and the 'app' is considered a subproject

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose)      apply false
}
