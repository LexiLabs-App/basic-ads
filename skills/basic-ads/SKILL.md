---
name: basic-ads
description: Help integrate, configure, and troubleshoot the Basic-Ads Kotlin Multiplatform library for Google Mobile Ads in Compose Multiplatform Android and iOS apps. Use for dependency setup, initialization, banner or full-screen ads, consent, test IDs, and iOS linking issues.
---

# Basic-Ads integration

Use this skill when integrating `app.lexilabs.basic:basic-ads` in a Compose Multiplatform app. Basic-Ads exposes Google Mobile Ads features as Compose APIs, but the consuming app must still configure the native SDKs for each platform.

## Bundled references

- `references/setup.md` — Gradle dependencies, Android/iOS native setup, opt-ins, and initialization.
- `references/ads.md` — banner and full-screen ad examples, preloading, states, sizes, and ad unit IDs.
- `references/consent.md` — UMP consent flow, ad-request gating, and privacy options.

These reference files ship with the skill. Read them for common usage; do not require a checkout of the Basic-Ads repository or its implementation source to answer integration questions.

## Guidance

- Check the consuming project's Kotlin, Compose, Gradle, Android, and Xcode setup before suggesting version changes.
- The examples document the common public API. If the consumer's resolved Basic-Ads version differs, verify signatures and requirements against that version's published API or release information; do not assume an API from another release.
- Use explicit compatible dependency versions in real projects; never recommend `+` as a production version pin.
- Basic-Ads currently integrates the legacy Google Mobile Ads SDK. Do not claim Next-Gen SDK support unless current Basic-Ads release information confirms it.
- Follow Google's current platform setup and the app's legal/privacy requirements. Do not infer consent obligations solely from a user's location.

Optional online references for changes beyond the bundled examples:

- Public API reference: <https://ads.basic.lexilabs.app>
- Maven Central artifact: <https://central.sonatype.com/artifact/app.lexilabs.basic/basic-ads>
- Android Mobile Ads setup: <https://developers.google.com/admob/android/quick-start>
- Android UMP setup: <https://developers.google.com/admob/android/privacy>
- iOS Mobile Ads setup: <https://developers.google.com/admob/ios/quick-start>
- iOS UMP setup: <https://developers.google.com/admob/ios/privacy>

## Troubleshooting

- **No ad / test setup:** Verify SDK initialization, network access, platform setup, and the platform-specific ad unit ID. Inspect `AdState` and failure callbacks.
- **iOS undefined symbols or link errors:** Confirm the Google Mobile Ads and (if used) UMP Swift Package Manager packages are added to the consuming app's correct Xcode target and linked by the final app. Basic-Ads metadata does not bundle these native SDK binaries.
- **Android missing classes or runtime setup errors:** Confirm the Ads SDK (and UMP when used) is an Android app dependency and Google's Android configuration is complete.
- **Opt-in compile errors:** Apply `@OptIn(DependsOnGoogleMobileAds::class)` and/or `@OptIn(DependsOnGoogleUserMessagingPlatform::class)` to the relevant call site, as applicable.
- **API mismatch:** Check the resolved artifact version and that version's published API. Do not blindly upgrade Kotlin, Compose, or Google SDK versions to fix a signature mismatch.