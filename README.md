# FaceMove Pro

**Developer: MEHEBUB HASAN SHIMUL**

FaceMove Pro is a free Android photo face-movement app. Import a photo, detect the face automatically, move the head smoothly left/right/up/down, blink naturally, run live auto sequences, and download a 10-second motion video — all on-device.

## Download

Latest APK: https://github.com/mehebubhasanshimul/face-move-blink-test-app/releases/latest/download/app-debug.apk

## Features

- **Auto Face Detection** — MediaPipe Face Mesh maps 468 face points (478 with iris landmarks) automatically for any photo.
- **Smooth Head Movement** — turn left/right, look up/down, center front; only the face moves, the photo background, hair, neck, shoulders and surroundings stay fixed.
- **No-Tear Mesh Warp** — detail mesh with subdivided triangles, stepped edge falloff and spatial smoothing so the face does not tear or distort at large angles.
- **Natural Blink** — blink and auto-blink using the photo's own eye pixels, iris included.
- **Live Auto Tool** — Left → Center → Right sequence, Auto Left–Right, Full Auto Sequence, with speed control.
- **AI Sync** — automatic smooth movement sequence.
- **AI Video Tab** — one-tap 10-second motion video (Calm / Natural / Lively styles) with download.
- **Expression Controls** — brow raise/lower, slight smile, mouth open, smoothness and detail sliders.
- **Photo / Video / Camera Import** — gallery photo, gallery video, live camera with recording, plus a built-in sample face.
- **10-Second Video Download** — export the animation as a downloadable video file.
- **Clean Professional UI** — mobile app shell with tab bar, light/dark theme, no guide marks on the preview.
- **All Features Free** — no premium, no payment.

## App Settings

- Theme: Light / Dark / System
- Preview quality: Low / Medium / High
- Auto face detection toggle
- HUD toggle
- Auto-blink default toggle
- Reset all settings

## Developer Options

- Debug overlay with live FPS, mesh points and render time
- Mesh wireframe view
- Warp strength and smoothing-passes sliders
- Live stats (points / triangles / FPS / canvas size)
- Force re-detect, clear mesh, blink test ×3
- Download debug info (.json), live log

## In-App Update System

The app checks for new versions automatically when opened, and also from the **Update** button in the header and the **Settings → Update Center**:

1. The app reads `version.json` from this repository (with GitHub Releases API fallback).
2. If a newer version exists, an update banner with a download button appears.
3. Tapping download fetches the latest APK from GitHub Releases; installing it updates the already-installed app in place — no uninstall needed.

To publish an update: bump the version in `version.json` and in the app, push to `main`, and GitHub Actions builds and publishes the new APK to the `latest` release. Every installed app then offers the update automatically.

## Build

GitHub Actions (`.github/workflows/build.yml`) builds the debug APK on every push to `main` and publishes it to the `latest` release.

- Android WebView app
- compileSdk 34, minSdk 24, targetSdk 34

## Note

Use FaceMove Pro with your own photos for content and testing.
