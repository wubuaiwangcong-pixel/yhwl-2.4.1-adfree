package com.yhwl.myapplication.zcom;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.lifecycle.MutableLiveData;
import com.alibaba.android.arouter.launcher.ARouter;
import com.anythink.core.api.ATSDK;
import com.anythink.network.baidu.BaiduATCustomController;
import com.anythink.network.baidu.BaiduATInitManager;
import com.anythink.network.ks.KSATCustomController;
import com.anythink.network.ks.KSATInitManager;
import com.anythink.network.toutiao.TTATInitManager;
import com.baidu.mobads.sdk.api.BDAdConfig;
import com.bsdk.stime.BSTSdk;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.github.gzuliyujiang.oaid.DeviceIdentifier;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.kwad.sdk.api.KsCustomController;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.mm.opensdk.modelmsg.SendAuth;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.umeng.commonsdk.UMConfigure;
import com.yhwl.myapplication.main.activity.HuaWeiAuthActivity;
import com.yhwl.myapplication.main.activity.SplashActivity;
import com.yhwl.myapplication.zcom.base.BaseApplication;
import java.util.ArrayList;
import java.util.List;
import q0.i;
import q0.j;
import u0.u;
import x0.aa;
import x0.ad;
import x0.ae;
import x0.aj;
import x0.ak;
import x0.an;
import x0.l;
import x0.n;
import x0.t;
import x0.z;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class App extends BaseApplication {
    public static final String APP_ID = "wxb1f6442072354049";
    private static final long MIN_BACKGROUND_DURATION = 5000;
    private static final long SPLASH_RESUME_INTERVAL = 30000;
    private static App instance;
    public static IWXAPI mWXApi;
    private static String oaid;
    private String accId;
    private String ispId;
    private String xingeToken = "";
    private l memberBean = null;
    private n mobileLoginBean = null;
    private String BASE_URL_APP = "https://www.szyhznkj.net/xcxInterface/app";
    private final MutableLiveData<aa> sysParaLiveData = new MutableLiveData<>();
    private final MutableLiveData<ae> userInfoLiveData = new MutableLiveData<>();
    private ad thirdUserinfoBean = null;
    private ak wxUserinfoBean = null;
    private ArrayList<x0.a> arrayAdvList = new ArrayList<>();
    private boolean mbLogin = false;
    private z sellerBean = null;
    private x0.c appAdvertBean = null;
    public List<t> pointRuleInfoBean = null;
    private p0.a connectType = p0.a.NONE;
    private int mActivityStartedCount = 0;
    private long mLastBackgroundTime = 0;
    private long mLastSplashShowTime = 0;
    private boolean mFullScreenAdShowing = false;
    private final Application.ActivityLifecycleCallbacks mAppLifecycleCallbacks = new a();
    private Activity mTopActivity = null;

    public class a implements Application.ActivityLifecycleCallbacks {
        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (App.this.mTopActivity == activity) {
                App.this.mTopActivity = null;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            App.this.mTopActivity = activity;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            App.this.mActivityStartedCount++;
            if (App.this.mActivityStartedCount == 1) {
                App.this.onAppForeground(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            App.this.mActivityStartedCount--;
            if (App.this.mActivityStartedCount == 0) {
                App.this.onAppBackground();
            }
        }
    }

    public class b extends BaiduATCustomController {
        public b() {
        }

        public boolean getPermissionAppList() {
            return false;
        }

        public boolean getPermissionAppUpdate() {
            return false;
        }

        public boolean getPermissionReadDeviceID() {
            return false;
        }

        public boolean getPermissionRunningApp() {
            return false;
        }
    }

    public class c extends KSATCustomController {

        public class a extends KsCustomController {
            public a() {
            }

            public boolean canReadInstalledPackages() {
                return false;
            }

            public boolean canReadLocation() {
                return false;
            }

            public boolean canUseMacAddress() {
                return false;
            }

            public boolean canUseNetworkState() {
                return false;
            }

            public boolean canUseOaid() {
                return false;
            }

            public boolean canUsePhoneState() {
                return false;
            }

            public boolean canUseStoragePermission() {
                return false;
            }

            public String getAndroidId() {
                return null;
            }

            public String getImei() {
                return null;
            }

            public String[] getImeis() {
                return null;
            }

            public List getInstalledPackages() {
                return null;
            }

            public String getMacAddress() {
                return null;
            }

            public String getOaid() {
                return null;
            }
        }

        public c() {
        }

        public boolean getCanReadICCID() {
            return false;
        }

        public boolean getCanReadMacAddress() {
            return false;
        }

        public boolean getCanReadNearbyWifiList() {
            return false;
        }

        public KsCustomController getKsCustomeController() {
            return new a();
        }
    }

    public class d extends TTCustomController {
        public d() {
        }

        public boolean alist() {
            return false;
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ Context b;

        public e(Context context) {
            this.b = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            App.this.loginWithWeChat(this.b);
        }
    }

    public class f implements y0.b {
        public f() {
        }

        @Override // y0.b
        public void a(String str) {
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, String str2) {
        }
    }

    public class g implements Runnable {
        public final /* synthetic */ Context b;
        public final /* synthetic */ aa c;
        public final /* synthetic */ ae d;

        public g(Context context, aa aaVar, ae aeVar) {
            this.b = context;
            this.c = aaVar;
            this.d = aeVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            App.this.startRecharge(this.b, this.c.a().intValue() - this.d.i().intValue());
        }
    }

    public class h implements y0.b {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ int d;

        public class a implements y0.b {
            public a() {
            }

            @Override // y0.b
            public void a(String str) {
                if (TextUtils.isEmpty(App.get().getUserinfoBean().r()) || str.equals("微信未授权获取appId")) {
                    App.get().showAuthDialog(h.this.a);
                }
                if (TextUtils.isEmpty(str)) {
                    str = "创建支付订单失败";
                }
                Toast.makeText(h.this.a, str, 0).show();
            }

            @Override // y0.b
            public void b(String str, x0.d dVar, aj ajVar) {
                if (ajVar == null) {
                    Toast.makeText(h.this.a, "获取支付参数失败", 0).show();
                } else {
                    if (u.a(ajVar)) {
                        return;
                    }
                    Toast.makeText(h.this.a, "发起支付失败", 0).show();
                }
            }
        }

        public h(Context context, String str, String str2, int i) {
            this.a = context;
            this.b = str;
            this.c = str2;
            this.d = i;
        }

        @Override // y0.b
        public void a(String str) {
            if (TextUtils.isEmpty(str)) {
                str = "获取订单号失败";
            }
            Toast.makeText(this.a, str, 0).show();
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, String str2) {
            if (TextUtils.isEmpty(str2)) {
                Toast.makeText(this.a, "获取订单号失败", 0).show();
                return;
            }
            z0.e.g(this.b, this.c, this.d + "", str2, new a());
        }
    }

    private void configAdSdkPrivacy() {
        try {
            BDAdConfig.Builder builder = new BDAdConfig.Builder();
            builder.putExtraParam("pk_change_rc", "false");
            builder.putExtraParam("mi_market_rc", "false");
            BaiduATInitManager.getInstance().setBDAdConfigBuilder(builder);
            BaiduATInitManager.getInstance().setBaiduATCustomController(new b());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            KSATInitManager.getInstance().setKSATCustomController(new c());
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        try {
            TTATInitManager.getInstance().setTtCustomController(new d());
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    private void disableSatelliteFeatures() {
        try {
            System.setProperty("satellite.disable", "true");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static App get() {
        return instance;
    }

    public static String getOaid() {
        String strB = i.a().b("oaid");
        if (oaid == null && !strB.isEmpty()) {
            oaid = strB;
        }
        return oaid;
    }

    private static String getSystemProperty(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getDeclaredMethod("get", String.class).invoke(cls, str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean isHarmonyOS() {
        try {
            Class.forName("com.huawei.system.BuildEx");
            return true;
        } catch (ClassNotFoundException unused) {
            String systemProperty = getSystemProperty("ro.build.version.hm");
            String systemProperty2 = getSystemProperty("ro.hw.build.version.release");
            if (systemProperty == null || systemProperty.isEmpty()) {
                return (systemProperty2 == null || systemProperty2.isEmpty()) ? false : true;
            }
            return true;
        }
    }

    public static boolean isHuaweiDevice() {
        String str = Build.BRAND;
        String str2 = Build.MANUFACTURER;
        return "huawei".equalsIgnoreCase(str) || "huawei".equalsIgnoreCase(str2) || "honor".equalsIgnoreCase(str) || "honor".equalsIgnoreCase(str2) || "harmony".equalsIgnoreCase(str) || isHarmonyOS();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAppBackground() {
        this.mLastBackgroundTime = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAppForeground(Activity activity) {
        if (this.mFullScreenAdShowing) {
            this.mFullScreenAdShowing = false;
            this.mLastBackgroundTime = System.currentTimeMillis();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.mLastBackgroundTime >= 5000 && jCurrentTimeMillis - this.mLastSplashShowTime >= SPLASH_RESUME_INTERVAL) {
            showSplashOnResume(activity);
        }
    }

    public static void setOaid(String str) {
        i.a().d("oaid", str);
        oaid = str;
    }

    private void showSplashOnResume(Activity activity) {
        if (activity != null) {
            try {
                if (activity instanceof SplashActivity) {
                    return;
                }
                this.mLastSplashShowTime = System.currentTimeMillis();
                Intent intent = new Intent(activity, (Class<?>) SplashActivity.class);
                intent.putExtra("from_background", true);
                activity.startActivity(intent);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startRecharge(Context context, int i) {
        ae userinfoBean = get().getUserinfoBean();
        if (userinfoBean == null) {
            Toast.makeText(this, "未获取到用户信息，请先登录", 0).show();
            return;
        }
        if (!get().isWechatAuth()) {
            get().showAuthDialog(context);
            return;
        }
        z0.e.o(1, 4, new h(context, userinfoBean.k() + "", userinfoBean.b() + "", i));
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public boolean checkLoginStatus() {
        if (isLogin()) {
            return true;
        }
        String memberKey = getMemberKey();
        if (memberKey == null || u0.t.a(memberKey)) {
            String cachedUserCredentials = getCachedUserCredentials();
            return (cachedUserCredentials == null || u0.t.a(cachedUserCredentials)) ? false : true;
        }
        setLogin(true);
        if ((!memberKey.contains("accTel=") || !memberKey.contains("&sign=")) && !memberKey.isEmpty()) {
            memberKey.startsWith("Bearer ");
        }
        return true;
    }

    public void clearUserCredentials() {
        i.a().d("cached_user_credentials", "");
        i.a().d("loginmobile", "");
        i.a().d("isLogin", "0");
    }

    public void clickAdvJump(x0.a aVar, Context context) {
        System.out.println(aVar.toString());
        z0.a.b(aVar.h(), new f());
        if (aVar.c().equals("")) {
            if (!aVar.i().equals("")) {
                jumpWX(aVar.d(), aVar.i());
            } else if (!aVar.g().equals("")) {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(aVar.g()));
                intent.addFlags(268435456);
                try {
                    startActivity(intent);
                } catch (Exception unused) {
                    j.c().f("跳转失败，未安装相关APP");
                }
            } else if (!aVar.f().equals("")) {
                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(aVar.f()));
                intent2.addFlags(268435456);
                try {
                    startActivity(intent2);
                } catch (Exception unused2) {
                    j.c().f("跳转失败，未安装相关APP");
                }
            } else if (!aVar.e().equals("")) {
                Intent intent3 = new Intent("android.intent.action.VIEW");
                intent3.setData(Uri.parse(aVar.e()));
                intent3.addFlags(268435456);
                try {
                    startActivity(intent3);
                } catch (Exception unused3) {
                    j.c().f("跳转失败，未安装相关APP");
                }
            }
        }
        if (aVar.c().equals("2")) {
            jumpWX(aVar.d(), aVar.i());
            return;
        }
        if (aVar.c().equals("3")) {
            Intent intent4 = new Intent("android.intent.action.VIEW", Uri.parse(aVar.g()));
            intent4.addFlags(268435456);
            try {
                startActivity(intent4);
                return;
            } catch (Exception unused4) {
                j.c().f("跳转失败，未安装相关APP");
                return;
            }
        }
        if (aVar.c().equals("4")) {
            Intent intent5 = new Intent("android.intent.action.VIEW", Uri.parse(aVar.f()));
            intent5.addFlags(268435456);
            try {
                startActivity(intent5);
                return;
            } catch (Exception unused5) {
                j.c().f("跳转失败，未安装相关APP");
                return;
            }
        }
        if (aVar.c().equals("5")) {
            Intent intent6 = new Intent("android.intent.action.VIEW");
            intent6.setData(Uri.parse(aVar.e()));
            intent6.addFlags(268435456);
            try {
                startActivity(intent6);
            } catch (Exception unused6) {
                j.c().f("跳转失败，未安装相关APP");
            }
        }
    }

    public String determineDeviceType(an anVar) {
        String str;
        String strE;
        if (anVar == null) {
            return "未知设备";
        }
        String strF = anVar.f();
        strF.getClass();
        switch (strF) {
            case "1":
                str = "热水表";
                break;
            case "2":
                str = "开水器";
                break;
            case "3":
                str = "吹风机";
                break;
            case "4":
                str = "洗衣机";
                break;
            case "5":
                str = "足疗机";
                break;
            case "6":
                str = "按摩椅";
                break;
            case "7":
                str = "共享设备";
                break;
            default:
                str = "未知设备";
                break;
        }
        if ("未知设备".equals(str) && (strE = anVar.e()) != null) {
            if (strE.contains("热水") || strE.contains("热水器")) {
                return "热水表";
            }
            if (strE.contains("开水")) {
                return "开水器";
            }
            if (strE.contains("吹风") || strE.contains("吹风机")) {
                return "吹风机";
            }
            if (strE.contains("洗衣")) {
                return "洗衣机";
            }
            if (strE.contains("足疗")) {
                return "足疗机";
            }
            if (strE.contains("按摩")) {
                return "按摩椅";
            }
        }
        return str;
    }

    public void finishOk(Activity activity) {
        activity.setResult(-1);
        activity.finish();
    }

    public String getAccId() {
        return this.accId;
    }

    public x0.c getAppAdvertBean() {
        return this.appAdvertBean;
    }

    public ArrayList<x0.a> getArrayAdvList() {
        return this.arrayAdvList;
    }

    public String getBASE_URL_APP() {
        return this.BASE_URL_APP;
    }

    public String getCachedPhone() {
        String cachedUserCredentials = getCachedUserCredentials();
        if (cachedUserCredentials == null || cachedUserCredentials.isEmpty()) {
            return null;
        }
        String[] strArrSplit = cachedUserCredentials.split("\\|");
        if (strArrSplit.length >= 1) {
            return strArrSplit[0];
        }
        return null;
    }

    public String getCachedUserCredentials() {
        return i.a().b("cached_user_credentials");
    }

    public p0.a getConnectType() {
        return this.connectType;
    }

    public String getIspId() {
        return this.ispId;
    }

    public l getMemberBean() {
        return this.memberBean;
    }

    public String getMemberKey() {
        return i.a().b("shared_member_key");
    }

    public n getMobileLoginBean() {
        return this.mobileLoginBean;
    }

    public List<t> getPointRuleInfoBean() {
        return this.pointRuleInfoBean;
    }

    public z getSellerBean() {
        return this.sellerBean;
    }

    public String getSellerKey() {
        return i.a().b("shared_seller_key");
    }

    public aa getSysParaBean() {
        return (aa) this.sysParaLiveData.getValue();
    }

    public MutableLiveData<aa> getSysParaLiveData() {
        return this.sysParaLiveData;
    }

    public MutableLiveData<ae> getUserInfoLiveData() {
        return this.userInfoLiveData;
    }

    public ae getUserinfoBean() {
        return (ae) this.userInfoLiveData.getValue();
    }

    public ak getWxUserinfoBean() {
        return this.wxUserinfoBean;
    }

    public String getXingeToken() {
        return this.xingeToken;
    }

    public void initSDK() {
        configAdSdkPrivacy();
        ATSDK.init(getApplicationContext(), "a6ab080ad02cf1", "ac255e14b244b03806bd1e29c6c32dde1");
        ATSDK.start();
        UMConfigure.init(this, "69e1e3976f259537c79a973c", Build.BRAND, 1, "");
        DeviceIdentifier.register(this);
        disableSatelliteFeatures();
        q0.h.a().b("yokey_tag");
        j.c().d(this, getString(ao.i.h), getString(ao.i.a));
        q0.g.g().i(this, "ShopAI", get().dp2Px(4), get().dp2Px(12));
        registerActivityLifecycleCallbacks(this.mAppLifecycleCallbacks);
        LiveEventBus.config().lifecycleObserverAlwaysActive(true).autoClear(false);
        w0.a.q().y(this, "https://advapi.icoreedu.com", "/api/adv/", "20");
        v0.g.a().m(14);
        v0.g.a().n(getColors(ao.c.a), getColors(ao.c.j), getColors(ao.c.b), getColors(ao.c.k));
        v0.g.a().v(7);
        v0.g.a().u(getColors(ao.c.a));
        v0.g.a().w(getString(ao.i.d));
        v0.g.a().p(ao.g.u);
        v0.g.a().o(-7829368);
        v0.g.a().q(getString(ao.i.f));
        v0.g.a().s(ao.g.v);
        v0.g.a().r(-7829368);
        v0.g.a().t(getString(ao.i.c));
        IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(this, APP_ID, true);
        mWXApi = iwxapiCreateWXAPI;
        iwxapiCreateWXAPI.registerApp(APP_ID);
    }

    public boolean isGuest(Context context) {
        ae userinfoBean = getUserinfoBean();
        if (userinfoBean == null) {
            return true;
        }
        if (!get().isWechatAuth()) {
            get().showAuthDialog(context);
            return true;
        }
        if (userinfoBean.k().intValue() != 0) {
            return false;
        }
        j.c().f("请先扫描设备上的二维码绑定项目");
        return true;
    }

    public boolean isLogin() {
        return this.mbLogin;
    }

    public boolean isMemberLogin() {
        return !u0.t.a(getMemberKey());
    }

    public boolean isNeedDeposit(Context context) {
        ae userinfoBean = get().getUserinfoBean();
        aa sysParaBean = get().getSysParaBean();
        if (sysParaBean == null) {
            return false;
        }
        String str = String.format("该项目需要支付押金%.2f元", Double.valueOf(((double) (sysParaBean.a().intValue() - userinfoBean.i().intValue())) / 1000.0d));
        if (sysParaBean.a().intValue() <= userinfoBean.i().intValue()) {
            return false;
        }
        u0.a.g(context, str, new g(context, sysParaBean, userinfoBean));
        return true;
    }

    public boolean isSellerLogin() {
        return !u0.t.a(getSellerKey());
    }

    public boolean isWechatAuth() {
        ae userinfoBean = getUserinfoBean();
        return (userinfoBean == null || userinfoBean.r().equals("")) ? false : true;
    }

    public void jumpWX(String str, String str2) {
        WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
        req.userName = str;
        req.path = str2;
        req.miniprogramType = 0;
        mWXApi.sendReq(req);
    }

    public void loginWithWeChat(Context context) {
        if (isHuaweiDevice()) {
            Intent intent = new Intent(context, (Class<?>) HuaWeiAuthActivity.class);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
            return;
        }
        get();
        if (!mWXApi.isWXAppInstalled()) {
            j.c().f("手机未安装微信客户端");
            return;
        }
        SendAuth.Req req = new SendAuth.Req();
        req.scope = "snsapi_userinfo";
        req.state = "yhwl_wechat_login";
        get();
        mWXApi.sendReq(req);
    }

    @Override // android.app.Application
    public void onCreate() {
        BSTSdk.init(this);
        super.onCreate();
        instance = this;
        ARouter.init(this);
        q0.a.c().e("P12appYhznkjyxgs");
        i.a().c(getSharedPreferences("shared_shopai", 0));
        UMConfigure.preInit(this, "69e1e3976f259537c79a973c", Build.BRAND);
    }

    public void saveUserCredentials(String str, String str2) {
        i.a().d("cached_user_credentials", str + "|" + str2);
    }

    public void setAccId(String str) {
        this.accId = str;
    }

    public void setAppAdvertBean(x0.c cVar) {
        this.appAdvertBean = cVar;
    }

    public void setArrayAdvList(ArrayList<x0.a> arrayList) {
        this.arrayAdvList.addAll(arrayList);
    }

    public void setBASE_URL_APP(String str) {
        this.BASE_URL_APP = str;
    }

    public void setConnectType(p0.a aVar) {
        this.connectType = aVar;
    }

    public void setFullScreenAdShowing(boolean z) {
        this.mFullScreenAdShowing = z;
    }

    public void setIspId(String str) {
        this.ispId = str;
    }

    public void setLogin(boolean z) {
        this.mbLogin = z;
    }

    public void setMemberBean(l lVar) {
        this.memberBean = lVar;
    }

    public void setMobileLoginBean(n nVar) {
        this.mobileLoginBean = nVar;
    }

    public void setPointRuleInfoBean(List<t> list) {
        this.pointRuleInfoBean = list;
    }

    public void setSellerBean(z zVar) {
        this.sellerBean = zVar;
    }

    public void setSysParaBean(aa aaVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.sysParaLiveData.setValue(aaVar);
        } else {
            this.sysParaLiveData.postValue(aaVar);
        }
    }

    public void setUserinfoBean(ae aeVar) {
        if (aeVar == null) {
            i.a().d("ispId", "");
            i.a().d("accId", "");
        } else {
            i.a().d("ispId", aeVar.k() + "");
            i.a().d("accId", aeVar.b() + "");
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.userInfoLiveData.setValue(aeVar);
        } else {
            this.userInfoLiveData.postValue(aeVar);
        }
    }

    public void setWxUserinfoBean(ak akVar) {
        this.wxUserinfoBean = akVar;
    }

    public void setXingeToken(String str) {
        this.xingeToken = str;
    }

    public void showAuthDialog(Context context) {
        u0.a.m(context, "温馨提示", "需要微信授权才能进行该操作，是否现在授权？", new e(context));
    }

    public void showDepositDialog(Context context) {
        ae userinfoBean = getUserinfoBean();
        aa sysParaBean = getSysParaBean();
        if (userinfoBean.i().intValue() >= sysParaBean.a().intValue()) {
            return;
        }
        u0.a.e(context, String.format("该项目需要支付押金%.2f元", Double.valueOf(((double) sysParaBean.a().intValue()) / 1000.0d)));
    }

    public void start(String str) {
        ARouter.getInstance().build(str).navigation();
    }

    public void startArticle(String str) {
        start("/main/article/detail", "data_id", str);
    }

    public void startChat(String str) {
        start("/member/chat", "data_url", str);
    }

    public void startGoods(a1.b bVar) {
        start("/goods/goods", "data_json", u0.g.f(bVar));
    }

    public void startGoodsBuy(a1.a aVar) {
        start("/goods/buy", "data_json", u0.g.f(aVar));
    }

    public void startGoodsList(a1.c cVar) {
        start("/goods/list", "data_json", u0.g.f(cVar));
    }

    public void startMain(String str) {
        if (u0.t.a(str)) {
            start("/main/main");
        } else {
            start("/main/main", "data_url", str);
        }
    }

    public void startMemberLogin() {
        if (isMemberLogin()) {
            return;
        }
        start("/member/login");
    }

    public void startOrderPinGou(a1.d dVar) {
        start("/order/pin/gou", "data_json", u0.g.f(dVar));
    }

    public void startPasswordLogin() {
        if (isMemberLogin()) {
            return;
        }
        start("/mobile/oldlogin");
    }

    public void startRedPacket(String str) {
        start("/main/red/packet", "data_id", str);
    }

    public void startSellerLogin() {
        if (isSellerLogin()) {
            return;
        }
        start("/seller/login");
    }

    public void startSpecial(String str) {
        start("/main/special", "data_id", str);
    }

    public void startStore(String str) {
        start("/store/index", "data_id", str);
    }

    public void startTypeValue(String str, String str2) {
        str.getClass();
        switch (str) {
            case "special":
                startSpecial(str2);
                break;
            case "keyword":
                a1.c cVar = new a1.c();
                cVar.b(str2);
                startGoodsList(cVar);
                break;
            case "article":
                startArticle(str2);
                break;
            case "2":
                startGoods(new a1.b(str2));
                break;
            case "url":
                startUrl(str2);
                break;
            case "goods":
                startGoods(new a1.b(str2));
                break;
            case "store":
                startStore(str2);
                break;
        }
    }

    public void startUrl(String str) {
        if (str.contains("gc_id=")) {
            a1.c cVar = new a1.c();
            cVar.a(str.substring(str.lastIndexOf("=") + 1));
            startGoodsList(cVar);
            return;
        }
        if (str.contains("goods_id=")) {
            startGoods(new a1.b(str.substring(str.lastIndexOf("=") + 1)));
            return;
        }
        if (str.contains("store_id=")) {
            startStore(str.substring(str.lastIndexOf("=") + 1));
            return;
        }
        if (str.contains("article_id=")) {
            startArticle(str.substring(str.lastIndexOf("=") + 1));
            return;
        }
        if (str.contains("special_id=")) {
            startSpecial(str.substring(str.lastIndexOf("=") + 1));
            return;
        }
        if (str.contains("red_packet.html?id=")) {
            startRedPacket(str.substring(str.lastIndexOf("=") + 1));
            return;
        }
        if (str.contains("chat_info.html?t_id=")) {
            str.substring(str.lastIndexOf("=") + 1);
            return;
        }
        if (str.contains("shop.html")) {
            start("/store/list");
            return;
        }
        if (str.contains("signin.html")) {
            start("/main/sign");
            return;
        }
        if (str.contains("pingou_list.html")) {
            start("/goods/pin/gou");
            return;
        }
        if (str.contains("product_list.html")) {
            startGoodsList(new a1.c());
            return;
        }
        if (str.contains("product_dazhe.html")) {
            start("/goods/roubbuy", "data_position", 1);
            return;
        }
        if (str.contains("product_robbuy.html")) {
            start("/goods/roubbuy", "data_position", 2);
            return;
        }
        if (str.contains("coupon_list.html")) {
            start("/main/voucher", "data_position", 1);
            return;
        }
        if (str.contains("voucher_list.html")) {
            start("/main/voucher", "data_position", 2);
        } else if (str.contains("pointspro_list.html")) {
            get().start("/point/list");
        } else {
            start("/main/browser", "data_url", str);
        }
    }

    public void start(String str, String str2, int i) {
        ARouter.getInstance().build(str).withInt(str2, i).navigation();
    }

    public void finishOk(Activity activity, Intent intent) {
        activity.setResult(-1, intent);
        activity.finish();
    }

    public void start(String str, String str2, String str3) {
        ARouter.getInstance().build(str).withString(str2, str3).navigation();
    }

    public void start(Activity activity, String str, int i) {
        ARouter.getInstance().build(str).navigation(activity, i);
    }

    public void start(Activity activity, String str, String str2, String str3, int i) {
        ARouter.getInstance().build(str).withString(str2, str3).navigation(activity, i);
    }
}
