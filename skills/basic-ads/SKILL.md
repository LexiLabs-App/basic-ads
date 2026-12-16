---
name: basic-ads
description: Help integrate, configure, and troubleshoot the Basic-Ads Kotlin Multiplatform library for Google Mobile Ads in Compose Multiplatform Android and iOS apps. Use for dependency setup, initialization, banner or full-screen ads, consent, test IDs, and iOS linking issues.
---

# Basic-Ads integration

Use this skill when working with the `app.lexilabs.basic:basic-ads` Kotlin Multiplatform library. Basic-Ads exposes Google Mobile Ads features as Compose Multiplatform APIs; it does not replace the platform SDK setup required by the consuming app.

## Verify before changing code

- Check the consuming project's existing Kotlin, Compose, Gradle, Android, and Xcode setup before suggesting versions or edits.
- Use the library's current README, API reference, and Maven Central release information as the source of truth. The README's version catalog examples use `+` as placeholders; prefer explicit compatible versions in real projects.
- Check `VERSIONS.md` in the library repository when determining compatibility for a specific Basic-Ads release. Do not assume APIs or SDK requirements from a different release.
- Basic-Ads currently integrates the legacy Google Mobile Ads SDK. The library README notes that its Next-Gen SDK integration is planned for v2; do not claim Next-Gen support unless current library documentation confirms it.

## Installation and platform setup

1. Add `app.lexilabs.basic:basic-ads:<version>` to the app's Gradle version catalog and use it in the Compose module. Add the Compose dependencies needed by the app's shared UI.
2. In `androidMain`, add the Google Play services Ads SDK (`com.google.android.gms:play-services-ads`) and, if using consent, the UMP SDK (`com.google.android.ump:user-messaging-platform`). Follow Google's current Android setup instructions, including app configuration and manifest requirements.
3. For iOS, add the Google Mobile Ads and User Messaging Platform packages to the consuming Xcode app using Swift Package Manager and configure the required `Info.plist` values. Basic-Ads switched from CocoaPods to SPM in v1.3.0. See the repository's `COCOAPODS-TO-SPM-CONVERSION.md` for downstream linking details.
4. Check the `@DependsOnGoogleMobileAds` and `@DependsOnGoogleUserMessagingPlatform` opt-ins on the API being used and apply the required `@OptIn` annotation in Kotlin.

Useful references:

- Basic-Ads README: <https://github.com/LexiLabs-App/basic-ads/blob/main/README.md>
- Version compatibility: <https://github.com/LexiLabs-App/basic-ads/blob/main/VERSIONS.md>
- iOS SPM linking notes: <https://github.com/LexiLabs-App/basic-ads/blob/main/COCOAPODS-TO-SPM-CONVERSION.md>
- API reference: <https://ads.basic.lexilabs.app>
- Android SDK setup: <https://developers.google.com/admob/android/quick-start>
- iOS SDK setup: <https://developers.google.com/admob/ios/quick-start>

## Initialize and render ads

Initialize once from the app's shared Compose entry point before composing ads:

```kotlin
@OptIn(DependsOnGoogleMobileAds::class)
@Composable
fun App() {
    BasicAds.Initialize()
    // App content
}
```

Import the relevant APIs from `app.lexilabs.basic.ads` and `app.lexilabs.basic.ads.composable`. Ad composables include `BannerAd`, `InterstitialAd`, `RewardedAd`, `RewardedInterstitialAd`, and `NativeAd`; check the current API reference for parameters and platform availability.

For a banner, `BannerAd()` is a quick test setup. The API defaults to `AdUnitId.BANNER_DEFAULT`, a test ad unit. Do not ship test IDs or assume this default is a production unit. Supply your own AdMob unit IDs for production, and use `AdUnitId.autoSelect(androidAdUnitId = ..., iosAdUnitId = ...)` when the app needs platform-specific IDs.

For preloading, use the matching `remember...Ad()` composable and then render the returned handler, for example:

```kotlin
val bannerAd by rememberBannerAd()
if (bannerAd.state == AdState.READY) {
    BannerAd(bannerAd)
}
```

`AdState` includes `NONE`, `LOADING`, `READY`, `SHOWING`, `SHOWN`, `DISMISSED`, and `FAILING`. Use state and callbacks to handle loading, display, dismissal, and failure rather than assuming an ad is immediately available. Check the current composable signature before copying a sample to a different ad format.

## Consent and privacy

- When the app uses UMP, follow Google's current consent guidance and the app's applicable privacy/legal requirements; do not infer consent obligations solely from a user's location.
- The library provides `rememberConsent()` and `ConsentPopup()` Compose APIs. Refresh consent information as directed by the UMP flow, show a form when required, and request ads only when consent state permits it (`consent.canRequestAds`).
- If users must be able to change privacy choices, honor `privacyOptionsRequired` and provide an entry point to `showPrivacyOptionsForm()` as required by the UMP flow.
- Android consent APIs may need an Activity context. Verify the current platform API before adapting examples.

## Troubleshooting checklist

- **No ad / test setup:** Verify SDK initialization, network access, the platform's SDK setup, and that the ad unit ID is valid for the platform. Check `AdState` and failure callbacks.
- **iOS undefined symbols or link errors:** Confirm both Google SPM packages are added to the consuming app's correct Xcode target and that the final app links them. Basic-Ads' Kotlin metadata does not bundle those native SDK binaries.
- **Android missing classes or runtime setup errors:** Confirm the Ads SDK (and UMP when used) is a dependency of the Android app source set and that Google's Android configuration is complete.
- **Opt-in compile errors:** Apply the relevant library `@OptIn` annotation at the call site and verify the annotation's current package/signature.
- **API mismatch:** Compare the installed Maven version with the current README and API reference; don't solve it by blindly upgrading Kotlin, Compose, or Google SDK versions.

## Source map

When repository source is available, use these files to verify details instead of guessing:

- `README.md`: installation, initialization, composable examples, ad sizes, consent.
- `basic-ads/src/commonMain/kotlin/app/lexilabs/basic/ads/BasicAds.kt`: initialization and SDK controls.
- `basic-ads/src/commonMain/kotlin/app/lexilabs/basic/ads/AdUnitId.kt`: platform selection and test defaults.
- `basic-ads/src/commonMain/kotlin/app/lexilabs/basic/ads/AdState.kt`: ad lifecycle values.
- `basic-ads/src/commonMain/kotlin/app/lexilabs/basic/ads/Consent.kt`: consent operations and properties.
- `basic-ads/src/commonMain/kotlin/app/lexilabs/basic/ads/composable/`: shared ad composable declarations.
- `COCOAPODS-TO-SPM-CONVERSION.md`: iOS native SDK consumption and linker troubleshooting.