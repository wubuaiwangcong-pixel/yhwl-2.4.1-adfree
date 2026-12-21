# 脱壳 DEX

- 包名：`com.yhwl.myapplication`
- 版本：2.4.1（versionCode 33）
- 来源：从 SecShell `JNI_OnLoad` 模拟进程内存中导出。
- `dex_1`～`dex_6` 为真实应用 DEX；应用自有代码在 `dex_5`。
- `dex_0`（壳 `classes.dex`，含原始 `dexdata0` 载荷）未包含。
- 可用 JADX / baksmali / Ghidra 直接打开。

这些 DEX 是原应用的派生分析产物，不在本项目 MIT 许可范围内，仅用于授权分析与自有设备研究。
