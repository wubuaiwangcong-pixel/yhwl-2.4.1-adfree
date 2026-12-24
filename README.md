# 一合物联 2.4.1 去广告（LSPosed 模块 / 直装版）

非官方修改，仅用于学习研究和自有设备，与官方无关。适配一合物联 2.4.1
（`com.yhwl.myapplication`，versionCode 33，minSdk 26，targetSdk 36）。

## 作用

- 拦截 AnyThink/TopOn 与自建广告展示：开屏、插屏、原生、banner、激励视频。
- 隐藏“超值福利”“兑换商品”相关入口和页面；底部只保留首页、扫码、我的；
  隐藏“我的”页“可提现收益/福利查看/积分订单”和商品详情底部兑换栏。
- 性能优化（v1.0.5）：后台回前台不再拉起开屏页；跳过首次开屏广告列表请求、
  商品详情广告轮询、隐藏页数据请求，以及广告/统计 SDK 初始化。
- 只处理展示层，不伪造广告曝光、点击或激励奖励，不改后端业务数据。

## 实现原理

- **广告拦截**：LSPosed 模块在真实 DEX 加载后，hook 应用层广告门面 `r0.g` 的
  `k/ar/as/at/aq/aw` 等方法直接返回；`App.getArrayAdvList()` 返回空列表；
  `SplashActivity.p()` 清空开屏列表，`SplashActivity.ai()` 直接调用 `aj()` 跳主界面；
  首页直连穿山甲的 `a0.ab.V()` 直接返回。
- **UI 隐藏**：在对应 Fragment/Activity 的视图创建后隐藏入口和页面控件（布局
  id `moneyGridView`、`taskRelativeLayout`、`exchangeRelativeLayout`、`ll_mytask`、
  `ll_orderlist`、`bottomInclude` 等）。
- **性能优化（v1.0.5）**：hook `App.showSplashOnResume()` 避免回前台重复拉起开屏；
  hook `b0.a.c()` 以空列表回调跳过首次开屏广告请求；hook 商品详情 `ag()/ah()` 停止
  插屏轮询；跳过隐藏页的初始化/数据请求；跳过 `ATSDK`、`UMConfigure`、OAID 等
  SDK 初始化与广告适配器隐私配置。
- **直装版**：直接改写脱壳后的 `dex_5` smali 与布局 XML，去掉 SecShell 壳并重打包，
  不依赖 LSPosed。

## 两个成品

| 版本 | 说明 | 前提 |
|---|---|---|
| LSPosed 模块 | 不修改宿主 APK、签名不变；需 LSPosed（libxposed API 101）；v1.0.5 含性能优化 | 已安装 LSPosed |
| 直装版 | 补丁写入 APK，去掉 SecShell；无需 LSPosed/root | 需先卸载官方版 |

### LSPosed 模块安装

1. 安装 `一合物联_2.4.1_去广告LSP模块_v1.0.5.apk`。
2. LSPosed 管理器启用“一合物联去广告”，作用域只勾选一合物联。
3. 强停一合物联后重新打开。模块无桌面图标是正常的。

### 直装版安装

1. 卸载官方一合物联（签名不同，无法覆盖安装，原数据会被清除）。
2. 安装 `一合物联_2.4.1_去广告直装版.apk`。
3. **直装版签名与原版不同，无法跳转充值；建议先在官方小程序或官方客户端充值后再使用。**
   部分依赖签名校验的登录/支付功能也可能失效。

## 下载

成品 APK 放在 GitHub Releases（`v1.0.5`）；源码与构建树在本仓库：

- `一合物联_2.4.1_去广告LSP模块_v1.0.5.apk`：LSPosed 模块（v1.0.5，含性能优化）
- `一合物联_2.4.1_去广告直装版.apk`：直装版（沿用 v1.0.4 构建，未含 v1.0.5 性能优化）
- `一合物联_2.4.1_校验值.txt`：资产校验值

> GitHub Release 的资产文件名会归一化为 ASCII；页面显示的中文名是资产标签，实际下载文件名
> 为 `yihewulian_2.4.1_LSP_v1.0.5.apk`、`yihewulian_2.4.1_zhizhuang.apk`。

## 仓库内容

```text
app/
├── decompiled/   dex_5 的 JADX 反编译源码树（可直接浏览）
└── dex/          6 个脱壳真实 DEX（反编译/直装构建输入）
reverse/          广告分析报告、Frida Hook、SecShell/DEX 脱壳脚本
module/           LSPosed 模块源码、构建脚本、libxposed API（签名证书需自备）
direct/           直装版补丁脚本、16KB 页对齐脚本和说明
BUILD.md          构建流程
```

## 构建

见 [BUILD.md](BUILD.md)。模块构建需要 JDK 17+ 与 Android SDK（`android.jar`、
aapt/zipalign、d8、apksigner）；Android SDK 工具不入库。模块编译依赖
`module/libs/libxposed-api-101.jar` 已随源码提供，许可证见
`module/libs/`。签名证书不随仓库分发，构建时需自备 keystore 并设 `KEYSTORE`、
`KS_PASS`、`KEY_PASS`（见 [BUILD.md](BUILD.md)）。

## 许可证与声明

- 本项目自有代码、脚本和文档采用 [MIT License](LICENSE)。
- libxposed API 采用 Apache-2.0，jar 与许可证放在
  `module/libs/`。
- 一合物联、AnyThink/TopOn、穿山甲等应用与 SDK 的权利归原权利人；反编译源码、
  脱壳 DEX 与修改版 APK 不在 MIT 许可范围内，仅供互操作研究和自有设备测试，
  请勿商用或二次传播。仓库不包含原始官方 APK。
- 直装版已移除 SecShell，安装前请先卸载官方版（签名不同，会清除原数据）。
