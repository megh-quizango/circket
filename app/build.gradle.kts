plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.google.services)
    alias(libs.plugins.firebase.crashlytics)
}

android {
    namespace = "com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates"
        minSdk = 24
        targetSdk = 36
        versionCode = 2
        versionName = "2.0.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        multiDexEnabled = true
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

    sourceSets {
        getByName("main") {
            manifest.srcFile("src/main/AndroidManifest.xml")
            java.setSrcDirs(listOf("src/main/java"))
            kotlin.setSrcDirs(listOf("src/main/java"))
            res.setSrcDirs(listOf("src/main/sourceRes"))
            assets.setSrcDirs(listOf("C:/Users/megh/Downloads/livehd.xapk.out/unknown/livehd/assets"))
        }
    }

    packaging {
        resources {
            excludes += setOf(
                "AndroidManifest.xml",
                "META-INF/LICENSE*",
                "META-INF/DEPENDENCIES",
                "META-INF/NOTICE*",
            )
        }
    }

    lint {
        abortOnError = false
    }

    buildFeatures {
        buildConfig = false
    }
}

dependencies {
    implementation(platform("com.google.firebase:firebase-bom:33.10.0"))
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.activity:activity-ktx:1.9.0")
    implementation("androidx.fragment:fragment-ktx:1.8.1")
    implementation("com.google.firebase:firebase-database:21.0.0")
    implementation("com.google.firebase:firebase-analytics")
    implementation("com.google.firebase:firebase-crashlytics")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.2")
    implementation("androidx.lifecycle:lifecycle-process:2.8.2")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("androidx.viewpager:viewpager:1.0.0")
    implementation("androidx.browser:browser:1.8.0")
    implementation("androidx.coordinatorlayout:coordinatorlayout:1.1.0")
    implementation("androidx.cardview:cardview:1.0.0")
    implementation("androidx.media3:media3-common:1.2.1")
    implementation("androidx.media3:media3-datasource:1.2.1")
    implementation("androidx.media3:media3-exoplayer:1.2.1")
    implementation("androidx.media3:media3-exoplayer-hls:1.2.1")
    implementation("androidx.media3:media3-exoplayer-dash:1.2.1")
    implementation("androidx.media3:media3-exoplayer-smoothstreaming:1.2.1")
    implementation("androidx.media3:media3-ui:1.2.1")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.onesignal:OneSignal:5.6.1")
    implementation("com.google.android.gms:play-services-ads:22.6.0")
    implementation("com.airbnb.android:lottie:6.6.7")
    implementation("de.hdodenhof:circleimageview:3.1.0")
    implementation("com.makeramen:roundedimageview:2.3.0")
    implementation(libs.androidx.multidex)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}

configurations.configureEach {
    exclude(group = "com.android.support")
}

// The legacy assets directory already contains `dexopt/baseline.prof`, and AGP also generates one for Release
// (from `compileReleaseArtProfile`). Remove the legacy one after `mergeReleaseAssets` to avoid duplicate zip entries.
afterEvaluate {
    tasks.matching { it.name == "mergeReleaseAssets" }.configureEach {
        doLast {
            project.delete(
                layout.buildDirectory.file("intermediates/assets/release/mergeReleaseAssets/dexopt/baseline.prof").get().asFile,
                layout.buildDirectory.file("intermediates/assets/release/mergeReleaseAssets/dexopt/baseline.profm").get().asFile,
            )
        }
    }
}
