package com.idlike.yhwl.adblock;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import io.github.libxposed.api.XposedInterface;
import io.github.libxposed.api.XposedModule;
import io.github.libxposed.api.XposedModuleInterface;
import java.lang.reflect.Method;
import java.util.ArrayList;

/**
 * 一合物联 2.4.1 去广告与功能精简 LSPosed 模块。
 *
 * 广告：只拦截展示入口，不改宿主 APK、不伪造广告回调或奖励。
 * 功能：隐藏“超值福利”和“兑换商品”的入口、页面与兑换按钮。
 * SecShell 在 AW.attachBaseContext() 的 loadLibrary 阶段解密真实 DEX，
 * 因此在 Application.attachBaseContext() 返回后再安装目标类 Hook。
 */
public final class AdBlockModule extends XposedModule {
    private static final String TAG = "YHWL-AdBlock";
    private static final String TARGET = "com.yhwl.myapplication";

    private volatile boolean installed;

    @Override
    public void onPackageLoaded(XposedModuleInterface.PackageLoadedParam param) {
        if (!TARGET.equals(param.getPackageName())) {
            return;
        }
        dlog("package loaded");
        try {
            Method attach = Application.class.getDeclaredMethod(
                    "attachBaseContext", Context.class);
            hookMethod(attach, chain -> {
                Object result = chain.proceed();
                try {
                    Object app = chain.getThisObject();
                    if (app != null) {
                        install(app.getClass().getClassLoader());
                    }
                } catch (Throwable t) {
                    dlog("install after attach failed: " + t);
                }
                return result;
            });
        } catch (Throwable t) {
            dlog("attach hook failed: " + t);
        }

        // 兜底：若当前 LSPosed 版本的 onPackageLoaded 晚于 attachBaseContext，
        // 仍在 Activity 创建前的 Application.onCreate 再尝试一次。
        try {
            Method onCreate = Application.class.getDeclaredMethod("onCreate");
            hookMethod(onCreate, chain -> {
                try {
                    Object app = chain.getThisObject();
                    if (app != null) {
                        install(app.getClass().getClassLoader());
                    }
                } catch (Throwable t) {
                    dlog("install at onCreate failed: " + t);
                }
                return chain.proceed();
            });
        } catch (Throwable t) {
            dlog("onCreate hook failed: " + t);
        }
    }

    @Override
    public void onPackageReady(XposedModuleInterface.PackageReadyParam param) {
        if (!TARGET.equals(param.getPackageName())) {
            return;
        }
        dlog("package ready");
        install(param.getClassLoader());
    }

    private synchronized void install(ClassLoader cl) {
        if (cl == null || installed) {
            return;
        }
        try {
            Class<?> r0g = Class.forName("r0.g", false, cl);
            Class<?> app = Class.forName("com.yhwl.myapplication.zcom.App", false, cl);
            Class<?> splash = Class.forName(
                    "com.yhwl.myapplication.main.activity.SplashActivity", false, cl);
            Class<?> home = Class.forName("a0.ab", false, cl);

            int count = 0;
            count += hookThirdParty(r0g);
            count += hookSelfAds(app, splash);
            count += hookPangle(home);
            count += hookFeatureUi(cl, home);
            installed = true;
            dlog("installed hooks=" + count);
        } catch (Throwable t) {
            // 真实 DEX 尚未注入时会走到这里；等下一次生命周期回调重试。
            dlog("install deferred: " + t);
        }
    }

    /**
     * AnyThink/TopOn 应用层入口都在 r0.g。
     * 只 hook 应用实际调用的六个公开入口；ay/ap/au/av 是它们内部的实现细节。
     */
    private int hookThirdParty(Class<?> cls) {
        int count = 0;
        for (Method m : cls.getDeclaredMethods()) {
            if (m.getReturnType() != void.class) {
                continue;
            }
            switch (m.getName()) {
                case "k":   // 开屏
                case "ar":  // 插屏（带自定义广告位）
                case "as":  // 插屏（默认广告位）
                case "at":  // 原生
                case "aq":  // banner
                case "aw":  // 激励视频
                    if (hookMethod(m, chain -> null)) {
                        count++;
                    }
                    break;
                default:
                    break;
            }
        }
        return count;
    }

