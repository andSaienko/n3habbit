plugins {
    id("n3habbit.hilt")
    id("n3habbit.android.library")
}

android {
    namespace = "com.n3.habbit.data"
}

dependencies {
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.auth)
}