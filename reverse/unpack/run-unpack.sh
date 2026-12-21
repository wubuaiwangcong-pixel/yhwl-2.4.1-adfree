#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
mkdir -p dumped decoded/lib/arm64-v8a

if [ ! -f decoded/lib/arm64-v8a/libSecShell.so ]; then
    echo "missing decoded/lib/arm64-v8a/libSecShell.so" >&2
    echo "extract it from your own APK first:" >&2
    echo "  unzip -p /path/一合物联_2.4.1.apk lib/arm64-v8a/libSecShell.so > decoded/lib/arm64-v8a/libSecShell.so" >&2
    exit 1
fi

if [ ! -f "${APK_PATH:-一合物联_2.4.1.apk}" ]; then
    echo "missing APK: ${APK_PATH:-一合物联_2.4.1.apk}" >&2
    echo "set APK_PATH=/path/to/一合物联_2.4.1.apk" >&2
    exit 1
fi

python3 emu_secshell.py
python3 emu_jni.py
