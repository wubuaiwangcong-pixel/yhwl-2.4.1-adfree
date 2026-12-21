#!/usr/bin/env bash
set -euo pipefail

ROOT="$(cd "$(dirname "$0")" && pwd)"
BUILD="$ROOT/build"
LIBXPOSED_JAR="${LIBXPOSED_JAR:-$ROOT/libs/libxposed-api-101.jar}"
SDK="${ANDROID_HOME:-${ANDROID_SDK_ROOT:-}}"
BUILD_TOOLS="${BUILD_TOOLS:-}"
ANDROID_JAR="${ANDROID_JAR:-}"
D8_JAR="${D8_JAR:-}"
APKSIGNER_JAR="${APKSIGNER_JAR:-}"
AAPT="${AAPT:-}"
ZIPALIGN="${ZIPALIGN:-}"

if [ -n "$SDK" ]; then
    if [ -z "$ANDROID_JAR" ]; then
        ANDROID_JAR="$(ls -1 "$SDK"/platforms/android-*/android.jar 2>/dev/null | sort -V | tail -1 || true)"
    fi
    if [ -z "$BUILD_TOOLS" ]; then
        BUILD_TOOLS="$(ls -1d "$SDK"/build-tools/* 2>/dev/null | sort -V | tail -1 || true)"
    fi
fi

D8_JAR="${D8_JAR:-${BUILD_TOOLS:+$BUILD_TOOLS/lib/d8.jar}}"
APKSIGNER_JAR="${APKSIGNER_JAR:-${BUILD_TOOLS:+$BUILD_TOOLS/lib/apksigner.jar}}"
AAPT="${AAPT:-${BUILD_TOOLS:+$BUILD_TOOLS/aapt}}"
ZIPALIGN="${ZIPALIGN:-${BUILD_TOOLS:+$BUILD_TOOLS/zipalign}}"
[ -n "$AAPT" ] || AAPT="$(command -v aapt || true)"
[ -n "$ZIPALIGN" ] || ZIPALIGN="$(command -v zipalign || true)"

if [ -n "${JAVA_HOME:-}" ] && [ -x "$JAVA_HOME/bin/javac" ]; then
    :
else
    JAVAC_PATH="$(command -v javac || true)"
    if [ -z "$JAVAC_PATH" ]; then
        echo "JDK not found: set JAVA_HOME or install javac" >&2
        exit 1
    fi
    JAVA_HOME="$(dirname "$(dirname "$(readlink -f "$JAVAC_PATH")")")"
fi
JAVAC="$JAVA_HOME/bin/javac"
JAVA="$JAVA_HOME/bin/java"
JAR="$JAVA_HOME/bin/jar"
KEYTOOL="$JAVA_HOME/bin/keytool"

KEYSTORE="${KEYSTORE:-$ROOT/keystore/adblock.keystore}"
KS_PASS="${KS_PASS:-android}"
KEY_PASS="${KEY_PASS:-android}"
KEY_ALIAS="${KEY_ALIAS:-adblock}"
OUT="${OUT:-$ROOT/../dist/yhwl-2.4.1-adblock-lsposed-v1.0.4.apk}"

for f in "$JAVAC" "$JAVA" "$JAR" "$ANDROID_JAR" "$LIBXPOSED_JAR" \
         "$D8_JAR" "$APKSIGNER_JAR" "$AAPT" "$ZIPALIGN"; do
    if [ ! -f "$f" ] && [ ! -x "$f" ]; then
        echo "missing build input: $f" >&2
        echo "set ANDROID_HOME/ANDROID_JAR/D8_JAR/APKSIGNER_JAR/AAPT/ZIPALIGN as needed" >&2
        exit 1
    fi
done

if [ ! -f "$KEYSTORE" ]; then
    mkdir -p "$(dirname "$KEYSTORE")"
    "$KEYTOOL" -genkeypair -noprompt \
        -keystore "$KEYSTORE" -storetype PKCS12 \
        -alias "$KEY_ALIAS" -keyalg RSA -keysize 2048 -validity 10000 \
        -storepass "$KS_PASS" -keypass "$KEY_PASS" \
        -dname "CN=YHWL AdBlock, OU=Local, O=Local, L=Local, ST=Local, C=CN"
fi

rm -rf "$BUILD"
mkdir -p "$BUILD/classes" "$BUILD/dex" "$(dirname "$OUT")"

find "$ROOT/src" -name '*.java' | sort > "$BUILD/sources.txt"
"$JAVAC" --release 8 -parameters -g:none \
    -classpath "$ANDROID_JAR:$LIBXPOSED_JAR" \
    -d "$BUILD/classes" @"$BUILD/sources.txt"
"$JAR" cf "$BUILD/classes.jar" -C "$BUILD/classes" .

"$JAVA" -cp "$D8_JAR" com.android.tools.r8.D8 \
    --lib "$ANDROID_JAR" \
    --classpath "$LIBXPOSED_JAR" \
    --min-api 26 \
    --output "$BUILD/dex" \
    "$BUILD/classes.jar"

"$AAPT" package -f \
    -M "$ROOT/AndroidManifest.xml" \
    -S "$ROOT/res" \
    -I "$ANDROID_JAR" \
    -F "$BUILD/base.apk"

python3 "$ROOT/merge_apk.py" \
    "$BUILD/base.apk" \
    "$BUILD/dex/classes.dex" \
    "$ROOT/META-INF/xposed" \
    "$BUILD/unsigned.apk"

"$ZIPALIGN" -f -p 4 "$BUILD/unsigned.apk" "$BUILD/aligned.apk"

"$JAVA" -jar "$APKSIGNER_JAR" sign \
    --ks "$KEYSTORE" \
    --ks-key-alias "$KEY_ALIAS" \
    --ks-pass "pass:$KS_PASS" \
    --key-pass "pass:$KEY_PASS" \
    --v1-signing-enabled true \
    --v2-signing-enabled true \
    --v3-signing-enabled true \
    --v4-signing-enabled false \
    --out "$OUT" \
    "$BUILD/aligned.apk"

"$JAVA" -jar "$APKSIGNER_JAR" verify --verbose --print-certs "$OUT"
"$ZIPALIGN" -c -p 4 "$OUT"
echo "built: $OUT"
