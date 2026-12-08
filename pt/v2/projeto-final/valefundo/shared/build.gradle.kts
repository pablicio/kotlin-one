plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidKmpLibrary)
    alias(libs.plugins.kotlinCompose)
    alias(libs.plugins.compose)
}

kotlin {
    android {
        namespace = "br.com.valefundo.shared"
        compileSdk = 37
        minSdk = 26
        withHostTest {}
        androidResources {
            enable = true
        }
    }
    jvm("desktop")
    listOf(iosArm64(), iosSimulatorArm64()).forEach { alvo ->
        alvo.binaries.framework {
            baseName = "Shared"
            isStatic = true
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.compose.resources)
            implementation(libs.lifecycle.viewmodel)
            implementation(libs.navigationevent)
        }
        commonTest.dependencies {
            implementation(kotlin("test"))
            implementation(libs.coroutines.test)
        }
        getByName("desktopMain").dependencies {
            implementation(compose.desktop.currentOs)
            implementation(libs.coroutines.swing)
        }
        getByName("desktopTest").dependencies {
            implementation(libs.compose.ui.test)
        }
    }
}

compose.resources {
    packageOfResClass = "valefundo.recursos"
}

compose.desktop {
    application {
        mainClass = providers
            .gradleProperty("principal")
            .getOrElse("valefundo.MainKt")
    }
}
