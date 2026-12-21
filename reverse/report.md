# 一合物联 2.4.1 广告生成点分析报告

- 样本：`一合物联_2.4.1.apk`（58,179,043 字节）
- 包名：`com.yhwl.myapplication`
- 版本：2.4.1 / versionCode 33；minSdk 26；targetSdk 36
- APK 大小：58,179,043 字节
- 加固：SecShell/Bangcle；`application=com.SecShell.SecShell.AW`，`appComponentFactory=com.SecShell.SecShell.AP`，`libSecShell.so`
- 真实 Application：`com.yhwl.myapplication.zcom.App`

## 结论速览

广告来源有三条，互相兜底：

| 优先级 | 生成来源 | 入口 | 关键标识 | 展示位置 |
|---|---|---|---|---|
| 1 | 自建广告服务 | `GET https://advapi.icoreedu.com/api/adv/common/adv` | 返回 `x0.a` 列表，`advPoistion=1/2/3/4` | 开屏、首页 banner、主界面弹窗、原生位 |
| 2 | AnyThink/TopOn 聚合 | `r0.g` 封装类 | appId `a6ab080ad02cf1`；多个 `b6ab…` 广告位 | 开屏、插屏、原生、banner、激励视频 |
| 3 | 直连穿山甲（疑似遗留） | `a0.ab.V()` | codeId `103534061` | 首页无自定义广告时的 banner 兜底 |

**最高效的两个 hook 点：**

1. **`r0.g`**：应用自己封装的 AnyThink 广告门面，所有开屏/插屏/原生/banner/激励视频都从这里过。hook 它的 `k/ay/ar/as/at/au/aq/ap/aw/av` 即可一次拦住绝大多数第三方广告。
2. **`App.getArrayAdvList()` + `SplashActivity.p()`**：自建广告统一先从 `/api/adv/common/adv` 拉取并存入 `App.arrayAdvList`；开屏用 `SplashActivity.af` 本地列表判断位置 2。拦这两个点即可去掉自建广告；开屏或在 `SplashActivity.p` 里直接 `aj()` 跳主界面（`aj()` 是应用自己的“跳主界面”方法）。

> 以下类名/方法名来自 v2.4.1 的 JADX 反编译结果；应用代码已混淆，换版本后需按字符串（广告位 ID、`advapi.icoreedu.com`、`TakuAdManager` 等）重新定位。

## 1. 脱壳与 DEX 恢复

应用使用 SecShell 加固，DEX 不是普通加固壳，而是“壳 DEX + 尾部加密载荷 + native 内存解密后交给 ART”：

- `classes.dex` 前约 1 MB 为壳代码（565 个类，含 androidx/firebase/SecShell 等壳依赖），尾部 `0x02640000` 字节是 `dexdata0` 载荷。
- `libSecShell.so` 自身也被加密打包。`DT_INIT` 在 vaddr `0x14a098`，调用自定义 LZMA 风格解压函数 `0x14a86c`，解出代码段后继续执行。我们用 Unicorn 模拟该 `DT_INIT`，得到可分析的解包镜像。
- `libSecShell.so` 的 `JNI_OnLoad` 位于 vaddr `0x3b5b0`。用模拟的 JNIEnv/JavaVM/Application/Context、libc 导入表、zlib inflate、原始 Linux syscall 等执行 `JNI_OnLoad` 后，注册了 `com.SecShell.SecShell.H` 的 18 个 native 方法，并在内存中解密、装载了真实 DEX。
- 在模拟进程内存中按 DEX 头 `dex\n` 定位并导出，得到 6 个真实 DEX（另有壳 DEX 自身）。6 个真实 DEX 的统计：

| 文件 | 大小 | strings | types | classes | 主要内容 |
|---|---:|---:|---:|---:|---|
| `dex_1_700fd298.dex` | 8,144,116 | 57,285 | 10,673 | 7,961 | 广告 SDK/依赖 |
| `dex_2_708c2298.dex` | 7,510,348 | 39,431 | 10,951 | 8,070 | AnyThink/TopOn 等 |
| `dex_3_70fec298.dex` | 8,174,036 | 48,572 | 10,129 | 8,008 | 广告/网络 SDK |
| `dex_4_717b8298.dex` | 9,212,160 | 63,277 | 12,936 | 10,481 | 广告 SDK 适配器 |
| `dex_5_72082298.dex` | 6,673,640 | 42,819 | 7,561 | 5,617 | **应用自有代码** |
| `dex_6_726e0298.dex` | 374,368 | 3,206 | 1,185 | 394 | 小型依赖 |

