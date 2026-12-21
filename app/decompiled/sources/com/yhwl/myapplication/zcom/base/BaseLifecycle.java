package com.yhwl.myapplication.zcom.base;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import ao.c;
import com.alibaba.android.arouter.launcher.ARouter;
import com.gyf.immersionbar.ImmersionBar;
import com.yhwl.myapplication.zcom.App;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class BaseLifecycle implements LifecycleObserver {
    public BaseActivity b;

    public BaseLifecycle(BaseActivity baseActivity) {
        this.b = baseActivity;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        ARouter.getInstance().inject(this.b);
        this.b.initView();
        ImmersionBar immersionBarStatusBarDarkFont = ImmersionBar.with(this.b).statusBarDarkFont(true);
        if (App.isHarmonyOS()) {
            immersionBarStatusBarDarkFont.navigationBarColor(c.c).navigationBarDarkIcon(true);
        }
        immersionBarStatusBarDarkFont.init();
        this.b.initData();
        this.b.m();
        this.b.n();
    }
}
