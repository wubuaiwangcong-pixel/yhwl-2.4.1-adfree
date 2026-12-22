# 构建流程

本仓库只包含源码和构建输入，不包含原始官方 APK、Android SDK 工具和成品 APK。
示例样本 SHA-256：

```text
efdc13c46e33aa935ff37c615b7dd3bb3336941b62830bc5373e838a47128108  一合物联_2.4.1.apk
```

## 1. LSPosed 模块

需要 JDK 17+、Android SDK（platform 的 `android.jar` 与 build-tools 中的
`aapt`、`zipalign`、`d8.jar`、`apksigner.jar`）。libxposed API 101 已放在
`module/libs/libxposed-api-101.jar`。

```bash
cd module
ANDROID_HOME=/path/to/android-sdk ./build.sh
```

也可以用环境变量分别指定：`ANDROID_JAR`、`D8_JAR`、`APKSIGNER_JAR`、`AAPT`、
`ZIPALIGN`。脚本默认使用 `libs/libxposed-api-101.jar`。签名证书不随仓库分发，
构建时必须提供自己的 keystore 与密码：

```bash
KEYSTORE=/path/to/your.keystore KS_PASS=... KEY_PASS=... \
  ANDROID_HOME=/path/to/android-sdk ./build.sh
```

生成密钥示例：

```bash
keytool -genkeypair -keystore my.keystore -storetype PKCS12 -alias adblock \
  -keyalg RSA -keysize 2048 -validity 10000
```

输出：`dist/一合物联_2.4.1_去广告LSP模块_v1.0.4.apk`。

## 2. 直装版

直装版需要原始 APK 与 `app/dex/` 中的 6 个真实 DEX；原始 APK 不入库。核心步骤：

1. 以原版 APK 为底，把 `dex_5` 作为 `classes.dex`，`dex_1`～`dex_4`、`dex_6` 作为
   `classes2.dex`～`classes6.dex`，得到临时 APK。
2. `apktool d 临时.apk -o project` 解出资源与 smali。
3. `apktool d 原版.apk -o shell_decoded -r --no-assets`，把
   `shell_decoded/smali` 复制为 `project/smali_classes7`。
4. 在 `project/` 目录执行 `python3 <仓库>/direct/patch_direct.py`。
5. `apktool b project --aapt <aapt2> -o unsigned.apk`。
   apktool 3.0.3 自带 aapt2 为 x86_64，arm64 环境可用 qemu 包装或改用 2.20+ 的
   arm64 aapt2。
6. `python3 <仓库>/direct/repack_16k.py unsigned.apk unsigned-16k.apk`，重排未压缩
   条目并做 16KB 原生库页对齐。
7. 用 `apksigner` 和你自己的 keystore 做 v2/v3 签名，输出
   `一合物联_2.4.1_去广告直装版.apk`。

完整说明见 `direct/README.md`。成品签名与官方不同，不能覆盖安装官方版。

## 3. 反编译与脱壳

- `app/decompiled/`：`dex_5` 的 JADX 反编译源码树。
- `app/dex/`：6 个脱壳真实 DEX。
- `reverse/report.md`：广告分析报告。
- `reverse/ad-hook.js`：Frida 观察/拦截脚本。
- `reverse/unpack/`：SecShell/DEX 脱壳脚本，需从自己的 APK 提取
  `libSecShell.so`，用法见该目录 README。

## 4. 依赖说明

Android SDK 工具、apktool、smali/baksmali、aapt2 等外部工具不随仓库分发，
请按各自许可证自行安装。第三方许可证与专有产物声明见
`THIRD_PARTY_NOTICES.md`。
