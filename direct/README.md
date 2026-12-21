# 直装版（无需 LSPosed）

- 成品：Release 资产 `yhwl-2.4.1-adblock-direct.apk`
- 包名/版本：`com.yhwl.myapplication` / 2.4.1（versionCode 33）
- 大小：57,845,251 字节
- SHA-256：`7d10c296e00ed773361b26b89885e4d7ab38eff0ab3e9c1dcaef869562724635`
- 签名：与 LSPosed 模块同一套本地证书（证书 SHA-256：
  `6351314a3633641f99888f8d5bc5c029074348b3fddf158e8422ade3518c89fe`）

## 与 LSPosed 版的关系

直装版直接修改宿主 APK，不需要 LSPosed/root；功能范围与 LSPosed 模块 v1.0.4 相同：

- 屏蔽 AnyThink/TopOn 广告入口（`r0.g` 的 `k/ar/as/at/aq/aw` 等全部广告方法直接返回）。
- 自建广告：`App.getArrayAdvList()` 返回空列表。
- 开屏：`SplashActivity.p()`、`SplashActivity.ai()` 直接调用 `aj()` 跳主界面。
- 首页直连穿山甲：`a0.ab.V()` 直接返回。
- 隐藏首页“超值福利”、首页“兑换商品”Tab/列表、底部“福利/兑换”入口、
  “福利”页、兑换页、“我的”页“可提现收益”/“福利查看”/“积分订单”、
  商品详情底部积分/兑换栏。

## 直装版的额外改动

1. 去掉 SecShell 壳：
   - Manifest 的 `application` 从 `com.SecShell.SecShell.AW` 改为真实
     `com.yhwl.myapplication.zcom.App`；
   - 移除 `android:appComponentFactory="com.SecShell.SecShell.AP"`；
   - 移除壳的 `com.SecShell.SecShell.CP` ContentProvider；
   - 6 个脱壳真实 DEX 作为 `classes.dex`～`classes6.dex`；
   - 原壳 DEX 中真实代码仍引用的 554 个 androidx/firebase 依赖类放入
     `classes7.dex`，已移除 `com.SecShell.*` 类。
2. 真实代码依赖的 `libSecShell*.so` 仍保留在 APK 中但不再被加载；其余原生库
   与 assets 保持不变。
3. 因为重建工具链（aapt2 2.20）不接受以 `$` 开头的资源文件名，40 个 AVD 子资源
   文件名/引用去掉了 `$`；`public.xml` 中原资源 ID 不变。
4. `resources.arsc` 保持未压缩；36 个 `lib/*.so` 保持未压缩；APK 经过
   `zipalign -p 4` 校验，`lib/*.so` 按原版 APK 的方式做 16KB 页对齐后使用
   v2/v3 签名。

## 安装

直装版使用本地签名，和原版签名不同，**不能覆盖安装原版**。需要先卸载原版
一合物联（会清除原应用数据），再安装本 APK。原版包名/版本号与直装版相同。

如果不想卸载原版或需要保留数据，请使用 `../module/` 的 LSPosed 模块。

**充值提示**：直装版签名与原版不同，无法跳转充值；建议先在官方小程序或官方客户端
充值后再使用。部分依赖签名校验的登录/支付功能也可能失效。

## 验证与限制

- 已通过 `apksigner verify`（v2/v3）和 `zipalign -c -p 4`。
- 已反编译校验：`r0.g` 的 10 个广告方法为空；`App.getArrayAdvList()` 返回新空列表；
  `SplashActivity.ai()` 调用 `aj()`；`a0.ab.V()` 为空。
- 已校验编译后布局：首页超值福利/兑换商品 Tab、底栏福利/兑换、我的页可提现收益/
  福利查看/积分订单、兑换页、福利页、商品详情兑换栏均为 `visibility=gone`。
- **发布前没有 Android 真机/模拟器可执行安装与启动，未做运行时回归**；直装版去掉了
  SecShell，如果 App 或其 SDK 存在隐藏的签名/完整性检查，可能出现启动失败，这需要
  真机验证。若启动失败，建议改用 LSPosed 模块。

## 补丁记录

`patch_direct.py` 记录了清单、布局和 smali 的补丁点；不包含 apktool 解码、aapt2
资源编译与 apksigner 签名流程。`repack_16k.py` 用于去掉旧签名并重排未压缩条目与
16KB 页对齐的原生库。

## 重建步骤（可选）

1. 使用本仓库 `app/dex/` 中的 `dex_1`～`dex_6`；原始 APK 需自备，不随仓库分发。
2. 以原版 APK 为底，去掉原 `classes*.dex` 与 `META-INF`，把 `dex_5` 命名为
   `classes.dex`，其余 `dex_1`～`dex_4`、`dex_6` 命名为 `classes2.dex`～`classes6.dex`，
   得到临时 APK。
3. `apktool d 临时.apk -o project` 得到资源、清单和真实 smali。
4. `apktool d 原版.apk -o shell_decoded -r --no-assets`，把
   `shell_decoded/smali` 复制为 `project/smali_classes7`。
5. 在 project 所在目录执行 `python3 <仓库>/direct/patch_direct.py`。
6. `apktool b project --aapt <aapt2路径> -o unsigned.apk`。
   apktool 3.0.3 自带的 aapt2 是 x86_64；在 arm64 上需用 qemu 包装，或改用
   2.20+ 的 arm64 aapt2。
7. `python3 <仓库>/direct/repack_16k.py unsigned.apk unsigned-16k.apk`，把未压缩条目按
   4 字节、`lib/*.so` 按 16KB 对齐。
8. 用 `apksigner` 对 `unsigned-16k.apk` 做 v2/v3 签名，输出 `yhwl-2.4.1-adblock-direct.apk`。
