# 一合物联 2.4.1 去广告 LSPosed 模块

- 模块包名：`com.idlike.yhwl.adblock`
- 模块版本：1.0.5（versionCode 6）
- Xposed API：libxposed 101（`minApiVersion=101`）
- 宿主：`com.yhwl.myapplication`（一合物联 2.4.1）
- 默认作用域：`com.yhwl.myapplication`
- 无权限、无网络、无桌面图标；不修改宿主 APK。

## 安装与启用

1. 安装 Release 资产 `一合物联_2.4.1_去广告LSP模块_v1.0.5.apk`。
2. 打开 LSPosed 管理器，在“模块”里启用“一合物联去广告”。
3. 将该模块的作用域只勾选 `一合物联`（`com.yhwl.myapplication`）。
4. 强停一合物联后重新打开。

模块没有桌面图标，安装后不会在桌面出现；这是正常现象。

## Hook 清单（广告/UI 拦截 + 性能优化）

1. AnyThink/TopOn 应用层门面 `r0.g`：
   - `k`：开屏
   - `ar`：插屏（自定义广告位）
   - `as`：插屏（默认广告位）
   - `at`：原生
   - `aq`：banner
   - `aw`：激励视频
   - 这些方法的共同点是 `void`，模块直接返回，不调用原始加载/展示逻辑。
   - `ay/ap/au/av` 是上述方法的内部实现细节，当前应用版本没有外部直接调用，因此不单独 hook。
2. 自建广告服务 `advapi.icoreedu.com`：
   - `com.yhwl.myapplication.zcom.App.getArrayAdvList()` 返回空 `ArrayList`，使主界面 banner、弹窗、原生位拿不到自建广告。
   - `SplashActivity.p(SplashActivity, ArrayList)` 把收到的自建开屏列表替换成空列表，避免位置 2 的自定义开屏。
   - `SplashActivity.ai()` 直接调用 `SplashActivity.aj()` 跳主界面，不再加载 AnyThink 开屏，也不等 5 秒超时。
3. 直连穿山甲 banner 兜底：
   - `a0.ab.V(String, int, int)` 直接返回，首页无自建 banner 时不会再请求 codeId `103534061`。
4. 功能精简 / UI 隐藏：
   - `a0.ab.f()`：Home 视图创建后隐藏“超值福利”区块（`moneyGridView` 所在区块与“更多”按钮），
     并隐藏首页 `mainTabLayout` + `mainViewPager`（兑换商品 Tab 及商品列表）。
   - `a0.bc.f()`：隐藏整个“福利”页（任务/福利 Fragment）。
   - `a0.e.f()`：隐藏整个兑换页（“积分商品”页头、积分、兑换记录、兑换商品 Tab/列表）。
   - `a0.as.f()`：隐藏“我的”页的“福利查看”（`ll_mytask`）、“积分订单”（`ll_orderlist`）
     入口，以及“可提现收益”卡片（整行，含提现按钮）。
   - `MainMainActivity.initView()`：隐藏底部导航的“福利”（`taskRelativeLayout`）和
     “兑换”（`exchangeRelativeLayout`）入口。
   - `GoodsDetailActivity.initView()`：隐藏商品详情底部兑换栏（`bottomInclude`）。

5. 性能优化（v1.0.5）：
   - `App.showSplashOnResume(Activity)`：后台回前台不再启动 `SplashActivity`。
   - `b0.a.c()`：通过反射 `LiveData` 字段立即回调空列表，跳过首次开屏的
     `/api/adv/common/adv` 请求；不直接拦 `z0.a.a`，避免开屏卡住。
   - `GoodsDetailActivity.ag()` / `ah()`：停止 5 秒/2 分钟插屏广告轮询。
   - `b0.d.j(int)`、`b0.c.c()`、`bt.a.h(int)`：跳过首页“超值福利”/“兑换商品”
     和兑换页的隐藏数据请求；`b0.d.l(int)`、`bt.a.i(int)`、`bt.a.j(String)` 被
     任务页/订单页/商品详情页共用，未拦截。
   - `a0.bc.c()/d()/e()`、`a0.e.c()/d()/e()`：跳过隐藏的福利页/兑换页初始化与数据加载。
   - `ATSDK.start()` / `ATSDK.init(Context,String,String)`：跳过 TopOn 广告 SDK 初始化。
   - `UMConfigure.preInit(...)` / `UMConfigure.init(...,int,String)`：跳过友盟统计初始化。
   - `DeviceIdentifier.register(...)`：跳过 OAID 采集。
   - `App.configAdSdkPrivacy()`：跳过百度/快手/穿山甲广告适配器隐私配置。

注入时机：SecShell 是在 `AW.attachBaseContext()` 中先 `System.loadLibrary("SecShell")`（此时
`JNI_OnLoad` 解密并装载真实 DEX），再调用 `super.attachBaseContext()`。模块在
`Application.attachBaseContext()` 返回后安装目标 Hook，并额外用 `Application.onCreate()` 与
`onPackageReady` 做兜底，避免真实 DEX 尚未装载时漏挂。

## 预期效果

