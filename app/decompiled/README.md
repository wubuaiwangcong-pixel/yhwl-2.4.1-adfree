# dex_5 反编译源码

- 来源：脱壳后的 `app/dex/dex_5_72082298.dex`（应用自有代码）。
- 工具：JADX 1.5.7，`--show-bad-code --no-res`。
- 说明：仅反编译应用自有 DEX；广告 SDK 位于 `dex_1`～`dex_4`、`dex_6`。
- 存在少量 JADX 报错（113 处），不影响广告关键调用点定位。
- 关键类：`r0.g`（AnyThink 封装）、`a0.ab`（首页 Fragment）、`SplashActivity`、
  `MainMainActivity`、`BaseDeviceActivity`、`GoodsDetailActivity`、`z0.a`、`App`。

该源码是原应用的派生分析产物，不在本项目 MIT 许可范围内。
