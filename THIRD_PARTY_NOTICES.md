# 第三方许可证与声明

本项目自有代码、脚本和文档采用 MIT License（见 `LICENSE`）。以下组件或产物
不在 MIT 许可范围内：

## libxposed API

- 文件：`module/libs/libxposed-api-101.jar`
- 许可证：Apache License 2.0
- 许可证原文：`module/libs/LICENSE-libxposed-api.txt`
- 上游：https://github.com/libxposed/api

jar 为编译依赖，未修改。本项目与 libxposed/LSPosed 项目无隶属关系。

## 构建工具

以下工具仅在构建时使用，不随仓库分发，请自行从官方渠道安装并遵守各自许可证：

- Android SDK（`android.jar`、aapt、zipalign、d8、apksigner）
- apktool（Apache-2.0）
- smali/baksmali（以 google/smali 上游许可证为准）
- aapt2（Android Open Source Project）

## 原应用与广告 SDK

一合物联及其集成的 AnyThink/TopOn、穿山甲、广点通等应用或 SDK 的版权归原权利人。
`app/decompiled/`、`app/dex/` 以及 Release 中的修改版 APK 属于原应用的派生分析/修改
产物，**不在本项目 MIT 许可范围内**，仅用于互操作研究、授权分析和自有设备测试；
请勿商用、二次传播或用于规避广告计费。仓库不包含原始官方 APK。

## 签名密钥

`module/keystore/adblock.keystore` 是公开测试密钥（别名 `adblock`，密码 `android`），
用于复现本项目 APK 的签名，不应视为可信的生产发布签名。
