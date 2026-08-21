#!/usr/bin/env bash
set -euo pipefail
SDK="${ANDROID_SDK_ROOT:-/opt/android-sdk}"; BT="$SDK/build-tools/35.0.0"; JAR="$SDK/platforms/android-35/android.jar"; ROOT="$(cd "$(dirname "$0")"&&pwd)"; OUT="$ROOT/build"; APK="$ROOT/release/StrikeZone-Mobile-v16.0.apk"
rm -rf "$OUT";mkdir -p "$OUT/classes" "$OUT/dex" "$OUT/gen" "$ROOT/release"
"$BT/aapt2" compile --dir "$ROOT/res" -o "$OUT/res.zip"
"$BT/aapt2" link -o "$OUT/base.apk" -I "$JAR" --manifest "$ROOT/AndroidManifest.xml" -R "$OUT/res.zip" --java "$OUT/gen" --auto-add-overlay
javac -encoding UTF-8 -source 8 -target 8 -classpath "$JAR" -d "$OUT/classes" $(find "$ROOT/src" "$OUT/gen" -name '*.java')
"$BT/d8" --lib "$JAR" --min-api 23 --output "$OUT/dex" $(find "$OUT/classes" -name '*.class')
cp "$OUT/base.apk" "$OUT/app.apk";(cd "$OUT/dex"&&zip -q -j "$OUT/app.apk" classes.dex)
"$BT/zipalign" -f 4 "$OUT/app.apk" "$OUT/aligned.apk"
if [ ! -f "$ROOT/signing.keystore" ];then keytool -genkeypair -keystore "$ROOT/signing.keystore" -storepass StrikeZone2026 -alias strikezone -keypass StrikeZone2026 -keyalg RSA -keysize 2048 -validity 10000 -dname "CN=Strike Zone Test,O=Strike Zone,C=NL";fi
rm -f "$APK" "$APK.idsig";"$BT/apksigner" sign --v4-signing-enabled false --ks "$ROOT/signing.keystore" --ks-pass pass:StrikeZone2026 --key-pass pass:StrikeZone2026 --out "$APK" "$OUT/aligned.apk"
"$BT/apksigner" verify --verbose --print-certs "$APK";echo "Built: $APK"
