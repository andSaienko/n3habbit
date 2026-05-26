plugins {
    id("n3habbit.android.library")
}

android {
    namespace = "com.n3.habbit.core.designsystem"
}

dependencies {
    implementation(libs.androidx.compose.ui.tooling.preview)
    debugImplementation(libs.androidx.compose.ui.tooling)
}
