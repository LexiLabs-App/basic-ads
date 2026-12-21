> [!IMPORTANT]
> **Android Ads Update:** Google is replacing the legacy Google Mobile Ads SDK (v25.x)—slated for deprecation in June 2027 and sunset in June 2028—with the GMA Next-Gen SDK. While our Next-Gen integration isn't live yet, it's coming in v2. During the transition, Lexilabs will maintain full backwards compatibility overlapping with Google's dates to ensure a smooth upgrade.

# Basic-Ads
<img src="images/logo-icon.svg" alt="basic" height="240" align="right"/> 

![GitHub License](https://img.shields.io/github/license/lexilabs-app/basic-ads)
![GitHub Release Date](https://img.shields.io/github/release-date/lexilabs-app/basic-ads)
[![Latest Release](https://img.shields.io/maven-central/v/app.lexilabs.basic/basic-ads?color=blue&label=latest)](https://central.sonatype.com/artifact/app.lexilabs.basic/basic-ads)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.5.0-7f52ff.svg?style=flat&logo=kotlin)](https://kotlinlang.org)

A Kotlin Multiplatform library to rapidly get Google AdMob running on Android and iOS

![badge-android](http://img.shields.io/badge/android-full_support-65c663.svg?style=flat)
![badge-ios](http://img.shields.io/badge/ios-full_support-65c663.svg?style=flat)

### How it works
Basic-Ads uses the existing Android and iOS [Google AdMob](https://admob.google.com/) libraries to display ads as `Composables`.
A [full walkthrough](https://medium.com/@robert.jamison/composable-ads-f8795924aa0d) is available on Medium,
and there's also [an easy-start template](https://github.com/LexiLabs-App/Example-Basic-Ads).

In case you need it, here's the [Basic-Ads API Documentation](https://ads.basic.lexilabs.app)

## Support the project
Basic-Ads is maintained for free. If it helps your app, please consider [sponsoring the project](https://github.com/sponsors/lexilabs-app) to support its ongoing maintenance. Contributions are welcome too—[open an issue](https://github.com/LexiLabs-App/basic-ads/issues) to report a bug or suggest an improvement, or submit a pull request.

## Agent Skill
The [Basic-Ads Agent Skill](skills/basic-ads/SKILL.md) gives AI assistants project-aware guidance for integrating and troubleshooting this library. It contains instructions only; it does not install Basic-Ads or its platform SDK dependencies in your app.

For instructions on installing it in AI tools, see [Install the Basic-Ads Agent Skill](INSTALL-SKILL-FOR-AI.md).

## Preparation
For **Android**, complete the steps in AdMob's instructions:

* [Configure your app](https://developers.google.com/admob/android/quick-start#import_the_mobile_ads_sdk)

For **iOS**, complete the steps in AdMob's instructions:

> [!WARNING]
> Starting with v1.3.0, Basic-Ads uses Swift Package Manager (SPM) instead of CocoaPods. For architectural details on downstream SPM consumption and linker setup, see the [CocoaPods to SPM Conversion Guide](COCOAPODS-TO-SPM-CONVERSION.md).
> For instructions for added SPM dependencies instead of using cocoapods, see the [Cocoapods to SPM Migration Instructions](https://kotlinlang.org/docs/multiplatform/multiplatform-cocoapods-spm-migration.html).

* [Import the Mobile Ads SDK](https://developers.google.com/admob/ios/quick-start#import_the_mobile_ads_sdk) (using Swift Package Manager)

* [For GDPR Compliance Only] [Import the User Messaging Platform SDK](https://developers.google.com/admob/ios/privacy)

* [Update your Info.plist](https://developers.google.com/admob/ios/quick-start#update_your_infoplist)

> [!NOTE] 
> For Xcode 13+, you can update your [Custom iOS Target Properties](https://useyourloaf.com/blog/xcode-13-missing-info.plist/).

### SwiftPM in a Kotlin Multiplatform project

When consuming the published Basic-Ads library, add the Google SDK packages to the host iOS app in Xcode as described above; this alone does not require `swiftPMDependencies` or a Gradle integration task.

If your KMP module declares Swift packages with Gradle's `swiftPMDependencies {}` DSL, run `integrateLinkagePackage` after configuring the packages so their products are available to the Xcode app:

```bash
XCODEPROJ_PATH="/path/to/iosApp.xcodeproj" \
GRADLE_PROJECT_PATH=":composeApp" \
./gradlew :composeApp:integrateLinkagePackage
```

Replace the Xcode project path and Gradle module path with your project's values. If Gradle prints a generated integration command, use that command for your project. The task creates `KotlinMultiplatformLinkedPackage` in the iOS project directory; run it again if you change the SwiftPM products. It is a one-time integration task, not an Xcode build phase.

## Installation
* [![Stable Release](https://img.shields.io/github/v/release/LexiLabs-App/basic-ads?filter=!*.*.*-*&label=stable&color=65c663)](https://central.sonatype.com/artifact/app.lexilabs.basic/basic-ads)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.5.0-7f52ff.svg?style=flat&logo=kotlin)](https://kotlinlang.org)

* [![Latest Release](https://img.shields.io/maven-central/v/app.lexilabs.basic/basic-ads?color=yellow&label=latest)](https://central.sonatype.com/artifact/app.lexilabs.basic/basic-ads)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.5.0-7f52ff.svg?style=flat&logo=kotlin)](https://kotlinlang.org)

> [!IMPORTANT] 
> Don't forget to [check the list of transitive dependencies and versions](VERSIONS.md) to ensure compatibility.

Add your dependencies from Maven
```toml
# in your 'libs.versions.toml' file
[versions]
kotlin = "+" # gets the latest version
compose = "+" # gets the latest version
basic = "+" # gets the latest version
google-play-services-ads = "+" # you did this during the preparation step
android-ump = "+" # you did this during the preparation step

[libraries]
basic-ads = { module = "app.lexilabs.basic:basic-ads", version.ref = "basic"}
google-play-services-ads = { module = "com.google.android.gms:play-services-ads", version.ref = "google-play-services-ads"}
android-ump = { module = "com.google.android.ump:user-messaging-platform", version.ref = "android-ump" }

[plugins] # make sure you're using the JetBrains plugin to import your composables
jetbrains-compose = { id = "org.jetbrains.compose", version.ref = "compose" }
jetbrains-compose-compiler = { id = "org.jetbrains.kotlin.plugin.compose", version.ref = "kotlin" }
```

then include the library in your gradle build
```kotlin
// in your 'composeApp/build.gradle.kts' file
plugins {
    alias(libs.plugins.jetbrains.compose)
    alias(libs.plugins.jetbrains.compose.compiler)
}

sourceSets {
    commonMain.dependencies {
        implementation(compose.runtime)
        implementation(compose.foundation)
        implementation(compose.material)
        implementation(compose.ui)
        implementation(libs.basic.ads)
    }
    androidMain.dependencies {
        implementation(libs.google.play.services.ads)
        implementation(libs.android.ump)
    }
}
```

## Initialization
Call `BasicAds.initialize` in your `commonMain` before building ads.

```kotlin
// in your 'composeApp/src/commonMain/App.kt' file
@OptIn(DependsOnGoogleMobileAds::class)
@Composable
fun App() {
    BasicAds.Initialize()
}
```

## Composing a `BannerAd`
You can build a `BannerAd` via a `Composable` function:
```kotlin
// in your 'composeApp/src/commonMain/AdScreen.kt' file
@Composable
fun AdScreen() {
    BannerAd() // Results in a Test Banner Ad being created
}
```

The default ad unit IDs are Google's test IDs. Before release, pass your own AdMob ad unit ID; use `AdUnitId.autoSelect` when Android and iOS use different IDs:

```kotlin
BannerAd(
    adUnitId = AdUnitId.autoSelect(
        androidAdUnitId = "YOUR_ANDROID_BANNER_ID",
        iosAdUnitId = "YOUR_IOS_BANNER_ID"
    )
)
```

If you want to preload your `BannerAds`, there's a way to do that too:
```kotlin
// Load the Ad within your Composable
val bannerAd by rememberBannerAd()
// Display the Ad as soon as it's available
BannerAd(bannerAd)
```
You can also check the `AdState` before doing something:
```kotlin
// Load the Ad within your Composable
val bannerAd by rememberBannerAd()
// Determine to show or hide the Ad
var showBannerAd by remember { mutableStateOf(false) }
// Composable Button with callbacks
Button(
    onClick = { showBannerAd = true }, // Shows the ad on click
    /** Checks AdState and disables the button if ad isn't ready **/
    enabled = bannerAd.state == AdState.READY
) { Text("Show Banner Ad") } // label for the button
// Checks for button click
if (showBannerAd){
    // Shows Composable Ad
    BannerAd(bannerAd)
}
```

## Banner Ad Sizes
You can configure banner ad dimensions using standard size constants or responsive adaptive banner functions:

### Standard Sizes
```kotlin
BannerAd(adSize = AdSize.BANNER)           // 320x50
BannerAd(adSize = AdSize.LARGE_BANNER)     // 320x100
BannerAd(adSize = AdSize.MEDIUM_RECTANGLE) // 300x250
BannerAd(adSize = AdSize.FULL_BANNER)      // 468x60 (Default)
BannerAd(adSize = AdSize.LEADERBOARD)      // 728x90
BannerAd(adSize = AdSize.WIDE_SKYSCRAPER)  // 160x600
BannerAd(adSize = AdSize.FLUID)            // Dynamic height matching creative
```

### Adaptive Banner Sizes
AdMob Adaptive Banners dynamically determine the optimal ad dimensions based on screen orientation and available container width. Basic-Ads provides `@Composable` helper functions to calculate the appropriate size:

```kotlin
// Inline Adaptive Banners (for scrollable feeds and lists)
BannerAd(
    adSize = AdSize.getCurrentOrientationInlineAdaptiveBannerAdSize(width = 320)
)
BannerAd(
    adSize = AdSize.getPortraitInlineAdaptiveBannerAdSize(width = 320)
)
BannerAd(
    adSize = AdSize.getLandscapeInlineAdaptiveBannerAdSize(width = 320)
)
BannerAd(
    adSize = AdSize.getInlineAdaptiveBannerAdSize(width = 320, maxHeight = 150)
)

// Large Anchored Adaptive Banners (for fixed top/bottom placement)
BannerAd(
    adSize = AdSize.getLargeAnchoredAdaptiveBannerAdSize(width = 320)
)

// Preloaded banner ads with adaptive sizing
val bannerAd by rememberBannerAd(
    adSize = AdSize.getCurrentOrientationInlineAdaptiveBannerAdSize(width = 320)
)
BannerAd(bannerAd)
```

## Creating Full Screen Ads
You can also build other Ad types.

```kotlin
// in your 'composeApp/src/commonMain/AdScreen.kt' file
InterstitialAd()
RewardedAd(onRewardEarned = {/** do something here **/})
RewardedInterstitialAd(onRewardEarned = {/** do something here **/}) // currently a Google Beta feature
```
If you want to preload your ads, there's a way to do that too:
```kotlin
// Load the Ad within your Composable
val rewardedAd by rememberRewardedAd()
// Display the Ad as soon as it's available
RewardedAd(
    ad = rewardedAd,
    onRewardEarned = { rewardItem ->
        /** do something here with the rewardItem (if it exists) **/
    }
)
```
You can also check the `AdState` before doing something:
```kotlin
// Load the Ad within your Composable
val interstitialAd by rememberInterstitialAd()
// Determine to show or hide the Ad
var showInterstitialAd by remember { mutableStateOf(false) }
// Composable Button with callbacks
Button(
    onClick = { showInterstitialAd = true }, // Shows the ad on click
    /** Checks AdState and disables the button if ad isn't ready **/
    enabled = interstitialAd.state == AdState.READY
) { Text("Show Interstitial Ad") } // label for the button
// Checks for button click
if (showInterstitialAd){
    // Shows Composable Ad
    InterstitialAd(interstitialAd)
}
```

## Custom Targeting
You can supply custom key-value targeting parameters to ad requests using `CustomTargeting`:

```kotlin
val targeting = CustomTargeting(
    key = "category",
    value = listOf("sports", "fitness")
)

// In a direct composable
BannerAd(customTargeting = targeting)
InterstitialAd(custom = targeting)
RewardedAd(customTargeting = targeting, onRewardEarned = { /** do something **/ })
RewardedInterstitialAd(customTargeting = targeting, onRewardEarned = { /** do something **/ })

// Or with preloaded ads
val bannerAd by rememberBannerAd(customTargeting = targeting)
val interstitialAd by rememberInterstitialAd(customTargeting = targeting)
val rewardedAd by rememberRewardedAd(customTargeting = targeting)
val rewardedInterstitialAd by rememberRewardedInterstitialAd(customTargeting = targeting)
```

## Consent Requests

Consent requirements depend on your audience, AdMob privacy-message configuration, and applicable laws. Read about [GDPR](https://gdpr.eu/) and [how AdMob complies with GDPR requirements](https://support.google.com/admob/answer/7666366?hl=en), and follow Google's current [UMP guidance](https://developers.google.com/admob).

For the default request, remember a `Consent` and show the UMP form from a stable part of your UI (not a repeated list item). `ConsentPopup` requests updated consent information and loads/shows a form when one is required. Only request ads when `canRequestAds` is true:

```kotlin
// in your 'composeApp/src/commonMain/AdScreen.kt' file
@OptIn(DependsOnGoogleMobileAds::class, DependsOnGoogleUserMessagingPlatform::class)
@Composable
fun ConsentAwareAdSlot() {
    val consent by rememberConsent()

    ConsentPopup(
        consent = consent,
        onFailure = { error -> /* Report or log the error. */ }
    )

    if (consent.canRequestAds) {
        BannerAd()
    }
}
```

To customize the consent request, build `ConsentRequestParameters` and pass them to `rememberConsent`. For example, debug geography and test-device settings are useful for testing UMP; do not ship debug settings to production:

```kotlin
@OptIn(DependsOnGoogleMobileAds::class, DependsOnGoogleUserMessagingPlatform::class)
@Composable
fun CustomConsentAdSlot() {
    val debugSettings = ConsentDebugSettings.builder(
        debugGeography = ConsentDebugSettings.DebugGeography.DEBUG_GEOGRAPHY_EEA,
        hashedId = "YOUR_TEST_DEVICE_HASHED_ID",
        forceTesting = true
    )
    val requestParameters = ConsentRequestParameters.Builder()
        .setConsentDebugSettings(debugSettings)
        .setTagForUnderAgeOfConsent(false)
        // iOS only, when required: .setAdMobAppId("YOUR_IOS_ADMOB_APP_ID")
        .build()

    val consent by rememberConsent(requestParameters = requestParameters)
    if (consent.canRequestAds) {
        BannerAd()
    }
}
```

`rememberConsent(requestParameters)` submits the configured consent-information request but does not show the form or expose that update's completion/error callbacks. `ConsentPopup(consent)` submits another update using default request parameters, so it is intended for the default-request example above. For a custom request-and-form flow, call `consent.requestConsentInfoUpdate(params = requestParameters, onCompletion = { ... }, onError = { ... })` and then `consent.loadAndShowConsentForm(...)` from `onCompletion`; do not use `ConsentPopup` for that flow. Be aware that `rememberConsent` has already submitted an update; the current convenience API does not provide a single helper that remembers the state and exposes the custom request callbacks. `ConsentPopup`'s `onFailure` callback reports form load/show errors; handle consent-update errors with the `onError` callback on `requestConsentInfoUpdate`.

After the consent-information update, check `consent.privacyOptionsRequired`. If it is true, provide a user-accessible privacy settings action that calls `consent.showPrivacyOptionsForm(...)`:

```kotlin
if (consent.privacyOptionsRequired) {
    Button(
        onClick = {
            consent.showPrivacyOptionsForm(
                onDismissed = { /* Refresh UI if needed. */ },
                onError = { error -> /* Report or log the error. */ }
            )
        }
    ) {
        Text("Privacy options")
    }
}
```

## Star History

<a href="https://www.star-history.com/?repos=lexilabs-app%2Fbasic-ads&type=date&logscale=&legend=top-left">
 <picture>
   <source media="(prefers-color-scheme: dark)" srcset="https://api.star-history.com/chart?repos=lexilabs-app/basic-ads&type=date&theme=dark&legend=top-left" />
   <source media="(prefers-color-scheme: light)" srcset="https://api.star-history.com/chart?repos=lexilabs-app/basic-ads&type=date&legend=top-left" />
   <img alt="Star History Chart" src="https://api.star-history.com/chart?repos=lexilabs-app/basic-ads&type=date&legend=top-left" />
 </picture>
</a>
