# Dhupkhola Strikers Fund Management — Android project

This is a Capacitor Android wrapper project scaffold using the supplied website source.

## Included
- `public/index.html`: supplied website source
- `capacitor.config.json`: app name and application ID
- `android-template/`: manifest and MainActivity template
- Firebase config remains the one already present in the supplied website.

## Important build note
This package is an Android project starter, not a signed/installable APK. A real APK must be compiled with Android Studio / Android SDK and signed. This execution environment does not have Android SDK/Gradle installed.

## Build on a computer
1. Install Node.js LTS and Android Studio (with Android SDK).
2. In this folder run: `npm install`
3. Run: `npx cap add android`
4. Run: `npx cap sync android`
5. Run: `npx cap open android`
6. In Android Studio choose Build > Build Bundle(s) / APK(s) > Build APK(s).

## Firebase / Google login
The supplied website uses Firebase Email/Password for Admin and Google sign-in popup for Viewer. Google popup sign-in can be blocked in Android WebView. Before production release, test Google Viewer login on a real Android device and, if needed, migrate it to Firebase Auth redirect or native Google sign-in. Add the Android app's package name and SHA-1/SHA-256 fingerprints in Firebase Console if native Google sign-in is configured.

## Online-only behavior
The website source continues to use Firebase Realtime Database and Firebase Authentication. This app does not implement offline queueing or offline edits. Internet access is required for login and live data.
