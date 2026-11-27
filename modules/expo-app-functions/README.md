# Native form files

The supplied native sources are placed in this local Expo module so they survive
native project regeneration:

- `FormBridgeModule.kt`: `android/src/main/java/expo/modules/formbridge/`, matching its Kotlin package. Registered in `expo-module.config.json` as `expo.modules.formbridge.FormBridgeModule` for the app's `FormBridge` lookup.
- `BaseFormService.kt`: `android/src/main/java/com/example/geminiform/`, matching its Kotlin package.
- `service.xml`: its service declaration is merged into the `<application>` element in `android/src/main/AndroidManifest.xml`. It is a manifest fragment, not an Android XML resource.

The supplied Kotlin files are copied without changes. The existing starter module
and app UI are preserved.

## AppFunctions build setup

This module declares AndroidX AppFunctions runtime and compiler `1.0.0-rc01`.
The KSP Gradle plugin is applied locally, using `rootProject.ext.kspVersion`
resolved by Expo so it matches the build's Kotlin version. Keep this setup in the
local module rather than the generated root Android project.

The debug build verifies that the supplied service compiles against this release.
KSP generates `com.example.geminiform.FormService` and
`assets/form_service.xml` under `android/build/generated/ksp/debug/`.
Do not create or edit these generated files by hand.

Use the official Android integration guide for that work:
https://developer.android.com/ai/appfunctions/add-appfunctions

This native functionality requires an Android development build, not Expo Go.
