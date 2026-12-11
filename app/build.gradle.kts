// Mini proyecto: 3 pantallas (Fragments), 1 sola Activity y Navigation Component.
// La palabra escrita en la pantalla 1 viaja en un Bundle a la 2 y a la 3.
// Ejecutar: botón ▶ en Android Studio, o ./gradlew installDebug
plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.navegacionxml"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.navegacionxml"
        minSdk = 26
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    // ViewBinding: genera una clase por layout (FragmentPantallaUnoBinding...)
    // para acceder a las vistas sin findViewById.
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    // Navigation Component para Fragments (versión XML, no Compose).
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)
}
