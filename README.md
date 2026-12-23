# SHADOW AIM
Android practice companion for Lenovo Yoga Tab Plus (TB520FU).

## Scope
Offline/practice billiards analysis only. It does not automate input, modify game clients, bypass protections, or provide live competitive-game assistance.

## Planned modules
- Explicit Android MediaProjection consent and on-device frame processing.
- Experimental OpenCV circle candidate detector.
- Simplified offline billiards physics: collisions, cushion reflections and friction.
- Optional floating practice panel.
- Local training-session history (planned).
- GitHub Actions debug APK build.

## Build
Android Studio, JDK 17, Android SDK 35. Open this repository and build the app. GitHub Actions builds on push; download the APK from Actions artifacts.

## Privacy
Capture starts only after Android's system consent prompt. Frames are processed locally and are not uploaded.

## Limitations
Detection is experimental and may report false positives. Physics is approximate and requires calibration against offline practice footage.
