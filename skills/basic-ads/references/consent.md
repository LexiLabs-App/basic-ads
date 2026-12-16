# Consent and privacy

Basic-Ads wraps Google's User Messaging Platform (UMP). Add the UMP dependency and platform setup described in `setup.md` when using these APIs. Apply the `DependsOnGoogleUserMessagingPlatform` opt-in; APIs combining consent and ad requests may also require `DependsOnGoogleMobileAds`.

## Request consent and gate ads

`rememberConsent()` provides a remembered `Consent` object. `ConsentPopup` requests updated consent information and loads/shows a form when required. Place this in the app's stable startup/ad area, handle failures, and request ads only when `canRequestAds` is true:

```kotlin
@OptIn(
    DependsOnGoogleMobileAds::class,
    DependsOnGoogleUserMessagingPlatform::class
)
@Composable
fun ConsentAwareAdSlot() {
    val consent by rememberConsent()

    ConsentPopup(
        consent = consent,
        onFailure = { /* Report or log the error. */ }
    )

    if (consent.canRequestAds) {
        BannerAd()
    }
}
```

`ConsentPopup` is a composable with consent-update/form behavior, not just a visual widget. Avoid placing it in a frequently repeated list item or another location that is composed multiple times. Its `onFailure` callback is passed to the form-loading/showing operation; use `Consent.requestConsentInfoUpdate` directly when the app needs to handle consent-information update errors separately. Follow current Google guidance for refresh timing and error handling.

## Privacy options

After updating consent information, check `privacyOptionsRequired`. If true, provide a user-accessible entry point to show the privacy options form:

```kotlin
if (consent.privacyOptionsRequired) {
    // Call this from the user's privacy-settings action.
    consent.showPrivacyOptionsForm(
        onDismissed = { /* Refresh or update UI if needed. */ },
        onError = { /* Report or log the error. */ }
    )
}
```

Do not show the form solely based on an assumed region or treat this example as legal advice. Follow Google's current UMP guidance and the app's applicable privacy/legal requirements. On Android, consent operations may require an Activity context; verify how the current library version supplies it before writing platform-specific code.

## Official UMP guidance

- Android: <https://developers.google.com/admob/android/privacy>
- iOS: <https://developers.google.com/admob/ios/privacy>