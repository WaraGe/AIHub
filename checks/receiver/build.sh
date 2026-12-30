#!/usr/bin/env bash
set -euo pipefail
cd checks/receiver
sdk="$ANDROID_HOME/platforms/android-35/android.jar"
tools="$ANDROID_HOME/build-tools/35.0.0"
mkdir -p classes out
javac -source 8 -target 8 -cp "$sdk" -d classes Receiver.java PasteCheck.java
"$tools/d8" --min-api 28 --lib "$sdk" --output out classes/com/ukbuild/testreceiver/*.class
"$tools/aapt2" link -I "$sdk" --manifest AndroidManifest.xml -o out/test.apk
cd out
zip -q test.apk classes.dex
"$tools/zipalign" -f 4 test.apk aligned.apk
keytool -genkeypair -keystore temp.p12 -alias test -keyalg RSA -storepass temporary -dname CN=Test -validity 2
"$tools/apksigner" sign --ks temp.p12 --ks-pass pass:temporary --out receiver.apk aligned.apk
