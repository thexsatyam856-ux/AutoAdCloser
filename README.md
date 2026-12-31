# Auto Ad Closer (Android prototype)

## What it does
- Runs as an Android Accessibility Service.
- Checks the active screen about every 900 ms.
- Searches accessibility labels/text/resource IDs for explicit `Close`, `Close ad`, `Skip`, `Skip ad`, `Dismiss`, or `Not now` controls.
- Attempts to tap a matching visible, enabled clickable node. It can repeat if another labelled close prompt appears.

## What it does NOT do
- Does not use AI or OCR.
- Cannot reliably detect X icons drawn only as images/canvas graphics.
- Is not guaranteed to close every ad; labels and layouts differ.
- It can potentially tap an unrelated control named Close/Skip. Use cautiously and disable the service when not needed.
- Does not bypass ads, app restrictions, or paywalls.

## Build
1. Install Android Studio on a computer.
2. Choose **Open** and select this project folder.
3. Allow Gradle sync/download.
4. Build > Build APK(s).
5. Install the generated APK on your Android phone (you may need to allow installation from that source).
6. Open Auto Ad Closer > Enable Accessibility Service > select Auto Ad Closer and enable it.
7. Test in a normal app and disable the service from Android Accessibility settings when finished.

This is source code, not a prebuilt APK. Android Studio and a computer are needed to build it.
