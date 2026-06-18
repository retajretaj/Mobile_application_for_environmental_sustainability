plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.environmental_sustainability"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.environmental_sustainability"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    signingConfigs {
        create("release") {
            storeFile = file("C:/Users/user/my-release-key.jks") // حدد مسار ملف التوقيع
            storePassword = project.findProperty("storePassword") as String? ?: "" // تذكر تحديد كلمة المرور
            keyAlias = "my-key-alias" // ضع الاسم هنا
            keyPassword = project.findProperty("keyPassword") as String? ?: "" // تذكر تحديد كلمة المرور
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.getByName("release") // ربط التوقيع مع البناء
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}
