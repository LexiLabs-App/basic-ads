// swift-tools-version: 5.9
import PackageDescription
let package = Package(
  name: "app_lexilabs_basic_basic_ads_1_3_0",
  platforms: [
    .iOS("15.0")
  ],
  products: [
    .library(
      name: "app_lexilabs_basic_basic_ads_1_3_0",
      type: .none,
      targets: ["app_lexilabs_basic_basic_ads_1_3_0"]
    )
  ],
  dependencies: [
    .package(
      url: "https://github.com/googleads/swift-package-manager-google-mobile-ads.git",
      from: "13.10.0"
    ),
    .package(
      url: "https://github.com/googleads/swift-package-manager-google-user-messaging-platform.git",
      from: "3.1.0"
    )
  ],
  targets: [
    .target(
      name: "app_lexilabs_basic_basic_ads_1_3_0",
      dependencies: [
        .product(
          name: "GoogleMobileAds",
          package: "swift-package-manager-google-mobile-ads"
        ),
        .product(
          name: "GoogleUserMessagingPlatform",
          package: "swift-package-manager-google-user-messaging-platform"
        )
      ]
    )
  ]
)
