# Setup and initialization

Basic-Ads provides Kotlin Multiplatform Compose APIs; the app consuming it must provide the platform SDK dependencies and configuration too. Add Compose dependencies required by the app separately.

## Gradle dependencies

Choose explicit versions compatible with the app and Basic-Ads release. The values below are placeholders, not literal versions.

```toml
# libs.versions.toml
[versions]
basic-ads = "<basic-ads-version>"
google-mobile-ads = "<android-gma-version>"
google-ump = "<android-ump-version>"

[libraries]
basic-ads = { module = "app.lexilabs.basic:basic-ads", version.ref = "basic-ads" }
google-mobile-ads = { module = "com.google.android.gms:play-services-ads", version.ref = "google-mobile-ads" }
google-ump = { module = "com.google.android.ump:user-messaging-platform", version.ref = "google-ump" }
```

```kotlin
// composeApp/build.gradle.kts
kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(libs.basic.ads)
            // Add the Compose runtime/UI dependencies used by your app here.
        }
        androidMain.dependencies {
            implementation(libs.google.mobile.ads)
            // Uncomment only if the app uses consent features.
            // implementation(libs.google.ump)
        }
    }
}
```

The catalog aliases above map `basic-ads`, `google-mobile-ads`, and `google-ump` to Gradle accessors such as `libs.basic.ads`. If the app does not use UMP, omit its dependency.

## Platform configuration

- **Android:** Follow Google's current Mobile Ads setup, including app ID, manifest/configuration, and initialization requirements. Add the Google Play services Ads SDK to the Android app source set; add UMP there if consent is used.
- **iOS:** Add Google Mobile Ads to the consuming Xcode app using Swift Package Manager (SPM), and add User Messaging Platform by SPM if consent is used. Configure the required app settings in `Info.plist` or Xcode target properties. Basic-Ads' Kotlin metadata does not package these native SDK binaries; the final app target must link them.
- Since Basic-Ads v1.3.0, iOS consumption uses SPM rather than CocoaPods. Confirm the requirements for the exact release and Google's current setup guidance.

## Opt-ins and initialization

APIs that depend on the Google Mobile Ads SDK require `DependsOnGoogleMobileAds`; UMP APIs require `DependsOnGoogleUserMessagingPlatform`. Apply the corresponding Kotlin opt-in at the call site.

Initialize once from the shared Compose app entry point before rendering ads; do not initialize separately in each platform source set:

```kotlin
import androidx.compose.runtime.Composable
import app.lexilabs.basic.ads.BasicAds
import app.lexilabs.basic.ads.DependsOnGoogleMobileAds

@OptIn(DependsOnGoogleMobileAds::class)
@Composable
fun App() {
    BasicAds.Initialize()
    // Compose the rest of the app.
}
```

## Official platform setup

- Android Mobile Ads: <https://developers.google.com/admob/android/quick-start>
- Android UMP: <https://developers.google.com/admob/android/privacy>
- iOS Mobile Ads: <https://developers.google.com/admob/ios/quick-start>
- iOS UMP: <https://developers.google.com/admob/ios/privacy>