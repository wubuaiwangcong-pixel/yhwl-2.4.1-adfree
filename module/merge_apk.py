#!/usr/bin/env python3
import sys
import zipfile


def main():
    base, dex, meta_dir, out = sys.argv[1:5]
    with zipfile.ZipFile(base, "r") as src, zipfile.ZipFile(
        out, "w", zipfile.ZIP_DEFLATED, compresslevel=6
    ) as dst:
        for item in src.infolist():
            if item.filename.startswith("META-INF/"):
                continue
            if item.filename == "resources.arsc":
                # Android 11+ (targetSdk 30+) requires resources.arsc to be
                # stored uncompressed; alignment is done by zipalign afterwards.
                item.compress_type = zipfile.ZIP_STORED
            dst.writestr(item, src.read(item.filename))
        dst.write(dex, "classes.dex")
        for name in ("module.prop", "java_init.list", "scope.list"):
            path = f"{meta_dir}/{name}"
            with open(path, "rb") as f:
                dst.writestr(f"META-INF/xposed/{name}", f.read())


if __name__ == "__main__":
    main()
