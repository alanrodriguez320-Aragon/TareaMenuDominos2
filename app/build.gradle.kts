plugins {
    id("com.android.application")
}

android {
    namespace = "fesa.alan.tareamenudominos2"
    compileSdk = 35

    defaultConfig {
        applicationId = "fesa.alan.tareamenudominos2"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {

}
