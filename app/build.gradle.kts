plugins {
    id("n3habbit.hilt")
    id("n3habbit.android.application")
}

android {
    namespace = "com.n3.habbit"
    defaultConfig {
        applicationId = "com.n3.habbit"
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    implementation(project(":presentation"))
}