plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.jetbrains.kotlin.android)
    id("com.google.gms.google-services")
}

android {
    namespace = "com.manikandan.pkmart"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.manikandan.pkmart"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    kotlinOptions {
        jvmTarget = "1.8"
    }

//    buildFeatures {
//        compose = true
//    }
//
//    composeOptions {
//        kotlinCompilerExtensionVersion = "1.5.1"
//    }
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.1"
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

//dependencies {
//    implementation(libs.androidx.core.ktx)
//    implementation(libs.androidx.lifecycle.runtime.ktx)
//    implementation(libs.androidx.activity.compose)
//    implementation(platform(libs.androidx.compose.bom))
//    implementation(libs.androidx.ui)
//    implementation(libs.androidx.ui.graphics)
//    implementation(libs.androidx.ui.tooling.preview)
//    implementation(libs.androidx.material3)
//
//    // Firebase BoM and Analytics
//    implementation(platform("com.google.firebase:firebase-bom:32.7.2"))
//    implementation("com.google.firebase:firebase-analytics")
////    implementation(libs.androidx.navigation.runtime.android)
////    implementation(libs.androidx.compose.navigation)
////    implementation(libs.androidx.navigation.compose.android)
////    implementation("androidx.navigation:navigation-compose:2.7.7")
//
////    implementation(libs.androidx.compose.navigation)
//
//    implementation(platform("androidx.compose:compose-bom:2024.05.00"))
//
//    // Navigation for Compose
//    implementation("androidx.navigation:navigation-compose:2.7.7")
//
//    // Core Compose libraries
//    implementation("androidx.activity:activity-compose:1.9.0")
//    implementation("androidx.compose.ui:ui")
//    implementation("androidx.compose.material3:material3")
//    implementation("androidx.compose.ui:ui-tooling-preview")
//
//    // Optional: Tooling for preview
//    debugImplementation("androidx.compose.ui:ui-tooling")
//    debugImplementation("androidx.compose.ui:ui-test-manifest")
//
//    testImplementation(libs.junit)
//    androidTestImplementation(libs.androidx.junit)
//    androidTestImplementation(libs.androidx.espresso.core)
//    androidTestImplementation(platform(libs.androidx.compose.bom))
//    androidTestImplementation(libs.androidx.ui.test.junit4)
//    debugImplementation(libs.androidx.ui.tooling)
//    debugImplementation(libs.androidx.ui.test.manifest)
//}
//dependencies {
//    // Core AndroidX
//    implementation("androidx.core:core-ktx:1.13.1")
//    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
//    implementation("androidx.activity:activity-compose:1.9.0")
//
//    // Jetpack Compose BOM
//    implementation(platform("androidx.compose:compose-bom:2024.05.00"))
//
//    // Compose UI
//    implementation("androidx.compose.ui:ui")
//    implementation("androidx.compose.ui:ui-tooling-preview")
//
//    // Material Design 3
//    implementation("androidx.compose.material3:material3")
//
//    // Navigation for Jetpack Compose
//    implementation("androidx.navigation:navigation-compose:2.7.7")
//
//    // Debugging and Preview Tools
//    debugImplementation("androidx.compose.ui:ui-tooling")
//    debugImplementation("androidx.compose.ui:ui-test-manifest")
//
//    // Firebase (optional)
//    implementation(platform("com.google.firebase:firebase-bom:32.7.2"))
//    implementation("com.google.firebase:firebase-analytics")
//
//    // Testing
//    testImplementation("junit:junit:4.13.2")
//    androidTestImplementation("androidx.test.ext:junit:1.1.5")
//    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
//    androidTestImplementation(platform("androidx.compose:compose-bom:2024.05.00"))
//    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
//}



dependencies {
    // Core
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
    implementation("androidx.activity:activity-compose:1.9.0")

    // Compose BOM (manages versioning)
    implementation(platform("androidx.compose:compose-bom:2024.05.00"))

    // Compose UI
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.ui:ui-tooling-preview")

    // Material3 UI components
    implementation("androidx.compose.material3:material3")

    // Navigation for Compose
    implementation("androidx.navigation:navigation-compose:2.7.7")
   // implementation(libs.firebase.common.ktx)

    // Debug tools (optional but useful)
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")

    implementation("com.google.firebase:firebase-firestore-ktx")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.6.2")
    implementation("androidx.navigation:navigation-compose:2.7.7")

    implementation(platform("com.google.firebase:firebase-bom:33.1.0"))
//    implementation ("com.google.firebase:firebase-firestore")
    implementation("com.google.firebase:firebase-auth:23.0.0")
    implementation("com.google.firebase:firebase-firestore:25.0.0")
    implementation("com.google.android.gms:play-services-auth:21.0.0")
// Firebase Firestore
    implementation("com.google.firebase:firebase-firestore-ktx")

// Firebase Core (for analytics, optional but good practice)
    implementation("com.google.firebase:firebase-analytics-ktx")

// Firebase Common (optional helper utilities)
    implementation("com.google.firebase:firebase-common-ktx")


    // coil
    implementation("io.coil-kt:coil-compose:2.5.0")

// lottie
        implementation("com.airbnb.android:lottie-compose:6.3.0") // or latest


    // test
    testImplementation("junit:junit:4.13.2")

// Android Instrumented Tests
    androidTestImplementation("androidx.test.ext:junit:1.2.1") // Or the version from your libs.versions.toml (androidx-junit)
    androidTestImplementation("androidx.test.espresso:espresso-core:3.6.1")

// Optional: If you are using Compose and want to test Compose UI
    androidTestImplementation(platform("androidx.compose:compose-bom:2024.05.00"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")


}
