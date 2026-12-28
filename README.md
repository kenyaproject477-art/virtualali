# Alimsuni Virtual Dialer

This repository contains the Ever-Dialer Android project with the Alimsuni virtual
environment integration and the reduced settings screen. It is an Android Studio
project; the repository root is the project root.

## Build

Requirements:

- Android Studio (current stable) or command-line Android SDK
- JDK 21
- Android SDK Platform 36 and the SDK build tools required by Gradle
- Android NDK 29.0.13846066 (used by Bcore)
- Internet access for Gradle to download Android and Maven dependencies

From the repository root, build the GitHub debug APK:

```bash
./gradlew :app:assembleGithubDebug
```

The APK is written under `app/build/outputs/apk/github/debug/`. Other distribution
flavors are `fdroid` and `play`; use the corresponding `assemble<Flavor>Debug`
Gradle task.

Release builds are unsigned unless a private signing keystore is configured. To
sign locally, set `EVERDIALER_RELEASE_STORE_FILE`,
`EVERDIALER_RELEASE_STORE_PASSWORD`, `EVERDIALER_RELEASE_KEY_ALIAS`, and
`EVERDIALER_RELEASE_KEY_PASSWORD` in your environment. Do not commit the keystore
or credentials.

## Alimsuni

The `Bcore`, `black-reflection`, and `compiler` modules are included in this
repository and wired into `:app`. The Alimsuni screen is reachable from the
floating button on the main dialer screen. It supports cloning visible installed
apps, installing a selected APK into the virtual environment, launching virtual
apps, listing virtual apps, and toggling the engine's GMS support.

Android package visibility is enabled so the clone picker can enumerate installed
apps. Distribution through Google Play may require declaring and qualifying for
the corresponding package-visibility permission.

## Settings

The main settings screen retains Appearance, Stranger Mode, SMS, SIM and Call
Placement, and Contacts Hider. The default-dialer prompt remains available until
the app is set as the device's default dialer. Update and donation prompts and
the removed links are disabled.

## Source and licenses

Ever-Dialer source and its existing notices are retained. The integrated Bcore
source is from NewBlackbox and retains its module license and notices. Review the
licenses in `LICENSE`, `Bcore/`, and the other included modules before distributing
modified builds.
