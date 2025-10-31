plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.myapplication4"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.myapplication4"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
    buildFeatures{
        viewBinding =true
        dataBinding =true
    }
}


dependencies {
    implementation("com.github.bumptech.glide:glide:4.15.1")
    implementation("com.tbuonomo:dotsindicator:4.3")
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
    // Retrofit（网络请求框架，基于 OkHttp）
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
// Gson 转换器（用于解析 JSON 数据，根据接口返回格式选择）
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
// OkHttp（Retrofit 的底层依赖，也可单独使用）
    implementation("com.squareup.okhttp3:okhttp:4.11.0")
// OkHttp 日志拦截器（可选，用于调试网络请求）
    implementation("com.squareup.okhttp3:logging-interceptor:4.11.0")
}