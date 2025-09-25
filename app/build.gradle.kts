plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.jetbrains.kotlin.android)
    alias(libs.plugins.dagger.hilt)
    alias(libs.plugins.jetbrains.kotlin.kapt)
    alias(libs.plugins.compose.compiler)
    id("kotlin-android")
    id("kotlin-kapt")
    id("dagger.hilt.android.plugin")
}

buildscript {
    dependencies {
        classpath(libs.hilt.android.gradle.plugin)
    }
}

android {
    // Set the namespace for the application
    namespace = "com.example.wharfstreetstudiotask2"
    // Set the compile SDK version
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        // Application ID
        applicationId = "com.example.wharfstreetstudiotask2"
        // Minimum SDK version
        minSdk = libs.versions.android.minSdk.get().toInt()
        // Target SDK version
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        // Version code and version name
        versionCode = libs.versions.version.code.get().toInt()
        versionName = libs.versions.version.name.get()

        // Test instrumentation runner for unit tests
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        // Enable vector drawables using the support library
        vectorDrawables {
            useSupportLibrary = true
        }

    }

    buildTypes {
        release {
            isDebuggable = false // is prefix for boolean
            // Enable Progaurd/R8 for release variants
            isMinifyEnabled = true
            // Shrink Resources for release variants
            isShrinkResources = true
            // Specify ProGuard files
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        // Set Java source and target compatibility to version 17
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlin {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
        }
    }
    buildFeatures {
        // Enable Compose support
        compose = true
        //Enable Build Configs
        buildConfig = true
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}


dependencies {

    // Material design dependency
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.material3)

    // Navigation
    implementation(libs.androidx.navigation.compose)

    // Dagger Hilt
    implementation(libs.hilt.android)
    implementation(libs.hilt.navigation.compose)
    implementation(libs.retrofit)
    implementation(libs.retrofit.gson)
    implementation(libs.okhttp)
    implementation(libs.okhttp.logging)
    implementation(libs.androidx.camera.core)
    kapt(libs.hilt.android.compiler)

    // Hilt
    implementation(libs.hilt.android.v247)
    kapt(libs.hilt.android.compiler.v247)

    // For ViewModel injection
    implementation(libs.androidx.hilt.lifecycle.viewmodel)
    kapt(libs.androidx.hilt.compiler)


}