# 逆向分析资料

- `report.md`：广告来源、调用链、Hook 点和 SecShell 分析。
- `ad-hook.js`：Frida 观察/拦截脚本，默认只观察。
- `unpack/`：SecShell 脱壳脚本；需要从自己的 APK 提取 `libSecShell.so`。

反编译源码树在 `../app/decompiled/`，6 个脱壳 DEX 在 `../app/dex/`。
这些产物仅用于授权分析和自有设备研究。
