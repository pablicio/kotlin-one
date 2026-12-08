plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.kotlinCompose)
}

val chave = providers.environmentVariable("VALEFUNDO_CHAVE")
val senha = providers.environmentVariable("VALEFUNDO_SENHA")

android {
    namespace = "br.com.valefundo"
    compileSdk = 37

    defaultConfig {
        applicationId = "br.com.valefundo"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }

    signingConfigs {
        create("envio") {
            storeFile = chave.map { file(it) }.orNull
            storePassword = senha.orNull
            keyAlias = "envio"
            keyPassword = senha.orNull
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile(
                    "proguard-android-optimize.txt",
                ),
            )
            signingConfig = signingConfigs.getByName("envio")
        }
    }
}

dependencies {
    implementation(project(":shared"))
    implementation(libs.activity.compose)
}
