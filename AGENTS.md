# Android project instructions

- The Android app is in `app` and uses AGP 1.5, Gradle 2.8, compileSdk 23. Building the APK needs that old SDK platform and JDK 8. CI does not build it.
- Keep calculations and game rules in plain Java classes without Android imports, and cover them in `app/src/test`.
- Run those tests without an SDK: `sh scripts/test-logic.sh`.
- Do not report the app as built or tested on a device unless you did it.
- Keep generated files and `local.properties` out of commits.
