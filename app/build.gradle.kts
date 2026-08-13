plugins {
    alias(libs.plugins.klyx)
}

klyx {
    autoPushToDevice = true
    outputDirectory.set(rootProject.file("output"))
}

android {
    namespace = "com.thekrdev.klyx.tslsp"
    compileSdk {
        version = release(37)
    }
}