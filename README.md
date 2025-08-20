# GigPulse Android (Hotspot Map + Earnings)

Minimal, working baseline with:
- Uber Eats–style bottom navigation
- Google Maps hotspot screen (needs your Maps API key to render)
- Earnings & expenses forms (Room-ready)
- Skeleton mileage tracker (FusedLocationProviderClient)

## Build locally
1) Open in Android Studio (JDK 17, compileSdk 34).
2) Put your Google Maps API key in `AndroidManifest.xml` (`YOUR_GOOGLE_MAPS_API_KEY_HERE`).
3) Run on a device.

## GitHub Actions (APK)
- Workflow included at `.github/workflows/android.yml`.
- It sets up JDK 17 + Android SDK, generates the Gradle wrapper, builds `assembleDebug` and uploads an artifact.