- 开屏：自建开屏被清空；第三方开屏不再加载，直接进入主界面。
- 主界面：自建位置 1/3/4 不再展示；AnyThink 插屏、banner 不再加载。
- 首页 banner：自建位置 1 不展示，直连穿山甲 banner 也被拦截。
- 设备页/商品页：原生、插屏不再加载。
- 激励视频：不再加载，因此依赖“看完激励视频”的奖励流程不会触发。
- 功能精简：首页“超值福利”区块不显示；首页“兑换商品”Tab 与商品列表不显示；
  底部“福利 / 兑换”入口隐藏；“福利”页、整个兑换页、“我的”页“福利查看/积分订单”隐藏；
  “我的”页“可提现收益”卡片隐藏；商品详情底部“兑换”栏隐藏。

## 明确不做的事

- 不伪造广告关闭、广告曝光、点击或激励回调；不绕过广告奖励校验。
- v1.0.4 及之前只拦展示层；v1.0.5 额外跳过广告/统计 SDK 初始化、首次开屏广告
  列表请求和隐藏页数据请求，需真机回归确认无 SDK 依赖问题。
- 不修改宿主 APK、不修改签名、不触碰宿主业务数据。
- 功能精简只隐藏 UI 与入口，不删除/改写后端数据，也不拦截商品或任务接口请求；
  若通过外部路由直接打开商品详情，底部兑换栏仍会被隐藏。

## 验证与限制

- 已使用 JDK 21、D8（minApi 26）、aapt 编译，`resources.arsc` 强制不压缩，经
  `zipalign -p 4` 对齐后再由 apksigner 完成 v2/v3 签名验证。
- 模块 DEX 已用 JADX 反编译核对：入口类、6 个 AnyThink 门面方法、自建广告 3 个方法与
  首页穿山甲 `V`、6 个功能 UI Hook 方法均在包内。
- **发布前没有可用的真实 root/LSPosed 运行时，未做真机 Hook 回归**；APK 仅完成静态校验。
- 需要 LSPosed 支持 libxposed API 101。
- 若启用后无效果，先在 LSPosed 日志中过滤标签 `YHWL-AdBlock`：
  - v1.0.4 的 `installed hooks=16` 表示 10 个广告 Hook 与 6 个功能 UI Hook 全部挂上；
  - v1.0.5 应大于 16，包含广告/UI 16 个与性能优化 Hook（数量取决于
    `DeviceIdentifier.register` 的重载数）；新增 Hook 若未命中会记录
    `hook ... failed` 日志，可据此确认；
  - 只有 `install deferred` 或数量不足，需确认作用域是否正确、宿主版本是否仍为 2.4.1、
    LSPosed 是否支持 API 101。

## 构建

源码树包含：

- `src/`、`res/`、`AndroidManifest.xml`、`META-INF/xposed/`
- `libs/libxposed-api-101.jar`（Apache-2.0，许可证随附）
- `build.sh`、`merge_apk.py`

需要 JDK 17+ 与 Android SDK（`android.jar`、`aapt`、`zipalign`、`d8.jar`、
`apksigner.jar`）。将 Android SDK 路径写入 `ANDROID_HOME`，或分别指定环境变量：

```bash
cd module
KEYSTORE=/path/to/your.keystore KS_PASS=... KEY_PASS=... \
  ANDROID_HOME=/path/to/android-sdk ./build.sh
# 也可以：ANDROID_JAR=... D8_JAR=... APKSIGNER_JAR=... AAPT=... ZIPALIGN=...
```

签名证书不随仓库分发，构建时必须提供自己的 keystore（默认别名 `adblock`）及密码。
生成示例：

```bash
keytool -genkeypair -keystore my.keystore -storetype PKCS12 -alias adblock \
  -keyalg RSA -keysize 2048 -validity 10000
```

默认输出：`../dist/一合物联_2.4.1_去广告LSP模块_v1.0.5.apk`（`dist/` 不入库）。
Android SDK 工具不随仓库分发。

Release 资产 SHA-256：`b4ee2f7586cd34b9783b899b3348250226cbbee696c8bfb621a997f1188e6e4d`。
用你自己的证书重建时，签名证书与 APK 哈希都会与 Release 资产不同；功能一致。

## 版本记录

- 1.0.1：修复 Android 11+ 安装报错 `resources.arsc ... uncompressed and aligned on a
  4-byte boundary`；`resources.arsc` 保持 stored，经 zipalign 对齐后再签名。
- 1.0.2：去除“超值福利”和“兑换商品”功能及对应 UI，隐藏首页区块、兑换商品 Tab/列表、
  底部兑换入口、兑换页和商品详情底部兑换栏。
- 1.0.3：补隐藏底部“福利”入口、整个“福利”页，以及“我的”页“福利查看/积分订单”；
  底栏仅保留首页、扫码、我的。
- 1.0.4：隐藏“我的”界面“可提现收益”整卡（含金额与“提现”按钮）。
- 1.0.5：新增性能优化 Hook：跳过回前台开屏页、首次开屏广告列表请求、商品详情
  插屏轮询、隐藏页数据请求、TopOn/友盟/OAID 初始化与广告适配器隐私配置。