应用自有代码（`com/yhwl/myapplication`、`r0.g`、`a0.ab`、`z0.a` 等）在 `dex_5`。广告 SDK 分布在 `dex_1`～`dex_4` 与 `dex_6`。全部 6 个 DEX 已放入仓库 `app/dex/`，可直接用 JADX/Ghidra 再打开。

## 2. 广告 SDK 清单

### 2.1 AnyThink/TopOn 聚合

`App.initSDK()`（反编译行 713-716）里：

```java
configAdSdkPrivacy();
ATSDK.init(getApplicationContext(),
        "a6ab080ad02cf1",                          // TopOn appId
        "ac255e14b244b03806bd1e29c6c32dde1");      // TopOn AppKey
ATSDK.start();
```

- `assets/anythink/pl/46/6.6.52-7.8.1.4-0.jar` 可见 AnyThink 插件，推断主 SDK 为 6.6.52 系列。
- `configAdSdkPrivacy()`（行 340-360）给 Baidu、Kuaishou、Pangle 设置隐私/自定义 controller：
  - `BaiduATInitManager` + `BaiduATCustomController`
  - `KSATInitManager` + `KSATCustomController`
  - `TTATInitManager` + `TTCustomController`
- Manifest/classes/assets 中可见的聚合网络：Pangle（穿山甲）、GDT（优量汇）、Kuaishou（快手）、Baidu（百度）、Sigmob、Beizi（倍孜）、Meishu（美数）、smartdigimkt；另有 Umeng 统计（`UMConfigure.init(..., "69e1e3976f259537c79a973c", ...)`）。
- 除首页直连穿山甲 banner 外，应用不直接调用这些网络的广告 API；大部分第三方广告由 AnyThink 按广告位统一加载。

### 2.2 自建广告服务

`App.initSDK()`（行 724）配置：

```java
w0.a.q().y(this, "https://advapi.icoreedu.com", "/api/adv/", "20");
```

- 广告图片地址：`https://advapi.icoreedu.com` + `advPic`
- 广告列表和详情均走应用自己的 `advapi.icoreedu.com` 服务，与 AnyThink 是两套独立链路。

### 2.3 直连穿山甲

首页 `MainHomeFragment`（`a0.ab`）保留了一套直连 Pangle 的 banner 兜底代码（见第 5 节）；AdSlot codeId `103534061`。

## 3. 第三方广告生成点：AnyThink/TopOn

### 3.1 广告门面 `r0.g`

`r0.g` 是应用自己的广告封装类，不是 AnyThink SDK 类。它内部持有：

- `ATSplashAd` / `ATInterstitial` / `ATNative` / `ATBannerView` / `ATRewardVideoAd`
- 对应的 `AT*Listener` 实现
- 加载完成后的自动展示逻辑

广告位与方法的对应关系（均来自 `r0/g.java`）：

| 广告类型 | 封装方法 | 默认广告位 ID | 说明 |
|---|---|---|---|
| 开屏 Splash | `k(Activity, boolean, FrameLayout, int, l)` → `ay(...)` | `b6ab9c32fd4cee`（`from_background=true`）或 `b6ab0a6fa51ca5`（`false`） | `SplashActivity.ah()` 调用；加载成功后自动 `show` |
| 插屏 Interstitial | `as(Activity, i)` → `ar(Activity, String, i)` | 默认 `b6ab0ac1578953`；设备页 `b6ab9c3e510cc5`；商品页 `b6ab9c3fb59907` | 加载成功后自动 `show` |
| 原生 Native | `at(Context, ATNativeAdView, int, int, j)` → `au(...)` | 默认 `b6ab0ac52c047d` | 页面传入 `ATNativeAdView` |
| Banner | `aq(ATBannerView, h)` → `ap(...)` | 默认 `b6ab0ac78e9490` | 需设置 adView 的 placementId |
| 激励视频 Reward | `aw(Activity, k)` → `av(Activity, String, k)` | 默认 `b6ab0ac3cca21c` | 加载成功后自动 `show` |

回调映射（关键）：

