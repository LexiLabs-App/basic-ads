# Ad usage examples

The examples use the shared packages `app.lexilabs.basic.ads` and `app.lexilabs.basic.ads.composable`. Add the relevant imports and Compose runtime imports to the consuming file. APIs marked with `DependsOnGoogleMobileAds` require that opt-in.

## Ad unit IDs

The library's default IDs (for example, `AdUnitId.BANNER_DEFAULT`) are Google test IDs. They are useful for development, but must not be used as production ad units. For production, create AdMob units and provide the Android and iOS IDs explicitly:

```kotlin
val bannerUnitId = AdUnitId.autoSelect(
    androidAdUnitId = "<android-banner-ad-unit-id>",
    iosAdUnitId = "<ios-banner-ad-unit-id>"
)
```

Use separate platform IDs for each format. Never commit secrets or replace test IDs with a real production ID in a sample app.

## Banner ads

A minimal test banner uses the default test ID and `AdSize.FULL_BANNER`:

```kotlin
@OptIn(DependsOnGoogleMobileAds::class)
@Composable
fun TestBanner() {
    BannerAd()
}
```

Use a remembered handler to preload a banner and observe its state before displaying it:

```kotlin
@OptIn(DependsOnGoogleMobileAds::class)
@Composable
fun BannerSlot() {
    val banner by rememberBannerAd(
        adUnitId = AdUnitId.autoSelect(
            androidAdUnitId = "<android-banner-ad-unit-id>",
            iosAdUnitId = "<ios-banner-ad-unit-id>"
        ),
        adSize = AdSize.BANNER,
        onFailure = { /* Report or log the error. */ }
    )

    if (banner.state == AdState.READY) {
        BannerAd(banner)
    }
}
```

Standard sizes include `AdSize.BANNER` (320×50), `AdSize.LARGE_BANNER` (320×100), `AdSize.MEDIUM_RECTANGLE` (300×250), `AdSize.FULL_BANNER` (468×60), `AdSize.LEADERBOARD` (728×90), and `AdSize.WIDE_SKYSCRAPER` (160×600). For responsive layouts, use an adaptive helper such as:

```kotlin
BannerAd(
    adSize = AdSize.getCurrentOrientationInlineAdaptiveBannerAdSize(width = 320)
)
```

The `width` passed to an adaptive helper should reflect the available ad container width in dp. Adaptive size functions are composable APIs; call them from a composable.

## Full-screen ads

Remembered handlers let the UI wait for an ad to be ready and decide when to show it. Only pass `showInterstitial = true` after the app's flow intends to show the ad, and set it back to `false` from `onFinished` so the ad is not presented again after reloading:

```kotlin
@OptIn(DependsOnGoogleMobileAds::class)
@Composable
fun InterstitialExample(showInterstitial: Boolean, onFinished: () -> Unit) {
    val interstitial by rememberInterstitialAd(
        onFailure = { /* Report or log the error. */ }
    )

    if (showInterstitial && interstitial.state == AdState.READY) {
        InterstitialAd(
            loadedAd = interstitial,
            onDismissed = onFinished,
            onFailure = { onFinished() }
        )
    }
}
```

For a rewarded ad, pass `showAd = true` only after the user chooses to watch, then set it back to `false` from `onFinished`. The composable loads and presents the ad and calls `onRewardEarned` when the reward is earned:

```kotlin
@OptIn(DependsOnGoogleMobileAds::class)
@Composable
fun RewardedExample(showAd: Boolean, onFinished: () -> Unit) {
    if (showAd) {
        RewardedAd(
            onRewardEarned = { rewardItem ->
                // Grant the app's reward based on rewardItem.
            },
            onDismissed = onFinished,
            onFailure = { onFinished() }
        )
    }
}
```

`RewardedInterstitialAd` is also available; confirm its support and signature for the resolved Basic-Ads and Google SDK versions before shipping, as this format may be subject to beta limitations.

## Lifecycle and callbacks

`AdState` values are `NONE`, `LOADING`, `READY`, `SHOWING`, `SHOWN`, `DISMISSED`, and `FAILING`. Loading is asynchronous: do not assume an ad is ready immediately. Use callbacks such as `onLoad`, `onFailure`, and `onDismissed` to update the app flow. Preload composables include `rememberBannerAd`, `rememberInterstitialAd`, `rememberRewardedAd`, and `rememberRewardedInterstitialAd`.

The API also accepts `CustomTargeting` on supported ad requests. Parameter names differ between composables (for example, some use `customTargeting` and others `custom`), so verify the resolved artifact's signature before adapting a targeting snippet.