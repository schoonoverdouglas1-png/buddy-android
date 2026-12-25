plugins {
    id("com.android.application")
}

// Version lives in BuildInfo.java so the Gradle and on-device (build.sh) builds always agree.
val buildInfo = file("src/main/java/app/buddy/assistant/BuildInfo.java").readText()
val appVersionName = Regex("""VERSION = "([^"]+)"""").find(buildInfo)!!.groupValues[1]
val appVersionCode = Regex("""VERSION_CODE = (\d+)""").find(buildInfo)!!.groupValues[1].toInt()

android {
    // proot for the built-in Linux ships as native libraries and must be extracted to disk to run
    packaging {
        jniLibs {
            useLegacyPackaging = true
        }
    }
    namespace = "app.buddy.assistant"
    compileSdk = 36

    defaultConfig {
        applicationId = "ai.muse.douglas.emberpurplerat"
        minSdk = 30
        targetSdk = 36
        versionCode = appVersionCode
        versionName = appVersionName
    }

    // Release signing comes from environment variables (set as GitHub Actions secrets).
    // Without them, assembleRelease produces an unsigned APK.
    val keystorePath = System.getenv("BUDDY_KEYSTORE")
    signingConfigs {
        if (keystorePath != null) {
            create("release") {
                storeFile = file(keystorePath)
                storePassword = System.getenv("BUDDY_KEYSTORE_PASSWORD")
                keyAlias = System.getenv("BUDDY_KEY_ALIAS") ?: "buddy"
                keyPassword = System.getenv("BUDDY_KEY_PASSWORD") ?: System.getenv("BUDDY_KEYSTORE_PASSWORD")
            }
        }
    }

    // github: the release on GitHub, which updates itself from GitHub releases.
    // fdroid: built and signed by F-Droid from this source; the same app without the self-updater (F-Droid updates it).
    flavorDimensions += "store"
    productFlavors {
        create("github") { dimension = "store" }
        create("fdroid") { dimension = "store" }
    }

    // house: which house identity this build carries (applied Dec 24, 2026, on branch
    // house-parallel-wiring, from the prepared parallel-wiring set of the same day).
    //   ember: Ember Purple Rat exactly as shipped in 0.2-alpha
    //          (package ai.muse.douglas.emberpurplerat).
    //   sbs:   the side-by-side variant of Dec 21, 2026
    //          (package ai.muse.douglas.emberpurplerat.sbs), which installs
    //          beside both the ember build and original Buddy Chat because
    //          every shared identifier carries its own prefix (HouseIds).
    // One invocation builds the identities side by side:
    //   ./gradlew :app:assembleEmberGithubRelease :app:assembleSbsGithubRelease
    // Combined with the "store" dimension, the variant matrix becomes:
    // emberGithub, emberFdroid, sbsGithub, sbsFdroid.
    flavorDimensions += "house"
    productFlavors {
        create("ember") {
            dimension = "house"
            // The FilesProvider authority for this identity. MUST match
            // HouseIds.FILES_AUTHORITY in the ember source set.
            manifestPlaceholders["filesAuthority"] = "ai.muse.douglas.emberpurplerat.files"
        }
        create("sbs") {
            dimension = "house"
            applicationIdSuffix = ".sbs"
            // MUST match HouseIds.FILES_AUTHORITY in the sbs source set.
            manifestPlaceholders["filesAuthority"] =
                "ai.muse.douglas.emberpurplerat.sbs.files"
        }
    }

    // No Google-only dependency blob and no git details in the APK: F-Droid requires the first, and both keep the
    // fdroid APK the same whoever builds it (F-Droid's reproducible build compares its APK with the one on GitHub).
    dependenciesInfo {
        includeInApk = false
        includeInBundle = false
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            vcsInfo.include = false
            if (keystorePath != null) signingConfig = signingConfigs.getByName("release")
        }
    }

    // the formula engine (JLaTeXMath), kept as source under third_party/ (see third_party/README.md)
    sourceSets {
        getByName("main") {
            java.srcDir("../third_party/jlatexmath/java")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    buildFeatures {
        buildConfig = false
    }
}
