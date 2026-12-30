# FaceTime For Android

An unofficial Android WebView wrapper for Apple's FaceTime web experience.

## What it does
- Opens the FaceTime website.
- Shows an invitation-link field immediately, so users do not need to hunt for it.
- Opens a FaceTime invitation link supplied by an iPhone/iPad/Mac user.
- Requests camera and microphone access for the FaceTime website.

## Important limitations
- This is **not** an official Apple app and does not provide iMessage.
- Android users cannot create FaceTime invitation links from this app; an Apple-device user must create and share the link.
- The Apple website controls the join flow and may change its interface or compatibility.
- Camera and microphone permissions are restricted to the FaceTime website origin.

## Build
Open this project in Android Studio with Android SDK 35 installed, then choose **Build → Build APK(s)**.