- 开屏：`onAdLoaded` 后自动 `show`；`onAdDismiss` → `r0.g.l.b`。
- 插屏：`onInterstitialAdLoaded` 后自动 `show`；`onInterstitialAdClose` 清 `App.setFullScreenAdShowing(false)`。
- 激励视频：`onRewardedVideoAdLoaded` 后自动 `show`；`onRewardedVideoAdClosed` → `r0.g.k.e`；`onReward` → `r0.g.k.p`。
  - 页面 `a0.e.c` 和 `a0.bc.a` 只重写了 `k.e(ATAdInfo)`，内部 `MainMainActivity.y(Boolean.TRUE)`。
  - 因此响应里“广告关闭”比“onReward”更容易被应用拿来做状态变化；hook 分析时两者都要观察，但不要伪造奖励。

### 3.2 应用调用点

| 页面/类 | 调用 | 广告位 | 触发条件 |
|---|---|---|---|
| `SplashActivity` | `aj.k(this, L, ab, 5000, listener)`（`ah()`） | `b6ab9c32fd4cee` / `b6ab0a6fa51ca5` | 无自定义开屏广告时加载第三方开屏 |
| `MainMainActivity` | `f303aq.as(this, null)`（`ai()`） | `b6ab0ac1578953` | 自定义位置 3 不存在时 |
| `BaseDeviceActivity` | `ab.at(this, adView, w, h, null)`（`ac()`） | `b6ab0ac52c047d` | `initView()` 发现原生广告容器 |
| `BaseDeviceActivity` | `ab.ar(this, "b6ab9c3e510cc5", null)`（`p()`） | `b6ab9c3e510cc5` | 设备页交互/生命周期 |
| `GoodsDetailActivity` | `ab.ar(activity, "b6ab9c3fb59907", null)`（静态方法 `v()`） | `b6ab9c3fb59907` | 商品详情页某个操作完成后 |
| `a0.as` | `z.aq(f15aw, null)` | `b6ab0ac78e9490` | 主界面 Fragment 加载 banner |
| `a0.bc` | `u.aq(s, null)`；`u.aw(requireActivity(), listener)` | `b6ab0ac78e9490`；`b6ab0ac3cca21c` | 主界面 Fragment 加载 banner + 激励视频 |
| `a0.e` | `m.aw(requireActivity(), listener)` | `b6ab0ac3cca21c` | 主界面 Fragment 加载激励视频 |

> 主界面 `MainMainActivity` 按 `ab → bc → e → as` 顺序挂载四个 Fragment；`a0.ab` 日志名为 `MainHomeFragment`（首页），其余据代码可判断分别承担任务/订单/个人/设备等功能，报告按类名标识即可。

### 3.3 与 AnyThink 对接的 SDK 层 hook 点（可选）

如果应用其他位置绕过 `r0.g` 直接调 AnyThink，可再 hook：

- `com.anythink.core.api.ATSDK.init(Context, String, String)` / `start()`
- `com.anythink.splashad.api.ATSplashAd.loadAd()` / `show(...)`
- `com.anythink.interstitial.api.ATInterstitial.load()` / `show(...)`
- `com.anythink.rewardvideo.api.ATRewardVideoAd.load()` / `show(...)`
- `com.anythink.banner.api.ATBannerView.loadAd()`
- `com.anythink.nativead.api.ATNative.makeAdRequest()`

这些类在广告 SDK 的 DEX 中；`r0.g` hook 已覆盖应用层入口，SDK 层 hook 主要用于观察具体命中哪个网络和排错。

## 4. 自建广告生成点：advapi.icoreedu.com

### 4.1 广告接口

请求方式：`w0.a.r()`/`w0.a.ac()` 等最终走 OkGo/OkHttp；列表接口为 GET，带 `Authorization` 头。

