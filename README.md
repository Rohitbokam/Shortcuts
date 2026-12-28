# Shortcuts — Android automation app

A Kotlin/Jetpack Compose application for creating, saving and running multi-step
automations on an Android device. Its local Room database stores shortcuts and
execution logs. A foreground service monitors supported trigger events; a widget
and launcher shortcuts provide additional entry points.

[Builds and test reports](https://github.com/Rohitbokam/Shortcuts/actions) ·
[Engineering case study](docs/engineering-case-study.md)

## Try it

1. Clone this repository and open it in Android Studio with JDK 21+ (for Android SDK 36 Robolectric tests), Gradle
   9.3.1 (the wrapper is included), and Android SDK Platform 36.1.
2. Run `./gradlew assembleDebug` (Windows: `.\gradlew.bat assembleDebug`).
   The debug APK is generated under `app/build/outputs/apk/debug/`.
3. Run `./gradlew testDebugUnitTest` for the Android project tests.
4. On an emulator or a test device, install the debug APK with Android Studio
   or `adb install -r app/build/outputs/apk/debug/app-debug.apk`.
5. Open a successful GitHub Actions run to download its debug APK artifact,
   if available. This is not a Play Store release.

A dependency-free regression suite for the app's result policy is available
with a JDK (not just a JRE): `bash tests/run.sh` (18 targeted cases).

### Safe walkthrough

On a test device, enable only notification permission if needed. Create a
manual shortcut named "Demo", add **Show Notification** with a harmless
message, **Delay** for one second, and another notification. Save it, then run
it from your shortcuts list and inspect the execution log. Close and reopen the
app to check whether the shortcut persists. For a failure-path check, create a
manual GPS lookup on an emulator that has no last-known location; the action
should fail rather than invent coordinates. These are manual acceptance steps,
not claimed completed device tests.

Do not grant optional SMS, calling, microphone, camera, or broad device
permissions merely to try this demo. The app includes features with side effects
and depends on Android's permission/background restrictions.

## Source catalog

This checkout defines **19 trigger enum types**, **33 action enum types** and
**17 gallery templates**. These are code inventory counts, not a guarantee
that every trigger/action pair works on every device. The earlier design
target of 21 triggers × 35 actions (735 potential combinations) is not an
implemented or tested coverage claim.

| Group | Examples |
| --- | --- |
| Triggers | manual tap, battery/charger, screen, time, connectivity, boot, shake, light, proximity, geofence |
| Actions | notifications, speech, volume, flashlight, delay, launch app, open URL, device settings, clipboard and sensors |
| Gallery | Meeting Silence, Sleep Routine Timer, Charger Plugged Alert |
| Persistence | Room records, logs, JSON import/export |
| UI | Compose builder, gallery, shortcut list, automation and settings views |

## Architecture

- `data/`: Room models, DAO, repository and Moshi converters.
- `automation/`: foreground service, sequential executor, result policy,
  boot receiver, widget and launcher entry points.
- `ui/`: Compose screens, ViewModel, theme and gallery.
- `tests/`: dependency-free regression suite.
- `.github/workflows/android.yml`: regression checks, Android build/test jobs
  and APK artifact upload on success.

## Current boundaries

This is an Android project, not a production service. No verified install
count, deployed-user metrics or Play Store distribution are claimed. Location
actions read cached/last-known readings, not a guaranteed live GPS fix.
The camera-preview action creates a marked synthetic preview, not a real
camera photograph. Some settings actions open the relevant Android settings
instead of directly modifying the setting. Sensor and background automation
behavior varies by OS version, permissions and hardware. Full physical-device
verification is still required. See the case study for the maintenance change,
its scope and known gaps.
