plugins { id("com.android.application") }

android {
    namespace = "com.cyberteamhelp.facemovepro"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.cyberteamhelp.facemovepro"
        minSdk = 24
        targetSdk = 34
        versionCode = 15
        versionName = "15.0"
    }

    buildTypes {
        release { isMinifyEnabled = false }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