| 用途 | 调用点 | URL | 参数/说明 |
|---|---|---|---|
| 拉取自定义广告列表 | `z0.a.a(y0.b)`；`b0.a.c()` 调用 | `https://advapi.icoreedu.com/api/adv/common/adv` | `advStatus=0`；`taskShow=SdkVersion.MINI_VERSION`（Umeng 常量，通常为 “1”） |
| 广告详情/点击回查 | `z0.a.b(String, y0.b)`；`App.clickAdvJump(x0.a, ...)` 调用 | `/api/adv/common/adv/getCommonAdv` | `id=<x0.a.id>` |
| 广告密码/隐藏参数 | `z0.a.b(y0.b)`；`MainMainActivity` 的 `L.m()` 调用 | `/api/adv/common/adv/app/getPassword` | 无参数 |
| 广告任务提交/登记 | `z0.j.a(String, y0.b)`；`h0.a.g()` 调用 | `/api/adv/user/task` | `advTaskId`, `accId`, `ispId`（POST） |
| 广告任务详情 | `z0.j.b(String, y0.b)` | `/api/adv/user/task/getAdvTaskInfo` | `id` |
| 用户任务列表 | `z0.j.c(int, y0.b)` | `/api/adv/user/task` | `pageNumber` |
| 上传广告任务图片 | `z0.j.e(String, String, y0.b)` | `/api/adv/user/task/uploadAdvImg` | `advImg`, `id` |
| 上传本地图片 | `z0.j.d(String, y0.b)` → `w0.a.ab(File, ...)` | `https://advapi.icoreedu.com/api/localStorage/pictures` | 文件上传 |

`h0.a` 的任务接口被 `TaskDetailActivity`、`TaskSubmitActivity`、`MyTaskDetailActivity` 使用，属于“广告任务”业务，不是开屏/插屏广告本身。

### 4.2 返回模型与广告位

`x0.a`（`@SerializedName` 字段）：

```
id, advPic, advPoistion, advStatus, advTitle, advType,
appGhId, appId, appUrl, deepLinkUrl, endDate, h5Url, miniUrl, startDate, taskShow
```

`advPoistion`（注意原字段拼写就是 `advPoistion`）在代码里的含义：

| advPoistion | 类型 | 展示代码 | 兜底 |
|---|---|---|---|
| `"1"` | 自定义 banner | `a0.ab.bi()`：`App.getArrayAdvList()` 里找位置 1，添加 ImageView 到 `this.g` | 无自定义时调用 `V("103534061", ..., 150)` 直连穿山甲 banner |
| `"2"` | 自定义开屏 | `SplashActivity.p/ak()`：找位置 2，显示 5 秒，图片为 `https://advapi.icoreedu.com + advPic` | 无自定义时走第三方开屏 `r0.g.k` |
| `"3"` | 自定义弹窗/插屏 | `MainMainActivity.ae()`：找位置 3，`ay` 对话框展示 | 无自定义时 `ai()` → `r0.g.as` 插屏 |
| `"4"` | 自定义原生位 | `a0.as.z()`：找位置 4，添加 ImageView 到 `this.x`（ATNativeAdView 容器） | 无自定义时该位不填充（未见其走 AnyThink native 加载） |

- 图片加载：`q0.g.g().c("https://advapi.icoreedu.com" + aVar.a(), imageView)`；部分位置带圆角参数 `e(...)`。
- 点击：`App.clickAdvJump(x0.a, Context)` 先 `z0.a.b(aVar.h(), ...)` 回查详情，再按字段顺序处理：
  - `miniUrl` → 微信小程序（`jumpWX(appGhId, miniUrl)`）
  - `h5Url` → 浏览器打开
  - `deepLinkUrl` → 深链
  - `appUrl` → 应用市场/应用链接
- `MainMainActivity` 还会通过 `b0.a.m()` 拉 `/api/adv/common/adv/app/getPassword`，用于广告相关隐藏参数；不影响广告位判断。

### 4.3 自建广告展示流程（开屏为例）

1. `SplashActivity.onCreate()`/`ad()`：如果 `Intent` 的 `from_background` 为 false，先 `App.initSDK()`；否则跳过重复初始化。
2. `this.ae = j(b0.a.class)`；`ae.c()` 触发 `z0.a.a(...)` → `GET /api/adv/common/adv?advStatus=0&taskShow=...`。
3. 回调 `b0.a` 把列表 post 到 `LiveData`；`SplashActivity.p(SplashActivity, ArrayList)` 收到：
   - 遍历查找 `aVar.b().equals("2")` 的自定义开屏；找到则 `ak(aVar)`，显示图片 5 秒，点击进 `App.clickAdvJump`。
   - 一个都没有则 `ai()` → `ah()` → `r0.g.k(...)` 加载 AnyThink 开屏；同时启动 5 秒超时，超时 `aj()` 跳主界面。
4. 其他位置类似：`MainMainActivity.ae()` 先查位置 3，`a0.ab.bi()` 先查位置 1，`a0.as.z()` 先查位置 4；`App.getArrayAdvList()` 是所有非开屏位置的自建广告来源。

