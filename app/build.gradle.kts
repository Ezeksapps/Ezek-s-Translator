plugins { // can now be applied
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

// TODO: add NDK to this config as well

android {
    // https://developer.android.com/build/configure-app-module#set-namespace
    // This is the internally-used app namespace for generated classes
    namespace  = "ezek.ezekstranslator"

    compileSdk {
        version = release(37) {
            minorApiLevel = 2
        }
    }

    sourceSets {
        getByName("main") {
            manifest.srcFile("src/AndroidManifest.xml")
            kotlin.directories += "src/kotlin"
            res.srcDirs("src/res")
        }
    }

    /**
     * (from https://developer.android.com/build)
     * The defaultConfig block encapsulates default settings and entries for all
     * build variants and can override some attributes in main/AndroidManifest.xml
     * dynamically from the build system.
     */

    defaultConfig {

        applicationId = "ezek.ezekstranslator" // This is the actual package name used
        minSdk        = 29 // Android 10
        targetSdk     = 37 // Android 17
        versionCode   = 1
        versionName   = "0.1"
    }

    /**
     * The buildTypes block is where you can configure multiple build types.
     * By default, the build system defines two build types: debug and release. The
     * debug build type is not explicitly shown in the default build configuration,
     * but it includes debugging tools and is signed with the debug key. The release
     * build type applies ProGuard settings (for R8) and is not signed by default.
     */

    buildTypes {

        debug {
            enableAndroidTestCoverage = false
            isPseudoLocalesEnabled = false
        }

        release {
            isMinifyEnabled = true // R8 minify
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"), // where is this being obtained from?
                "proguard-rules.pro" // my own rules
            )
            //signingConfig = TODO: Check how to sign app properly
        }
    }
}

// dependencies not included by default in the main SDK
dependencies {

    // navigation 3
    implementation(libs.androidx.navigation3.ui)
    implementation(libs.androidx.navigation3.runtime)

    // compose
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.runtime)
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.compose.foundation)

    // dataStore
    implementation(libs.androidx.datastore.preferences)

    // Coroutines
    implementation(libs.kotlinx.coroutines.android)

    // activity compose
    implementation(libs.androidx.activity.compose)
}
