plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.gms.google-services")
}

apply(plugin ="kotlin-android")
apply (plugin= "kotlin-kapt")
apply (plugin= "kotlin-parcelize")

android {
    namespace = "com.switchcasetech.grouppurchases"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.switchcasetech.grouppurchases"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    packagingOptions{
        exclude("license/LICENSE.dom-documentation.txt")
        exclude("license/NOTICE")
        exclude("license/README.dom.txt")
        exclude("license/LICENSE.dom-software.txt")
        exclude("license/LICENSE")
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

    buildFeatures{
        viewBinding= true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        viewBinding = true
    }
}

dependencies {

    implementation("androidx.core:core-ktx:1.9.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.10.0")

    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation ("com.android.support:multidex:1.0.3")
    implementation("androidx.cardview:cardview:1.0.0")
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    //AndroidX Capable

    //Navigation component
    implementation ("androidx.navigation:navigation-fragment-ktx:2.5.2")
    implementation ("androidx.navigation:navigation-ui-ktx:2.5.2")


    //Modules
    implementation(project(":domain"))
    implementation(project(":data"))

    //di
    implementation("io.insert-koin:koin-android:3.4.2")

    //lotties
    implementation (libs.lottie)
    implementation(kotlin("script-runtime"))

    //viewpager2
    implementation("androidx.viewpager2:viewpager2:1.1.0")

    //glide
    implementation ("com.github.bumptech.glide:glide:4.16.0")

    //Firebase
    implementation(platform("com.google.firebase:firebase-bom:33.6.0"))
    implementation("com.google.firebase:firebase-auth")
    implementation("com.google.android.gms:play-services-auth:21.2.0")
    implementation("org.apache.xmlgraphics:batik-transcoder:1.17")

    val credentials = "1.2.2"
    val identity = "1.1.0"

    implementation("androidx.credentials:credentials:${credentials}")
    implementation("androidx.credentials:credentials-play-services-auth:${credentials}")
    implementation("com.google.android.libraries.identity.googleid:googleid:${identity}")
}