## 5. 直连穿山甲 banner（疑似遗留/未启用路径）

- 类：`a0.ab`（日志名 `MainHomeFragment`，首页 Fragment）。
- 方法：`bi()` 先尝试自建位置 1；没有时调用：

```java
V("103534061", u0.s.b(getActivity()), 150);
```

- `V(String codeId, int width, int height)`：

```java
AdSlot adSlot = new AdSlot.Builder()
        .setCodeId(codeId)          // 103534061
        .setAdCount(1)
        .setExpressViewAcceptedSize(width, height)
        .build();
if (this.c != null) this.c.loadBannerExpressAd(adSlot, new b());
```

- `c` 的类型是 `com.bytedance.sdk.openadsdk.TTAdNative`，但我们在 `dex_5` 中**没有找到 `TTAdSdk`/`TTAdConfig`/`createAdNative` 的初始化调用，也没有看到 `this.c` 被赋值**。因此这条直连穿山甲路径在本包中很可能是**历史遗留/未启用**；如果实机验证发现它确实加载，那么 `this.c` 应由其它插件或外部代码注入，需要另行确认。
- 其配套的 `q0.b` 是 Pangle 的 `TTDislikeDialogAbstract` 负反馈弹窗，进一步说明应用曾集成或保留直连 Pangle 代码。
- Hook 时仍建议把 `a0.ab.V` 一并处理，成本很低。

## 6. Hook 思路

### 6.1 推荐顺序

1. **先 hook `r0.g`**：用广告位 ID 和调用栈确认实际命中路径；这是应用所有 AnyThink 广告的门面。
2. **再 hook 自建广告**：`App.getArrayAdvList()`、`SplashActivity.p()`、`App.clickAdvJump()`；开屏尤其要处理 `SplashActivity.af` 本地列表，而不是只改全局列表。
3. **最后处理直连 Pangle**：`a0.ab.V`；若确认 `this.c` 未初始化，可只观察。
4. 若要做网络层或 SDK 层分析，再 hook `ATSDK.init/start` 和 `AT*` 广告类的 `load/show`。

### 6.2 具体 hook 点

| 目标 | 类.方法 | 说明 |
|---|---|---|
| 第三方广告总闸 | `r0.g.k` / `r0.g.ay` | 开屏；`k` 内部按 boolean 选择广告位 |
| 第三方插屏 | `r0.g.as` / `r0.g.ar` | 主界面、设备页、商品页 |
| 第三方原生 | `r0.g.at` / `r0.g.au` | 设备页 |
| 第三方 Banner | `r0.g.aq` / `r0.g.ap` | `a0.as`、`a0.bc` |
| 第三方激励 | `r0.g.aw` / `r0.g.av` | `a0.e`、`a0.bc` |
| 自建广告列表 | `App.getArrayAdvList` | 非开屏页面从这里读自定义广告；返回空列表即可不展示 |
| 开屏自建广告 | `SplashActivity.p(SplashActivity, ArrayList)` | 收到列表后检查位置 2；阻断时可直接调用 `SplashActivity.aj()` 跳主界面 |
| 开屏第三方广告 | `SplashActivity.ai` / `ah` | `ai` 是加载第三方开屏的入口；`ah` 调用 `r0.g.k`；阻断时可让 `ai` 直接进入 `aj()` |
| 自定义广告点击 | `App.clickAdvJump` | 阻止外跳、记录点击的广告 ID |
| 直连 Pangle | `a0.ab.V(String, int, int)` | 首页 banner 兜底 |
| 广告 SDK 初始化 | `ATSDK.init(Context, String, String)` / `start()` | 观察 appId/AppKey，确认 SDK 是否初始化 |
| 自建广告接口 | `z0.a.a(y0.b)` / `z0.a.b(...)` | 观察列表、详情、密码请求 |

### 6.3 拦截时的流程副作用

