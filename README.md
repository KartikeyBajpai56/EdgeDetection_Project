# Real-Time Edge Detection – Android + OpenCV (C++) + OpenGL ES + Web Viewer

This repository is a scaffold for the Flam / R&D intern assignment: an Android app that captures camera frames, processes them with OpenCV in native C++ (via JNI), and renders results using OpenGL ES 2.0. A minimal TypeScript web viewer shows a saved processed frame.

> This is a scaffold. Replace placeholders and integrate with an Android Studio project and OpenCV SDK.

## Contents
- `app/` — Kotlin source placeholders and native files
- `jni/` — C++ OpenCV code (same as app/src/main/cpp)
- `web/` — TypeScript viewer and sample base64 frame
- `README.md` — this file

## Quick start (high-level)
1. Open Android Studio and create a new project (Native C++ support).
2. Copy files from `app/src/main` in this repo into your Android project's `app/src/main`.
3. Install NDK, CMake, and add OpenCV Android SDK to your project.
4. Build and run on a device (camera access required).
5. From the running app, save a processed frame as PNG, copy its base64 into `web/sample_frame_base64.txt`.
6. In `web/` run `tsc` (TypeScript compiler) to produce `viewer.js` and open `index.html`.

## Files included (placeholders)
- Kotlin: `MainActivity.kt`, `CameraHandler.kt`, `GLRenderer.kt`
- C++: `native-lib.cpp`, `edge_detect.cpp`, `edge_detect.h`, `CMakeLists.txt`
- Web: `index.html`, `viewer.ts`, `tsconfig.json`, `sample_frame_base64.txt`
- `.gitignore`

## README: Fill in real screenshots, commit history, and README details before submission.

