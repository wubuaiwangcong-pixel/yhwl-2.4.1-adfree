# SecShell / DEX 脱壳脚本

针对一合物联 2.4.1（SecShell 壳）。原始 APK 与 `libSecShell.so` 不随仓库分发，
需从自己的样本中提取。

## 文件

- `emu_secshell.py`：模拟 `libSecShell.so` 的 `DT_INIT`/解压流程，生成运行时镜像。
- `emu_jni.py`：模拟 `JNI_OnLoad`，解密真实 DEX 到 `dumped/`。
- `func_starts.txt`：脱壳镜像中解析出的函数起点。
- `jni_index.txt`：JNIEnv 函数索引表。
- `run-unpack.sh`：一键执行脚本。

## 复现

```bash
cd reverse/unpack
mkdir -p decoded/lib/arm64-v8a
unzip -p /path/一合物联_2.4.1.apk lib/arm64-v8a/libSecShell.so \
  > decoded/lib/arm64-v8a/libSecShell.so
APK_PATH=/path/一合物联_2.4.1.apk bash run-unpack.sh
```

运行后 `dumped/` 生成 7 个 DEX：`dex_0` 为壳 DEX（含原始载荷），
`dex_1`～`dex_6` 为应用真实 DEX。仓库 `app/dex/` 已收录 `dex_1`～`dex_6`。

## 依赖

- Python 3
- unicorn（脚本直接依赖）
- capstone / pyelftools（辅助静态分析，非必需）

反编译源码在 `app/decompiled/`，分析报告与 Hook 脚本在 `reverse/`。