- **开屏**：只 hook `r0.g.k` 不返回结果时，`SplashActivity` 仍可能等 5 秒超时；要立即进入主界面，应同时 hook `SplashActivity.ai`/`ah` 或在 `SplashActivity.p` 中调用 `aj()`。
- **插屏/激励**：应用某些流程可能会等待广告关闭回调（例如 `a0.e.c`/`a0.bc.a` 的 `k.e`）来继续业务。直接 return 会“没有广告”，但业务状态可能不推进；做广告清理时优先用“无广告/加载失败”回调语义，避免破坏业务流程。
- **自建广告列表**：不要只 hook `/api/adv/common/adv` 的请求函数使其不回调；`SplashActivity` 可能因此没有收到任何列表而停在开屏等待。更稳妥的是让请求照常返回，在展示层（`SplashActivity.p`、`App.getArrayAdvList`）拦截，或在 `SplashActivity.p` 中直接 `aj()`。
- **激励/广告金**：本报告只建议观察和屏蔽广告，不建议伪造曝光/奖励；`MainMainActivity.y(Boolean)` 是广告关闭后的业务状态位，伪造它可能构成广告欺诈。

### 6.4 壳与反调试

应用加固层在 `JNI_OnLoad` 和 `H` 的 native 方法里做了反调试/root/文件检查。若 Frida 启动即崩溃：

- 优先用 **attach 模式**，在应用完成启动、壳已把真实 DEX 注入后再注入脚本（`frida -U com.yhwl.myapplication -l ...`），不要一开始就 spawn 注入。
- 或 hook 壳的 Java native 方法（方法都是 `public static`）：

```javascript
var H = Java.use('com.SecShell.SecShell.H');
H.q.implementation = function () { return 0; };   // 反调试/文件检查
H.mu.implementation = function () { return 0; };
H.p.implementation = function () {};              // root_kill
```

- 可直接对 `libSecShell.so` 做 native hook；本版本脱壳镜像里的相关 vaddr：

| Java native 方法 | vaddr | 作用 |
|---|---:|---|
| `H.attach` | `0x2bddc` | 调原 Application.attach，不是广告入口 |
| `H.b` | `0x21d64` | shell native |
| `H.c` | `0x22060` | shell native |
| `H.d` | `0x20a44` | shell native |
| `H.e` | `0x330d0` | 资源/文件相关 |
| `H.f` | `0x19378` | shell native |
| `H.g` | `0x198d0` | shell native |
| `H.h` | `0x1a2d8` | shell native |
| `H.n` | `0x1ab5c` | shell native |
| `H.j` | `0x18edc` | shell native |
| `H.k` | `0x187b0` | shell native |
| `H.l` | `0x188b8` | shell native |
| `H.m` | `0x18834` | shell native |
| `H.bb` | `0x27484` | 调整 ActivityThread/Application 列表 |
| `H.o` | `0x2b97c` | 接收 Context，返回 int（环境检查相关） |
| `H.p` | `0x184b0` | root_kill |
| `H.q` | `0x1f07c` | 读 `/proc/self/cmdline`、`/proc/self/maps` 等 |
| `H.mu` | `0x1e348` | 环境/反调试相关（未逐指令确认） |
| `JNI_OnLoad` | `0x3b5b0` | 注册 native、解密并加载真实 DEX |

> 这些 vaddr 基于本版本脱壳后的 `libSecShell.so` 镜像，运行时地址 = 模块加载基址 + vaddr。磁盘上的 `libSecShell.so` 是加密的，静态文件偏移并不等于这些 vaddr。

## 7. 附件与复现

- `reverse/ad-hook.js`：Frida 脚本，默认只观察；顶部 `CONFIG` 中 `blockThirdPartyAds` 拦截 AnyThink/首页穿山甲，`blockCustomAds` 拦截自建广告展示，`blockAdClicks` 拦截自建广告点击；两个 block 都为 true 时全部广告路径都拦住。
- `app/dex/`：6 个真实 DEX（`dex_1`～`dex_6`），不含壳 DEX。
- `app/decompiled/`：`dex_5` 的 JADX 反编译源码（应用自有代码）。广告 SDK 代码未全部转成 Java，但 DEX 已提供，可直接用 JADX 打开。

复现分析所需的命令（本地环境）：

```bash
# 反编译应用自有 DEX（已在本报告环境执行）
/opt/jadx/bin/jadx -d jadx-app --show-bad-code --no-res \
  app/dex/dex_5_72082298.dex
```

说明：本环境没有真实 root/Frida，未在真机上执行 Hook 脚本；`JNI_OnLoad` 行为基于 Unicorn 模拟，DEX 是从模拟进程内存导出后验证的。实机测试请在自有设备/授权环境进行，并注意 SecShell 的反调试策略。
