# Pickle Fun Matchups — Android app

This folder is a complete, ready-to-build Android project. Your whole app lives
inside it as `app/src/main/assets/index.html`, wrapped in a lightweight WebView
so it installs and runs like a normal Android app (`.apk`).

It includes the new **Announcement** microphone feature: turn the mic on and the
device passes your voice straight to the audio output. Pair the device with a
**Bluetooth speaker** first and Android routes the announcement there — so the
facilitator can call out results between rounds.

---

## Getting the APK — pick ONE path

### Option A — Build in the cloud with GitHub (recommended, no installs)

You never touch the Android SDK; GitHub builds it for you.

1. Create a free GitHub account and a **new repository**.
2. Upload the **contents of this `android/` folder** to the repository root.
   (The `.github/workflows/build-apk.yml` file must sit at the repo root.)
3. Go to the repo's **Actions** tab. A workflow called **"Build APK"** runs
   automatically. If it doesn't, click it and press **Run workflow**.
4. When it finishes (green check, ~3–5 min), open the run and download the
   artifact **`pickle-fun-matchups-apk`**. Inside is **`app-debug.apk`**.
5. Copy that APK to your Android phone/tablet and install it (see
   *Installing the APK* below).

### Option B — Build locally with Android Studio

1. Install **Android Studio** (free).
2. **File → Open** and select this `android/` folder. Let it sync.
3. **Build → Build App Bundle(s) / APK(s) → Build APK(s)**.
4. Click **locate** in the popup to find `app/build/outputs/apk/debug/app-debug.apk`.

### Option C — Command line

With the Android SDK installed and `ANDROID_HOME`/`local.properties` set:

```bash
cd android
gradle assembleDebug        # or ./gradlew assembleDebug if you add the wrapper
# -> app/build/outputs/apk/debug/app-debug.apk
```

---

## Installing the APK on your device

This is a **debug** APK (auto-signed, no keystore needed) — perfect for your own
use. To sideload it:

1. Copy `app-debug.apk` to the device (USB, email, Drive, etc.).
2. Tap it. Android will ask to allow installing from this source — enable
   **"Allow from this source" / "Install unknown apps"** for the app you're
   installing from (Files, Chrome, etc.).
3. Open **Pickle Fun Matchups** from your app drawer.
4. On first launch it asks for **microphone permission** — tap **Allow** so the
   Announcement button works.

> A debug APK is fine for personal/club use. To publish on the Play Store you'd
> create a signed **release** build; that's a separate signing step.

---

## Using the Announcement (mic) feature

- Pair your **Bluetooth speaker** with the device *before* announcing.
- Tap **Announcement** to go live (button turns orange, a pulsing dot shows).
  Tap it again to turn the mic off.
- When the round timer hits **0:00** the button pulses to remind you it's ready,
  and turning it on automatically silences the end-of-round beep.
- Use the **🔊 volume slider** (appears when live) to set loudness.
- **Avoiding feedback squeal:** keep the phone/tablet away from the speaker and
  don't crank the volume past what the room needs. Echo cancellation and noise
  suppression are already on to help.

---

## What's inside

```
android/
├─ app/
│  ├─ build.gradle                     app module config (minSdk 26, target 34)
│  └─ src/main/
│     ├─ AndroidManifest.xml           mic + audio permissions
│     ├─ assets/index.html             <-- your app (edit here to update it)
│     ├─ java/.../MainActivity.java    WebView host, grants mic to the page
│     └─ res/                          app name + launcher icon
├─ build.gradle, settings.gradle, gradle.properties
├─ gradle/wrapper/gradle-wrapper.properties
└─ .github/workflows/build-apk.yml     cloud APK build
```

**To update the app later:** replace `app/src/main/assets/index.html` with a new
version and rebuild. Nothing else needs to change.