    /**
     * 自建广告（advapi.icoreedu.com）：
     *  - App.getArrayAdvList() 返回空，屏蔽主界面 banner/弹窗/原生位置；
     *  - SplashActivity.p() 清空开屏列表，避免位置 2 的自定义开屏；
     *  - SplashActivity.ai() 直接跳到 aj()，不再加载 AnyThink 开屏也不等 5 秒。
     */
    private int hookSelfAds(Class<?> app, Class<?> splash) {
        int count = 0;

        Method getAdvList = find(app, "getArrayAdvList", 0);
        if (getAdvList != null
                && hookMethod(getAdvList, chain -> new ArrayList<Object>())) {
            count++;
        }

        Method notifyList = find(splash, "p", 2);
        if (notifyList != null) {
            if (hookMethod(notifyList, chain -> {
                Object[] args = chain.getArgs().toArray();
                if (args.length == 2) {
                    args[1] = new ArrayList<Object>();
                }
                return chain.proceed(args);
            })) {
                count++;
            }
        }

        Method startThirdParty = find(splash, "ai", 0);
        Method jumpMain = find(splash, "aj", 0);
        if (startThirdParty != null && jumpMain != null) {
            jumpMain.setAccessible(true);
            if (hookMethod(startThirdParty, chain -> {
                try {
                    jumpMain.invoke(chain.getThisObject());
                } catch (Throwable t) {
                    dlog("jump failed: " + t);
                }
                return null;
            })) {
                count++;
            }
        }
        return count;
    }

