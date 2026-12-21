#!/usr/bin/env python3
"""Remove APK signatures and repack with 4-byte / 16KB alignment.

Usage: python3 repack_16k.py input.apk unsigned.apk

All stored entries are 4-byte aligned. Uncompressed lib/*.so files are aligned
to 16KB, matching the original APK (extractNativeLibs=false). The output is
unsigned; run apksigner afterwards.
"""
import struct
import sys
import zipfile


def main() -> None:
    if len(sys.argv) != 3:
        raise SystemExit("usage: repack_16k.py input.apk output-unsigned.apk")
    src, dst = sys.argv[1], sys.argv[2]
    with zipfile.ZipFile(src) as zin, zipfile.ZipFile(dst, "w") as zout:
        for info in zin.infolist():
            if info.filename.startswith("META-INF/"):
                continue
            data = zin.read(info.filename)
            stored = (
                info.compress_type == zipfile.ZIP_STORED
                or info.filename == "resources.arsc"
            )
            if info.filename.startswith("lib/") and info.filename.endswith(".so"):
                align = 16384
            elif stored:
                align = 4
            else:
                align = 0

            zi = zipfile.ZipInfo(info.filename, date_time=info.date_time)
            zi.compress_type = zipfile.ZIP_STORED if stored else info.compress_type
            zi.external_attr = info.external_attr
            zi.internal_attr = info.internal_attr
            zi.create_system = info.create_system
            zi.comment = info.comment
            if align:
                data_off = zout.fp.tell() + 30 + len(info.filename.encode("utf-8"))
                need = (align - (data_off % align)) % align
                if need < 4:
                    need += align
                # Valid extra field (0xd935 = Android zipalign padding).
                zi.extra = struct.pack("<HH", 0xD935, need - 4) + b"\0" * (need - 4)
            zout.writestr(zi, data)


if __name__ == "__main__":
    main()