    /**
     * 首页 MainHomeFragment 在没有自建 banner 时会调用
     * a0.ab.V(codeId, width, height) 直连穿山甲 banner。
     */
    private int hookPangle(Class<?> cls) {
        int count = 0;
        for (Method m : cls.getDeclaredMethods()) {
            if ("V".equals(m.getName())
                    && m.getParameterTypes().length == 3
                    && m.getReturnType() == void.class) {
                if (hookMethod(m, chain -> null)) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * 去除“超值福利”和“兑换商品”功能及对应 UI：
     *  - a0.ab.f()：隐藏首页“超值福利”区块，以及首页的 mainTabLayout/mainViewPager（兑换商品）；
     *  - a0.bc.f()：隐藏“福利”页；
     *  - a0.e.f()：隐藏整个兑换页（积分商品/兑换记录/兑换商品）；
     *  - a0.as.f()：隐藏“我的”页的“福利查看”“积分订单”和“可提现收益”卡片；
     *  - MainMainActivity.initView()：隐藏底部导航的“福利”和“兑换”入口；
     *  - GoodsDetailActivity.initView()：隐藏商品详情底部“兑换”栏。
     *
     * 只做 UI/入口隐藏，不修改业务数据，不伪造数据。
     */
    private int hookFeatureUi(ClassLoader cl, Class<?> home) {
        int count = 0;

        Method homeView = find(home, "f", 0);
        if (homeView != null) {
            if (hookMethod(homeView, chain -> {
                Object result = chain.proceed();
                if (result instanceof View) {
                    View root = (View) result;
                    hideBenefitSection(root);
                    hideById(root, "mainTabLayout");
                    hideById(root, "mainViewPager");
                }
                return result;
            })) {
                count++;
            }
        }

        try {
            Class<?> exchange = Class.forName("a0.e", false, cl);
            Method exchangeView = find(exchange, "f", 0);
            if (exchangeView != null) {
                if (hookMethod(exchangeView, chain -> {
                    Object result = chain.proceed();
                    if (result instanceof View) {
                        ((View) result).setVisibility(View.GONE);
                    }
                    return result;
                })) {
                    count++;
                }
            }
        } catch (Throwable t) {
            dlog("hook exchange ui failed: " + t);
        }

        try {
            Class<?> task = Class.forName("a0.bc", false, cl);
            Method taskView = find(task, "f", 0);
            if (taskView != null) {
                if (hookMethod(taskView, chain -> {
                    Object result = chain.proceed();
                    if (result instanceof View) {
                        ((View) result).setVisibility(View.GONE);
                    }
                    return result;
                })) {
                    count++;
                }
            }
        } catch (Throwable t) {
            dlog("hook task ui failed: " + t);
        }

        try {
            Class<?> mine = Class.forName("a0.as", false, cl);
            Method mineView = find(mine, "f", 0);
            if (mineView != null) {
                if (hookMethod(mineView, chain -> {
                    Object result = chain.proceed();
                    if (result instanceof View) {
                        hideById((View) result, "ll_mytask");
                        hideById((View) result, "ll_orderlist");
                        hideParentOfText((View) result, "可提现收益");
                    }
                    return result;
                })) {
                    count++;
                }
            }
        } catch (Throwable t) {
            dlog("hook mine ui failed: " + t);
        }

        try {
            Class<?> main = Class.forName(
                    "com.yhwl.myapplication.main.activity.MainMainActivity", false, cl);
            Method initView = find(main, "initView", 0);
            if (initView != null) {
                if (hookMethod(initView, chain -> {
                    Object result = chain.proceed();
                    Object self = chain.getThisObject();
                    if (self instanceof Activity) {
                        hideById((Activity) self, "taskRelativeLayout");
                        hideById((Activity) self, "exchangeRelativeLayout");
                    }
                    return result;
                })) {
                    count++;
                }
            }
        } catch (Throwable t) {
            dlog("hook main nav failed: " + t);
        }

        try {
            Class<?> goods = Class.forName(
                    "com.yhwl.myapplication.good.activity.GoodsDetailActivity", false, cl);
            Method initView = find(goods, "initView", 0);
            if (initView != null) {
                if (hookMethod(initView, chain -> {
                    Object result = chain.proceed();
                    Object self = chain.getThisObject();
                    if (self instanceof Activity) {
                        hideById((Activity) self, "bottomInclude");
                    }
                    return result;
                })) {
                    count++;
                }
            }
        } catch (Throwable t) {
            dlog("hook goods detail failed: " + t);
        }

        return count;
    }

    private static void hideBenefitSection(View root) {
        View grid = findById(root, "moneyGridView");
        View section = null;
        if (grid != null) {
            View child = grid;
            ViewParent parent = child.getParent();
            while (parent instanceof View) {
                if (parent.getClass().getName().endsWith("AppBarLayout")) {
                    section = child;
                    break;
                }
                child = (View) parent;
                parent = child.getParent();
            }
        }
        if (section == null) {
            View title = findText(root, "超值福利");
            if (title != null) {
                ViewParent p1 = title.getParent();
                if (p1 instanceof View) {
                    ViewParent p2 = ((View) p1).getParent();
                    if (p2 instanceof View) {
                        section = (View) p2;
                    }
                }
            }
        }
        if (section != null) {
            section.setVisibility(View.GONE);
        } else {
            if (grid != null) {
                grid.setVisibility(View.GONE);
            }
            hideById(root, "textViewMore");
        }
    }

    private static View findById(View root, String idName) {
        if (root == null) {
            return null;
        }
        try {
            int id = root.getResources().getIdentifier(
                    idName, "id", root.getContext().getPackageName());
            return id == 0 ? null : root.findViewById(id);
        } catch (Throwable t) {
            return null;
        }
    }

    private static void hideById(View root, String idName) {
        View view = findById(root, idName);
        if (view != null) {
            view.setVisibility(View.GONE);
        }
    }

    private static View findById(Activity activity, String idName) {
        if (activity == null) {
            return null;
        }
        try {
            int id = activity.getResources().getIdentifier(
                    idName, "id", activity.getPackageName());
            return id == 0 ? null : activity.findViewById(id);
        } catch (Throwable t) {
            return null;
        }
    }

    private static void hideById(Activity activity, String idName) {
        View view = findById(activity, idName);
        if (view != null) {
            view.setVisibility(View.GONE);
        }
    }

    private static View findText(View root, String text) {
        if (root == null) {
            return null;
        }
        if (root instanceof TextView) {
            CharSequence value = ((TextView) root).getText();
            if (value != null && text.contentEquals(value)) {
                return root;
            }
        }
        if (root instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) root;
            for (int i = 0; i < group.getChildCount(); i++) {
                View found = findText(group.getChildAt(i), text);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }

    private static void hideParentOfText(View root, String text) {
        View child = findText(root, text);
        if (child == null) {
            return;
        }
        ViewParent parent = child.getParent();
        if (parent instanceof View) {
            ((View) parent).setVisibility(View.GONE);
        }
    }

    private boolean hookMethod(Method method, XposedInterface.Hooker hooker) {
        try {
            method.setAccessible(true);
            hook(method).intercept(hooker);
            return true;
        } catch (Throwable t) {
            dlog("hook failed " + method + ": " + t);
            return false;
        }
    }

    private static Method find(Class<?> cls, String name, int parameterCount) {
        for (Method m : cls.getDeclaredMethods()) {
            if (m.getName().equals(name)
                    && m.getParameterTypes().length == parameterCount) {
                return m;
            }
        }
        return null;
    }

    private void dlog(String msg) {
        try {
            log(4, TAG, msg);
        } catch (Throwable ignored) {
            // 日志失败不影响 Hook。
        }
    }
}
